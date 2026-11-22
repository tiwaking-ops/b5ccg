$c = Import-Csv "$PSScriptRoot\comparison.csv"
'--- bottom-right CHANGED (all) ---'
$c | Where-Object { $_.bottomright_status -eq 'CHANGED' } | ForEach-Object {
    "$($_.set) $($_.id) sheet=$($_.sheet): sheet_br=[$($_.bottomright_sheet)] pool_cost=[$($_.pool_cost)]"
}
''
'--- premiere text divergence examples (rules-only sim < 0.3), 12 samples ---'
$c | Where-Object { $_.set -eq 'premiere' -and $_.text_status -eq 'CHANGED' } |
    Sort-Object { [double]$_.text_similarity_rules } | Select-Object -First 12 |
    ForEach-Object { "$($_.id) sim_rules=$($_.text_similarity_rules)" }
''
'--- text MATCH by set ---'
$c | Where-Object { $_.text_status -eq 'MATCH' } | Group-Object set | ForEach-Object { "$($_.Name)=$($_.Count)" }
''
'--- distinct premiere records with text CHANGED vs MATCH (per record, not per row) ---'
$prem = $c | Where-Object { $_.set -eq 'premiere' } | Group-Object id
"premiere records: $($prem.Count)"
$premMatch = @($prem | Where-Object { @($_.Group | Where-Object { $_.text_status -eq 'MATCH' }).Count -gt 0 }).Count
"premiere records with >=1 text MATCH row: $premMatch"
$del = $c | Where-Object { $_.set -eq 'deluxe' } | Group-Object id
"deluxe records: $($del.Count)"
$delMatch = @($del | Where-Object { @($_.Group | Where-Object { $_.text_status -eq 'MATCH' }).Count -gt 0 }).Count
"deluxe records with >=1 text MATCH row: $delMatch"
