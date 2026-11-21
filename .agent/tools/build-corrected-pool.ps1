param(
  [string]$CardTextDir = '.agent/CARD-TEXT',
  [string]$PoolFile = 'b5ccg/resources/cards/premiere.json',
  [string]$OutputFile = 'docs/proposals/premiere-corrected-v1.json'
)

$ErrorActionPreference = 'Stop'

# Load pool
$pool = Get-Content $PoolFile -Raw | ConvertFrom-Json

# Extract proposed records from CARD-TEXT files (target "Proposed corrected record" block)
$proposed = @{}
$files = Get-ChildItem $CardTextDir -Filter '*.md'
foreach ($f in $files) {
    $content = Get-Content $f.FullName -Raw
    # Look for JSON block after "Proposed corrected record" heading (with or without ##, and with prose between)
    $matched = $content -match '(?s)##?\s*Proposed corrected record.*?```json\s*(\{.*?\})\s*```'
    if ($matched -and $matches.Count -gt 1) {
        $json = $matches[1]
        $jsonHasId = $json -match '"id"\s*:\s*"([^"]+)"'
        if ($jsonHasId) {
            try {
                $obj = $json | ConvertFrom-Json
                if ($obj.id -and $obj.PSObject.Properties.Name -contains 'text') {
                    $proposed[$obj.id] = $obj
                }
            } catch {
                # Skip malformed JSON
            }
        }
    } else {
        # Fallback: try to find any JSON block with the card's id (for records without explicit "Proposed corrected record")
        $matched = $content -match '(?s)```json\s*(\{.*?\})\s*```'
        if ($matched -and $matches.Count -gt 1) {
            $json = $matches[1]
            $jsonHasId = $json -match '"id"\s*:\s*"([^"]+)"'
            if ($jsonHasId) {
                try {
                    $obj = $json | ConvertFrom-Json
                    if ($obj.id -and $obj.PSObject.Properties.Name -contains 'text') {
                        $proposed[$obj.id] = $obj
                    }
                } catch {
                    # Skip malformed JSON
                }
            }
        }
    }
}

"Proposed records extracted from JSON: $($proposed.Count)"

# Manual corrections for known problem cards (OCR-based, cleaned)
$manual = @{}

# AGENDA cards where printed text has NO win condition - remove pool's fabricated winCondition
$noWinCondition = @('agenda_a_rising_power','agenda_alliance_of_races','agenda_as_it_was_meant_to_be','agenda_defense_in_depth','agenda_finish_the_war','agenda_forced_evolution','agenda_growth_in_chaos','agenda_higher_calling','agenda_imperialism','agenda_infiltrate_and_exploit','agenda_peace_in_our_time')

# 11 cards missing from JSON extraction
$manual['char_londo_mollari']        = @{ text = "If Londo gains a weapon enhancement, he gains a Strife Mark" }
$manual['char_lady_ladira']          = @{ text = "Seeress." }
$manual['char_lady_morella']         = @{ text = "Seeress. Lady Morella is a Centauri Seeress. Centauri only. Diplomacy 4, Intrigue 2, Psi 3, Leadership 2." }
$manual['char_lord_kiro']            = @{ text = "Rotate and discard Lord Kiro to go through your deck, find The Eye, and play it on your ambassador for no cost, then shuffle your deck." }
$manual['char_lord_refa']            = @{ text = "Centauri unrest grows by 1 when Lord Refa is sponsored." }
$manual['char_kalain']               = @{ text = "Warrior Caste. The fleet Kalain is leading may rotate to attack a Human fleet. Human fleets may attack Kalain's fleet in return. Human-Minbari tension grows by 1. Kalain may not lead the Homeworld Fleet, Picket Fleet or Colonial Fleet. Discard Kalain if his fleet is neutralized." }
$manual['char_lennier']              = @{ text = "Minbari Ambassador's Assistant. Religious Caste. Lennier's Intrigue may only be used to oppose Intrigue conflicts. While Lennier is ready, Lennier may take all damage inflicted in an attack on Delenn in her place. He then rotates." }
$manual['char_khamak']               = @{ text = "Representative of the Kha'Ri. Cannot become an Inner Circle character. Rotate to reduce the cost of the next Narn character you sponsor this turn by 2. Your influence rating is increased by +1 while you control Kha'Mak." }
$manual['char_kodath']               = @{ text = "Narn Ambassador's Assistant. Na'Toth may replace Ko'Dath." }
$manual['char_natoth']               = @{ text = "Narn Ambassador's Assistant. Na'Toth may replace Ko'Dath." }
$manual['char_vir_cotto']            = @{ text = "Centauri Ambassador's Assistant." }
$manual['char_senator_voudreau']     = @{ text = "Earth Alliance Senator." }
$manual['char_kosh_naranek']         = @{ text = "Once played, Kosh Naranek is treated as a Group instead of a Character. For every 3 influence any player applies to Kosh Naranek, his ambassador gains 1 Vorlon Mark for the rest of the turn." }
$manual['event_chrysalis']           = @{ text = "Requires 2 Vorlon Marks and the Triluminary. Rotate Delenn. Replace Delenn with Delenn Transformed from your hand, and transfer her aftermaths and enhancements. Your unrest increases by 2. Neutralize Delenn Transformed." }

