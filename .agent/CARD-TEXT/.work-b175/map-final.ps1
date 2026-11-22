$ErrorActionPreference = 'Stop'
$WorkDir = '.agent/CARD-TEXT/.work-b175'
$root = 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images'
$sha = [System.Security.Cryptography.SHA256]::Create()
function Get-Sha256([string]$path) {
    try {
        $bytes = [System.IO.File]::ReadAllBytes($path)
    } catch {
        Write-Output ('  HASH-FAIL path=[' + $path + '] len=' + $path.Length + ' : ' + $_.Exception.Message)
        return 'ERROR-' + [Guid]::NewGuid().ToString('N').Substring(0,12)
    }
    (($sha.ComputeHash($bytes) | ForEach-Object { $_.ToString('x2') }) -join '')
}
New-Item -ItemType Directory -Force -Path $WorkDir | Out-Null

function Get-Records([string]$path) {
    $raw = Get-Content $path -Raw | ConvertFrom-Json
    if ($raw.PSObject.Properties['cards']) { return @($raw.cards) }
    return @($raw)
}
$prem = Get-Records 'b5ccg\resources\cards\premiere.json'
$del  = Get-Records 'b5ccg\resources\cards\deluxe.json'
$pc = @($prem | Where-Object { $_.id -like 'char_*' })
$dc = @($del  | Where-Object { $_.id -like 'de_char_*' })

# duplicate-id flags per set
$dupIdsPrem = @($pc | Group-Object id | Where-Object { $_.Count -gt 1 })
$dupIdsDel  = @($dc | Group-Object id | Where-Object { $_.Count -gt 1 })
$dupTitlesPrem = @($pc | Group-Object title | Where-Object { $_.Count -gt 1 })
$dupTitlesDel  = @($dc | Group-Object title | Where-Object { $_.Count -gt 1 })

# image inventory
$allImg = Get-ChildItem -LiteralPath $root -File -Recurse |
    Where-Object { $_.Extension -in '.gif','.jpg','.png' }
Write-Output ('image files (recursive): ' + $allImg.Count)
$hashMap = @{}
foreach ($f in $allImg) {
    $h = Get-Sha256 $f.FullName
    if (-not $hashMap.ContainsKey($h)) { $hashMap[$h] = New-Object System.Collections.Generic.List[string] }
    $hashMap[$h].Add($f.FullName)
}
Write-Output ('distinct hashes: ' + $hashMap.Count)

# sorted index (title key, case-insensitive)
$mj = Get-Content (Join-Path $root 'sorted\MAPPING.json') -Raw | ConvertFrom-Json
$idx = @{}
$emptyFileEntries = 0
foreach ($p in $mj.mapping.PSObject.Properties) {
    $idx[$p.Name.ToLower()] = $p.Value
    foreach ($f in @($p.Value.files)) {
        if ([string]::IsNullOrWhiteSpace($f)) { $emptyFileEntries++; Write-Output ('EMPTY-FILE-ENTRY: title "' + $p.Name + '" id ' + $p.Value.id) }
    }
}
Write-Output ('sorted index empty file entries: ' + $emptyFileEntries)

# id-keyed dirs
$sortedByName = @{}
Get-ChildItem -LiteralPath (Join-Path $root 'sorted') -File | Where-Object { $_.Extension -ne '.json' } | ForEach-Object { $sortedByName[$_.BaseName.ToLower()] = $_.FullName }
$sanitByName = @{}
Get-ChildItem -LiteralPath (Join-Path $root 'sanitized') -File | ForEach-Object { $sanitByName[$_.BaseName.ToLower()] = $_.FullName }

# root files, fully-normalized keys (alnum only, .jpg.gif double extension handled)
$rootByName = @{}
foreach ($f in (Get-ChildItem -LiteralPath $root -File)) {
    if ($f.Extension -notin '.jpg','.gif','.png') { continue }
    $n = ($f.BaseName.ToLower() -replace '\.jpe?g$', '' -replace '[^a-z0-9]', '')
    if (-not $rootByName.ContainsKey($n)) { $rootByName[$n] = New-Object System.Collections.Generic.List[string] }
    $rootByName[$n].Add($f.FullName)
}

