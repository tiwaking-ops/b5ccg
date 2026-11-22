# B5-0175 read plan: order the distinct scans for the read phase.
# Pool-blind: this script never reads pool JSON fields for content; it works
# only from MANIFEST-readable.csv (which carries paths + hash prefixes) and
# recomputes full SHA-256 over the candidate files so dedupe-by-hash is real
# byte identity, not a 12-hex prefix promise.
param(
    [string]$Manifest = "$PSScriptRoot\MANIFEST-readable.csv",
    [string]$OutPlan = "$PSScriptRoot\read-plan.csv"
)
$ErrorActionPreference = 'Stop'

$records = Import-Csv -Path $Manifest
if ($records.Count -ne 161) { throw "Expected 161 records, got $($records.Count)" }

# Hash the full deduped candidate set once (byte identity, not filename).
$allCands = foreach ($r in $records) { ($r.candidates -split ' ;; ') | ForEach-Object { $_ } }

function Parse-Cand([string]$s) {
    # "name [hash16]" -> name, hash16
    if ($s -match '^(.*) \[([0-9a-f]+)\]$') {
        return [pscustomobject]@{ name = $Matches[1]; prefix = $Matches[2] }
    }
    throw "Unparseable candidate: $s"
}

$cands = foreach ($c in $allCands) { Parse-Cand $c }
$distinctNames = $cands.name | Sort-Object -Unique
Write-Host ("distinct candidate names: {0}" -f $distinctNames.Count)

$root = 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images'
function Resolve-Cand([string]$n) {
    if ([System.IO.Path]::IsPathRooted($n)) {
        if (Test-Path -LiteralPath $n) { return $n }
        throw "rooted candidate missing on disk: $n"
    }
    foreach ($d in @($root, (Join-Path $root 'sorted'), (Join-Path $root 'sanitized'))) {
        $p = Join-Path $d $n
        if (Test-Path -LiteralPath $p) { return $p }
    }
    throw "candidate missing on disk: $n"
}

$hashByName = @{}
foreach ($n in $distinctNames) {
    $p = Resolve-Cand $n
    $h = (Get-FileHash -LiteralPath $p -Algorithm SHA256).Hash.ToLower()
    $hashByName[$n] = $h
}

# Sanity: for each name, the recorded 16-hex prefix printed in the manifest
# must be a prefix of the recomputed full hash. (MANIFEST-readable.csv carries
# 16-hex prefixes; earlier summaries said 12 — re-derive, never assume.)
$bad = 0
foreach ($c in $cands) {
    $full = $hashByName[$c.name]
    if (-not $full.StartsWith($c.prefix)) { $bad++; Write-Host "PREFIX MISMATCH: $($c.name) manifest=$($c.prefix) full=$($full.Substring(0,$c.prefix.Length))" }
}
Write-Host ("prefix mismatches: {0}" -f $bad)

# Order: premiere records alphabetically by id; each record's base scan(s)
# first (no (V)/(AS) marker in filename), then (V), then (AS). Share-mark any
# scan whose full hash was already read under an earlier sheet.
$rows = New-Object System.Collections.Generic.List[object]
$seenHash = @{}
foreach ($r in ($records | Where-Object { $_.set -eq 'premiere' } | Sort-Object { $_.id })) {
    $list = ($r.candidates -split ' ;; ') | ForEach-Object { Parse-Cand $_ }
    $bases    = @($list | Where-Object { $_.name -notmatch '\((V|AS)\)\.' -and $_.name -notmatch '\((V|AS)\) ?\.jpg' })
    # fallback if the regex above mis-splits: recompose by marker
    if ($bases.Count -eq 0) {
        $altV  = @($list | Where-Object { $_.name -match '\(V\)' })
        $altAS = @($list | Where-Object { $_.name -match '\(AS\)' })
        $bases = @($list | Where-Object { $_ -notin $altV -and $_ -notin $altAS })
        $altV  = @($altV  | Where-Object { $_ -notin $altAS })
        $altV  = @($altV | Where-Object { $_.name -match '\(V\)' -and $_.name -notmatch '\(AS\)' })
        $ordered = @($bases) + $altV + $altAS
    } else {
        $altV  = @($list | Where-Object { $_.name -match '\(V\)' -and $_.name -notmatch '\(AS\)' })
        $altAS = @($list | Where-Object { $_.name -match '\(AS\)' })
        $ordered = @($bases) + $altV + $altAS
    }

    foreach ($c in $ordered) {
        $full = $hashByName[$c.name]
        if ($c.name -match '\(AS\)')      { $suffix = '-AS' }
        elseif ($c.name -match '\(V\)')   { $suffix = '-V'  }
        else                              { $suffix = ''    }
        $sheet = $r.id + $suffix + '.md'
        $isDup = $seenHash.ContainsKey($full)
        $rows.Add([pscustomobject]@{
            sheet    = $sheet
            rec      = $r.id
            title    = $r.title
            scan     = (Resolve-Cand $c.name)
            hash     = $full
            shared   = $(if ($isDup) { 'dup' } else { 'fresh' })
            shared_with = $(if ($isDup) { $seenHash[$full] } else { '' })
        })
        if (-not $isDup) { $seenHash[$full] = $sheet }
    }
}

$fresh    = @($rows | Where-Object { $_.shared -eq 'fresh' })
$dups     = @($rows | Where-Object { $_.shared -eq 'dup' })
Write-Host ("plan rows: {0}, fresh reads: {1}, dups: {2}" -f $rows.Count, $fresh.Count, $dups.Count)
Write-Host ("distinct sheets to read: {0}" -f ($rows | Sort-Object -Property sheet | Select-Object -ExpandProperty sheet -Unique).Count)
# guard: a-(V).jpg o.s. pattern used below; guard alt marker split
$dups | ForEach-Object { Write-Host ("  dup: {0} == {1}" -f $_.sheet, $_.shared_with) }
$rows | Export-Csv -Path $OutPlan -NoTypeInformation -Encoding UTF8
Write-Host "wrote $OutPlan"
