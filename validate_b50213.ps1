try {
    $j = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' -Raw | ConvertFrom-Json
    Write-Host "premiere.json: VALID ($($j.cards.Count) cards)"
    $targets = @('fleet_colonial_centauri','fleet_colonial_human','fleet_colonial_minbari','fleet_colonial_narn','fleet_deep_space_centauri','fleet_deep_space_human','fleet_deep_space_narn','fleet_first_battle_centauri','fleet_first_battle_human','fleet_first_battle_minbari')
    foreach ($id in $targets) {
        $card = $j.cards | Where-Object { $_.id -eq $id }
        if ($card) {
            $cost = if ($card.PSObject.Properties.Name -contains 'cost') { $card.cost } else { '(none)' }
            $mil = if ($card.PSObject.Properties.Name -contains 'military') { $card.military } else { '(none)' }
            $rar = if ($card.PSObject.Properties.Name -contains 'rarity') { $card.rarity } else { '(none)' }
            $flav = if ($card.PSObject.Properties.Name -contains 'flavor_text') { 'YES' } else { 'no' }
            Write-Host "  ${id}: cost=$cost military=$mil rarity=$rar flavor=$flav"
        } else {
            Write-Host "  ${id}: NOT FOUND"
        }
    }
} catch {
    Write-Host "premiere.json: INVALID - $($_.Exception.Message)"
}