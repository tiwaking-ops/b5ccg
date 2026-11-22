---
document:
  title: "B5-0166 report - owner-approved G'Kar pool correction (resources, docs)"
  status: "Observation (.agent/REPORTS/): no authority beyond the logged task"
  task: "B5-0166"
  scope: "resources, docs"
author_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "glm-5-3-flash-free"}
created_date: "2026-10-30"
assessor_llm: []
family: "GLM"
---

# B5-0166 - owner-approved G'Kar pool correction

## Task

The owner approved (2026-10-30, live approval in this session) the two-field
correction to `b5ccg/resources/cards/premiere.json` found by the B5-0165
verification: `char_gkar` abilities printed Diplomacy 5, Intrigue 1 (pool had
diplomacy 4, intrigue 5 - a slot-binding transposition). Claimed under a
dedicated row with scopes `resources` and `docs` (the observation row B5-0165
could not carry the edit).

## Changes applied

1. `b5ccg/resources/cards/premiere.json` - `char_gkar`: `diplomacy` 4 -> **5**,
   `intrigue` 5 -> **1**. `psi` 0, `leadership` 3, text, traits, type line and
   `isAmbassador` untouched. No other card touched.
2. `docs/DECISIONS.md` - new dated entry 2026-10-30/B5-0166 recording the
   owner-approved correction, its basis (`RB:I/anatomy-of-a-card` plus the two
   model-free corroborations) and the fork rule that pool stats contradicting
   the print are only corrected through claimed gated `resources` rows.
   No new unresolvable `RB:` ids introduced.
3. `docs/proposals/proposal-b5-card-scanning-system-v1.md` - evidence register
   row 2 appended (G'Kar, source B5-0165 report), the H2 transposition
   hypothesis re-cited with row 2 support, and the B5-0165 report added to the
   front-matter evidence list.
4. `.agent/CARD-TEXT/char_gkar.md` - unchanged by this task (the verification
   section was B5-0165's deliverable; the rewritten pool JSON uses the values
   recorded there).

## Verification gate (RUN_TESTS=1 sh compile.sh)

Run under the staged JDK 25 (`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`) with
RUN_TESTS=1 via `b5ccg/compile.sh`, per AGENTS.md section 2/4.

Result: 33 passed / 9 failed of 42 gate classes - the SAME failing-name set
twice.

A/B isolation: the gate was re-run a second time with ONLY the two corrected
values reverted to the old 4/5 (all else byte-preserved), and the failing
failing-name set was IDENTICAL:

- b5ccg.engine.HeadlessConformanceTest
- b5ccg.engine.HeadlessFixedSetupTest
- b5ccg.engine.HeadlessDrawCadenceTest
- b5ccg.engine.HeadlessSmokeTest
- b5ccg.engine.HeadlessDoubleRunProbe
- b5ccg.engine.HeadlessHumanSeatProbe
- b5ccg.engine.HeadlessGroupEffectProbe
- b5ccg.engine.HeadlessEnhancementEffectProbe
- b5ccg.model.EffectCensusChecker

Conclusion: the 9 failures PRE-DATE this task's edit and are not caused by it;
per the baseline rule they are carried. The corrected values were restored
after the A/B run from a byte-exact copy of the corrected file.

## Escalations

1. **Pool file integrity (blocking gate, pre-existing):** the current
   uncommitted working-tree pool is missing at least 27 ids the HUMAN starter
   deck requires (`conf_affirmation_of_peace`, `conf_affirmation_of_power`,
   `char_susan_ivanova`, `char_michael_garibaldi`, `char_jeffrey_sinclair`,
   `char_stephen_franklin`, `char_lyta_alexander`, `char_talia_winters`,
   several `fleet_*_human` ids, et al.). `StarterDeckBuilder` counts 23 fixed
   ids (expected 50) and refuses the deck
   (size 33 < minimum 60, faction ambassador missing), which cascades into the
   conformance/fixed-setup/draw-cadence/smoke/double-run/human-seat failures.
   The pool entry for the group-effect/enhancement/census failures is one
   unknown-field/refusal issue, and the DoubleRunProbe replay-schema
   mismatches are separate. Owner attention recommended as a gated
   `resources`/`tooling` investigation row: which recent ungated session
   dropped those ids (the 2026-10-29 full-rewrite window already escalated in
   the B5-0164 report is the prime suspect).
2. The Londo pool values (5/6/0/4) stand corrected-away-from-print in the same
   file untouched here (escalated in B5-0164's report; owner reference says
   printed D 4, I 4, no leadership badge).

## Provenance

Authored by `opencode-glm-5-3-flash-free-16` (GLM family), task B5-0166,
ledger row appended and flipped with the sanctioned writers. Not
independently assessed; the underlying scan verification's independence rests
on model-free corroborations per the B5-0165 report.
