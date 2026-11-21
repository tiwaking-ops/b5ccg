---
document:
  title: "22 Enhancement Cards — Re-derived Effect Entries from Printed Text"
  status: "Advisory"
provenance:
  author_llm: {name: "NVIDIA: Nemotron 3 Ultra (free)", version: "nemotron-3-ultra-550b-a55b:free"}
  created_date: "2026-10-27"
  last_modified_date: "2026-10-27"
  last_modified_by_llm: {name: "NVIDIA: Nemotron 3 Ultra (free)", version: "nemotron-3-ultra-550b-a55b:free"}
  unassessed_revision:
    - {author_llm: {name: "NVIDIA: Nemotron 3 Ultra (free)", version: "nemotron-3-ultra-550b-a55b:free"}, date: "2026-10-27", change: "Initial re-derivation of all 22 Enhancement cards from printed card text (CARD-TEXT/ transcriptions), vocabulary delta, and DECISIONS draft for B5-0035.", note: "Authored by this agent and NOT independently assessed; no assessor_llm entry claimed. A different-family assessment is required per AGENTS.md §1."}
---

# 22 Enhancement Cards — Re-derived Effect Entries

**Ground truth:** Printed card text from `.agent/CARD-TEXT/` transcriptions (vision-verified scans).  
**Not used:** Pool records, paraphrase layer, or prior `effects-*.json` pilot data.  
**Row context:** B5-0035 (BLOCKED) / B5-0107 (BLOCKED) — re-derives the 22 cards whose pilot entries carry `kind: STAT_MODIFY` (39) or `CONFLICT_BONUS` (1) and fail to load.

---

## 1. Upgraded Defenses *(Babylon 5 Enhancement, cost 3)*

**Printed:** "Babylon 5 gains +4 influence."

