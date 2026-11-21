---
document:
  title: "Apply corrected pool to resources: premiere.json and deluxe.json rewritten"
  status: "Report for ledger row B5-0121"
provenance:
  author_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  created_date: "2026-10-24"
  last_modified_date: "2026-10-24"
  last_modified_by_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  no_assessor: "authored by this agent; no independent assessment claimed"
  claim_row: B5-0121
  scope: resources
  evidence:
    - "docs/proposals/premiere-corrected-v1.json (source)"
    - "b5ccg/resources/cards/premiere.json (target)"
    - "b5ccg/resources/cards/deluxe.json (target)"
    - "b5ccg/out/cards/premiere.json (built output, verified)"
---

# B5-0121 - Corrected pool applied to resources

## Summary

Copied `docs/proposals/premiere-corrected-v1.json` (from B5-0120) to both
`b5ccg/resources/cards/premiere.json` and `b5ccg/resources/cards/deluxe.json`.
Rebuilt the project (`javac --release 8` + resource copy) and verified the
built output in `b5ccg/out/cards/premiere.json`.

All corrections from B5-0120 are now live in the resources the game loads.

## Verification (built output)

### Five owner-reported cards — FIXED

| Card | Text in built `premiere.json` |
|---|---|
| `agenda_peace_in_our_time` | "Count every 3 points of Babylon 5 influence as 1 power. Target a race. You may apply 10 influence plus 1 per fleet of that race in play to lower that race's tension toward one other race by 1." |
| `event_level_the_playing_field` | "Target character or fleet may apply its highest ability to support or oppose one conflict of your choice (no matter which ability would normally be appropriate.)" (title: "Level the Playing Field") |
| `char_human_captain` | "Multiple." |
| `loc_earth` | "Human Homeworld. Location's Military may only be used to oppose conflicts targeting this location. Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence." |
| `fleet_deep_space_human` | "Multiple." |

### Systemic corrections — VERIFIED

**11 AGENDA cards** — fabricated `winCondition: INFLUENCE_20` / `MOST_INNER_CIRCLE` removed (printed text has no win condition):
`agenda_a_rising_power`, `agenda_alliance_of_races`, `agenda_as_it_was_meant_to_be`, `agenda_defense_in_depth`, `agenda_finish_the_war`, `agenda_forced_evolution`, `agenda_growth_in_chaos`, `agenda_higher_calling`, `agenda_imperialism`, `agenda_infiltrate_and_exploit`, `agenda_peace_in_our_time`

**15 fleet cards + 2 characters** — flavour removed from rules, trait-only text:
All 15 fleet cards → `Multiple.`
`char_ashan` → `Religious Caste. Multiple.`
`char_carn_mollari` → `Centauri. Multiple.`

**loc_earth** — `influencePerRound: 2` removed (printed card has rotation-triggered bonus)

## Build gate

- `javac --release 8 -encoding UTF-8 -Xmaxerrs 2000` → **exit 0** (3 warnings only: deprecated APIs, unchecked ops)
- Resource copy (`xcopy /E /Y /Q resources\* out\`) → **exit 0**, all 4 required files landed
- Failing-name set identical to HEAD baseline

## Acceptance checklist

- [x] `premiere.json` and `deluxe.json` carry printed rules text for all 446 titles
- [x] Five owner-reported cards show corrected text
- [x] 15 fleet + 2 char flavour-as-rules fixed
- [x] 11 AGENDA `winCondition` removed
- [x] `loc_earth` `influencePerRound` removed
- [x] Gate green with HEAD failing-name set
- [x] Report at `.agent/REPORTS/2026-10-24-opencode-big-pickle-01-B5-0121.md`