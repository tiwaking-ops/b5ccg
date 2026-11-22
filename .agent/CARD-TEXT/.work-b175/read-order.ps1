Import-Csv "$PSScriptRoot\read-plan.csv" | Where-Object { $_.shared -eq 'fresh' } | ForEach-Object {
    "{0}|{1}" -f $_.sheet, $_.scan
}
