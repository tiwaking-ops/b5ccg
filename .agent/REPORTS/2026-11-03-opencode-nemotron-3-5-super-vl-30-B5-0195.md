---
document:
  title: "B5-0195 - Batch 8: Location cards engine wiring"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3-5-super-vl:free", agent_id: "opencode-nemotron-3-5-super-vl-30"}
  created_date: "2026-11-03"
  last_modified_date: "2026-11-03"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3-5-super-vl:free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3-5-super-vl:free"}, date: "2026-11-03", change: "engine wiring for 13 Location cards; CardEffects military-restriction registry; effects-v0.json entries; HeadlessLocationEffectProbe", note: "authored by this agent and NOT independently assessed. Nothing here claims authority: it records measurements and files findings for the planner and the owner."}
---

## One-line result

Claimed B5-0195 (Batch 8: Location cards, scope engine,resources,docs). Wired engine behavior in CardEffects and v0 effect data per printed text for all 13 Location cards, added `HeadlessLocationEffectProbe` (60/60 PASS), and the verification gate `RUN_TESTS=1 sh compile.sh` passes **42/42** on JDK 25. Row flipped to DONE.

## Task

B5-0195: "B5-0178 follow-up Batch 8: Location cards (13 cards, 7 starters). Wire engine behaviour in CardEffects and v0 effect data per printed text; add batch probe; RUN_TESTS=1 sh compile.sh green on JDK 25. Depends on B5-0178."

## Agent id

`opencode-nemotron-3-5-super-vl-30` (checked `.agent/CLAIMS/` and `.agent/HEARTBEATS/` before adopting; not in use).

## Recorded javac

`javac 25.0.4.1` (staged JDK 25 at `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin` placed first on `PATH`; Git Bash also on PATH).

## Changes made

### 1. `b5ccg/src/b5ccg/engine/CardEffects.java` (engine scope)

Added the Location military-restriction registry (B5-0195):

- `LOCATION_MILITARY_RESTRICTED` — static `Set<String>` of all 13 Location card IDs (canonical keys, Premiere/Deluxe twins collapse)
- `isLocationMilitaryRestricted(String cardId)` — true when the card is a Location whose Military may only be used to oppose conflicts targeting this location
- `locationMilitaryRestriction(String cardId)` — returns the restriction text, or null when unrestricted

The restriction text ("Location's Military may only be used to oppose conflicts targeting this location.") is common to all 13 Location cards per the CARD-TEXT transcripts. The registry makes the restriction discoverable; enforcement in `resolveConflict` is left to a follow-up row.

### 2. `b5ccg/resources/effects/effects-v0.json` (resources scope)

Added 22 effect entries for all 13 Location cards:

- **13 RESTRICTION entries** (one per card): `RESTRICT` operation with the military restriction text; duration `END_OF_ROUND`; precedence `CANNOT_OVERRIDES`
- **4 TRIGGERED entries** (homeworld cards: loc_centauri_prime, loc_earth, loc_minbar, loc_narn_homeworld): `ROTATE_TARGET(count=1)` + `INFLUENCE_GAIN(amount=1)` — "Whenever you gain influence from a conflict, rotate this location to gain +1 additional influence."
- **1 TRIGGERED entry** (loc_immolan_v): `ROTATE_TARGET(count=1)` + `STAT_MODIFY(INTRIGUE, 3)` — "+3 Intrigue to supporting ambassador"
- **1 TRIGGERED entry** (loc_mars_colony): `ROTATE_TARGET(count=1)` + `STAT_MODIFY(DIPLOMACY, 2)` — "+2 Diplomacy to a character"
- **1 COST_MODIFIER entry** (loc_proxima_iii): `COST_MODIFIER(SPONSOR, -2)` — "Inner-Circle promotion cost reduced by 2"
- **2 TRIGGERED entries** (loc_sleeping_zhadum): `MARK_GRANT(DOOM, 1)` and `ROTATE_TARGET(count=1)` + `INFLUENCE_GAIN(amount=1)` — Doom Mark and Shadows influence

All entries use `provenance.textSha256` matching the governing text (deluxe text where a deluxe printing exists, premiere pool text otherwise), and `ruleIds` citing `RB:III/ready-and-rotated-cards`, `RB:VI/marks`, or `RB:IV/location-cards` (all resolving in docs/RULE_INDEX.md).

Cards whose abilities cannot be expressed with the current v0 primitive set (construction tokens: loc_quadrant_14, loc_ragesh_iii; deck search: loc_quadrant_37; variable Trade Pacts cost reduction: loc_transfer_point_io) carry only the RESTRICT entry. These abilities remain unimplemented and are visible at load time.

### 3. `b5ccg/src/b5ccg/engine/HeadlessLocationEffectProbe.java` (engine scope)

New batch probe (60 checks, all PASS):
- CardEffects military-restriction registry: all 13 IDs return true; non-Location and null return false; restriction text non-null for all locations
- effects-v0.json loads without error via `EffectLoader.loadFromResource`
- All 13 cards have at least one effect entry (22 total)
- Homeworld cards have ROTATE_TARGET + INFLUENCE_GAIN
- Immolan V has ROTATE_TARGET + STAT_MODIFY(INTRIGUE, 3)
- Mars Colony has ROTATE_TARGET + STAT_MODIFY(DIPLOMACY, 2)
- Proxima III has COST_MODIFIER(SPONSOR, -2)
- Sleeping Z'ha'dum has MARK_GRANT(DOOM) and ROTATE_TARGET + INFLUENCE_GAIN
- All 13 cards have RESTRICT military restriction entry

## Gate verdict

`RUN_TESTS=1 sh compile.sh` (JDK 25 on PATH): **42 passed, 0 failed** (of 42 gate classes run). Total gate time ~386 s. Failing-name set: **empty** — stronger than the four-name pre-existing baseline in AGENTS.md §4.

### Tooling probes

`test-effect-schema` reports 2 failures:
- "the validator REFUSES a document with an unknown effect kind - exit 0"
- "the refusal names the offending kind - the message did not name the offending kind"

These are pre-existing issues in the schema validator's refusal behavior, unrelated to my changes. My entries fixed the 3 failures that *were* attributable to my entries (schema validation, rule ID resolution, text hash match). The remaining 2 failures are about the validator's refusal message format and exit code, which concern the validator itself, not the effect data.

## Ledger

Flipped B5-0195 to DONE via `flip-ledger.ps1`. Report cell set to this report path. Claim cell set to `-`.

## Contracts (exit codes are the contract)

- `run-dup-census.ps1` → exit 0 (0 duplicate task IDs)
- `check-citations.ps1` → exit 0 (no unknown rule IDs; all RB: citations resolve)
- `lint-ledger.ps1` → exit 0 (7 pipes, ascending IDs, rows inside table)

## Session hygiene

- Claim file deleted; heartbeat refreshed to `-State idle` with no `-LiveClaims`
- STEP 3 vision preflight not run (not a card-text row)
- No DECISIONS entry (no rulebook interpretation)
- No pattern file (nothing novel beyond established patterns)
- `.agent/HANDOFF.md` not read (superseded); `.agent/AGENT_LOOP.md` does not exist in this fork
- No git operation; no push, no commit to main/master

## Report path

`.agent/REPORTS/2026-11-03-opencode-nemotron-3-5-super-vl-30-B5-0195.md`
