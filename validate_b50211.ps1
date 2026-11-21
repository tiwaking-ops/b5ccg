$j = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' -Raw | ConvertFrom-Json
$targets = @('char_jeffrey_sinclair','char_londo_mollari','char_khamak','char_minbari_agent','char_minbari_captain','char_narn_agent','char_narn_aide','char_shal_mayan')
foreach ($id in $targets) {
    $card = $j.cards | Where-Object { $_.id -eq $id }
    if ($card) {
        $traits = if ($card.PSObject.Properties.Name -contains 'traits') { $card.traits -join ',' } else { '(none)' }
        $cost = if ($card.PSObject.Properties.Name -contains 'cost') { $card.cost } else { '(none)' }
        Write-Host "${id}: text='$($card.text)' cost=$cost traits=$traits"
    } else {
        Write-Host "${id}: NOT FOUND"
    }
}