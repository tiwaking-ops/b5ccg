$root = 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images'
Write-Output '--- root + subdir files whose name matches emperor/varian/turh spellings ---'
Get-ChildItem -LiteralPath $root -File -Recurse | Where-Object {
    $_.Name -match '(?i)emper|turh|turam|turhan'
} | ForEach-Object { Write-Output ('  ' + $_.FullName + '  ' + $_.Length) }
Write-Output '--- sorted MAPPING.json entries containing EMPE / TURH ---'
$mj = Get-Content (Join-Path $root 'sorted\MAPPING.json') -Raw | ConvertFrom-Json
$mj.mapping.PSObject.Properties | Where-Object { $_.Name -match '(?i)emper|turh' } | ForEach-Object {
    Write-Output ('  "' + $_.Name + '" -> ' + $_.Value.id + ' [' + $_.Value.set + '] files: ' + ($_.Value.files -join ', '))
}
Write-Output '--- pool: the Emperor Turhan record ---'
function Get-Records([string]$path) {
    $raw = Get-Content $path -Raw | ConvertFrom-Json
    if ($raw.PSObject.Properties['cards']) { return @($raw.cards) }
    return @($raw)
}
$prem = Get-Records 'b5ccg\resources\cards\premiere.json'
$prem | Where-Object { $_.id -like 'char_emperor*' } | ConvertTo-Json -Depth 3
