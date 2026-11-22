# Emit a compact digest of comparison.csv for the B5-0175 report.
$rows = @(Import-Csv (Join-Path $PSScriptRoot 'comparison.csv'))
"total rows: $($rows.Count)"

"--- overall by set ---"
$rows | Group-Object set, overall | Sort-Object Name | ForEach-Object { "$($_.Name): $($_.Count)" }

"--- bottom-right non-MATCH rows ---"
$br = @($rows | Where-Object { $_.bottomright_status -ne 'MATCH' })
"count: $($br.Count)"
foreach ($r in $br) {
    "{0} {1} sheet={2} mark={3} pool_cost='{4}' status={5}" -f $r.set, $r.id, $r.sheet, $r.bottomright_sheet, $r.pool_cost, $r.bottomright_status
}

"--- text CHANGED with rules-similarity 0 ---"
$t0 = @($rows | Where-Object { $_.text_status -eq 'CHANGED' -and [double]$_.text_similarity_rules -eq 0 })
"count: $($t0.Count)"
foreach ($r in $t0) { "{0} {1} (sheet {2})" -f $r.set, $r.id, $r.sheet }

"--- text MATCH rows by set ---"
$rows | Where-Object { $_.text_status -eq 'MATCH' } | Group-Object set | ForEach-Object { "$($_.Name): $($_.Count)" }

"--- fully MATCH rows (title+type+bottomright+text all MATCH) ---"
$full = @($rows | Where-Object { $_.title_status -eq 'MATCH' -and $_.type_status -eq 'MATCH' -and $_.bottomright_status -eq 'MATCH' -and $_.text_status -eq 'MATCH' })
"count: $($full.Count)"
$full | Group-Object set | ForEach-Object { "  by set $($_.Name): $($_.Count)" }

"--- records pairing with more than one distinct scan (multi-scan) ---"
$multi = @($rows | Group-Object set, id | Where-Object { @($_.Group | Select-Object -ExpandProperty sheet -Unique).Count -gt 1 })
"count: $($multi.Count)"
foreach ($g in $multi) {
    $sheets = ($g.Group | Select-Object -ExpandProperty sheet -Unique) -join ';'
    "{0} {1} -> {2}" -f $g.Group[0].set, $g.Name.Split(',')[1], $sheets
}

"--- REVIEW rows (any field) ---"
$rev = @($rows | Where-Object { $_.overall -eq 'REVIEW' -or $_.bottomright_status -eq 'REVIEW' -or $_.abilities_status -eq 'REVIEW' })
"count: $($rev.Count)"
$rev | ForEach-Object { "{0} {1} bottomright={2} abilities={3} overall={4}" -f $_.set, $_.id, $_.bottomright_status, $_.abilities_status, $_.overall }
