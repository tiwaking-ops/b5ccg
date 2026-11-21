try {
    $j = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' -Raw | ConvertFrom-Json
    Write-Host "premiere.json: VALID ($($j.cards.Count) cards)"
    $targets = @('event_balance','event_contact_with_vorlons','event_declaration_of_war','event_destiny_fulfilled','event_early_warning','event_for_the_good_of_all','event_hidden_knowledge','event_medical_assistance','event_short_term_goals','event_support_babylon5','event_the_price_of_power','event_victory_in_my_grasp','event_you_are_not_ready','event_you_know_my_reputation')
    foreach ($id in $targets) {
        $card = $j.cards | Where-Object { $_.id -eq $id }
        if ($card) {
            $cost = if ($card.PSObject.Properties.Name -contains 'cost') { $card.cost } else { '(none)' }
            Write-Host "  ${id}: cost=$cost text='$($card.text)'"
        } else {
            Write-Host "  ${id}: NOT FOUND"
        }
    }
} catch {
    Write-Host "premiere.json: INVALID - $($_.Exception.Message)"
}

try {
    $j = Get-Content 'C:\temp\projects\b5ccg\scan-data.json' -Raw | ConvertFrom-Json
    Write-Host "scan-data.json: VALID"
    $targets = @('event_balance','event_contact_with_vorlons','event_declaration_of_war','event_destiny_fulfilled','event_early_warning','event_for_the_good_of_all','event_hidden_knowledge','event_medical_assistance','event_short_term_goals','event_support_babylon5','event_the_price_of_power','event_victory_in_my_grasp','event_you_are_not_ready','event_you_know_my_reputation')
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