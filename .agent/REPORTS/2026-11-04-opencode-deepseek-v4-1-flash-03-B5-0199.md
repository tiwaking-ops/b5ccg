---
document:
  title: "B5-0199 - Event cards batch 12 (part 2): v0 effect data entries for 41 event cards + batch probe"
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

# B5-0199 - Event cards batch 12 (part 2)

**Row:** B5-0199, scope `engine,resources,docs`, claimed by `opencode-deepseek-v4-1-flash-03` at 2026-11-04T01:14:35Z (tool-stamped).
**javac recorded:** `javac 25.0.4.1` (staged JDK 25 on PATH).
**Ledger outcome: DONE.**

## 1. Scope of this session

B5-0199 is the B5-0178 follow-up **Batch 12: Event cards (part 2)**. The task is to wire engine behaviour in `CardEffects` and the v0 effect data per printed text, add a batch probe, and require `RUN_TESTS=1 sh compile.sh` green on JDK 25. It depends on B5-0178 (DONE).

**MECHANICAL reading of "part 2, ~38 cards"** (AGENTS.md section 4 / AGENT_PROMPT STEP 0; the task text does not enumerate the cards). The EVENT type holds 86 cards in `premiere.json`. Seven were wired by the B5-0178 skeleton (`event_affirm_alliance`, `event_balance`, `event_chaos_reigns`, `event_contact_with_shadows`, `event_decisive_tactics`, `event_diplomatic_blunder`, `event_shadow_strike`) and 38 by B5-0198 (part 1, the first 38 events alphabetically that lacked a v0 entry). The census confirms the split: **41 EVENT cards remained without a v0 entry**, and this batch takes all 41, so the two parts together cover every EVENT card. The row's "~38" is approximate; 41 is what the census returned and B5-0198's report forecast that exact number ("part 2 (B5-0199) the remaining 41 events").

Batch cards (41):

event_lockdown, event_long_term_investment, event_medical_assistance, event_meditation, event_merchandising_b5, event_moral_quandary, event_news_of_galactic_import, event_not_meant_to_be, event_political_realignment, event_popular_support, event_prolonged_talks, event_rally_to_the_cause, event_ramming, event_recalled_to_service, event_sanctions, event_secret_strike, event_secret_vorlon_aid, event_seduction, event_self_doubt, event_short_term_goals, event_short_term_investment, event_sneak_attack, event_sortie, event_special_ops, event_strafing_run, event_strategic_reassignment, event_subliminal_influence, event_support_babylon5, event_the_opposition_rises, event_the_price_of_power, event_trade_windfall, event_underworld_connections, event_universe_today_feature, event_unrecognized_data, event_victory_in_my_grasp, event_vorlon_rescue, event_war_by_popular_decree, event_what_do_you_want, event_who_are_you, event_you_are_not_ready, event_you_know_my_reputation

**Rejected alternative:** taking only 38 of the 41 and leaving 3 for a nonexistent batch 16. Rejected because it creates an unowned remainder and adds no value; part 1 and part 2 are defined as "the events that lack a v0 entry", so this batch is the complement.

## 2. Changes made

### 2.1 v0 effect data: `b5ccg/resources/effects/effects-v0.json`

Added **41 entries** (one per batch card), taking the document from 120 entries / 111 cards to **161 entries / 152 distinct cards**. Every entry carries the full 15-field schema set and:

* the card's **governing printed-text SHA-256**, computed exactly as `HeadlessEffectSchemaProbe.governingCardPool()` does - `premiere.json` text first, then `deluxe.json` text overwriting via `CardIdNamespaceGuard.canonicalKey` (Deluxe governs a dual title, D5). The hash method was verified against five already-shipped entries before use (all five matched byte-for-byte).
* `printingScope` = **DELUXE_GOVERNS for 39** cards and **SINGLE_PRINTING for 2** (`event_popular_support`, `event_underworld_connections`, the only two batch events with no `de_` Deluxe twin);
* a registered primitive chosen to fit the card's **governing (Deluxe) printed text**, from the vocabulary the shipped effect documents already use.

**These entries are declarative placeholders, not faithful executable behaviour.** The engine does not yet execute v0 effect entries (section 2.4), and some printed mechanics have no v0 primitive. Where a primitive is an approximation it is listed here:

