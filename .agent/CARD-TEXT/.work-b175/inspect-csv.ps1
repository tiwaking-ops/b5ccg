$c = Import-Csv "$PSScriptRoot\comparison.csv"
'title: ' + (($c | Group-Object title_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
'type:  ' + (($c | Group-Object type_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
'cost:  ' + (($c | Group-Object cost_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
'text:  ' + (($c | Group-Object text_status | ForEach-Object { "$($_.Name)=$($_.Count)" }) -join ' ')
$sim = $c | Measure-Object text_similarity -Average -Minimum -Maximum
"sim avg=$($sim.Average) min=$($sim.Minimum) max=$($sim.Maximum)"
''
'--- zack rows ---'
$c | Where-Object { $_.id -like '*zack*' } | ForEach-Object {
    "id=$($_.id) sheet=$($_.sheet) overall=$($_.overall) title=$($_.title_status) cost=$($_.cost_status)[$($_.cost_sheet) vs $($_.cost_pool)] text=$($_.text_status) sim=$($_.text_similarity) abil_sheet=[$($_.abilities_sheet)] abil_pool=[$($_.abilities_pool)]"
}
''
'--- best 15 text sims ---'
$c | Sort-Object { [double]$_.text_similarity } -Descending | Select-Object -First 15 | ForEach-Object {
    "$($_.id) sim=$($_.text_similarity) text=$($_.text_status)"
}
