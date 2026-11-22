Import-Csv "$PSScriptRoot\read-plan.csv" | ForEach-Object {
    if (-not (Test-Path (Join-Path "$PSScriptRoot\read" $_.sheet))) { "MISSING: $($_.sheet)" }
}
$sealed = (Get-ChildItem "$PSScriptRoot\read" -Filter *.md).Count
$bodies = (Get-ChildItem "$PSScriptRoot\body" -Filter *.txt).Count
"sealed=$sealed bodies=$bodies"
