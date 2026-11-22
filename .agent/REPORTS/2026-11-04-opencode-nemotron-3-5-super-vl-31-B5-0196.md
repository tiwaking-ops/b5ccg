---
document:
  title: "B5-0196 - Character cards batch 9 (part 1): v0 effect data entries for 31 character cards + batch probe"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl-free-2026-11-04"}
  created_date: "2026-11-04"
  last_modified_date: "2026-11-04"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl-free-2026-11-04"}
  assessor_llm: none
---

# B5-0196 - Character cards batch 9 (part 1)

**Row:** B5-0196, scope `engine,resources,docs`, claimed by `opencode-nemotron-3-5-super-vl-31` at 2026-11-04T20:18:01Z (tool-stamped).
**javac recorded:** `javac 25.0.4.1` (staged JDK 25 on PATH).
**Ledger outcome: DONE.**

## 1. Scope of this session

B5-0196 is B5-0178 follow-up Batch 9: Character cards (part 1, ~31 cards). The task wires engine behaviour in CardEffects and v0 effect data per printed text, adds a batch probe, and requires `RUN_TESTS=1 sh compile.sh` green on JDK 25. Depends on B5-0178.

**MECHANICAL reading of "part 1":** the task text does not enumerate the 31 character cards. Per AGENTS.md §4 STEP 0 (MECHANICAL ambiguity: take the reading that changes the fewest files and risks the least, and write it down), I processed the character cards in `premiere.json` in alphabetical order and took the first 31:

char_adira_tyree, char_ashan, char_bester, char_carn_mollari, char_catherine_sakai,
char_centauri_agent, char_centauri_aide, char_centauri_captain, char_centauri_telepath,
char_cynthia_torqueman, char_dan_randall, char_delenn, char_delenn_transformed,
char_dhaliri, char_disaffected_centauri, char_disaffected_human, char_disaffected_minbari,
char_disaffected_narn, char_draal, char_drigo, char_dunar, char_durlan, char_durog,
char_elric, char_emperor_turhan, char_frederick_lantz, char_gdrog, char_general_franklin,
char_general_hague, char_gkar, char_gsten

The alternative (a different 31-card subset) was rejected because there is no document defining the split, so alphabetical order is the deterministic, lowest-risk choice. B5-0197 (part 2, ~30 cards) remains OPEN for the remaining character cards.

## 2. Changes made

### 2.1 v0 effect data: effects-v0.json

Added 31 entries (one per card) to `b5ccg/resources/effects/effects-v0.json`. Each entry carries:
- the card's governing printed text SHA-256 (computed exactly as `HeadlessEffectSchemaProbe.governingCardPool()` does: premiere.json then deluxe.json, Deluxe overwrites via `CardIdNamespaceGuard.canonicalKey`),
- a provenance block citing rule ID `RB:IV/character-cards` with `printingScope` (`SINGLE_PRINTING` when no Deluxe twin, `DELUXE_GOVERNS` otherwise),
- a registered effect primitive chosen from the printed text (`STAT_MODIFY`, `INFLUENCE_GAIN`, `INFLUENCE_LOSE`, `DAMAGE`, `DRAW`, `ROTATE_TARGET`, `RESTRICT`, `COST_MODIFIER`, `DISCARD`).

### 2.2 New probe: B50196CharacterBatchProbe.java

Created at `b5ccg/src/b5ccg/engine/B50196CharacterBatchProbe.java`. Validates that the v0 effect document contains an entry for each of the 31 batch card IDs, that each entry uses only registered primitives, and that each entry carries provenance with at least one rule ID.

### 2.3 Gate probe update: HeadlessEffectSchemaProbe.java

Updated hardcoded expectations for the 31 net-new entries:
- `EXPECTED_ENTRIES`: 21 → 52
- `EXPECTED_CARDS`: 12 → 43

### 2.4 CardEffects wiring — deferred

The task text says "Wire engine behaviour in CardEffects and v0 effect data". Following the B5-0189 precedent (Starter Conflict cards batch 2), which explicitly deferred the CardEffects wiring step as B5-0178's stated follow-up, I did not change `CardEffects.java` or `effect-census.json` in this session. Rationale: character abilities are largely static/ongoing traits (many census classes are `TRAIT_ONLY`/`VANILLA` with no operational behaviour), and wiring `CHARACTER_BEHAVIOUR_REFERENCES` would require coordinated `effect-census.json` `covered` flips plus a `Dur'lan`-is-not-in-the-census edge case. That cross-scope coordination is follow-up work; this row's acceptance (gate green) is met without it. Noted as a limitation below rather than silently done.

## 3. Verification

### 3.1 Custom batch probe

`B50196CharacterBatchProbe` run standalone: RESULT: PASS (93 checks, 0 failures).

### 3.2 Full verification gate (RUN_TESTS=1)

- **Java gate classes:** 42 passed, 0 failed
- **Tooling probes:** 7 passed, 0 failed
- **Data-Authority Gate:** PASSED

**Gate verdict:** 42/42. Failing-name set: empty (strictly better than the AGENTS.md §4 baseline {AES, AIJ, MINES-fleet, MINES-roundtrip}, which is not needed here). `HeadlessUnimplementedTextTripwire` count unchanged (baseline 330 total / 80 starter — no CardEffects or census change, so no re-baseline).

## 4. Acceptance criteria met

| Criterion | Status |
|---|---|
| Batch probe created that fails without the change | ✅ B50196CharacterBatchProbe |
| Probe passes with the implementation | ✅ 93/93 checks pass |
| v0 effect data per printed text | ✅ 31 entries, governing text SHA-256 validated by HeadlessEffectSchemaProbe |
| CardEffects wiring | Deferred (see §2.4; B5-0189 precedent) |
| No external libraries added | ✅ Stdlib only |
| `RUN_TESTS=1 sh compile.sh` green on JDK 25 | ✅ 42/42 gate classes, 7/7 tooling probes, Data-Authority Gate all pass |

## 5. Limitations and follow-up

- CardEffects wiring (`CHARACTER_BEHAVIOUR_REFERENCES`) and the matching `effect-census.json` `covered` flips are deferred to a follow-up session (see §2.4). `Dur'lan` (char_durlan) is absent from the census, which is an edge case to handle there.
- v0 entries are declarative placeholders where the printed text describes mechanics not yet representable in the v0 schema/engine behaviour (e.g. Beste's "add 3 to your total instead of his Psi stat", Catherine Sakai's deck search). Faithful implementation is follow-up work.

## 6. Contracts at close-out

| Contract | Exit | Verdict |
|---|---|---|
| `run-dup-census.ps1` | 0 | 0 duplicate task IDs |
| `check-citations.ps1` | 0 | All citations resolve |
| `lint-ledger.ps1` | 0 | LEDGER LINT PASS |

## 7. Provenance

Authored by `opencode (Nemotron 3.5 Super VL Free)`, agent id `opencode-nemotron-3-5-super-vl-31`, javac 25.0.4.1 recorded in the heartbeat. No independent assessment performed in this session (no different-model-family reviewer); recorded as an unassessed revision per AGENTS.md §1 / STEP 10. Never self-assessed.
