$ErrorActionPreference = 'Stop'
$mj = Get-Content 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\sorted\MAPPING.json' -Raw | ConvertFrom-Json
Write-Output ('mapping entries: ' + @($mj.mapping.PSObject.Properties).Count)
Write-Output ('files_copied: ' + $mj.files_copied)
Write-Output ('dup_titles keys: ' + @($mj.dup_titles.PSObject.Properties).Count)

# set distribution
$mj.mapping.PSObject.Properties | ForEach-Object { $_.Value.set } | Group-Object | ForEach-Object { Write-Output ('set ' + $_.Name + ' : ' + $_.Count) }

function Get-Records([string]$path) {
    $raw = Get-Content $path -Raw | ConvertFrom-Json
    if ($raw.PSObject.Properties['cards']) { return @($raw.cards) }
    return @($raw)
}
$prem = Get-Records 'b5ccg\resources\cards\premiere.json'
$del  = Get-Records 'b5ccg\resources\cards\deluxe.json'
$pc = @($prem | Where-Object { $_.id -like 'char_*' })
$dc = @($del  | Where-Object { $_.id -like 'de_char_*' })

# how many of the 161 character titles appear in the MAPPING.json index?
$idx = @{}
foreach ($p in $mj.mapping.PSObject.Properties) {
    $idx[$p.Name.ToLower()] = $p.Value
}
$hit = 0; $miss = New-Object System.Collections.Generic.List[string]
foreach ($r in $pc) { if ($idx.ContainsKey($r.title.ToLower())) { $hit++ } else { $miss.Add('premiere ' + $r.id + ' "' + $r.title + '"') } }
foreach ($r in $dc) { if ($idx.ContainsKey($r.title.ToLower())) { $hit++ } else { $miss.Add('deluxe ' + $r.id + ' "' + $r.title + '"') } }
Write-Output ('character titles in MAPPING.json: ' + $hit + ' / 161')
Write-Output 'misses:'
$miss | ForEach-Object { Write-Output ('  ' + $_) }

# sample entry for Morden
Write-Output '--- Morden entry ---'
$mj.mapping.'Morden' | ConvertTo-Json -Depth 5
# and for a title with deluxe + premiere both presumably: G'Kar
Write-Output '--- G Kar-ish entries ---'
$mj.mapping.PSObject.Properties | Where-Object { $_.Name -match "G.?Kar|Delenn|Londo" } | ForEach-Object { Write-Output $_.Name + ' -> ' + $_.Value.id + ' [' + $_.Value.set + '] files: ' + ($_.Value.files -join ', ') }
