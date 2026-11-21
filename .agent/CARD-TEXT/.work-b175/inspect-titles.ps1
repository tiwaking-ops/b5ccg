$c = Import-Csv "$PSScriptRoot\comparison.csv"
'--- title CHANGED samples (20) ---'
$c | Where-Object { $_.title_status -eq 'CHANGED' } | Select-Object -First 20 | ForEach-Object {
    "$($_.set) $($_.id) sheet=$($_.sheet) sheet_title=[$($_.title_sheet)] pool_title=[$($_.title_pool)] type=[$($_.type_sheet)] expect=[$($_.type_pool_expect)] sub=[$($_.subtype_pool)]"
}
''
'--- title MATCH samples (10) ---'
$c | Where-Object { $_.title_status -eq 'MATCH' } | Select-Object -First 10 | ForEach-Object {
    "$($_.set) $($_.id) sheet=$($_.sheet) sheet_title=[$($_.title_sheet)] pool_title=[$($_.title_pool)] type=[$($_.type_sheet)] expect=[$($_.type_pool_expect)]"
}