function Join-U {
    # flatten, dedupe, preserve order
    $out = @(); $seen = @{}
    foreach ($x in @($args)) {
        if ($null -eq $x) { continue }
        foreach ($y in @($x)) {
            if (-not $y) { continue }
            if ($y -notmatch '^[A-Za-z]:\\') { continue }
            if (-not (Test-Path -LiteralPath $y -PathType Leaf)) { continue }
            if (-not $seen.ContainsKey($y)) { $seen[$y] = $true; $out += $y }
        }
    }
    return $out
}

# title aliases: printed titles that differ from pool titles (documented in earlier card-pool work)
$aliases = @{
    'emperor turhan' = @('Empereror Turham')
    'central bounty'  = @('Centauri Bounty')
}
function Root-Cands([string]$title) {
    $out = @()
    foreach ($t in ((@($title) + @($aliases[$title.ToLower()])) | Where-Object { $_ })) {
        $n = ($t.ToLower() -replace '[^a-z0-9]', '')
        foreach ($k in @($n, ($n + 'v'), ($n + 'as'))) {
            if ($rootByName.ContainsKey($k)) { $out += $rootByName[$k] }
        }
    }
    return $out
}
function Root-Cands-ImageKey([string]$imageKey) {
    if ([string]::IsNullOrWhiteSpace($imageKey)) { return @() }
    $n = $imageKey.ToLower()
    $out = @()
    foreach ($k in @($n, ($n + 'v'), ($n + 'as'))) {
        if ($rootByName.ContainsKey($k)) { $out += $rootByName[$k] }
    }
    return $out
}

# Emperor Turhan title-variant search
Write-Output '--- Turhan title-variant root hits (urhan|turam) ---'
$rootByName.Keys | Where-Object { $_ -match 'urhan|turam' } | ForEach-Object { Write-Output ('  key ' + $_ + ' -> ' + ($rootByName[$_] -join ' | ')) }

$rows = New-Object System.Collections.Generic.List[object]
function Add-Row([string]$set,[string]$id,[string]$title,[array]$cands,[string]$via,[object]$rec) {
    $cells = @()
    foreach ($p in $cands) {
        $h = Get-Sha256 $p
        $dim = ''
        try {
            Add-Type -AssemblyName System.Drawing
        } catch { }
        $cells += (Join-Path $root -ChildPath (Split-Path $p -Leaf)) + '|' + $h.Substring(0,12)
    }
    $rows.Add([PSCustomObject]@{ set=$set; id=$id; title=$title; via=$via; candidates=($cells -join ' ;; '); cand=($cands | Where-Object { $_ }).Count })
}
# track per-row candidate path list (not hashed cells) for later distillation
$detail = New-Object System.Collections.Generic.List[object]
foreach ($r in $pc) {
    $c = Join-U @($idx[$r.title.ToLower()].files | ForEach-Object { Join-Path $root $_ }) (Root-Cands $r.title) (Root-Cands-ImageKey $r.imageKey) $sortedByName[$r.id.ToLower()] $sanitByName[$r.id.ToLower()]
    $detail.Add([PSCustomObject]@{ set='premiere'; id=$r.id; title=$r.title; imageKey=$r.imageKey; paths=$c })
}
foreach ($r in $dc) {
    $tw = '' ; if ($sortedByName.ContainsKey($r.id.Substring(3).ToLower())) { $tw = $sortedByName[$r.id.Substring(3).ToLower()] }
    $c = Join-U @($idx[$r.title.ToLower()].files | ForEach-Object { Join-Path $root $_ }) (Root-Cands $r.title) (Root-Cands-ImageKey $r.imageKey) $sortedByName[$r.id.ToLower()] $sanitByName[$r.id.ToLower()] $tw
    $detail.Add([PSCustomObject]@{ set='deluxe'; id=$r.id; title=$r.title; imageKey=$r.imageKey; paths=$c })
}

