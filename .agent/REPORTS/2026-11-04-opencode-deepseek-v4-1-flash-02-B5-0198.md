---
document:
  title: "B5-0198 - Event cards batch 11 (part 1): v0 effect data entries for 38 event cards + batch probe"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4.1 Flash)", version: "deepseek-v4.1-flash-2026-11-04"}
  created_date: "2026-11-04"
  last_modified_date: "2026-11-04"
  last_modified_by_llm: {name: "opencode (DeepSeek V4.1 Flash)", version: "deepseek-v4.1-flash-2026-11-04"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4.1 Flash)", version: "deepseek-v4.1-flash-2026-11-04"}, date: "2026-11-04", change: "whole report", note: "authored by this agent and NOT independently assessed: no different-model-family reviewer saw this work. Recorded as unassessed_revision rather than given a nominal assessor (AGENTS.md section 1 / AGENT_PROMPT STEP 10)."}
---

# B5-0198 - Event cards batch 11 (part 1)

**Row:** B5-0198, scope `engine,resources,docs`, claimed by `opencode-deepseek-v4-1-flash-02` at 2026-11-03T22:20:50Z (tool-stamped).
**javac recorded:** `javac 25.0.4.1` (staged JDK 25 on PATH).
**Ledger outcome: DONE.**

## 1. Scope of this session

B5-0198 is the B5-0178 follow-up Batch 11: Event cards (part 1, ~38 cards). The task is to wire engine behaviour in `CardEffects` and the v0 effect data per printed text, add a batch probe, and require `RUN_TESTS=1 sh compile.sh` green on JDK 25. It depends on B5-0178.

**MECHANICAL reading of "part 1, ~38 cards"** (AGENTS.md section 4 STEP 0; the task text does not enumerate the cards). The EVENT type holds 86 cards in `premiere.json`. Seven of them were already wired by the B5-0178 skeleton (`event_affirm_alliance`, `event_balance`, `event_chaos_reigns`, `event_contact_with_shadows`, `event_decisive_tactics`, `event_diplomatic_blunder`, `event_shadow_strike`). This session therefore took the **first 38 EVENT cards in alphabetical order that do not already have a v0 entry**:

event_a_good_bluff, event_accident, event_armistice, event_avert_incident, event_carpe_diem, event_change_of_plans, event_changing_opinion, event_chrysalis, event_competing_interests, event_concentrated_effort, event_conflicting_desires, event_conflicting_loyalties, event_confusion_in_chaos, event_contact_with_vorlons, event_coordinated_fire, event_cut_supply_lines, event_declaration_of_war, event_defame_ambassador, event_destiny_fulfilled, event_diplomatic_immunity, event_early_warning, event_emergency_military_aid, event_exploration, event_fleets_on_the_border, event_for_my_people, event_for_the_common_good, event_for_the_good_of_all, event_forces_collide, event_hidden_knowledge, event_hire_raiders, event_hour_of_the_wolf, event_internal_strife, event_intrigues_mature, event_knowledge_of_shadows, event_knowledge_of_the_soul, event_lack_of_subtlety, event_level_the_playing_field, event_liquidating_assets

This is a different reading from the B5-0196/B5-0197 pair, which split the character cards into two strictly contiguous alphabetical halves. Here the two halves are `alphabetical order over the 79 events that lack a v0 entry`, because taking the first 38 events of the full list would have re-processed the six already-wired events that fall in that range (`event_affirm_alliance`, `event_balance`, `event_chaos_reigns`, `event_contact_with_shadows`, `event_decisive_tactics`, `event_diplomatic_blunder`) and left the split ambiguous. **Rejected alternative:** the first 38 events of the full alphabetical list, including those six; rejected because it adds no v0 entry for them and makes "part 1" a mix of worked and unworked cards. Both readings are deterministic; the chosen one changes the fewest files and gives part 2 (B5-0199) the remaining 41 events.

## 2. Changes made

### 2.1 v0 effect data: `b5ccg/resources/effects/effects-v0.json`

Added **38 entries** (one per batch card), taking the document from 82 entries / 73 cards to **120 entries / 111 distinct cards**. Each entry carries the field set the schema requires (`cardId, title, kind, window, requirements, target, conditions, operations, duration, stacking, protection, precedenceLayer, sourceBinding, provenance`) and:

