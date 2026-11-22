$c = Import-Csv "$PSScriptRoot\comparison.csv"
'title:        ' + (($c | Group-Object title_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
'type line:    ' + (($c | Group-Object type_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
'bottom-right: ' + (($c | Group-Object bottomright_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
'text:         ' + (($c | Group-Object text_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
'overall:      ' + (($c | Group-Object overall | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
''
'bottom-right mark values: ' + (($c | Group-Object bottomright_sheet | Where-Object { $_.Name -notmatch '^\d+$' } | ForEach-Object { "[$($_.Name)]x$($_.Count)" }) -join ' ')
''
'--- rows fully MATCH ---'
$c | Where-Object { $_.overall -eq 'MATCH' } | ForEach-Object { "$($_.set) $($_.id) sheet=$($_.sheet)" }
''
'--- spot rows ---'
$c | Where-Object { $_.id -in @('char_zack_allen','de_char_zack_allen','char_gkar','char_minister_malachi','de_char_minbari_telepath','char_minbari_telepath','char_ashan') } | ForEach-Object {
    "{0} {1} [{2}] overall={3} type={4} br={5}(sheet={6} pool={7}) text={8} sims={9}/{10}" -f $_.set, $_.id, $_.sheet, $_.overall, $_.type_status, $_.bottomright_status, $_.bottomright_sheet, $_.pool_cost, $_.text_status, $_.text_similarity_rules, $_.text_similarity_full
}
