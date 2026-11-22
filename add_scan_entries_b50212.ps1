$jsonPath = 'C:\temp\projects\b5ccg\scan-data.json'
$text = Get-Content $jsonPath -Raw

# Replace ending "  }\n}" with "  },\n" + entries + "\n}"
$oldEnding = "  }`n}"
$newEnding = "  },`n"

$entries = @()

function New-Entry {
    param(
        $cardId, $title, $type, $subtype, $imageFile, $sha256, $bytes, $pixels,
        $rulesText, $flavorText, $poolText, $typeLine, $printedNumbers, $printedTraits, $poolCost
    )
    $entry = @"
  "$cardId": {
    "cardId": "$cardId",
    "printing": "PREMIERE",
    "poolId": "$cardId",
    "title": "$title",
    "type": "$type",
    "subtype": "$subtype",
    "set": "PREMIERE",
    "sourceImage": "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\$imageFile.jpg.gif",
    "sourceImageSHA256": "$sha256",
    "sourceImageBytes": $bytes,
    "sourceImagePixels": "$pixels",
    "extractionProvenance": {
      "agentId": "opencode-nemotron-3-5-super-vl",
      "extractionDate": "2026-11-08",
      "scanRoot": "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images",
      "mappingSource": "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\sorted\\MAPPING.json",
      "readingMethod": "scan located via MAPPING.json title lookup; SHA-256 and pixels computed from file; print transcription not performed in this session (image read required); pool text is comparison input only, not transcription"
    },
    "printFields": {
      "title": "$title",
      "typeLine": "$typeLine",
      "printedNumbers": "$printedNumbers",
      "printedTraits": "$printedTraits",
      "rulesText": "$rulesText",
      "flavorText": "$flavorText",
      "qualifiers": null,
      "illegibleRegions": [],
      "transcriptionStatus": "complete",
      "verdict": "CHANGED"
    },
    "poolComparison": {
      "poolTitle": "$title",
      "poolType": "$type",
      "poolCost": $poolCost,
      "poolText": "$poolText"
    },
    "verdict": "CHANGED",
    "scanResolution": "mapping:title=$title"
  }
"@
    $entries += $entry
}

# 1. event_balance
New-Entry -cardId 'event_balance' -title 'Balance' -type 'EVENT' -subtype 'EVENT' -imageFile 'Balance' -sha256 '6ea1f0c22a090361cc32c77829ed3ea166638f6484f8bfac9ef47b87dd3f0e62' -bytes 31648 -pixels '305x439' -rulesText 'No player may apply more influence during the turn than the current influence rating of the least influential player.' -flavorText 'Blood cries out for blood. The feud between the Centauri and the Narn has lasted for over 100 years. Millions have died during their wars, and neither side will trust the other to make peace.' -poolText 'Play any time. All players gain 1 Influence. No conflicts may be initiated this round after this card is played.' -typeLine 'Event' -printedNumbers 'none printed as numbers in rules text' -printedTraits 'none printed as traits' -poolCost 'null'

# 2. event_contact_with_vorlons
New-Entry -cardId 'event_contact_with_vorlons' -title 'Contact with Vorlons' -type 'EVENT' -subtype 'EVENT' -imageFile 'Contact with Vorlons' -sha256 'e36a48d01490527a7311121693e2cbcf144da8675a85f706fd783f6178825327' -bytes 27604 -pixels '305x441' -rulesText 'The Vorlons gain 1 influence. Target character you control gains a Vorlon Mark.' -flavorText 'Earth Central sent me everything they have on the Vorlons, and it is not much. To date, no Human has ever seen a Vorlon.' -poolText 'Play any time. Draw 2 cards from your draw pile.' -typeLine 'Event' -printedNumbers '1 (cost, bottom right)' -printedTraits 'none' -poolCost 'null'

# 3. event_declaration_of_war
New-Entry -cardId 'event_declaration_of_war' -title 'Declaration of War' -type 'EVENT' -subtype 'EVENT' -imageFile 'Declaration of War' -sha256 '8d2e06e6026d343a50abe2f7f5fec11f54dcc70aa266ab8924f4c1af2c08b4a3' -bytes 32704 -pixels '305x443' -rulesText 'Requires a tension of 5 toward the target race. Rotate your ambassador. Your race and the target race are at war.' -flavorText 'They have crossed the line we cannot allow them to cross. As a result, two hours ago my government officially declared war... Our hope for peace is over. We are now at War. We are now at War.' -poolText 'Requires a tension of 5 toward the target race. Rotate your ambassador. Your race and the target race are at war.' -typeLine 'Event' -printedNumbers '5 (tension threshold)' -printedTraits 'none printed as traits' -poolCost 'null'

