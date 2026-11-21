$rawBytes = [System.IO.File]::ReadAllBytes('C:\temp\projects\b5ccg\premiere-tiwa-claude-edit.json')
$u00c2 = 0; $ufffd = 0; $bom = 0
for ($i = 0; $i -lt $rawBytes.Length; $i++) {
    if ($i -eq 0 -and $rawBytes[$i] -eq 0xEF) { $bom++ }
    if ($rawBytes[$i] -eq 0xC2) { $u00c2++ }
    if ($rawBytes[$i] -eq 0xEF -and $i+2 -lt $rawBytes.Length -and $rawBytes[$i+1] -eq 0xBF -and $rawBytes[$i+2] -eq 0xBD) { $ufffd++ }
}
Write-Host ("BOM: " + $bom)
Write-Host ("U+00C2: " + $u00c2)
Write-Host ("U+FFFD: " + $ufffd)

# Validate JSON parses
try {
    $j = Get-Content 'C:\temp\projects\b5ccg\premiere-tiwa-claude-edit.json' -Raw | ConvertFrom-Json
    Write-Host ("Valid JSON: YES (" + $j.cards.Count + " cards)")
} catch {
    Write-Host ("Valid JSON: NO - " + $_.Exception.Message)
}