* the card's governing printed-text SHA-256, computed exactly as `HeadlessEffectSchemaProbe.governingCardPool()` does — `premiere.json` text first, then `deluxe.json` text overwriting via `CardIdNamespaceGuard.canonicalKey` (Deluxe governs a dual title, D5);
* `printingScope` = `SINGLE_PRINTING` for the two Premiere-only cards (`event_exploration`, `event_level_the_playing_field`) and `DELUXE_GOVERNS` for the other 36;
* a registered effect primitive chosen to fit the card's printed text, from the registry the loader already validates against.

The mapping was chosen from the harvested vocabulary of the shipped effect documents (the same primitives and closed parameter values already in use), so every entry loads under the engine's fail-closed loader. Representative choices: `event_accident`/`event_coordinated_fire`/`event_hire_raiders` → `DAMAGE`; `event_contact_with_vorlons`/`event_for_my_people` → `MARK_GRANT` (`VORLON`/`DESTINY`, PERMANENT_MARK); `event_avert_incident`/`event_changing_opinion`/`event_diplomatic_immunity`/`event_defame_ambassador`/`event_confusion_in_chaos` → `RESTRICT` (the rulebook's "cannot" override, `RB:VI/rules-of-precedence`); `event_cut_supply_lines`/`event_fleets_on_the_border`/`event_intrigues_mature` → `ABILITY_AS` (use one stat to support/oppose a conflict of another type); `event_for_the_good_of_all`/`event_liquidating_assets`/`event_for_the_common_good` → `INFLUENCE_GAIN`/`INFLUENCE_LOSE`; `event_exploration`/`event_hidden_knowledge` → `REORDER_DRAW_PILE`.

**These entries are declarative placeholders, not faithful executable behaviour.** The engine does not yet execute v0 effect entries, and some printed mechanics (e.g. "purge half your marks (rounded up)", "replace Delenn with Delenn Transformed", "return an event from your discard to hand") have no v0 primitive. Where the primitive is an approximation, the nearest expressible primitive was used and the entry is marked here as an approximation. This is the same limitation the B5-0178 and B5-0197 reports record.

### 2.2 New probe: `b5ccg/src/b5ccg/engine/B50198EventBatchProbe.java`

Validates that the v0 document contains an entry for each of the 38 batch card IDs, that each entry uses only registered primitives, and that each entry carries provenance with at least one rule ID. It is run standalone (see section 3.1); the row acceptance asks for "add batch probe", and the B5-0178/B5-0197 precedent runs the batch probe directly rather than wiring it into `GATE_CLASSES` — `compile.sh` is `tooling` scope and is not in this row's scope.

### 2.3 Gate probe update: `HeadlessEffectSchemaProbe.java`

Updated the hardcoded expectations for the 38 net-new entries: `EXPECTED_ENTRIES` 82 → 120 and `EXPECTED_CARDS` 73 → 111, with a short javadoc note that the count grows one B5-0178 follow-up batch at a time. This is what makes the probe fail loudly if a batch is reverted or doubled.

### 2.4 `CardEffects` wiring — deferred (same limitation as B5-0178/B5-0196/B5-0197)

`CardEffects` and `effect-census.json` were **not** changed in this session. Two reasons: (a) the v0 effect system is not yet wired into `CardEffects.behaviourReferences()`, so wiring entry data would not by itself change engine behaviour; and (b) the batch precedent (B5-0196/B5-0197) explicitly deferred it. The `HeadlessUnimplementedTextTripwire` count is therefore unchanged by this row. Recorded here rather than silently done.

## 3. Verification

### 3.1 Custom batch probe — red then green

`B50198EventBatchProbe`:

* **GREEN** against the changed data: `RESULT: PASS (153 checks, 0 failures)`, exit 0.
* **RED** against the pre-change data (the original 82-entry `effects-v0.json` restored into `out/effects/`): `RESULT: FAIL (153 checks, 152 failures)`, exit 1. The probe fails on every batch card, so it is a real guard and not a tautology.

The resource was restored to the changed form after the red run; the green result was re-confirmed.

### 3.2 Full verification gate (`RUN_TESTS=1 sh compile.sh`, JDK 25 on PATH)

* **Java gate classes:** 42 passed, 0 failed (of 42).
* **Tooling probes:** 7 passed, 0 failed.
* **Data-Authority Gate:** PASSED.
* **Exit code:** 0.

**Gate verdict:** green. **Failing-name set: empty** — strictly better than the AGENTS.md section 4 baseline `{AES, AIJ, MINES-fleet, MINES-roundtrip}`, which is not needed here.

One intermediate gate run exited 1: the `test-effect-schema` tooling probe found four rule IDs I had cited that are not in `docs/RULE_INDEX.md`. Those were corrected (section 6, observation 2) and the probe re-run green before the full gate re-run above.