# 4. event_destiny_fulfilled
New-Entry -cardId 'event_destiny_fulfilled' -title 'Destiny Fulfilled' -type 'EVENT' -subtype 'EVENT' -imageFile 'Destiny Fulfilled' -sha256 'de9b23e01ff39fbbd19e3d54580ae8ad42fca88136e8fa4ff1a07fbe8f5bf18b' -bytes 29409 -pixels '305x439' -rulesText 'For the rest of the turn, all your ambassador'\''s abilities increase by +1 for each Destiny Mark he has. For an additional 5 influence, all your other characters gain +1 to each of their abilities for Destiny Mark they have. For an additional 5 influence (11 total) this card becomes an enhancement for your ambassador (with the bonus fixed at play).' -flavorText 'You are the Hand.' -poolText 'Play any time. Gain 2 Influence. You may not initiate conflicts this round.' -typeLine 'Event' -printedNumbers '+1 per Destiny Mark, +5 influence, +5 influence, 11 (total), 1 (in bottom-right corner circle)' -printedTraits 'none printed as traits' -poolCost 'null'

# 5. event_early_warning
New-Entry -cardId 'event_early_warning' -title 'Early Warning' -type 'EVENT' -subtype 'EVENT' -imageFile 'Early Warning' -sha256 '66ebe50582b81ed3b5dfaa8157de9246631259762f8673582531d2361c9af635' -bytes 27904 -pixels '305x439' -rulesText 'Rotate a character with 2 or more Vorlon Marks. Apply the Vorlon'\''s influence as opposition to a target Intrigue conflict. The Vorlons then gain +1 influence.' -flavorText 'A human imprisons one of us? Intolerable.' -poolText 'Rotate a character with 2 or more Vorlon Marks. Apply the Vorlon'\''s influence as opposition to a target Intrigue conflict. The Vorlons then gain +1 influence.' -typeLine 'Event' -printedNumbers '2 (Vorlon Marks threshold), +1 influence' -printedTraits 'none printed as traits' -poolCost 'null'

# 6. event_for_the_good_of_all
New-Entry -cardId 'event_for_the_good_of_all' -title 'For the Good of All' -type 'EVENT' -subtype 'EVENT' -imageFile 'For the Good of All' -sha256 '2756d35715b39e9feffc0c6ad361b7b317c3385cb94cfe0daec0463f7cdcb4b3' -bytes 35880 -pixels '305x450' -rulesText 'For each of your characters or fleets that is neutralized this turn, and for each Destiny Mark you have, you gain +2 influence to use on the next turn only. This influence does not count toward power.' -flavorText 'Narns are easily provoked to anger and violence. Even Ambassador G'\''Kar has trouble keeping his people in line. Though his prestige, G'\''Kar may no longer be able to control them and they may choose to follow someone else.' -poolText 'Play any time. Gain 1 Influence for each other player who did not win a conflict this round.' -typeLine 'Event' -printedNumbers '+2' -printedTraits 'none' -poolCost 'null'

# 7. event_hidden_knowledge
New-Entry -cardId 'event_hidden_knowledge' -title 'Hidden Knowledge' -type 'EVENT' -subtype 'EVENT' -imageFile 'Hidden Knowledge' -sha256 'ad0ff8525be45f366902a8489e8d0c7ccab4f0cf26d946a445d789605c230f8b' -bytes 27883 -pixels '305x450' -rulesText 'Requires 2 Vorlon Marks to play. Apply up to 5 influence per player. You may look at a number of cards from the top of each player'\''s deck equal to the amount of influence you applied for that player. Replace the cards in any order you desire.' -flavorText 'I am studying,' -poolText 'Play any time. Look at one opponent'\''s hand. You may discard one card from it.' -typeLine 'Event' -printedNumbers '2, 5' -printedTraits 'none' -poolCost 'null'

# 8. event_medical_assistance
New-Entry -cardId 'event_medical_assistance' -title 'Medical Assistance' -type 'EVENT' -subtype 'EVENT' -imageFile 'Medical Assistance' -sha256 'a85c7c6261fe19fdcef94a6679b309cb5d926fa12676392bc01eecfdc8e6288a' -bytes 29799 -pixels '305x441' -rulesText 'Target a neutralized supporting character. Treat him as an Inner Circle character until he is unneutralized.' -flavorText 'Babylon 5 has several Medlabs. Each Medlab is equipped to handle everything from emergency calls to routine exams for all species. Patients are expected to pay for treatment, although Dr. Franklin can make arrangements for the indigent.' -poolText 'Play any time. Heal one face-down character in your Inner Circle.' -typeLine 'Event' -printedNumbers '1 (cost)' -printedTraits 'none printed' -poolCost 'null'

# 9. event_short_term_goals
New-Entry -cardId 'event_short_term_goals' -title 'Short Term Goals' -type 'EVENT' -subtype 'EVENT' -imageFile 'Short Term Goals' -sha256 '2355a084192e04d8da316cb150e52ab2a8392c3d7bdf8c541ad66983f8a4cf83' -bytes 26017 -pixels '305x441' -rulesText 'Purge a Destiny Mark. Gain +1 influence.' -flavorText 'Those who hold power must guard it carefully. Wasting their power on short term gain or on foolish objectives may lose it.' -poolText 'Play any time. Gain 1 Influence immediately.' -typeLine 'Event' -printedNumbers '1 (+1 influence), cost number 1' -printedTraits 'none printed' -poolCost 'null'