# emit human-readable manifest with per-candidate leaf [hash12]
$leafCount = @{}
foreach ($d in $detail) {
    $cells = foreach ($p in @($d.paths)) { (Split-Path $p -Leaf) + ' [' + (Get-Sha256 $p).Substring(0,12) + ']' }
    foreach ($p in @($d.paths)) { $leafCount[(Split-Path $p -Leaf)] = $true }
    $rows.Add([PSCustomObject]@{ set=$d.set; id=$d.id; title=$d.title; via=''; candidates=($cells -join ' ;; '); cand=@($d.paths).Count })
}
$rows | Export-Csv -LiteralPath (Join-Path $WorkDir 'MANIFEST-readable.csv') -NoTypeInformation -Encoding UTF8
$pman = Join-Path $WorkDir 'MANIFEST.csv'
$detail | Export-Csv -LiteralPath $pman -NoTypeInformation -Encoding UTF8
Write-Output ('manifest csv: ' + $pman)

$noCand = $detail | Where-Object { @($_.paths).Count -eq 0 }
Write-Output ('rows with NO candidate: ' + @($noCand).Count)
$noCand | ForEach-Object { Write-Output ('  NO IMAGE: ' + $_.set + ' ' + $_.id + ' "' + $_.title + '"') }

# distinct scans among candidate paths of character rows
$distinct = @{}
foreach ($d in $detail) {
    foreach ($p in @($d.paths)) {
        if (-not $p) { continue }
        $h = Get-Sha256 $p
        if (-not $distinct.ContainsKey($h)) { $distinct[$h] = @{} }
        $distinct[$h][$p] = $true
    }
}
Write-Output ('distinct scans (hash distinct) among candidates: ' + $distinct.Count)

# which hash groups are byte-shared BETWEEN the two sets (premiere record + deluxe record…) and which within set
$crossSet = 0
$withinPre = 0
foreach ($d in $detail) {
    foreach ($p in @($d.paths)) {
        if (-not $p) { continue }
        $h = Get-Sha256 $p
        $hkey = $h.Substring(0,12)
        # collect usage map separately
    }
}
$usage = @{}
foreach ($d in $detail) {
    $seenRow = @{}
    foreach ($p in @($d.paths)) {
        if (-not $p) { continue }
        $h = (Get-Sha256 $p).Substring(0,12)
        if ($seenRow.ContainsKey($h)) { continue }
        $seenRow[$h] = 1
        if (-not $usage.ContainsKey($h)) { $usage[$h] = @{} }
        $usage[$h][$d.set + ':' + $d.id] = $true
    }
}
$cross = $usage.Values | Where-Object {
    $pcount = @($_.Keys | Where-Object { $_ -like 'premiere:*' }).Count
    $dcount = @($_.Keys | Where-Object { $_ -like 'deluxe:*' }).Count
    (@($_.Keys).Count -gt 1) -and ($pcount -gt 0) -and ($dcount -gt 0)
}
Write-Output ('byte-shared scan hash groups spanning premiere+deluxe records: ' + @($cross).Count)
$usage | Export-Csv -LiteralPath (Join-Path $WorkDir 'scan-usage.csv') -NoTypeInformation -Encoding UTF8

Write-Output ('premiere dup ids: ' + @($dupIdsPrem).Count + ' ; deluxe dup ids: ' + @($dupIdsDel).Count)
Write-Output ('premiere dup titles: ' + @($dupTitlesPrem).Count + ' ; deluxe dup titles: ' + @($dupTitlesDel).Count)
$dupTitlesPrem | ForEach-Object { Write-Output ('  prem duel title: ' + $_.Name + ' x' + $_.Count) }
$dupTitlesDel  | ForEach-Object { Write-Output ('  del  duel title: ' + $_.Name + ' x' + $_.Count) }

# list scans of (V)/(AS)/variant groups that became candidates
$variantOwned = $detail | Where-Object { $_.paths | Where-Object { $_ -match '\(V\)|\(AS\)' } } | ForEach-Object { $_.set + ' ' + $_.id + ' -> ' + (($_.paths | Where-Object { $_ -match '\(V\)|\(AS\)' }) -join ' | ') }
Write-Output '--- records whose candidates include (V)/(AS) alternates ---'
$variantOwned | ForEach-Object { Write-Output ('  ' + $_) }