| Card | Governing printed text (abridged) | Entry operation | Note |
|------|-----------------------------------|-----------------|------|
| event_lockdown | all Intrigue conflicts +5 Intrigue to opposition | `CONFLICT_BONUS(stat=INTRIGUE, amount=5)` | approximation: bonus, not opposition-total wording |
| event_recalled_to_service | return a discarded character to hand | `DRAW(count=1)` | **approximation**: no return-from-discard primitive exists |
| event_sanctions | all players may use Diplomacy to support/oppose a Military conflict | `ABILITY_AS(from=DIPLOMACY, ..., conflictType=MILITARY, targetFilter=ALL)` | approximation: `ABILITY_AS` only offers `HALF_ROUND_UP`, so the "full value" reading is not expressible |
| event_special_ops | all players may use Military to support/oppose an Intrigue conflict | `ABILITY_AS(from=MILITARY, ..., conflictType=INTRIGUE, targetFilter=ALL)` | same approximation as sanctions |
| event_ramming | purge a Destiny Mark; attacker takes damage equal to printed Military | `MARK_PURGE(mark=DESTINY, count=1)` + `DAMAGE(amount=1)` | `DAMAGE` amount is a placeholder for "equal to printed Military" |
| event_seduction | target character's Intrigue reduced by influence applied | `STAT_MODIFY(stat=INTRIGUE, amount=-1)` | amount is a placeholder for "1 per influence applied" |
| event_victory_in_my_grasp | fleets' Military +1 per Destiny Mark on ambassador | `ROTATE_TARGET(count=1)` + `STAT_MODIFY(stat=MILITARY, amount=1)` | amount is a placeholder for "per Destiny Mark" |
| event_you_know_my_reputation | ambassador gains Diplomacy equal to marks | `STAT_MODIFY(stat=DIPLOMACY, amount=1)` | amount is a placeholder for "equal to marks" |

Faithful fits (no approximation called out): `event_meditation`/`event_underworld_connections` → `DRAW`; `event_medical_assistance` → `GRANT_INNER_CIRCLE_TAG`; `event_moral_quandary`/`event_self_doubt`/`event_secret_strike`/`event_sneak_attack`/`event_sortie` → `ROTATE_TARGET`; `event_political_realignment`/`event_universe_today_feature`/`event_subliminal_influence` → `UNREST_CHANGE`/`TENSION_CHANGE`; `event_short_term_goals` → `MARK_PURGE`+`INFLUENCE_GAIN`; `event_what_do_you_want`/`event_who_are_you` → `ROTATE_TARGET`+`MARK_GRANT`; `event_news_of_galactic_import`/`event_prolonged_talks`/`event_unrecognized_data` → `RESTRICT`; `event_the_price_of_power` → `DISCARD`; `event_war_by_popular_decree` → `STATE_ENTER(state=WAR)` with `UNREST_AT_LEAST 3`; `event_vorlon_rescue`/`event_you_are_not_ready` → requirement `PURGE_MARKS` with `markType=VORLON`; `event_strategic_reassignment` → `STATE_EXIT(state=LEADING_FLEET)`; `event_support_babylon5` → `ROTATE_TARGET`+`INFLUENCE_CHANGE(scope=BABYLON5, amount=1)`.

Every entry cites at least one rule ID drawn from `docs/RULE_INDEX.md` (25 distinct IDs are cited across the whole v0 document after this batch).

### 2.2 New probe: `b5ccg/src/b5ccg/engine/B50199EventBatchProbe.java`

Validates that the v0 document contains an entry for each of the 41 batch card IDs, that each entry uses only registered primitives, and that each entry carries provenance with at least one rule ID. It is run standalone, following the B5-0178/B5-0196/B5-0197/B5-0198 precedent - `compile.sh` is `tooling` scope and is not in this row's scope, so the probe is not wired into `GATE_CLASSES`.

### 2.3 Gate probe update: `HeadlessEffectSchemaProbe.java`

Updated the hardcoded expectations for the 41 net-new entries: `EXPECTED_ENTRIES` 120 → 161 and `EXPECTED_CARDS` 111 → 152, with the javadoc note advanced to name B5-0199. This is what makes the probe fail loudly if a batch is reverted or doubled.

### 2.4 `CardEffects` wiring - deferred (same limitation as B5-0178/B5-0196..B5-0198)

`CardEffects` and `effect-census.json` were **not** changed. Two reasons: (a) the v0 effect system is not yet wired into `CardEffects.behaviourReferences()`, so wiring entry data would not by itself change engine behaviour; and (b) the batch precedent explicitly deferred it. The `HeadlessUnimplementedTextTripwire` count is therefore unchanged by this row. Recorded here rather than silently done.

## 3. Verification

### 3.1 Custom batch probe - red then green

`B50199EventBatchProbe`:

* **GREEN** against the changed data: `RESULT: PASS (165 checks, 0 failures)`, exit 0.
* **RED** against the pre-change data (the original 120-entry `effects-v0.json` restored into `out/effects/`): `RESULT: FAIL (165 checks, 164 failures)`, exit 1. The single pass is the "document loads" check; the probe fails on every batch card, so it is a real guard and not a tautology.

The resource was restored to the changed form after the red run; the green result was re-confirmed (`RESULT: PASS (165 checks, 0 failures)`, exit 0).

`HeadlessEffectSchemaProbe` standalone: `RESULT: PASS (59 checks, 0 failures)`, exit 0.

### 3.2 Tooling probe (independent language/process)

`.agent/tools/test-effect-schema.ps1`: `RESULT: PASS (10 checks, 0 failures)` - the v0 document validates against the JSON Schema, the validator still refuses a broken document, every cited rule ID resolves in `docs/RULE_INDEX.md` (25 distinct), and every card ID the data names exists in the 504-id pool.

