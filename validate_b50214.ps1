try {
    $j = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' -Raw | ConvertFrom-Json
    Write-Host "premiere.json: VALID ($($j.cards.Count) cards)"
    $targets = @('fleet_first_battle_narn','fleet_picket_centauri','fleet_picket_human','fleet_picket_minbari','fleet_picket_narn','fleet_second_battle_centauri','fleet_second_battle_human','fleet_second_battle_minbari','fleet_second_battle_narn')
    foreach ($id in $targets) {
        $card = $j.cards | Where-Object { $_.id -eq $id }
        if ($card) {
            $cost = if ($card.PSObject.Properties.Name -contains 'cost') { $card.cost } else { '(none)' }
            $mil = if ($card.PSObject.Properties.Name -contains 'military') { $card.military } else { '(none)' }
            $flav = if ($card.PSObject.Properties.Name -contains 'flavor_text') { 'YES' } else { 'no' }
            Write-Host "  ${id}: cost=$cost military=$mil flavor=$flav"
        } else {
            Write-Host "  ${id}: NOT FOUND"
        }
    }
} catch {
    Write-Host "premiere.json: INVALID - $($_.Exception.Message)"
}