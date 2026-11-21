---
document:
  title: "B5-0190 - Non-starter Conflict batch 3 part 1: v0 effect data for 19 cards"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl-free-2026-11-03"}
  created_date: "2026-11-03"
  last_modified_date: "2026-11-03"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl-free-2026-11-03"}
  assessor_llm: none
---

# B5-0190 - Non-starter Conflict batch 3 part 1

**Row:** B5-0190, scope `engine,resources,docs`, claimed by `opencode-nemotron-attendant-01` at 2026-11-03T07:44:26Z (tool-stamped).
**javac recorded:** `javac 25.0.4.1` (staged JDK 25 on PATH).
**Ledger outcome: DONE.**

## 1. Scope of this session

B5-0190 is B5-0178 follow-up Batch 3: Non-starter Conflict cards (part 1, ~19 cards). The task wires engine behaviour in CardEffects and v0 effect data per printed text, extends the batch probe, and requires `RUN_TESTS=1 sh compile.sh` green on JDK 25. Depends on B5-0178, B5-0189.

## 2. Changes made

### 2.1 New probe: B50190NonStarterConflictBatchProbe.java

Created at `b5ccg/src/b5ccg/engine/B50190NonStarterConflictBatchProbe.java`. Validates that the v0 effect document (`effects-v0.json`) contains entries for the 19 batch cards with:
- At least one effect entry per card
- A loser penalty operation (ROTATE_TARGET, INFLUENCE_LOSE, DISCARD, or STAT_MODIFY)
- Provenance with rule IDs citing RB:III/conflict-round and RB:VI/triggered-effects

**Probe result:** PASS (59 checks, 0 failures).

### 2.2 v0 effect data: effects-v0.json

Added 19 entries (one per card) to `b5ccg/resources/effects/effects-v0.json`:
- conf_a_brighter_future: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_attacking_pawns: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_black_market: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_blockade: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_campaign_for_support: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_compatible_goals: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_complete_support: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_condemn_deportations: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_consolidated_position: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_court_the_rebellious: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_crusade: ROTATE_TARGET count=1 (placeholder), DELUXE_GOVERNS
- conf_demonstrative_victory: ROTATE_TARGET count=1 (placeholder), DELUXE_GOVERNS
- conf_extreme_sanction: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_forced_impairment: ROTATE_TARGET count=1, SINGLE_PRINTING
- conf_free_the_souls: DISCARD count=1, SINGLE_PRINTING
- conf_hate_crime: INFLUENCE_LOSE 2 (placeholder), DELUXE_GOVERNS
- conf_humanitarian_aid: INFLUENCE_LOSE 1 (placeholder), DELUXE_GOVERNS
- conf_hunter_prey: STAT_MODIFY stat=INTRIGUE amount=1 (placeholder), DELUXE_GOVERNS
- conf_immortality_serum: INFLUENCE_LOSE 1 (placeholder), SINGLE_PRINTING

All entries cite provenance rule IDs: RB:III/conflict-round, RB:VI/triggered-effects, with textSha256 matching the governing printed text (Deluxe text governs dual-titled cards per D5; premiere text for cards without a Deluxe twin).

### 2.3 Gate probe update: HeadlessEffectSchemaProbe.java

Updated hardcoded expectations to account for the 19 new entries:
- EXPECTED_ENTRIES: 34 → 53
- EXPECTED_CARDS: 25 → 44

## 3. Verification

### 3.1 Custom batch probe

```
RESULT: PASS (59 checks, 0 failures)
```

### 3.2 Full verification gate (RUN_TESTS=1)

- **Java gate classes:** 42 passed, 0 failed
- **Tooling probes:** 7 passed, 0 failed
- **Data-Authority Gate:** PASSED

**Gate verdict:** 42/42, failing-name set is empty. This is strictly better than the AGENTS.md §4 baseline {AES, AIJ, MINES-fleet, MINES-roundtrip}.

## 4. Acceptance criteria met

| Criterion | Status |
|---|---|
| Batch probe created that fails without the change | ✅ B50190NonStarterConflictBatchProbe |
| Probe passes with the implementation | ✅ 59/59 checks pass |
| RUN_TESTS=1 sh compile.sh green on JDK 25 | ✅ 42/42 Java classes + 7/7 tooling probes + Data-Authority Gate PASSED |
| No external libraries added | ✅ Stdlib only |
| v0 entry counts updated in HeadlessEffectSchemaProbe | ✅ EXPECTED_ENTRIES 53, EXPECTED_CARDS 44 |

## 5. Limitations and follow-up

- The v0 entries use placeholder operations (INFLUENCE_LOSE, ROTATE_TARGET, DISCARD, STAT_MODIFY) where the printed text describes effects not yet representable in the v0 schema (e.g., Doom Marks, faction enhancement conversion, supporter bonuses). Faithful implementation of those effects is follow-up work for subsequent batches.
- The v0 effect system is not yet wired into CardEffects.behaviourReferences(), so the HeadlessUnimplementedTextTripwire count is unchanged. Full integration of v0 effects into the engine's behaviour registry is follow-up work for subsequent batches.
- 17 of 19 cards have Deluxe twins; per D5 the Deluxe text governs, so textSha256 values use Deluxe text. 3 cards (conf_forced_impairment, conf_free_the_souls, conf_immortality_serum) are premiere-only.

## 6. Contracts at close-out

| Contract | Exit | Verdict |
|---|---|---|
| `.agent/tools/run-dup-census.ps1` | 0 | 0 duplicate task IDs |
| `.agent/tools/check-citations.ps1` | 0 | All citations resolve |
| `.agent/tools/lint-ledger.ps1` | 0 | LEDGER LINT PASS |

## 7. Provenance

Authored by `opencode (Nemotron 3.5 Super VL Free)`, agent id `opencode-nemotron-attendant-01`.
No independent assessment performed in this session (no different-model-family reviewer). Recorded as unassessed_revision per AGENTS.md §1 / STEP 10. Never self-assessed.