```json
{
  "cardId": "enh_upgraded_defenses",
  "kind": "ONE_SHOT",
  "window": "ANY",
  "target": { "scope": "BABYLON5", "controllerRelation": "ANY" },
  "operations": [
    { "primitive": "INFLUENCE_GAIN", "params": { "amount": 4 } }
  ],
  "duration": "INSTANT",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:I/influence", "RB:IV/enhancement-cards"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 2. The Eye *(Centauri Character Enhancement, cost 5)*

**Printed:** "Target your ambassador. He gains +1 Influence Rating. He provides a Destiny Mark."

```json
{
  "cardId": "enh_the_eye",
  "kind": "ONGOING",
  "window": "ANY",
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["CHARACTER"], "ambassadorOnly": true, "races": ["CENTAURI"] },
  "operations": [
    { "primitive": "INFLUENCE_RATING_MODIFY", "params": { "amount": 1, "beneficiary": "TARGET_CONTROLLER" } },
    { "primitive": "MARK_PROVIDE", "params": { "markType": "DESTINY", "count": 1 } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:II/influence-changes", "RB:VI/marks"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 3. Book of G'Quan *(Narn Character Enhancement, cost 6)*

**Printed:** "Target your ambassador. He gains +2 Diplomacy and +1 Leadership. He provides a Destiny Mark."

```json
{
  "cardId": "enh_book_of_gquan",
  "kind": "ONGOING",
  "window": "ANY",
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["CHARACTER"], "ambassadorOnly": true, "races": ["NARN"] },
  "operations": [
    { "primitive": "STAT_MODIFY", "params": { "stat": "DIPLOMACY", "amount": 2 } },
    { "primitive": "STAT_MODIFY", "params": { "stat": "LEADERSHIP", "amount": 1 } },
    { "primitive": "MARK_PROVIDE", "params": { "markType": "DESTINY", "count": 1 } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards", "RB:VI/marks"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 4. Triluminary *(Minbari Character Enhancement, cost 6)*

**Printed:** "Target your ambassador. He gains +2 Diplomacy. All tensions of Minbari toward Human are capped at 4. He provides a Destiny Mark and a Vorlon Mark."

**Replaces both v0 entries (which incorrectly granted PSI +2 and DIPLOMACY +2 without the tension cap or Vorlon mark).**

```json
{
  "cardId": "enh_triluminary",
  "kind": "ONGOING",
  "window": "ANY",
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["CHARACTER"], "ambassadorOnly": true, "races": ["MINBARI"] },
  "operations": [
    { "primitive": "STAT_MODIFY", "params": { "stat": "DIPLOMACY", "amount": 2 } },
    { "primitive": "TENSION_CAP", "params": { "race": "MINBARI", "toward": "HUMAN", "value": 4 } },
    { "primitive": "MARK_PROVIDE", "params": { "markType": "DESTINY", "count": 1 } },
    { "primitive": "MARK_PROVIDE", "params": { "markType": "VORLON", "count": 1 } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:II/tension", "RB:VI/marks", "RB:IV/enhancement-cards"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 5. Covert Allies *(Character Enhancement, cost 4)*

**Printed:** "Target a character you control. His Intrigue equals half his Diplomacy (rounded up)."

```json
{
  "cardId": "enh_covert_allies",
  "kind": "ONGOING",
  "window": "ANY",
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["CHARACTER"] },
  "operations": [
    { "primitive": "STAT_MODIFY_DERIVED", "params": {
        "stat": "INTRIGUE",
        "from": "DIPLOMACY",
        "formula": "HALF_ROUND_UP",
        "excludeSources": ["enh_power_posturing"]
      } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 6. Power Posturing *(Character Enhancement, cost 4)*

**Printed:** "Target a character you control. His Diplomacy equals half his Intrigue (rounded up)."

```json
{
  "cardId": "enh_power_posturing",
  "kind": "ONGOING",
  "window": "ANY",
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["CHARACTER"] },
  "operations": [
    { "primitive": "STAT_MODIFY_DERIVED", "params": {
        "stat": "DIPLOMACY",
        "from": "INTRIGUE",
        "formula": "HALF_ROUND_UP",
        "excludeSources": ["enh_covert_allies"]
      } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 7. Psi Bodyguard *(Character Enhancement, cost 4)*

**Printed:** "Target a character you control. He may use half his Psi (rounded up) as Intrigue to oppose Intrigue conflicts against any of your characters."

```json
{
  "cardId": "enh_psi_bodyguard",
  "kind": "ONGOING",
  "window": "CONFLICT",
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["CHARACTER"] },
  "conditions": [ { "type": "PSI_AT_LEAST", "amount": 1 } ],
  "operations": [
    { "primitive": "ABILITY_AS", "params": {
        "from": "PSI",
        "formula": "HALF_ROUND_UP",
        "as": "INTRIGUE",
        "use": "OPPOSE",
        "conflictType": "INTRIGUE",
        "targetFilter": "ANY_OF_YOUR_CHARACTERS"
      }, "optional": true }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards", "RB:V/intrigue-conflicts"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 8. Latent Telepath *(Character Enhancement, cost 4)*

**Printed:** "A Non-Narn character with a Psi of 0 gains Psi 3. Cannot be played on an ambassador."

```json
{
  "cardId": "enh_latent_telepath",
  "kind": "ONGOING",
  "window": "ANY",
  "requirements": [ { "type": "ROTATE_SPONSOR" } ],
  "target": { "scope": "CARD", "controllerRelation": "ANY", "cardTypes": ["CHARACTER"], "notAmbassador": true, "racesNot": ["NARN"] },
  "conditions": [ { "type": "PSI_AT_MOST", "amount": 0 } ],
  "operations": [
    { "primitive": "SET_STAT", "params": { "stat": "PSI", "value": 3 } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards", "RB:IV/characters", "RB:II/psi"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 9. Working Relationship *(Character Enhancement, cost 4)*

**Printed:** "Target your ambassador, and choose a race other than your own. Your ambassador can sponsor characters of that race at -2 influence cost. You may play this card once for each race."

```json
{
  "cardId": "enh_working_relationship",
  "kind": "ONGOING",
  "window": "ANY",
  "requirements": [ { "type": "ROTATE_SPONSOR" } ],
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["CHARACTER"], "ambassadorOnly": true },
  "operations": [
    { "primitive": "COST_MODIFIER", "params": {
        "cost": "SPONSOR",
        "amount": -2,
        "appliesToRace": "<chosen-at-play>",
        "appliesTo": "CHARACTER_SPONSORING"
      } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards", "RB:IV/sponsoring"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING", "playLimitByRace": 1 }
}
```

---

## 10. Shunned *(Character Enhancement, cost 1)*

**Printed:** "Rotate your ambassador and select a target character. Call a Babylon 5 vote. If the vote passes, Babylon 5 gains +1 influence and the target character loses Diplomacy equal to half of Babylon 5's influence, rounded up, to a minimum ability of 1."

```json
{
  "cardId": "enh_shunned",
  "kind": "ONE_SHOT",
  "window": "ANY",
  "requirements": [ { "type": "ROTATE_SPONSOR", "sponsor": "AMBASSADOR" } ],
  "target": { "scope": "CARD", "controllerRelation": "ANY", "cardTypes": ["CHARACTER"] },
  "operations": [
    { "primitive": "BABYLON5_VOTE", "params": {
        "onPass": [
          { "primitive": "INFLUENCE_GAIN", "params": { "amount": 1, "scope": "BABYLON5" } },
          { "primitive": "STAT_REDUCE", "params": {
              "stat": "DIPLOMACY",
              "from": "BABYLON5_INFLUENCE_RATING",
              "formula": "HALF_ROUND_UP",
              "floor": 1
            } }
        ],
        "onFail": []
      } }
  ],
  "duration": "INSTANT",
  "provenance": { "ruleIds": ["RB:V/votes", "RB:IV/enhancement-cards"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 11. Crystal Cities *(Minbari Location Enhancement, cost 6)*

**Printed:** "Rotate this enhancement and apply influence. For each 3 influence you apply, add +1 support or opposition to one Diplomacy conflict."

```json
{
  "cardId": "enh_crystal_cities",
  "kind": "TRIGGERED",
  "window": "ACTION",
  "trigger": "ROTATE_CARD",
  "requirements": [ { "type": "APPLY_INFLUENCE" } ],
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["LOCATION"] },
  "operations": [
    { "primitive": "CONVERT_INFLUENCE_TO_SUPPORT", "params": {
        "ratio": 3,
        "conflictType": "DIPLOMACY",
        "maxRecipients": 1
      } }
  ],
  "duration": "INSTANT",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards", "RB:V/diplomacy-conflicts"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 12. Fleet Support Base *(Location Enhancement, cost 8)*

**Printed:** "Target one of your locations. Rotate this enhancement to repair up to 4 total points of damage from any combination of fleets you control."

```json
{
  "cardId": "enh_fleet_support_base",
  "kind": "TRIGGERED",
  "window": "ACTION",
  "trigger": "ROTATE_CARD",
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["LOCATION"] },
  "operations": [
    { "primitive": "HEAL", "params": {
        "amount": 4,
        "distribute": true,
        "targetFilter": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["FLEET"] }
      } }
  ],
  "duration": "INSTANT",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards", "RB:III/fleets"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 13. Luxuries of Homeworld *(Character Enhancement, cost 6)*

**Printed:** "Target a supporting character. The target may act as an Inner Circle character until he is neutralized. Then, the character is not discarded and heals as an Inner Circle character, but once unneutralized, this enhancement must be discarded."

```json
{
  "cardId": "enh_luxuries_of_homeworld",
  "kind": "ONGOING",
  "window": "ANY",
  "target": { "scope": "CARD", "controllerRelation": "ANY", "cardTypes": ["CHARACTER"], "supportingOnly": true },
  "operations": [
    { "primitive": "GRANT_INNER_CIRCLE_TAG", "params": {
        "whileNeutralized": "HEAL_AS_INNER_CIRCLE",
        "onUnneutralized": "DISCARD_SOURCE"
      } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards", "RB:IV/characters"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 14. Armed Resistance *(Location Enhancement, cost 4)*

**Printed:** "Target a location you played which was conquered. The unrest level of the current controller of the location increases by 1. You may initiate an extra Intrigue conflict each turn. If you win this conflict by 10 or more, you reconquer the location and this enhancement is discarded."

```json
{
  "cardId": "enh_armed_resistance",
  "kind": "ONGOING",
  "window": "ACTION",
  "target": { "scope": "CARD", "controllerRelation": "ANY", "cardTypes": ["LOCATION"], "condition": "WAS_PLAYED_BY_YOU_AND_CONQUERED" },
  "operations": [
    { "primitive": "UNREST_CHANGE", "params": { "amount": 1, "target": "CURRENT_CONTROLLER" } },
    { "primitive": "GRANT_EXTRA_CONFLICT", "params": { "conflictType": "INTRIGUE", "perTurn": 1 } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "trigger": {
    "onConflictWinBy": {
      "conflictType": "INTRIGUE",
      "margin": 10,
      "effect": [
        { "primitive": "RECONQUER_LOCATION" },
        { "primitive": "DISCARD_SOURCE" }
      ]
    }
  },
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards", "RB:II/unrest", "RB:V/intrigue-conflicts"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 15. Assault Troops *(Faction Enhancement, cost 4)*

**Printed:** "For every influence the target player applies, he may apply +2 Military support to a Military conflict targeting a location."

```json
{
  "cardId": "enh_assault_troops",
  "kind": "ONGOING",
  "window": "CONFLICT",
  "target": { "scope": "PLAYER", "controllerRelation": "ANY" },
  "operations": [
    { "primitive": "CONVERT_INFLUENCE_TO_SUPPORT", "params": {
        "ratio": 1,
        "supportPerInfluence": 2,
        "conflictType": "MILITARY",
        "targetConflictFilter": "TARGETING_LOCATION"
      } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards", "RB:V/military-conflicts"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 16. Backroom Dealing *(Character Enhancement, cost 7)*

**Printed:** "Target your ambassador. During a vote, you may alter one 'abstain' vote cast by an ambassador besides the Vorlons (whether actively played or not) to a 'yes' or 'no'. Apply any amount of influence when you do this. Any player may apply 1 more influence than you applied to return the vote to 'abstain'."

```json
{
  "cardId": "enh_backroom_dealing",
  "kind": "ONGOING",
  "window": "VOTE",
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["CHARACTER"], "ambassadorOnly": true },
  "operations": [
    { "primitive": "VOTE_ALTER", "params": {
        "fromVote": "ABSTAIN",
        "toVote": ["YES", "NO"],
        "excludedAmbassadors": ["VORLON"],
        "cost": { "primitive": "APPLY_INFLUENCE", "amount": "ANY" },
        "counter": { "anyPlayerMay": true, "applyInfluence": "AMOUNT_PLUS_1", "revertsTo": "ABSTAIN" }
      } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:V/votes", "RB:IV/enhancement-cards"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 17. Energy Mines *(Narn Fleet Enhancement, cost 6)*

**Printed:** "All fleets attacking or being attacked by the target fleet suffer 1 point of damage before the attack is resolved."

```json
{
  "cardId": "enh_energy_mines",
  "kind": "ONGOING",
  "window": "COMBAT",
  "target": { "scope": "CARD", "controllerRelation": "ANY", "cardTypes": ["FLEET"], "race": "NARN" },
  "operations": [
    { "primitive": "DEAL_PRE_COMBAT_DAMAGE", "params": {
        "amount": 1,
        "targetFilter": { "scope": "CARD", "cardTypes": ["FLEET"], "relationToTarget": ["ATTACKER", "DEFENDER"] }
      } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:III/fleets", "RB:IV/enhancement-cards"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 18. Exploitation *(Location Enhancement, cost 8)*

**Printed:** "Target another race's location that you control. Treat the target location as if you had originally sponsored it (you gain all benefits of the location's effect text)."

```json
{
  "cardId": "enh_exploitation",
  "kind": "ONGOING",
  "window": "ANY",
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["LOCATION"], "condition": "ORIGINAL_SPONSOR_RACE_NOT_YOURS" },
  "operations": [
    { "primitive": "GRANT_SPONSORSHIP_BENEFITS", "params": { "to": "CONTROLLER" } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards", "RB:IV/locations"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 19. Mass Drivers *(Fleet Enhancement, cost 5)*

**Printed:** "The target fleet gains +10 Military while supporting a conflict targeting a location or while attacking a location. Each time this bonus is applied, all other players' tensions toward the controller of the fleet increase by 1, and Babylon 5 loses 1 influence."

```json
{
  "cardId": "enh_mass_drivers",
  "kind": "ONGOING",
  "window": "CONFLICT",
  "target": { "scope": "CARD", "controllerRelation": "ANY", "cardTypes": ["FLEET"] },
  "conditions": [ { "type": "CONFLICT_TARGETS_LOCATION" } ],
  "operations": [
    { "primitive": "STAT_MODIFY", "params": { "stat": "MILITARY", "amount": 10 } },
    { "primitive": "TENSION_CHANGE_ALL_OTHERS", "params": { "toward": "CONTROLLER_OF_FLEET", "amount": 1 } },
    { "primitive": "INFLUENCE_CHANGE", "params": { "scope": "BABYLON5", "amount": -1 } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:II/tension", "RB:I/influence", "RB:IV/enhancement-cards", "RB:V/military-conflicts"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 20. Pulling Strings *(Character Enhancement, cost 4)*

**Printed:** "If target character does not have a Destiny Mark, discard this enhancement. As an action, the character's controller may rotate this enhancement and apply 2 influence to give the target character +2 Diplomacy for the rest of the turn."

```json
{
  "cardId": "enh_pulling_strings",
  "kind": "ONGOING",
  "window": "ANY",
  "conditions": [ { "type": "MARK_COUNT_AT_LEAST", "markType": "DESTINY", "amount": 1, "invert": true } ],
  "operations": [ { "primitive": "DISCARD_SOURCE" } ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "provenance": { "ruleIds": ["RB:VI/marks", "RB:IV/enhancement-cards"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

```json
{
  "cardId": "enh_pulling_strings",
  "kind": "TRIGGERED",
  "window": "ACTION",
  "trigger": "ROTATE_CARD",
  "requirements": [ { "type": "APPLY_INFLUENCE", "amount": 2 } ],
  "target": { "scope": "CARD", "controllerRelation": "ANY", "cardTypes": ["CHARACTER"] },
  "operations": [
    { "primitive": "STAT_MODIFY", "params": { "stat": "DIPLOMACY", "amount": 2 } }
  ],
  "duration": "END_OF_TURN",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:IV/enhancement-cards"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 21. Security Training *(Character Enhancement, cost 4)*

**Printed:** "Target a character you control, and choose a character for him to protect. If ready and not neutralized, target character takes damage in place of the protected character when the protected character is attacked during an Intrigue conflict."

```json
{
  "cardId": "enh_security_training",
  "kind": "ONGOING",
  "window": "CONFLICT",
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["CHARACTER"] },
  "params": { "protectedCharacter": { "scope": "CARD", "controllerRelation": "ANY", "cardTypes": ["CHARACTER"] } },
  "conditions": [
    { "type": "CONFLICT_TYPE_IS", "value": "INTRIGUE" },
    { "type": "TARGET_IS_READY_AND_NOT_NEUTRALIZED" }
  ],
  "operations": [
    { "primitive": "REDIRECT_DAMAGE", "params": {
        "from": "PROTECTED_CHARACTER",
        "to": "TARGET_CHARACTER"
      } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:V/intrigue-conflicts", "RB:IV/enhancement-cards"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## 22. Stealth Technology *(Minbari Fleet Enhancement, cost 9)*

**Printed:** "Target fleet suffers only half damage (rounded up) during all attacks as long as your faction has no Doom Marks."

```json
{
  "cardId": "enh_stealth_technology",
  "kind": "ONGOING",
  "window": "COMBAT",
  "target": { "scope": "CARD", "controllerRelation": "SELF", "cardTypes": ["FLEET"], "race": "MINBARI" },
  "conditions": [ { "type": "MARK_COUNT_AT_LEAST", "markType": "DOOM", "amount": 0, "invert": true } ],
  "operations": [
    { "primitive": "HALVE_DAMAGE_TAKEN", "params": { "rounding": "UP" } }
  ],
  "duration": "WHILE_SOURCE_IN_PLAY",
  "stacking": "ADDITIVE",
  "provenance": { "ruleIds": ["RB:III/fleets", "RB:VI/marks", "RB:IV/enhancement-cards"], "textSha256": "<tbd>", "printingScope": "SINGLE_PRINTING" }
}
```

---

## Notes on the 22 Entries

| Card | Entries | Notes |
|---|---|---|
| Upgraded Defenses | 1 | ONE_SHOT INFLUENCE_GAIN to BABYLON5 scope (V1) |
| The Eye | 1 (2 ops) | INFLUENCE_RATING_MODIFY (V2) + MARK_PROVIDE (V4) |
| Book of G'Quan | 1 (3 ops) | STAT_MODIFY ×2 + MARK_PROVIDE |
| Triluminary | 1 (4 ops) | Replaces v0's 2 entries; adds TENSION_CAP (V5), MARK_PROVIDE ×2 |
| Covert Allies | 1 | STAT_MODIFY_DERIVED (V8) with excludeSources |
| Power Posturing | 1 | STAT_MODIFY_DERIVED (V8) with excludeSources |
| Psi Bodyguard | 1 | ABILITY_AS (V9) with optional:true |
| Latent Telepath | 1 | SET_STAT + PSI_AT_MOST (V11) + negative target filters (V10) |
| Working Relationship | 1 | COST_MODIFIER with appliesToRace + playLimitByRace (V12) |
| Shunned | 1 | BABYLON5_VOTE (V14) + STAT_REDUCE (V13) |
| Crystal Cities | 1 | TRIGGERED ROTATE_CARD + CONVERT_INFLUENCE_TO_SUPPORT extended (V20) |
| Fleet Support Base | 1 | TRIGGERED ROTATE_CARD + HEAL (existing) |
| Luxuries of Homeworld | 1 | GRANT_INNER_CIRCLE_TAG (new) |
| Armed Resistance | 1 | UNREST_CHANGE (V15), GRANT_EXTRA_CONFLICT (V16), RECONQUER_LOCATION (V17), DISCARD_SOURCE (V18), onConflictWinBy trigger (V19) |
| Assault Troops | 1 | CONVERT_INFLUENCE_TO_SUPPORT extended (V20) |
| Backroom Dealing | 1 | VOTE_ALTER (V21) |
| Energy Mines | 1 | DEAL_PRE_COMBAT_DAMAGE (V22) |
| Exploitation | 1 | GRANT_SPONSORSHIP_BENEFITS (V23) |
| Mass Drivers | 1 | TENSION_CHANGE_ALL_OTHERS (V24), CONFLICT_TARGETS_LOCATION (V26) |
| Pulling Strings | 2 | MARK_COUNT_AT_LEAST.invert (V27), END_OF_TURN (V28) |
| Security Training | 1 | REDIRECT_DAMAGE (V29), CONFLICT_TYPE_IS (V30), TARGET_IS_READY_AND_NOT_NEUTRALIZED (V31), dual-target params |
| Stealth Technology | 1 | HALVE_DAMAGE_TAKEN (V32), MARK_COUNT_AT_LEAST.invert (V27) |

**Total entries:** 23 (Pulling Strings has 2).  
**Total new vocabulary items:** 32 (V1–V32, some extending existing primitives).