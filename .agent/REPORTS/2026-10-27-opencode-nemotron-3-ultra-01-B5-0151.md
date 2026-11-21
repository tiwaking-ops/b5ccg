---
document:
  title: "B5-0151 - Audit all CONFLICT cards' influenceReward against printed rules text"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3 Ultra Free)", version: "nvidia/nemotron-3-ultra-550b-a55b:free"}
  created_date: "2026-10-27"
  last_modified_date: "2026-10-27"
  last_modified_by_llm: {name: "opencode (Nemotron 3 Ultra Free)", version: "nvidia/nemotron-3-ultra-550b-a55b:free"}
  assessor_llm: none
---

# B5-0151 Audit Report: CONFLICT influenceReward Classification

**Date:** 2026-10-27
**Agent:** opencode-nemotron-3-ultra-01
**Basis:** Owner decisions from B5-0150 recorded in DECISIONS.md

## Classification Categories (per B5-0150)

- **FLAT**: Printed text states a flat winner influence reward (unconditional) → **keep value**
- **CONDITIONAL**: Printed text states a conditional influence gain (margin-dependent, "if successful") → **set IR=0, flag for effect schema**
- **NONE**: Printed text states no winner influence reward → **set IR=0** (or remove field per B5-0107 schema change)
- **DELUXE_FLAT**: Deluxe annotation states a flat winner reward not in premiere → **set deluxe IR to that value**

## Summary

- Premiere cards audited: 59
  - FLAT: 2
  - CONDITIONAL: 20
  - NONE: 37
  - MISSING_TRANSCRIPT: 0
- Deluxe DELUXE_FLAT overrides: 1

## Discrepancy Report

