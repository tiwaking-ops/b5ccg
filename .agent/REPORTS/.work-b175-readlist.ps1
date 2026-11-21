$ErrorActionPreference = 'Stop'
$OutDir = '.agent/REPORTS/.work-b175'
$root = 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images'
$sha = [System.Security.Cryptography.SHA256]::Create()
function Get-Sha256([string]$path) {
    $bytes = [System.IO.File]::ReadAllBytes($path)
    (($sha.ComputeHash($bytes) | ForEach-Object { $_.ToString('x2') }) -join '')
}

$mj = Get-Content (Join-Path $root 'sorted\MAPPING.json') -Raw | ConvertFrom-Json
# title-key index (case-insensitive)
$idx = @{}
foreach ($p in $mj.mapping.PSObject.Properties) { $idx[$p.Name.ToLower()] = $p.Value }

function Get-Records([string]$path) {
    $raw = Get-Content $path -Raw | ConvertFrom-Json
    if ($raw.PSObject.Properties['cards']) { return @($raw.cards) }
    return @($raw)
}
$prem = Get-Records 'b5ccg\resources\cards\premiere.json'
$del  = Get-Records 'b5ccg\resources\cards\deluxe.json'
$pc = @($prem | Where-Object { $_.id -like 'char_*' })
$dc = @($del  | Where-Object { $_.id -like 'de_char_*' })

$sortedByName = @{}
Get-ChildItem -LiteralPath (Join-Path $root 'sorted') -File | ForEach-Object { if ($_.Extension -ne '.json') { $sortedByName[$_.BaseName.ToLower()] = $_.FullName } }
$sanitByName = @{}
Get-ChildItem -LiteralPath (Join-Path $root 'sanitized') -File | ForEach-Object { $sanitByName[$_.BaseName.ToLower()] = $_.FullName }
$rootByName = @{}
Get-ChildItem -LiteralPath $root -File | ForEach-Object {
    if ($_.Extension -in '.jpg','.gif','.png') {
        $n = $_.BaseName.ToLower() -replace '\.jpe?g$', ''
        if (-not $rootByName.ContainsKey($n)) { $rootByName[$n] = New-Object System.Collections.Generic.List[string] }
        $rootByName[$n].Add($_.FullName)
    }
}

function Join-Cands { $acc=@(); $seen=@{}; foreach ($x in $args) { if ($x -and -not $seen.ContainsKey($x)) { $seen[$x]=1; $acc+=$x } }; return $acc }

$rows = New-Object System.Collections.Generic.List[object]
foreach ($r in $pc) {
    $t = $r.title.ToLower()
    $cids = @()
    if ($idx.ContainsKey($t)) { $cids = $cids + ($idx[$t].files | ForEach-Object { Join-Path $root $_ }) }
    if ($sortedByName.ContainsKey($r.id.ToLower())) { $cids += $sortedByName[$r.id.ToLower()] }
    if ($sanitByName.ContainsKey($r.id.ToLower()))  { $cids += $sanitByName[$r.id.ToLower()] }
    # (V)/(AS) alternate-visible at root: title + suffix variants
    $n = $t -replace "[^a-z0-9]", ''
    if ($rootByName.ContainsKey($n)) { $cids += $rootByName[$n] }
    if ($rootByName.ContainsKey($n + 'v'))  { $cids += $rootByName[$n + 'v'] }
    if ($rootByName.ContainsKey($n + 'as')) { $cids += $rootByName[$n + 'as'] }
    $cids = Join-Cands $cids
    $rows.Add([PSCustomObject]@{ set='premiere'; id=$r.id; title=$r.title; paths=($cids -join ' | '); cand=$cids.Count })
}
foreach ($r in $dc) {
    $t = $r.title.ToLower()
    $cids = @()
    if ($idx.ContainsKey($t)) { $cids = $cids + ($idx[$t].files | ForEach-Object { Join-Path $root $_ }) }
    if ($sortedByName.ContainsKey($r.id.ToLower())) { $cids += $sortedByName[$r.id.ToLower()] }
    if ($sanitByName.ContainsKey($r.id.ToLower()))  { $cids += $sanitByName[$r.id.ToLower()] }
    $deid = $r.id.Substring(3)
    if ($sortedByName.ContainsKey($deid.ToLower())) { $cids += $sortedByName[$deid.ToLower()] }
    $n = $t -replace "[^a-z0-9]", ''
    if ($rootByName.ContainsKey($n)) { $cids += $rootByName[$n] }
    if ($rootByName.ContainsKey($n + 'v'))  { $cids += $rootByName[$n + 'v'] }
    if ($rootByName.ContainsKey($n + 'as')) { $cids += $rootByName[$n + 'as'] }
    $cids = Join-Cands $cids
    $rows.Add([PSCustomObject]@{ set='deluxe'; id=$r.id; title=$r.title; paths=($cids -join ' | '); cand=$cids.Count })
}
Write-Output ('rows: ' + $rows.Count)
$noCand = $rows | Where-Object { $_.cand -eq 0 }
Write-Output ('rows with NO candidate: ' + $noCand.Count)
$noCand | ForEach-Object { Write-Output ('  NO IMAGE: ' + $_.set + ' ' + $_.id + ' "' + $_.title + '"') }

# distinct-scan read set
$hashGroups = @{}
$i = 0
foreach ($r in $rows) {
    $r.paths -split ' \| ' | Where-Object { $_ } | ForEach-Object {
        $h = Get-Sha256 $_
        if (-not $hashGroups.ContainsKey($h)) { $hashGroups[$h] = New-Object System.Collections.Generic.List[string] }
        if (-not $hashGroups[$h].Contains($_)) { $hashGroups[$h].Add($_) }
    }
}
Write-Output ('distinct candidate FILES: ' + (($rows | ForEach-Object { $_.paths -split ' \| ' } | Where-Object { $_ } | Sort-Object -Unique).Count))
Write-Output ('distinct hashes among candidates: ' + $hashGroups.Count)

# emit read-list CSV: record -> list of candidate paths with short hash
$read = New-Object System.Collections.Generic.List[object]
foreach ($r in $rows) {
    $cells = foreach ($p in ($r.paths -split ' \| ')) {
        if ($p) { $p + ' [' + (Get-Sha256 $p).Substring(0,8) + ']' } else { '' }
    }
    $read.Add([PSCustomObject]@{ set=$r.set; id=$r.id; title=$r.title; candidates=($cells -join ' | ') })
}
$read | Export-Csv -LiteralPath (Join-Path $OutDir 'READLIST.csv') -NoTypeInformation -Encoding UTF8

# which hash groups span multiple titles (cross-title scan reuse?) - detect via candidate path overlap
$distinctFiles = $rows | ForEach-Object { $_.paths -split ' \| ' } | Where-Object { $_ } | Sort-Object -Unique
Write-Output '--- files serving 2+ records (same file as candidate for multiple printings) ---'
$owners = @{}
foreach ($r in $rows) { $r.paths -split ' \| ' | Where-Object { $_ } | ForEach-Object { if (-not $owners.ContainsKey($_)) { $owners[$_] = New-Object System.Collections.Generic.List[string] }; $owners[$_].Add($r.set + ':' + $r.id) } }
$multi = $owners.GetEnumerator() | Where-Object { $_.Value.Count -gt 1 } | Sort-Object Name
Write-Output ('files serving multiple records: ' + @($multi).Count)
$multi | Select-Object -First 40 | ForEach-Object { Write-Output ('  ' + (Split-Path $_.Key -Leaf) + ' <- ' + ($_.Value -join ', ')) }
