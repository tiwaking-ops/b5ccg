$read = "$PSScriptRoot\read"
$withInf = @(Select-String -Path "$read\*.md" -Pattern '^INFLUENCE:' -CaseSensitive | Select-Object -Unique Path).Count
$withTitle = @(Select-String -Path "$read\*.md" -Pattern '^TITLE:' -CaseSensitive | Select-Object -Unique Path).Count
$withType = @(Select-String -Path "$read\*.md" -Pattern '^Type:' -CaseSensitive | Select-Object -Unique Path).Count
$withPM = @(Select-String -Path "$read\*.md" -Pattern '^Position/Mark:' -CaseSensitive | Select-Object -Unique Path).Count
"sheets with INFLUENCE: $withInf"
"sheets with TITLE:     $withTitle"
"sheets with Type:      $withType"
"sheets with Position/Mark: $withPM"
''
'--- case-sensitivity probe ---'
$raw = [System.IO.File]::ReadAllText("$read\char_minbari_aide.md")
$lines = @($raw -split "`n" | ForEach-Object { $_.TrimEnd("`r") })
$i = 1; while ($i -lt $lines.Count -and $lines[$i] -ne '---') { $i++ }; $i++
$fields = [ordered]@{}
$cur = $null
for (; $i -lt $lines.Count; $i++) {
    $L = $lines[$i]
    if ($L -match '^([A-Za-z][A-Za-z0-9 /_-]*?):\s?(.*)$') { $cur = $Matches[1]; $fields[$cur] = $Matches[2] }
    elseif ($cur -and $L.Trim() -ne '') { $fields[$cur] = ($fields[$cur] + ' ' + $L.Trim()).Trim() }
}
"keys: " + ($fields.Keys -join ' | ')
"Contains('TITLE') -> " + $fields.Contains('TITLE')
"Contains('Type')  -> " + $fields.Contains('Type')