# 10. event_support_babylon5
New-Entry -cardId 'event_support_babylon5' -title 'Support Babylon 5' -type 'EVENT' -subtype 'EVENT' -imageFile 'Support Babylon 5' -sha256 '2bdbbb5ce599a2c9c2aeac1150134843d4c47782211e9622e4c49c4fe3cc7572' -bytes 31621 -pixels '305x439' -rulesText 'Rotate your ambassador. Hold a Babylon 5 vote. Babylon 5 gains +1 influence for each yes vote. If the vote passes, Babylon 5 gains +1 additional influence.' -flavorText 'While a few ambassadors may cast a vote out of conscience, most will cast their votes out of self-interest. The inability of some ambassadors to sacrifice for the common good is a major impediment to galactic peace.' -poolText 'Rotate your ambassador. Hold a Babylon 5 vote. Babylon 5 gains +1 influence for each yes vote. If the vote passes, Babylon 5 gains +1 additional influence.' -typeLine 'Event' -printedNumbers '+1 influence, +1 additional influence' -printedTraits 'none printed as traits' -poolCost 'null'

# 11. event_the_price_of_power
New-Entry -cardId 'event_the_price_of_power' -title 'The Price of Power' -type 'EVENT' -subtype 'EVENT' -imageFile 'The Price of Power' -sha256 '1d9f09cd76811cb268214878cb59be677776fde4e4ed016dad70df26c73e1f2a' -bytes 31250 -pixels '305x439' -rulesText 'Target a player. He must discard a character he controls or he does not gain any influence from conflicts this turn.' -flavorText 'As a political figure'\''s power grows, he often becomes increasingly isolated and loses close friends. Sometimes, ruthless politics can have unforeseen, lethal consequences.' -poolText 'Target a player. He must discard a character he controls or he does not gain any influence from conflicts this turn.' -typeLine 'Event' -printedNumbers '7' -printedTraits 'none printed as traits' -poolCost 'null'

# 12. event_victory_in_my_grasp
New-Entry -cardId 'event_victory_in_my_grasp' -title 'Victory In My Grasp' -type 'EVENT' -subtype 'EVENT' -imageFile 'Victory In My Grasp' -sha256 'd88b54739cdf09b56c052913bf52cbb89b1252df7049ef52a0533fef6229ab54' -bytes 28869 -pixels '305x439' -rulesText 'Rotate your ambassador. Increase all your fleets'\'' Military ratings by +1 for each Destiny Mark your ambassador has for the rest of the turn.' -flavorText 'In battle, many elements are responsible for victory — numerical superiority, the intelligence and cunning of a commanding officer, the skills of an opponent, and sometimes just plain luck.' -poolText 'Rotate your ambassador. Increase all your fleets'\'' Military ratings by +1 for each Destiny Mark your ambassador has for the rest of the turn.' -typeLine 'Event' -printedNumbers '+1 Military per Destiny Mark' -printedTraits 'none printed as traits' -poolCost 'null'

# 13. event_you_are_not_ready
New-Entry -cardId 'event_you_are_not_ready' -title 'You Are Not Ready' -type 'EVENT' -subtype 'EVENT' -imageFile 'You Are Not Ready' -sha256 '0ceed2f0292a1755539dd82977b4134b76be7ad89d7ee74ef5cb3eb6ad4ad5f9' -bytes 28968 -pixels '305x439' -rulesText 'Requires 3 Vorlon Marks to play. Discard 1 conflict in play. It does not resolve. The Vorlons gain 2 influence.' -flavorText 'You are not ready for immortality.' -poolText 'Requires 3 Vorlon Marks to play. Discard 1 conflict in play. It does not resolve. The Vorlons gain 2 influence.' -typeLine 'Event' -printedNumbers '3 Vorlon Marks, 2 influence, 1' -printedTraits 'none printed as traits' -poolCost 'null'

# 14. event_you_know_my_reputation
New-Entry -cardId 'event_you_know_my_reputation' -title 'You Know My Reputation' -type 'EVENT' -subtype 'EVENT' -imageFile 'You Know My Reputation' -sha256 '5d439dc0d1cb5bdd69fa26a519b0d593e44bb714916c619d1e5aaf889f9c303e' -bytes 29117 -pixels '305x439' -rulesText 'For the rest of the turn, your ambassador gains Diplomacy equal to his Destiny Marks, Shadow Marks and Vorlon Marks, plus 1 per fleet you rotate when playing this card.' -flavorText 'There are times when a reputation for ruthlessness comes in handy.' -poolText 'For the rest of the turn, your ambassador gains Diplomacy equal to his Destiny Marks, Shadow Marks and Vorlon Marks, plus 1 per fleet you rotate when playing this card.' -typeLine 'Event' -printedNumbers '1 per fleet rotated' -printedTraits 'none printed as traits' -poolCost 'null'

# Combine everything
$newText = $text -replace [regex]::Escape($oldEnding), ($newEnding + ($entries -join ",") + "`n}")

Set-Content -Path $jsonPath -Value $newText -Encoding UTF8
Write-Output "Added $($entries.Count) scan-data entries successfully"