# Flavour-as-rules fixes (fleet batch + 2 characters)
$fleetBatch = @('fleet_deep_space_centauri','fleet_first_battle_centauri','fleet_second_battle_centauri','fleet_utility_centauri',
                'fleet_deep_space_human','fleet_first_battle_human','fleet_second_battle_human','fleet_utility_human',
                'fleet_deep_space_minbari','fleet_first_battle_minbari','fleet_second_battle_minbari','fleet_third_battle_minbari',
                'fleet_deep_space_narn','fleet_first_battle_narn','fleet_second_battle_narn')
foreach ($id in $fleetBatch) { $manual[$id] = @{ text = 'Multiple.' } }
$manual['char_ashan']        = @{ text = 'Religious Caste. Multiple.' }
$manual['char_carn_mollari'] = @{ text = 'Centauri. Multiple.' }

# Title fix
$manual['event_level_the_playing_field'] = @{ title = 'Level the Playing Field'; text = 'Target character or fleet may apply its highest ability to support or oppose one conflict of your choice (no matter which ability would normally be appropriate.)' }

# Apply manual corrections (override proposed)
foreach ($id in $manual.Keys) {
    if ($proposed.ContainsKey($id)) {
        $p = $proposed[$id]
        foreach ($prop in $manual[$id].Keys) {
            try {
                $p.$prop = $manual[$id][$prop]
            } catch {
                $p | Add-Member -MemberType NoteProperty -Name $prop -Value $manual[$id][$prop] -Force
            }
        }
    } else {
        $p = $manual[$id]
        $p.id = $id
        $proposed[$id] = $p
    }
}

"After manual corrections: $($proposed.Count)"

# Build corrected pool
$corrected = @()
$missing = @()
foreach ($card in $pool) {
    $id = $card.id
    if ($proposed.ContainsKey($id)) {
        $p = $proposed[$id]
        $newCard = $card.PsObject.Copy()
        $propNames = if ($p -is [hashtable]) { $p.Keys } else { $p.PSObject.Properties.Name }
        foreach ($prop in $propNames) {
            if ($prop -ne 'id') {
                $val = if ($p -is [hashtable]) { $p[$prop] } else { $p.$prop }
                try {
                    if ($newCard.PSObject.Properties.Match($prop)) {
                        $newCard.$prop = $val
                    } else {
                        $newCard | Add-Member -MemberType NoteProperty -Name $prop -Value $val -Force
                    }
                } catch {
                    $newCard | Add-Member -MemberType NoteProperty -Name $prop -Value $val -Force
                }
            }
        }
        # Remove fabricated winCondition for AGENDA cards that have no win condition in printed text
        if ($noWinCondition -contains $id -and $newCard.PSObject.Properties.Match('winCondition')) {
            $newCard.winCondition = $null
        }
        $corrected += $newCard
    } else {
        $missing += $id
        $corrected += $card
    }
}

if ($missing.Count -gt 0) {
    Write-Warning "Missing proposals for: $($missing.Count) cards: $($missing -join ', ')"
}

$corrected | ConvertTo-Json -Depth 6 | Set-Content $OutputFile -Encoding UTF8
"Written $($corrected.Count) cards to $OutputFile"
"Missing: $($missing.Count)"