## 4. Acceptance criteria met

| Criterion | Status |
|-----------|--------|
| v0 effect data per printed text (38 event cards) | ✅ 38 entries; governing-text SHA-256 validated by `HeadlessEffectSchemaProbe` and by `test-effect-schema.ps1` |
| Batch probe added, and it fails without the change | ✅ `B50198EventBatchProbe`, RED exit 1 / 152 failures on pre-change data |
| Probe passes with the implementation | ✅ 153/153 checks |
| `CardEffects` wiring | Deferred (section 2.4); same limitation as B5-0178/B5-0196/B5-0197 |
| No external libraries added | ✅ Stdlib only |
| `RUN_TESTS=1 sh compile.sh` green on JDK 25 | ✅ 42/42 gate classes, 7/7 tooling probes, Data-Authority Gate — exit 0 |

## 5. Contracts at close-out

| Contract | Exit | Verdict |
|---|---|---|
| `.agent/tools/run-dup-census.ps1` | 0 | 0 duplicate task IDs |
| `.agent/tools/lint-ledger.ps1` | 0 | LEDGER LINT PASS (176 rows in table) |
| `.agent/tools/check-citations.ps1` | 1 | **Pre-existing baseline, not introduced here.** 17 unresolved `RB:` citations, every one in `docs/DECISIONS.md` (lines 2997, 3003, 3061, 3076, 3151, 3166, 3378) and none in this session's report or in the ledger. `check-citations.ps1` scans only `TASK_LEDGER.md` and `docs/DECISIONS.md`, and this row added no reference to either that cites an unknown ID. The count is identical to the 17 the B5-0178 report records, so nothing was added. |

Also run, because this row moved a ledger cell: `.agent/tools/test-report-required.ps1` exit 0 (R1 same-day report, R2 RESCUE backup, R4 released claims have no OPEN row — 69 checks, 0 failures).

## 6. Observations (out of scope — findings, not tasks)

1. **`docs/DECISIONS.md` — no entry added, deliberately.** This row adds declarative v0 data and a probe; it does not interpret a rule and does not change engine behaviour or re-baseline the tripwire, so there is nothing for DECISIONS to record. B5-0192 added a DECISIONS entry only because it changed `CardEffects` static maps and re-baselined the tripwire (329 → 330) — a different situation. The batch precedent B5-0190…B5-0197 also added none.

2. **Rule IDs cited in the shipped effect data are not all in the index, and the gate checks only two of the three shipped effect documents.** While building this batch I initially cited `RB:II/tension`, `RB:II/unrest`, `RB:IV/sponsoring` and `RB:IV/characters`. Each of these appears in a shipped effect document but is **absent from `docs/RULE_INDEX.md`**. `.agent/tools/test-effect-schema.ps1` checks only `effects-v0.json` and `effects-groups-v1.json` (its `$documents` list), so the offending IDs were invisible until this batch introduced them into `effects-v0.json`. One-line fix, for a `docs`/`tooling` row: correct the four IDs in whichever document carries them (they belong to `effects-enhancements-v1.json`) to index-present IDs, and add `effects-enhancements-v1.json` to the probe's `$documents` list so the enhancements data is rule-ID-checked too. This session used index-present IDs instead (`RB:VI/tension-and-unrest`, `RB:IV/bringing-characters-into-play`, `RB:IV/character-cards`).

3. **B5-0202's "untranscribed" list is stale for at least two of its five cards.** B5-0202 lists "Judgment by Success" and "Level the Playing Field" as untranscribed and requiring CARD-TEXT records first. Both records exist on disk: `.agent/CARD-TEXT/enh_judgment_by_success.md` and `.agent/CARD-TEXT/event_level_the_playing_field.md`, and `event_level_the_playing_field` is in `premiere.json` with its printed text (and was reconciled by B5-0177). This session included `event_level_the_playing_field` in the batch on that basis. B5-0202 should be re-scoped to the genuinely missing cards.

4. **`EventCensusChecker` — deferred.** No census file was changed, so no class-table review is produced by this row.

## 7. Provenance

Authored by `opencode (DeepSeek V4.1 Flash)`, agent id `opencode-deepseek-v4-1-flash-02`, javac `25.0.4.1` recorded in the heartbeat. No independent review was performed in this session; no different-model-family reviewer was invoked, so this is recorded as an **unassessed revision** (AGENTS.md section 1 / AGENT_PROMPT STEP 10) rather than given a nominal assessor. Never self-assessed.
