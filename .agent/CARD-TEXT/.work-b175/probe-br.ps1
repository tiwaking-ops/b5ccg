$read = "$PSScriptRoot\read"
$hits = Select-String -Path "$read\*.md" -Pattern 'bottom[- ]right' -CaseSensitive
"lines mentioning bottom-right: $($hits.Count)"
$sheets = @($hits | ForEach-Object { Split-Path $_.Path -Leaf } | Select-Object -Unique)
"distinct sheets: $($sheets.Count)"
$sheets | ForEach-Object { "  $_" }
''
'--- sample mentions ---'
$hits | Select-Object -First 12 | ForEach-Object { "$(Split-Path $_.Path -Leaf): $($_.Line)" }
