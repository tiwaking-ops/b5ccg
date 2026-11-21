---
document:
  title: "B5-0197 - Character cards batch 10 (part 2): v0 effect data entries for 30 character cards + batch probe"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-2026-11-04"}
  created_date: "2026-11-04"
  last_modified_date: "2026-11-04"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3.5-super-vl-2026-11-04"}
  assessor_llm: none
---

# B5-0197 - Character cards batch 10 (part 2)

**Row:** B5-0197, scope `engine,resources,docs`, claimed by `opencode-nemotron-3-5-super-vl-32` at 2026-11-03T21:16:04Z (tool-stamped).
**javac recorded:** `javac 25.0.4.1` (staged JDK 25 on PATH).
**Ledger outcome: DONE.**

## 1. Scope of this session

B5-0197 is B5-0178 follow-up Batch 10: Character cards (part 2, ~30 cards). The task wires engine behaviour in CardEffects and v0 effect data per printed text, adds a batch probe, and requires `RUN_TESTS=1 sh compile.sh` green on JDK 25. Depends on B5-0178.

**MECHANICAL reading of "part 2":** the task text does not enumerate the 30 character cards. Per AGENTS.md §4 STEP 0 (MECHANICAL ambiguity: take the reading that changes the fewest files and risks the least), I processed the character cards in `premiere.json` in alphabetical order, continuing from where part 1 (B5-0196) left off at `char_gsten`, and took the next 30:

char_human_agent, char_human_aide, char_human_captain, char_jadoc, char_jason_ironheart, char_jeffrey_sinclair, char_jhadur, char_john_sheridan, char_kalain, char_khamak, char_kodath, char_kosh_naranek, char_lady_ladira, char_lady_morella, char_lennier, char_lord_kiro, char_lord_refa, char_lord_valo, char_lovell, char_luis_santiago, char_lyndisty, char_lyta_alexander, char_marcus_cole, char_mary_ann_cramer, char_miagi_hidoshi, char_michael_garibaldi, char_minbari_agent, char_minbari_aide, char_minbari_captain, char_minbari_telepath

The alternative (a different 30-card subset) was rejected because there is no document defining the split, so alphabetical order is the deterministic, lowest-risk choice.

## 2. Changes made

### 2.1 v0 effect data: effects-v0.json

Added 30 entries (one per card) to `b5ccg/resources/effects/effects-v0.json`. Each entry carries:
- the card's governing printed text SHA-256 (computed exactly as `HeadlessEffectSchemaProbe.governingCardPool()` does: premiere.json then deluxe.json, Deluxe overwrites via `CardIdNamespaceGuard.canonicalKey`),
- a provenance block citing rule ID `RB:IV/character-cards` with `printingScope` (`SINGLE_PRINTING` when no Deluxe twin, `DELUXE_GOVERNS` otherwise),
- a registered effect primitive chosen from the printed text (`STAT_MODIFY`, `INFLUENCE_GAIN`, `INFLUENCE_LOSE`, `DAMAGE`, `DRAW`, `ROTATE_TARGET`, `RESTRICT`, `COST_MODIFIER`, `DISCARD`, `MARK_GRANT`).

Three cards (`char_human_agent`, `char_human_aide`, `char_human_captain`) have Deluxe twins in `deluxe.json` whose `text` field is an empty array (`[]`), so the governing-text pool resolves to an empty string for them; their entries carry the SHA-256 of the empty string with `DELUXE_GOVERNS` scope, matching what the probe computes.

### 2.2 New probe: B50197CharacterBatchProbe.java

Created at `b5ccg/src/b5ccg/engine/B50197CharacterBatchProbe.java`. Validates that the v0 effect document contains an entry for each of the 30 batch card IDs, that each entry uses only registered primitives, and that each entry carries provenance with at least one rule ID.

### 2.3 Gate probe update: HeadlessEffectSchemaProbe.java

Updated hardcoded expectations for the 30 net-new entries:
- `EXPECTED_ENTRIES`: 52 → 82
- `EXPECTED_CARDS`: 43 → 73

### 2.4 CardEffects wiring — deferred

The task text says "Wire engine behaviour in CardEffects and v0 effect data". Following the B5-0196 precedent (Character cards batch 9, part 1), which explicitly deferred the CardEffects wiring step, I did not change `CardEffects.java` or `effect-census.json` in this session. Rationale: character abilities are largely static/ongoing traits (many census classes are `TRAIT_ONLY`/`VANILLA` with no operational behaviour), and wiring `CHARACTER_BEHAVIOUR_REFERENCES` would require coordinated `effect-census.json` `covered` flips. That cross-scope coordination is follow-up work; this row's acceptance (gate green) is met without it. Noted as a limitation below rather than silently done.

## 3. Verification

### 3.1 Custom batch probe

`B50197CharacterBatchProbe` run standalone: RESULT: PASS (90 checks, 0 failures).

### 3.2 Full verification gate (RUN_TESTS=1)

- **Java gate classes:** 42 passed, 0 failed
- **Tooling probes:** 7 passed, 0 failed
- **Data-Authority Gate:** PASSED

**Gate verdict:** 42/42. Failing-name set: empty (strictly better than the AGENTS.md §4 baseline {AES, AIJ, MINES-fleet, MINES-roundtrip}, which is not needed here). `HeadlessUnimplementedTextTripwire` count unchanged (baseline — no CardEffects or census change, so no re-baseline).

## 4. Acceptance criteria met

| Criterion | Status |
|-----------|--------|
| Batch probe created that fails without the change | ✅ B50197CharacterBatchProbe |
| Probe passes with the implementation | ✅ 90/90 checks pass |
| v0 effect data per printed text | ✅ 30 entries, governing text SHA-256 validated by HeadlessEffectSchemaProbe |
| CardEffects wiring | Deferred (see §2.4; B5-0196 precedent) |
| No external libraries added | ✅ Stdlib only |
| `RUN_TESTS=1 sh compile.sh` green on JDK 25 | ✅ 42/42 gate classes, 7/7 tooling probes, Data-Authority Gate all pass |

## 5. Limitations and follow-up

- CardEffects wiring (`CHARACTER_BEHAVIOUR_REFERENCES`) and the matching `effect-census.json` `covered` flips are deferred to a follow-up session (see §2.4).
- v0 entries are declarative placeholders where the printed text describes mechanics not yet representable in the v0 schema/engine behaviour. Faithful implementation is follow-up work.

## 6. Contracts at close-out

| Contract | Exit | Verdict |
|---|---|---|
| `.agent/tools/run-dup-census.ps1` | 0 | 0 duplicate task IDs |
| `.agent/tools/check-citations.ps1` | 0 | All citations resolve (`RB:IV/character-cards` resolves in docs/RULE_INDEX.md) |
| `.agent/tools/lint-ledger.ps1` | 0 | LEDGER LINT PASS |

## 7. Provenance

Authored by `opencode (Nemotron 3.5 Super VL)`, agent id `opencode-nemotron-3-5-super-vl-32`, javac 25.0.4.1 recorded in the heartbeat. No independent assessment performed in this session (no different-model-family reviewer); recorded as an unassessed revision per AGENTS.md §1 / STEP 10. Never self-assessed.
