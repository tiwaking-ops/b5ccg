$ErrorActionPreference = 'Stop'
$OutDir = '.agent/REPORTS/.work-b175'
$root = 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images'
$sha = [System.Security.Cryptography.SHA256]::Create()
function Get-Sha256([string]$path) {
    $bytes = [System.IO.File]::ReadAllBytes($path)
    (($sha.ComputeHash($bytes) | ForEach-Object { $_.ToString('x2') }) -join '')
}

# sorted/ index json (what is the 1 json file there?)
Get-ChildItem -LiteralPath (Join-Path $root 'sorted') -Filter *.json | ForEach-Object {
    Write-Output ('sorted index file: ' + $_.Name + '  ' + $_.Length + ' B')
}

# all image files (recursive) keyed by hash
$allFiles = Get-ChildItem -LiteralPath $root -File -Recurse |
    Where-Object { $_.Name -notmatch '\.(json|md|db)$' }
Write-Output ('all image files (recursive): ' + $allFiles.Count)
$hashMap = @{}
foreach ($f in $allFiles) {
    $h = Get-Sha256 $f.FullName
    if (-not $hashMap.ContainsKey($h)) { $hashMap[$h] = New-Object System.Collections.Generic.List[string] }
    $hashMap[$h].Add($f.FullName)
}
Write-Output ('distinct hashes: ' + $hashMap.Count)

# pools
function Get-Records([string]$path) {
    $raw = Get-Content $path -Raw | ConvertFrom-Json
    if ($raw.PSObject.Properties['cards']) { return @($raw.cards) }
    return @($raw)
}
$prem = Get-Records 'b5ccg\resources\cards\premiere.json'
$del  = Get-Records 'b5ccg\resources\cards\deluxe.json'
$pc = @($prem | Where-Object { $_.id -like 'char_*' })
$dc = @($del  | Where-Object { $_.id -like 'de_char_*' })
Write-Output ('premiere char records: ' + $pc.Count + ' ; deluxe de_char records: ' + $dc.Count)

# candidate sets
$sortedDir = Join-Path $root 'sorted'
$sanitDir  = Join-Path $root 'sanitized'
$sortedByName = @{}
Get-ChildItem -LiteralPath $sortedDir -File | ForEach-Object { $sortedByName[$_.BaseName.ToLower()] = $_ }
$sanitByName = @{}
Get-ChildItem -LiteralPath $sanitDir -File | ForEach-Object { $sanitByName[$_.BaseName.ToLower()] = $_ }

function Norm([string]$t) {
    ($t.ToLower() -replace "[^a-z0-9]", '')
}
$rootByNorm = @{}
foreach ($f in $allFiles) {
    if ($f.DirectoryName -ne $root) { continue }
    $n = $f.BaseName.ToLower() -replace '\.jpe?g\.gif$', '' -replace "[^a-z0-9]", ''
    if (-not $rootByNorm.ContainsKey($n)) { $rootByNorm[$n] = New-Object System.Collections.Generic.List[string] }
    $rootByNorm[$n].Add($f.FullName)
}

function FindCandidates([string]$id, [string]$title, [string]$twinsorted) {
    $cands = New-Object System.Collections.Generic.List[string]
    # 1. id-keyed in sorted/
    if ($sortedByName.ContainsKey($id.ToLower())) { $cands.Add($sortedByName[$id.ToLower()].FullName) }
    # 2. twin (premiere) id-keyed in sorted/
    if ($twinsorted) { $cands.Add($twinsorted) }
    # 3. sanitized/ id-keyed
    if ($sanitByName.ContainsKey($id.ToLower())) { $cands.Add($sanitByName[$id.ToLower()].FullName) }
    # 4. title-named at root (normalized); also with 'V'/'AS' suffix stripped tries
    $t = Norm $title
    foreach ($k in @($t)) {
        if ($rootByNorm.ContainsKey($k)) { $rootByNorm[$k] | ForEach-Object { $cands.Add($_) } }
    }
    return $cands | Get-Unique
}

$rows = New-Object System.Collections.Generic.List[object]
$mapPremSorted = @{}
foreach ($r in $pc) {
    $mapPremSorted[$r.id] = if ($sortedByName.ContainsKey($r.id.ToLower())) { $sortedByName[$r.id.ToLower()].FullName } else { '' }
}
foreach ($r in $pc) {
    $c = @(FindCandidates $r.id $r.title '')
    $rows.Add([PSCustomObject]@{ set='premiere'; id=$r.id; title=$r.title; candidates=($c -join ' | ') ; candidate_count=$c.Count })
}
foreach ($r in $dc) {
    # twin = de_char_<x> -> char_<x>
    $tw = $mapPremSorted[$r.id.Substring(3)]
    $c = @(FindCandidates $r.id $r.title $tw)
    $rows.Add([PSCustomObject]@{ set='deluxe'; id=$r.id; title=$r.title; candidates=($c -join ' | '); candidate_count=$c.Count })
}

$rows | Export-Csv -LiteralPath (Join-Path $OutDir 'MAPPING.csv') -NoTypeInformation -Encoding UTF8
Write-Output ('mapping rows: ' + $rows.Count)

# gaps
$noCand = $rows | Where-Object { $_.candidate_count -eq 0 }
Write-Output ('rows with NO candidate: ' + $noCand.Count)
$noCand | ForEach-Object { Write-Output ('  NO IMAGE: ' + $_.set + ' ' + $_.id + ' "' + $_.title + '"') }
$onePlus = $rows | Where-Object { $_.candidate_count -gt 0 }
# hash identity across printings
Write-Output '--- hash groups touching 2+ rows (cross-set scan identity) ---'
$dups = 0
foreach ($r in $onePlus) {
    $first = $r.candidates -split ' \| ' | Select-Object -First 1
    if ($first) {
        $h = Get-Sha256 $first
        $r | Add-Member -NotePropertyName scan_sha256_16 -NotePropertyValue $h.Substring(0,16) -Force
    }
}
$byHash = $onePlus | Group-Object scan_sha256_16
foreach ($g in $byHash) {
    if ($g.Count -gt 1) {
        $dups++
        Write-Output ('  DUP-HASH ' + $g.Name + ' : rows ' + (($g.Group | ForEach-Object { $_.id }) -join ', '))
    }
}
$onePlus | Export-Csv -LiteralPath (Join-Path $OutDir 'MAPPING-hashed.csv') -NoTypeInformation -Encoding UTF8
Write-Output ('cross-set byte-identical scan groups: ' + $dups)
