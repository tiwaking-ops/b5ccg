try {
    $j = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' -Raw | ConvertFrom-Json
    Write-Host "premiere.json: VALID ($($j.cards.Count) cards)"
} catch {
    Write-Host "premiere.json: INVALID - $($_.Exception.Message)"
}

try {
    $j = Get-Content 'C:\temp\projects\b5ccg\scan-data.json' -Raw | ConvertFrom-Json
    Write-Host "scan-data.json: VALID"
    $targets = @('fleet_colonial_centauri','fleet_colonial_human','fleet_colonial_minbari','fleet_colonial_narn','fleet_deep_space_centauri','fleet_deep_space_human','fleet_deep_space_narn','fleet_first_battle_centauri','fleet_first_battle_human','fleet_first_battle_minbari')
    foreach ($id in $targets) {
        $entry = $j.$id
        if ($entry) {
            Write-Host "  ${id}: rulesText='$($entry.printFields.rulesText)'"
        } else {
            Write-Host "  ${id}: NOT FOUND"
        }
    }
} catch {
    Write-Host "scan-data.json: INVALID - $($_.Exception.Message)"
}