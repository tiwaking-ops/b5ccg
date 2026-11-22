$ErrorActionPreference = 'Stop'
$OutDir = '.agent/REPORTS/.work-b175'
$root = 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images'

function Get-Records([string]$path) {
    $raw = Get-Content $path -Raw | ConvertFrom-Json
    if ($raw.PSObject.Properties['cards']) { return @($raw.cards) }
    return @($raw)
}

$prem = Get-Records 'b5ccg\resources\cards\premiere.json'
$del  = Get-Records 'b5ccg\resources\cards\deluxe.json'
Write-Output ('premiere.json records : ' + $prem.Count)
Write-Output ('deluxe.json records   : ' + $del.Count)

$pc = @($prem | Where-Object { $_.id -like 'char_*' })
$dc = @($del  | Where-Object { $_.id -like 'de_char_*' })
$delChAny = @($del | Where-Object { $_.id -like 'char_*' })
Write-Output ('premiere char_* records : ' + $pc.Count)
Write-Output ('deluxe  de_char_* records : ' + $dc.Count)
Write-Output ('deluxe  bare char_* records : ' + $delChAny.Count)
Write-Output '--- premiere char id stem distribution ---'
$pc | ForEach-Object { if ($_.id -match '^char_([a-z]+)') { $Matches[1] } } | Group-Object | Sort-Object Count -Descending | ForEach-Object { Write-Output ('  ' + $_.Name + ' : ' + $_.Count) }