| CID | Title | Prem IR | Prem Class | Prem Action | Deluxe IR | Deluxe Class | Deluxe Action |
|-----|-------|---------|------------|-------------|-----------|--------------|---------------|
| conf_a_brighter_future | A Brighter Future | 3 | FLAT | Keep IR=3 | 3 | FLAT | Keep IR=3 |
| conf_affirmation_of_peace | Affirmation of Peace | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema | — | CONDITIONAL | Set IR=0 (was None), flag for effect schema |
| conf_affirmation_of_power | Affirmation of Power | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema |
| conf_alliance | Alliance | 1 | CONDITIONAL | Set IR=0 (was 1), flag for effect schema | 1 | CONDITIONAL | Set IR=0 (was 1), flag for effect schema |
| conf_attacking_pawns | Attacking Pawns | 1 | CONDITIONAL | Set IR=0 (was 1), flag for effect schema | 1 | CONDITIONAL | Set IR=0 (was 1), flag for effect schema |
| conf_bio_weapon_discovery | Bio-Weapon Discovery | 3 | CONDITIONAL | Set IR=0 (was 3), flag for effect schema | 3 | CONDITIONAL | Set IR=0 (was 3), flag for effect schema |
| conf_black_market | Black Market | 2 | NONE | Set IR=0 (was 2) | 2 | DELUXE_FLAT | Set IR=3 (was 2) |
| conf_blockade | Blockade | 3 | CONDITIONAL | Set IR=0 (was 3), flag for effect schema | 3 | CONDITIONAL | Set IR=0 (was 3), flag for effect schema |
| conf_border_raid | Border Raid | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema |
| conf_campaign_for_support | Campaign for Support | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_compatible_goals | Compatible Goals | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_complete_support | Complete Support | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_condemn_deportations | Condemn Deportations | 1 | NONE | Set IR=0 (was 1) | 1 | NONE | Set IR=0 (was 1) |
| conf_consolidated_position | Consolidated Position | 3 | NONE | Set IR=0 (was 3) | 3 | NONE | Set IR=0 (was 3) |
| conf_court_the_rebellious | Court the Rebellious | 1 | NONE | Set IR=0 (was 1) | 1 | NONE | Set IR=0 (was 1) |
| conf_crusade | Crusade | 3 | CONDITIONAL | Set IR=0 (was 3), flag for effect schema | 3 | CONDITIONAL | Set IR=0 (was 3), flag for effect schema |
| conf_demonstrative_victory | Demonstrative Victory | 3 | NONE | Set IR=0 (was 3) | 3 | NONE | Set IR=0 (was 3) |
| conf_dishonor | Dishonor | 1 | NONE | Set IR=0 (was 1) | — | NONE | Set IR=0 (was None) |
| conf_establish_base | Establish Base | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_euphrates_treaty | Euphrates Treaty | 2 | NONE | Set IR=0 (was 2) | — | NONE | Set IR=0 (was None) |
| conf_extreme_sanction | Extreme Sanction | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_forced_impairment | Forced Impairment | 2 | NONE | Set IR=0 (was 2) | — | NONE | Set IR=0 (was None) |
| conf_free_the_souls | Free the Souls | 3 | CONDITIONAL | Set IR=0 (was 3), flag for effect schema | — | CONDITIONAL | Set IR=0 (was None), flag for effect schema |
| conf_gunboat_diplomacy | Gunboat Diplomacy | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema |
| conf_hate_crime | Hate Crime | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema |
| conf_humanitarian_aid | Humanitarian Aid | 1 | CONDITIONAL | Set IR=0 (was 1), flag for effect schema | 1 | CONDITIONAL | Set IR=0 (was 1), flag for effect schema |
| conf_hunter_prey | Hunter, Prey | 1 | NONE | Set IR=0 (was 1) | 1 | NONE | Set IR=0 (was 1) |
| conf_immortality_serum | Immortality Serum | 4 | FLAT | Keep IR=4 | — | FLAT | Keep IR=None |
| conf_kidnapping | Kidnapping | 2 | NONE | Set IR=0 (was 2) | — | NONE | Set IR=0 (was None) |
| conf_limited_strike | Limited Strike | 1 | NONE | Set IR=0 (was 1) | — | NONE | Set IR=0 (was None) |
| conf_loss_of_support | Loss of Support | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_muddy_the_waters | Muddy the Waters | 1 | NONE | Set IR=0 (was 1) | 1 | NONE | Set IR=0 (was 1) |
| conf_nakalen_feeder | Na'Ka'Leen Feeder | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_neutrality_treaty | Neutrality Treaty | 1 | NONE | Set IR=0 (was 1) | 1 | NONE | Set IR=0 (was 1) |
| conf_non_aggression_pact | Non-Aggression Pact | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema |
| conf_non_aligned_support | Non-Aligned Support | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_parliament_of_dreams | Parliament of Dreams | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema |
| conf_peacekeeping | Peacekeeping | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_precision_strike | Precision Strike | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema |
| conf_psi_attack | Psi Attack | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_psi_interrogation | Psi Interrogation | 1 | NONE | Set IR=0 (was 1) | 1 | NONE | Set IR=0 (was 1) |
| conf_purge_the_disloyal | Purge the Disloyal | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_raid_shipping | Raid Shipping | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_rally_the_people | Rally the People | 3 | CONDITIONAL | Set IR=0 (was 3), flag for effect schema | 3 | CONDITIONAL | Set IR=0 (was 3), flag for effect schema |
| conf_saber_rattling | Saber Rattling | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema |
| conf_sabotage | Sabotage | 0 | NONE | Set IR=0 (was 0) | 0 | NONE | Set IR=0 (was 0) |
| conf_shadow_assault | Shadow Assault | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_sleeper_personality | Sleeper Personality | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_sponsor_rebels | Sponsor Rebels | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_stop_hostilities | Stop Hostilities | 1 | NONE | Set IR=0 (was 1) | 1 | NONE | Set IR=0 (was 1) |
| conf_supplement_security | Supplement Security | 2 | NONE | Set IR=0 (was 2) | — | NONE | Set IR=0 (was None) |
| conf_technological_espionage | Technological Espionage | 1 | CONDITIONAL | Set IR=0 (was 1), flag for effect schema | 1 | CONDITIONAL | Set IR=0 (was 1), flag for effect schema |
| conf_telepathic_scan | Telepathic Scan | 1 | NONE | Set IR=0 (was 1) | 1 | NONE | Set IR=0 (was 1) |
| conf_temptations | Temptations | 1 | CONDITIONAL | Set IR=0 (was 1), flag for effect schema | 1 | CONDITIONAL | Set IR=0 (was 1), flag for effect schema |
| conf_terrorist_bombings | Terrorist Bombings | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_test_their_mettle | Test Their Mettle | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema | 2 | CONDITIONAL | Set IR=0 (was 2), flag for effect schema |
| conf_the_great_machine | The Great Machine | 4 | NONE | Set IR=0 (was 4) | — | NONE | Set IR=0 (was None) |
| conf_trade_pact | Trade Pact | 2 | NONE | Set IR=0 (was 2) | 2 | NONE | Set IR=0 (was 2) |
| conf_witness_protection | Witness Protection | 3 | NONE | Set IR=0 (was 3) | 3 | NONE | Set IR=0 (was 3) |

