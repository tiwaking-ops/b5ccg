$j = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json.backup' -Raw | ConvertFrom-Json
$json = $j | ConvertTo-Json -Depth 100
$bytes = [System.Text.Encoding]::UTF8.GetBytes($json)
$count = 0
for ($i = 0; $i -lt $bytes.Length; $i++) {
    if ($bytes[$i] -eq 0xC2) { $count++ }
}
Write-Host ("ConvertTo-Json output U+00C2 count: " + $count)
