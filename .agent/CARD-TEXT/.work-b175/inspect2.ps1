$c = Import-Csv "$PSScriptRoot\comparison.csv"
'title:        ' + (($c | Group-Object title_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
'type line:    ' + (($c | Group-Object type_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
'bottom-right: ' + (($c | Group-Object bottomright_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
'text:         ' + (($c | Group-Object text_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
$sim = $c | Measure-Object text_similarity_rules -Average -Minimum -Maximum
"sim rules  avg=$([math]::Round($sim.Average,3)) min=$($sim.Minimum) max=$($sim.Maximum)"
$simf = $c | Measure-Object text_similarity_full -Average -Minimum -Maximum
"sim full   avg=$([math]::Round($simf.Average,3)) min=$($simf.Minimum) max=$($simf.Maximum)"
''
'--- rows fully MATCH ---'
$c | Where-Object { $_.overall -eq 'MATCH' } | ForEach-Object { "$($_.set) $($_.id) sheet=$($_.sheet)" }
''
'--- title CHANGED (distinct sheet/pool pairs) ---'
$c | Where-Object { $_.title_status -eq 'CHANGED' } | ForEach-Object { "$($_.set) $($_.id): sheet=[$($_.title_sheet)] pool=[$($_.title_pool)]" } | Select-Object -First 25
''
'--- bottom-right CHANGED samples (15) ---'
$c | Where-Object { $_.bottomright_status -eq 'CHANGED' } | Select-Object -First 15 | ForEach-Object { "$($_.set) $($_.id): sheet_br=[$($_.bottomright_digit_sheet)] pool_cost=[$($_.pool_cost)]" }
''
'--- bottom-right: sheet digit present but pool empty ---'
$c | Where-Object { $_.bottomright_status -eq 'CHANGED' -and $_.pool_cost -eq '' } | ForEach-Object { "$($_.set) $($_.id): sheet_br=[$($_.bottomright_digit_sheet)]" }
''
'--- type CHANGED (distinct pairs) ---'
$c | Where-Object { $_.type_status -eq 'CHANGED' } | ForEach-Object { "$($_.set) $($_.id): sheet=[$($_.type_sheet)] expect=[$($_.type_pool_expect)] sub=[$($_.subtype_pool)]" } | Select-Object -First 20
