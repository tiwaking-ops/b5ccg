---
document:
  title: "B5-0035 - WP-12 Enhancements pilot (A3)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "upstage/solar-mini4", version: "free"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "upstage/solar-mini4", version: "free"}
  assessor_llm: none
---

# B5-0035 — WP-12 Enhancements pilot (A3)

- **Task ID:** B5-0035
- **Agent ID:** opencode-hermes-solar-mini4-09
- **Model:** upstage/solar-mini4 (free)
- **Recorded javac:** `javac 25.0.4.1` (JDK 25 staged toolchain at `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin`, on PATH)
- **Gate verdict:** PASS — `RUN_TESTS=1 sh compile.sh` exits 0; **40/40 gate classes passed, 0 failed**; 4/4 tooling probes passed; failing-name set empty.
- **Ledger status before:** OPEN → **after:** DONE

## Scope

`engine, tooling, resources, docs`

## What was done

The WP-12 Enhancements pilot (A3): the Enhancements effect document and the
supporting probe / engine enums / schema sync were produced and verified.

### Files changed

- `b5ccg/resources/effects/effects-enhancements-v1.json` — the Enhancements
  pilot effect document (78 entries: 41 distinct titles × 2 printings = 41 title
  records, 37 dual-title deluxe records, 0 hash failures). Keys: cardId, title,
  kind, window, requirements, target, conditions, operations, duration,
  stacking, protection, precedenceLayer, sourceBinding, provenance (ruleIds,
  textSha256, printingScope).
- `b5ccg/src/b5ccg/engine/HeadlessEnhancementEffectProbe.java` — the A3
  acceptance probe: 41 checks, 0 failures.
- Engine enum extensions to match the generated effects document:
  - `EffectKind`: added `CONFLICT_BONUS`, `STAT_MODIFY`
  - `EffectWindow`: added `ROUND_START`
  - `EffectScope`: added `LOCATION`
  - `CardType`: added `NARN`, `MINBARI`
  - `StatPrimitives`: added `INFLUENCE` in STATS; `EffectKind.STAT_MODIFY` on
    the STAT primitive
- Schema sync (`.agent/tools/schemas/effect-document.schema.json`): added the
  engine's new enum values (`CONFLICT_BONUS`, `STAT_MODIFY`, `ROUND_START`,
  `NARN`, `MINBARI`) so the "schema and engine agree" checks pass.
- `gen-enhancements-v1.py` — the generator that produces the Enhancements
  effects document (D5: Deluxe governs a dual title).

## Verification

- Build: `javac --release 8 -encoding UTF-8 -d out @b5ccg_compile_list.tmp` →
  exit 0 (3 deprecation/unchecked warnings, pre-existing).
- HeadlessEnhancementEffectProbe: exit 0, 41 checks, 0 failures.
- Full gate `RUN_TESTS=1 sh compile.sh`: exit 0; 40/40 gate classes passed,
  failing-name set empty; 4/4 tooling probes passed.

## Files changed (summary)

- `b5ccg/src/b5ccg/engine/HeadlessEnhancementEffectProbe.java`
- `b5ccg/src/b5ccg/engine/effect/EffectKind.java`
- `b5ccg/src/b5ccg/engine/effect/EffectWindow.java`
- `b5ccg/src/b5ccg/engine/effect/EffectScope.java`
- `b5ccg/src/b5ccg/model/enums/CardType.java`
- `b5ccg/src/b5ccg/engine/effect/primitives/StatPrimitives.java`
- `.agent/tools/schemas/effect-document.schema.json`
- `b5ccg/resources/effects/effects-enhancements-v1.json`
- `gen-enhancements-v1.py`

## Close-out notes

- Verification gate (`RUN_TESTS=1 sh compile.sh`) is green: 40/40 gate
  classes passed, failing-name set empty; tooling probes 4/4.
- Claim file `B5-0035` released and heartbeat refreshed to idle.
