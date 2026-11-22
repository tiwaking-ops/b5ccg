# B5-0175 assembly: pair 161 set records (92 premiere + 69 deluxe) with their
# canonical pool-blind read sheets by byte-hash equality, compare sealed
# transcriptions mechanically against the pool records (post-seal), and emit
# per-printing sheets + comparison CSV. Observation only, not authority.
#
# Field mapping (established empirically post-seal on 5 sample records):
#   pool.cost (empty for ambassadors) <-> bottom-right orb digit
#     legacy sheets: INFLUENCE line; new sheets: Position/Mark line
#   pool.title <-> legacy TITLE / new Title
#   subtype-derived type line <-> legacy TYPE_LINE / new Type
#   pool.text vs printed rules text alone AND printed rules+flavour combined
#     (status MATCH if either is an exact token match)
$ErrorActionPreference = 'Stop'
$Work = $PSScriptRoot
$PremPath = 'b5ccg\resources\cards\premiere.json'
$DelPath  = 'b5ccg\resources\cards\deluxe.json'
$AgentId = 'opencode-glm-5-3-flash-free-18'

function Hash-File([string]$p) { (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLower() }
function Norm([string]$s) {
    if ($null -eq $s) { return '' }
    $t = $s.ToLower() -replace '[^a-z0-9 ]', ' '
    return ($t -replace '\s+', ' ').Trim()
}
function Tokens([string]$s) {
    $n = Norm $s
    if ($n -eq '') { return @() }
    return @($n -split ' ')
}
function Jaccard([string]$a, [string]$b) {
    $ta = @(Tokens $a | Select-Object -Unique)
    $tb = @(Tokens $b | Select-Object -Unique)
    if ($ta.Count -eq 0 -and $tb.Count -eq 0) { return 1.0 }
    if ($ta.Count -eq 0 -or $tb.Count -eq 0) { return 0.0 }
    $inter = 0
    foreach ($t in $ta) { if ($tb -contains $t) { $inter++ } }
    $union = $ta.Count + $tb.Count - $inter
    return [math]::Round($inter / $union, 4)
}
function First-Digit([string]$s) {
    if ([string]::IsNullOrWhiteSpace($s)) { return $null }
    if ($s -match '(\d+)') { return $Matches[1] }
    return $null
}
function Esc([string]$s) {
    if ($null -eq $s) { return '' }
    return ($s -replace '\|', '\|' -replace "`r|`n", ' ')
}
function Worst([string]$cur, [string]$s) {
    if ($s -eq 'CHANGED') { return 'CHANGED' }
    if ($s -eq 'REVIEW' -and $cur -eq 'MATCH') { return 'REVIEW' }
    return $cur
}

# --- 1. load plan -------------------------------------------------------------
$plan = @(Import-Csv (Join-Path $Work 'read-plan.csv'))
$fresh = @($plan | Where-Object { $_.shared -eq 'fresh' })
$dups  = @($plan | Where-Object { $_.shared -ne 'fresh' })
if ($fresh.Count -ne 104) { throw "expected 104 fresh plan rows, got $($fresh.Count) (plan total $($plan.Count))" }

# canonical sheet per byte hash: fresh rows define the 104 canonical reads;
# manifest cells carry hash prefixes, so resolve by prefix against full hashes.
$freshHashes = @{}
foreach ($r in $fresh) {
    if ($freshHashes.ContainsKey($r.hash)) { throw "duplicate full hash in fresh rows: $($r.hash)" }
    $freshHashes[$r.hash] = $r.sheet
}
function Sheet-For-Prefix([string]$hex) {
    foreach ($h in $freshHashes.Keys) { if ($h.StartsWith($hex)) { return $freshHashes[$h] } }
    return $null
}
$dupCanon = @{}
foreach ($r in $dups) {
    $canon = Sheet-For-Prefix $r.hash.Substring(0, 12)
    if ($null -eq $canon -or $canon -ne $r.shared_with) {
        throw "dup row canonical mismatch: $($r.sheet) shared_with=$($r.shared_with) but prefix resolves to $canon"
    }
    $dupCanon[$r.sheet] = $canon
}
Write-Host ("plan rows: {0} (fresh {1}, dup {2})" -f $plan.Count, $fresh.Count, $dups.Count)

# --- 2. parse sealed read sheets (both body conventions) ----------------------
function Parse-Body([string]$sheetName) {
    $raw = [System.IO.File]::ReadAllText((Join-Path (Join-Path $Work 'read') $sheetName))
    $lines = @($raw -split "`n" | ForEach-Object { $_.TrimEnd("`r") })
    $i = 0
    if ($lines[0] -eq '---') {
        $i = 1
        while ($i -lt $lines.Count -and $lines[$i] -ne '---') { $i++ }
        $i++  # past closing ---
    }
    $fields = [ordered]@{}
    $cur = $null
    for (; $i -lt $lines.Count; $i++) {
        $L = $lines[$i]
        if ($L -match '^([A-Za-z][A-Za-z0-9 /_-]*?):\s?(.*)$') {
            $cur = $Matches[1]
            $fields[$cur] = $Matches[2]
        } elseif ($cur -and $L.Trim() -ne '') {
            $fields[$cur] = ($fields[$cur] + ' ' + $L.Trim()).Trim()
        }
    }
    return $fields
}
$read = @{}
foreach ($r in $fresh) {
    $raw = [System.IO.File]::ReadAllText((Join-Path (Join-Path $Work 'read') $r.sheet))
    $f = Parse-Body $r.sheet
    $keys = @($f.Keys)
    $legacy = ($keys -ccontains 'TITLE')
    $title = ''; $typeline = ''
    $brMark = 'UNRECORDED'   # digit | ABSENT (observed absent) | NONDIGIT:<v> | UNRECORDED
    $rules = ''; $flavour = ''; $abilRaw = ''
    if ($legacy) {
        $title   = [string]$f['TITLE']
        $typeline = [string]$f['TYPE_LINE']
        $rules  = [string]$f['RULES_TEXT']
        $flavour = [string]$f['FLAVOUR_TEXT']
        if ($keys -ccontains 'ABILITY_ORBS / STATS') { $abilRaw = [string]$f['ABILITY_ORBS / STATS'] }
        if ($keys -ccontains 'INFLUENCE') {
            $d0 = First-Digit ([string]$f['INFLUENCE'])
            if ($null -ne $d0) { $brMark = $d0 }
        }
        if ($brMark -eq 'UNRECORDED' -and $keys -ccontains 'BADGES') {
            $b = [string]$f['BADGES']
            if ($b -match 'bottom-right,\w+,(\d+)') { $brMark = $Matches[1] }
        }
        if ($brMark -eq 'UNRECORDED' -and $raw -match 'NO bottom-right orb observed') { $brMark = 'ABSENT' }
    } else {
        $title   = [string]$f['Title']
        $typeline = [string]$f['Type']
        $rules  = [string]$f['Text']
        $flavour = (([string]$f['Background']) + ' ' + ([string]$f['Flavor'])).Trim()
        if ($keys -ccontains 'Cost') { $abilRaw = "top-left raw 'Cost' field: " + [string]$f['Cost'] }
        if ($keys -ccontains 'Position/Mark') {
            $v = [string]$f['Position/Mark']
            $d0 = First-Digit $v
            if ($null -ne $d0) { $brMark = $d0 } else { $brMark = 'NONDIGIT:' + $v.Trim() }
        }
    }
    $read[$r.sheet] = @{
        sheet = $r.sheet; scan = $r.scan; hash = $r.hash
        convention = if ($legacy) { 'legacy' } else { 'new' }
        title = $title; typeline = $typeline
        brMark = $brMark
        rules = $rules; full = (($rules + ' ' + $flavour).Trim())
        abilRaw = $abilRaw
    }
}
Write-Host ("parsed sealed sheets: {0}" -f $read.Count)

# --- 3. pool records ----------------------------------------------------------
$premSha = Hash-File $PremPath
$delSha  = Hash-File $DelPath
$premRaw = Get-Content $PremPath -Raw | ConvertFrom-Json
$delRaw  = Get-Content $DelPath -Raw | ConvertFrom-Json
if ($premRaw.PSObject.Properties['cards']) { $premCards = @($premRaw.cards) } else { $premCards = @($premRaw) }
$delCards = @($delRaw)
$pc = @($premCards | Where-Object { $_.id -like 'char_*' })
$dc = @($delCards  | Where-Object { $_.id -like 'de_char_*' })
Write-Host ("pool character records: premiere={0} deluxe={1}" -f $pc.Count, $dc.Count)
if ($pc.Count -ne 92) { throw "expected 92 premiere character records, got $($pc.Count)" }
if ($dc.Count -ne 69) { throw "expected 69 deluxe character records, got $($dc.Count)" }
$poolById = @{}
foreach ($r in $pc) { $poolById['premiere:' + $r.id] = $r }
foreach ($r in $dc) { $poolById['deluxe:' + $r.id] = $r }

$subtypeMap = @{
    'CHARACTER_HUMAN'    = 'Human Character'
    'CHARACTER_MINBARI'  = 'Minbari Character'
    'CHARACTER_NARN'     = 'Narn Character'
    'CHARACTER_CENTAURI' = 'Centauri Character'
    'CHARACTER_NEUTRAL'  = 'Neutral Character'
    'CHARACTER_VORLON'   = 'Vorlon Character'
    'CHARACTER_SHADOW'   = 'Shadow Character'
}

# --- 4. manifest -> record/sheet pairings ------------------------------------
$man = @(Import-Csv (Join-Path $Work 'MANIFEST-readable.csv'))
if ($man.Count -ne 161) { throw "expected 161 manifest rows, got $($man.Count)" }
$pairings = New-Object System.Collections.Generic.List[object]
$sheetsUsed = @{}
$noCand = 0
foreach ($m in $man) {
    $cells = @($m.candidates -split ' ;; ' | Where-Object { $_ })
    $sheets = New-Object System.Collections.Generic.List[string]
    foreach ($c in $cells) {
        if ($c -notmatch '^(.*) \[([0-9a-f]+)\]$') { throw "unparseable candidate in $($m.id): $c" }
        $sh = Sheet-For-Prefix $Matches[2]
        if ($null -eq $sh) { throw "candidate hash prefix not in fresh plan: $($m.id) $c" }
        if (-not $sheets.Contains($sh)) { $sheets.Add($sh) }
        $sheetsUsed[$sh] = $true
    }
    if ($sheets.Count -eq 0) { $noCand++ }
    $pairings.Add([PSCustomObject]@{
        set = $m.set; id = $m.id; title = $m.title
        sheets = ($sheets -join ';')
        nhits = $sheets.Count
    })
}
Write-Host ("pairings built: {0}; records with no candidate: {1}" -f $pairings.Count, $noCand)
if ($noCand -ne 0) { throw "records with no candidate image - resolve before assembly" }
$orphans = @($fresh | Where-Object { -not $sheetsUsed.ContainsKey($_.sheet) })
Write-Host ("orphan sheets (matched by no record): {0}" -f $orphans.Count)
$orphans | ForEach-Object { Write-Host ("  ORPHAN: " + $_.sheet) }

# --- 5. compare + emit --------------------------------------------------------
$outRoot = Join-Path $Work 'out'
New-Item -ItemType Directory -Force -Path (Join-Path $outRoot 'premiere') | Out-Null
New-Item -ItemType Directory -Force -Path (Join-Path $outRoot 'deluxe')  | Out-Null

$csvRows = New-Object System.Collections.Generic.List[object]

foreach ($p in $pairings) {
    $set = $p.set
    $rec = $poolById[$set + ':' + $p.id]
    if ($null -eq $rec) { throw "pool record missing: $($p.id)" }
    $isPrem = ($set -eq 'premiere')
    $poolFile = $PremPath; $poolSha = $premSha; $poolSet = 'PREMIERE'
    if (-not $isPrem) { $poolFile = $DelPath; $poolSha = $delSha; $poolSet = 'DELUXE' }

    $poolText = '' + $rec.text
    $poolCost = ('' + $rec.cost).Trim()
    $poolSub  = [string]$rec.subtype
    $typeExpect = ''
    if ($subtypeMap.ContainsKey($poolSub)) { $typeExpect = $subtypeMap[$poolSub] }
    $poolAbil = ('{0} / {1} / {2} / {3}' -f $rec.diplomacy, $rec.intrigue, $rec.psi, $rec.leadership)

    $sheetLines = New-Object System.Collections.Generic.List[string]
    $recordWorst = 'MATCH'
    foreach ($sh in ($p.sheets -split ';')) {
        $d = $read[$sh]
        $simRules = Jaccard $d.rules $poolText
        $simFull  = Jaccard $d.full  $poolText
        $simBest  = [math]::Max($simRules, $simFull)

        $tSt = if ((Norm $d.title) -eq (Norm $rec.title)) { 'MATCH' } else { 'CHANGED' }
        $ySt = if ($typeExpect -eq '') { 'REVIEW' } elseif ((Norm $d.typeline) -eq (Norm $typeExpect)) { 'MATCH' } else { 'CHANGED' }
        if ($d.brMark -match '^\d+$') {
            if ($poolCost -eq '') { $cSt = 'CHANGED' }
            elseif ($d.brMark -eq $poolCost) { $cSt = 'MATCH' } else { $cSt = 'CHANGED' }
        } elseif ($d.brMark -eq 'ABSENT') {
            $cSt = if ($poolCost -eq '') { 'MATCH' } else { 'CHANGED' }
        } else {
            $cSt = 'REVIEW'  # orb not recorded on the sheet (or non-digit glyph recorded)
        }
        $xSt = if ($simBest -ge 0.999) { 'MATCH' } else { 'CHANGED' }
        $aSt = 'REVIEW'  # badge-to-field assignment not mechanically established

        $rowWorst = 'MATCH'
        foreach ($s in @($tSt, $ySt, $cSt, $xSt)) { $rowWorst = Worst $rowWorst $s }
        $recordWorst = Worst $recordWorst $rowWorst

        $csvRows.Add([PSCustomObject]@{
            set = $set; id = $p.id; sheet = $sh; convention = $d.convention; overall = $rowWorst
            title_status = $tSt; title_sheet = $d.title; title_pool = $rec.title
            type_status = $ySt; type_sheet = $d.typeline; type_pool_expect = $typeExpect; subtype_pool = $poolSub
            bottomright_status = $cSt; bottomright_sheet = $d.brMark; pool_cost = $poolCost
            text_status = $xSt; text_similarity_rules = $simRules; text_similarity_full = $simFull
            abilities_status = $aSt; abilities_sheet = $d.abilRaw; abilities_pool = $poolAbil
        })

        $sheetLines.Add(('## Pairing with canonical read sheet: ' + $sh))
        $sheetLines.Add('')
        $sheetLines.Add('- scan: ' + $d.scan)
        $sheetLines.Add('- scan_sha256: ' + $d.hash)
        $sheetLines.Add('- read sealed pool-blind: yes (front matter on the read sheet); body convention: ' + $d.convention)
        $sheetLines.Add('')
        $sheetLines.Add('| field | sheet (sealed read) | pool record | status |')
        $sheetLines.Add('|---|---|---|---|')
        $sheetLines.Add('| title | ' + (Esc $d.title) + ' | ' + (Esc $rec.title) + ' | ' + $tSt + ' |')
        $sheetLines.Add('| type line | ' + (Esc $d.typeline) + ' | ' + (Esc $typeExpect) + ' (from subtype ' + (Esc $poolSub) + ') | ' + $ySt + ' |')
        $sheetLines.Add('| bottom-right orb digit vs pool `cost` | ' + (Esc $d.brMark) + ' | ' + (Esc $(if ($poolCost -eq '') { '(empty)' } else { $poolCost })) + ' | ' + $cSt + ' |')
        $sheetLines.Add('| ability orbs | ' + (Esc $(if ($d.abilRaw -eq '') { '(not recorded on sheet)' } else { $d.abilRaw })) + ' | ' + (Esc $poolAbil) + ' (dip/int/psi/lead) | ' + $aSt + ' (badge-to-field assignment not established mechanically) |')
        $sheetLines.Add('| printed rules text vs pool `text` | sim ' + $simRules + ' (rules-only), ' + $simFull + ' (rules+flavour) |  | ' + $xSt + ' |')
        $sheetLines.Add('')
        $sheetLines.Add('<details><summary>sheet text (rules; flavour in read sheet)</summary>')
        $sheetLines.Add('')
        $sheetLines.Add((Esc $d.rules))
        $sheetLines.Add('')
        $sheetLines.Add('</details>')
        $sheetLines.Add('')
        $sheetLines.Add('<details><summary>pool text</summary>')
        $sheetLines.Add('')
        $sheetLines.Add((Esc $poolText))
        $sheetLines.Add('')
        $sheetLines.Add('</details>')
        $sheetLines.Add('')
    }

    # per-printing sheet (cites reads; never duplicates transcription content
    # beyond the comparison excerpts above)
    $fm = New-Object System.Collections.Generic.List[string]
    $fm.Add('---')
    $fm.Add('record_id: "' + $p.id + '"')
    $fm.Add('set: "' + $poolSet + '"')
    $fm.Add('title: "' + (($rec.title -replace '"', '\"')) + '"')
    if ($rec.PSObject.Properties['imageKey']) { $fm.Add('imageKey: "' + $rec.imageKey + '"') }
    $fm.Add('canonical_read_sheets: [' + ((($p.sheets -split ';') | ForEach-Object { '"' + $_ + '"' }) -join ', ') + ']')
    $fm.Add('pool_file: "' + ($poolFile -replace '\\', '/') + '"')
    $fm.Add('pool_file_sha256: ' + $poolSha)
    $fm.Add('author_llm: "' + $AgentId + '"')
    $fm.Add('assembly_date: 2026-10-31')
    $fm.Add('status: "observation, not authority"')
    $fm.Add('overall_comparison: "' + $recordWorst + '"')
    $fm.Add('---')
    $fm.Add('')
    $fm.Add('# ' + $p.id + ' - ' + $rec.title + ' (' + $poolSet + ')')
    $fm.Add('')
    $fm.Add('Per-printing comparison sheet. The transcription lives on the cited')
    $fm.Add('canonical read sheet (pool-blind, sealed); byte-identical printings cite')
    $fm.Add('the same sheet. This sheet adds only the post-seal mechanical comparison')
    $fm.Add('against the pool record. Observation, not authority.')
    $fm.Add('')
    foreach ($L in $sheetLines) { $fm.Add($L) }
    $enc = New-Object System.Text.UTF8Encoding($false)
    $outPath = Join-Path (Join-Path $outRoot $set) ($p.id + '.md')
    [System.IO.File]::WriteAllText($outPath, ($fm -join "`n"), $enc)
}

foreach ($k in @('MATCH', 'CHANGED', 'REVIEW')) {
    Write-Host ('row overall ' + $k + ': ' + @($csvRows | Where-Object { $_.overall -eq $k }).Count)
}

$csvPath = Join-Path $Work 'comparison.csv'
$csvRows | Export-Csv -LiteralPath $csvPath -NoTypeInformation -Encoding UTF8
Write-Host ('comparison rows: ' + $csvRows.Count + ' -> ' + $csvPath)
Write-Host ('per-printing sheets: premiere=' + @(Get-ChildItem (Join-Path $outRoot 'premiere') -Filter *.md).Count + ' deluxe=' + @(Get-ChildItem (Join-Path $outRoot 'deluxe') -Filter *.md).Count)

# multi-scan records (ambiguous or variant-bearing) for the report
$multi = @($pairings | Where-Object { $_.nhits -gt 1 })
Write-Host ('records matching more than one distinct scan: ' + $multi.Count)
$multi | ForEach-Object { Write-Host ('  MULTI: ' + $_.set + ' ' + $_.id + ' -> ' + $_.sheets) }