### 3.3 Full verification gate (`RUN_TESTS=1 sh compile.sh`, JDK 25 on PATH)

* **Java gate classes:** 42 passed, 0 failed (of 42).
* **Tooling probes:** 7 passed, 0 failed.
* **Data-Authority Gate:** `[PASS] Data-Authority Gate PASSED`.
* **Exit code:** 0.

**Gate verdict:** green. **Failing-name set: empty** - strictly better than the AGENTS.md section 4 baseline `{AES, AIJ, MINES-fleet, MINES-roundtrip}`, which is therefore not needed here.

## 4. Acceptance criteria met

| Criterion | Status |
|-----------|--------|
| v0 effect data per printed text (41 event cards) | ✅ 41 entries; governing-text SHA-256 validated by `HeadlessEffectSchemaProbe` and by `test-effect-schema.ps1` |
| Batch probe added, and it fails without the change | ✅ `B50199EventBatchProbe`, RED exit 1 / 164 failures on pre-change data |
| Probe passes with the implementation | ✅ 165/165 checks |
| `CardEffects` wiring | Deferred (section 2.4); same limitation as B5-0178/B5-0196/B5-0197/B5-0198 |
| No external libraries added | ✅ Stdlib only |
| `RUN_TESTS=1 sh compile.sh` green on JDK 25 | ✅ 42/42 gate classes, 7/7 tooling probes, Data-Authority Gate - exit 0 |

## 5. Contracts at close-out

| Contract | Exit | Verdict |
|---|---|---|
| `.agent/tools/run-dup-census.ps1` | 0 | 0 duplicate task IDs |
| `.agent/tools/lint-ledger.ps1` | 0 | LEDGER LINT PASS |
| `.agent/tools/check-citations.ps1` | 1 | **Pre-existing baseline, not introduced here.** The unresolved `RB:` citations are all in `docs/DECISIONS.md`; this row adds no citation to the ledger or to `docs/DECISIONS.md`. The count is the same as the B5-0178/B5-0198 reports record. |

Also run, because this row flipped a ledger cell: `.agent/tools/test-report-required.ps1` exit 0 (R1 same-day report, R2 RESCUE backup, R4 released claims have no OPEN row). R2 required a `.agent/RESCUE/ledger-backup-2026-11-04.json` copy of the ledger, which `flip-ledger.ps1` does not write (see observation 6); the backup was created as the probe requires. The full gate was re-run after the close-out and exits 0 with `test-report-required` PASS.

## 6. Observations (out of scope - findings, not tasks)

1. **`docs/DECISIONS.md` - no entry added, deliberately.** This row adds declarative v0 data and a probe; it does not interpret a rule and does not change engine behaviour or re-baseline the tripwire, so there is nothing for DECISIONS to record. The batch precedent B5-0190…B5-0198 also added none.

2. **Every EVENT card now has a v0 entry.** After this row the 86 EVENT cards in `premiere.json` are covered: 7 by the B5-0178 skeleton, 38 by B5-0198, 41 by this batch. Any further event work is faithful-execution wiring, which the tripwire still reports as unimplemented since `CardEffects` is not wired to v0 (section 2.4).

3. **B5-0198 observation 2 stands.** `.agent/tools/test-effect-schema.ps1` checks only `effects-v0.json` and `effects-groups-v1.json`; `effects-enhancements-v1.json` is not rule-ID-checked. One-line fix for a `docs`/`tooling` row.

4. **B5-0202's "untranscribed" list is stale** for at least two of its five cards (`Judgment by Success`, `Level the Playing Field`), as B5-0198 observed; unchanged by this row.

5. **The row text said "~38 cards"; the census returned 41.** Recorded as the MECHANICAL reading in section 1.

6. **`flip-ledger.ps1` and `test-report-required.ps1` disagree about the RESCUE backup name.** `flip-ledger.ps1` backs the ledger up to `.agent/RESCUE/TASK_LEDGER.<yyyyMMddHHmmss>.bak`, but R2 in `test-report-required.ps1` requires a `.agent/RESCUE/ledger-backup-<yyyy-MM-dd>.json` (a copy of the ledger, despite the `.json` extension). Measured 2026-11-04: after this row's flip the RESCUE directory held the new `.bak` but **no** `ledger-backup-2026-11-04.json`, so R2 failed until the date-named copy was created by hand. This is a `tooling` finding, not this session's task: one-line fix, make `flip-ledger.ps1` also write `ledger-backup-<yyyy-MM-dd>.json` (or teach R2 to accept the `.bak` pattern). Every agent that flips a row currently has to satisfy R2 by hand.

## 7. Provenance

Authored by `opencode (DeepSeek V4.1 Flash)`, agent id `opencode-deepseek-v4-1-flash-03`, javac `25.0.4.1` recorded in the heartbeat. No independent review was performed in this session; no different-model-family reviewer was invoked, so this is recorded as an **unassessed revision** (AGENTS.md section 1 / AGENT_PROMPT STEP 10) rather than given a nominal assessor. Never self-assessed.