## Cards Requiring Effect Schema Updates (CONDITIONAL)

The following cards have conditional influence rewards that must be implemented
in the effect schema (B5-0107) via `EffectTriggerType.WIN_BY_MARGIN` +
`EffectPrimitiveType.GRANT_INFLUENCE`, not via the flat `influenceReward` field:

- **conf_affirmation_of_peace** (Affirmation of Peace): conditional reward in printed text
- **conf_affirmation_of_power** (Affirmation of Power): conditional reward in printed text
- **conf_alliance** (Alliance): conditional reward in printed text
- **conf_attacking_pawns** (Attacking Pawns): conditional reward in printed text
- **conf_bio_weapon_discovery** (Bio-Weapon Discovery): conditional reward in printed text
- **conf_blockade** (Blockade): conditional reward in printed text
- **conf_border_raid** (Border Raid): conditional reward in printed text
- **conf_crusade** (Crusade): conditional reward in printed text
- **conf_free_the_souls** (Free the Souls): conditional reward in printed text
- **conf_gunboat_diplomacy** (Gunboat Diplomacy): conditional reward in printed text
- **conf_hate_crime** (Hate Crime): conditional reward in printed text
- **conf_humanitarian_aid** (Humanitarian Aid): conditional reward in printed text
- **conf_non_aggression_pact** (Non-Aggression Pact): conditional reward in printed text
- **conf_parliament_of_dreams** (Parliament of Dreams): conditional reward in printed text
- **conf_precision_strike** (Precision Strike): conditional reward in printed text
- **conf_rally_the_people** (Rally the People): conditional reward in printed text
- **conf_saber_rattling** (Saber Rattling): conditional reward in printed text
- **conf_technological_espionage** (Technological Espionage): conditional reward in printed text
- **conf_temptations** (Temptations): conditional reward in printed text
- **conf_test_their_mettle** (Test Their Mettle): conditional reward in printed text

## DELUXE_FLAT Overrides

The following deluxe cards have annotations specifying a flat winner reward
not present in the premiere printing. Per B5-0150 Q4 decision, these get
the annotated value in their `influenceReward` field:

- **conf_black_market** (Deluxe): annotation states "winner may instead gain 3 Influence" → set deluxe IR=3

## Rule IDs Cited

- `RB:III/conflict-round` (conflict outcome clauses printed on card, lines 366–375)
- `RB:IV/conflict-cards` (conflict card details, lines 548–585)
- `RB:VI/legal-targets` (legal targets for conflicts, lines 827–833)
- `RB:VI/errata` (deluxe-governs rule D5, lines 1066–1089)

## Notes

1. This audit does **not** modify any pool files. The rewrite is a separate gated row.
2. Cards classified as CONDITIONAL require effect schema work in B5-0107.
3. Cards classified as NONE should have `influenceReward` set to 0 (or field removed per B5-0107 schema change).
4. Deluxe cards without a premiere counterpart (or vice versa) are handled per their actual printed text.
5. `conf_sabotage` already has IR=0 correctly (no winner reward in printed text).
6. `conf_trapact` appears in deluxe.json but has no transcript — data artifact, flagged for review.