$ErrorActionPreference = 'Stop'
$root = 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images'
foreach ($sub in 'sorted','sanitized') {
    $files = Get-ChildItem -LiteralPath (Join-Path $root $sub) -File
    Write-Output ('=== ' + $sub + ' : ' + $files.Count + ' files ===')
    $files | Select-Object -First 15 | ForEach-Object { Write-Output ('  ' + $_.Name) }
    $files | Group-Object Extension | Sort-Object Count -Descending | ForEach-Object { Write-Output ('  ext ' + $_.Name + ' : ' + $_.Count) }
}
$topFiles = Get-ChildItem -LiteralPath $root -File
Write-Output ('=== root files : ' + $topFiles.Count + ' ===')
$topFiles | Select-Object -First 10 | ForEach-Object { Write-Output ('  ' + $_.Name) }
$extra = Get-ChildItem -LiteralPath $root -File | Where-Object { $_.Extension -ne '.gif' }
Write-Output '--- non-gif root files ---'
$extra | ForEach-Object { Write-Output ('  ' + $_.Name + '  ' + $_.Length) }
