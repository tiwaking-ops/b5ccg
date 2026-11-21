# B5-0201 close-out report

**Task:** B5-0178 follow-up Batch 14: Fleet cards (7 cards)  
**Agent:** hermes-step-3-7-flash-free-01  
**Date:** 2026-11-04  
**Claim:** `.agent/CLAIMS/B5-0201.json` (active)  
**Scope:** engine, resources, docs

## What changed

- `b5ccg/resources/effects/effects-v0.json` — added 8 entries for 7 fleet cards:
  - `fleet_garrison_centauri` (1 entry)
  - `fleet_grey_council_fleet` (2 entries)
  - `fleet_homeworld_centauri` (1 entry)
  - `fleet_homeworld_human` (1 entry)
  - `fleet_homeworld_minbari` (1 entry)
  - `fleet_homeworld_narn` (1 entry)
  - `fleet_ipsha_battleglobe` (1 entry)
- `b5ccg/resources/cards/premiere.json` — updated `text` for 4 homeworld fleet cards to match the scan-verified printed text (`fleet_homeworld_centauri`, `fleet_homeworld_human`, `fleet_homeworld_minbari`, `fleet_homeworld_narn`).
- `b5ccg/src/b5ccg/engine/CardEffects.java` — added fleet restriction registries:
  - `isFleetParticipationRestricted` / `fleetParticipationRestriction`
  - `isFleetParticipationRestrictedAtWar` / `fleetParticipationRestrictionAtWar`
  - `isFleetInitiationRestricted` / `fleetInitiationRestriction`
- `b5ccg/src/b5ccg/engine/HeadlessEffectSchemaProbe.java` — bumped `EXPECTED_ENTRIES` to 203, `EXPECTED_CARDS` to 193.
- `b5ccg/src/b5ccg/engine/B50201FleetBatchProbe.java` — new batch probe (29 checks).
- `b5ccg/compile.sh` — wired `B50201FleetBatchProbe` into the gate list.

## Gate result

- `HeadlessEffectSchemaProbe` — PASS (59/59)
- `B50201FleetBatchProbe` — PASS (29/29)
- `RUN_TESTS=1 sh compile.sh` (JDK 25) — **43 passed, 0 failed** (of 43 gate classes run).

## Blockers / follow-up

- `RulesEngine.canPromote(Player, Card)` still refuses `FleetCard` at line 268, so *Grey Council Fleet*’s “promote to Inner Circle” is not enforceable in the engine yet.
- `RulesEngine.canJoinConflict` does not check fleet participation restrictions, so printed texts like “Can only participate in conflicts targeting you” are not enforced at the rules layer.
- No engine mechanism exists yet for *Ipsha Battleglobe*’s control-transfer behavior.
- Several printed abilities (ignore damage, cancel enhancements, conditional military bonuses) remain without a corresponding primitive or engine path.
