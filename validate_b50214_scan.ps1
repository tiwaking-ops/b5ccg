try {
    $j = Get-Content 'C:\temp\projects\b5ccg\scan-data.json' -Raw | ConvertFrom-Json
    Write-Host "scan-data.json: VALID"
    $targets = @('fleet_first_battle_narn','fleet_picket_centauri','fleet_picket_human','fleet_picket_minbari','fleet_picket_narn','fleet_second_battle_centauri','fleet_second_battle_human','fleet_second_battle_minbari','fleet_second_battle_narn')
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