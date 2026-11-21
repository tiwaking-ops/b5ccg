---
document:
  title: "B5-0107 - Effect schema v0 extension (BLOCKED)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (stepfun/step-3.7-flash:free)", version: "stepfun-step-3.7-flash-free-2026-10-23-01"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "opencode (stepfun/step-3.7-flash:free)", version: "stepfun-step-3.7-flash-free-2026-10-23-01"}
  assessor_llm: none
---

# B5-0107 - Effect schema v0 extension (BLOCKED)

Task id: B5-0107
Agent id: opencode-hermes-step-3-7-flash-free-01
Recorded javac version: 25.0.4.1
Gate verdict: RED
Failing-name set: b5ccg.engine.HeadlessUnimplementedTextTripwire, b5ccg.model.EffectCensusChecker
Ledger status left behind: BLOCKED
Report path: .agent/REPORTS/2026-10-23-opencode-hermes-step-3-7-flash-free-01-B5-0107.md

## Vision capability

Vision test: PASS - native vision_analyze - C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif.
Cited from .agent/VISION.md.

## Work performed

Claimed B5-0107 (engine scope) and investigated the effect schema, vocabulary, and data flow needed to express the printed Vorlon Enhancement (mark requirement, stat-threshold condition, replacement operation, traits field). Read the following source files:

- b5ccg/src/b5ccg/engine/effect/EffectEntry.java
- b5ccg/src/b5ccg/engine/effect/EffectOperation.java
- b5ccg/src/b5ccg/engine/effect/EffectPrimitive.java
- b5ccg/src/b5ccg/engine/effect/EffectRegistry.java
- b5ccg/src/b5ccg/engine/effect/EffectLoader.java
- b5ccg/src/b5ccg/engine/effect/EffectTarget.java
- b5ccg/src/b5ccg/engine/effect/EffectKind.java
- b5ccg/src/b5ccg/engine/effect/EffectConditionType.java
- b5ccg/src/b5ccg/engine/effect/EffectRequirementType.java
- b5ccg/src/b5ccg/engine/effect/primitives/SimplePrimitive.java
- b5ccg/src/b5ccg/engine/effect/primitives/StatPrimitives.java
- b5ccg/src/b5ccg/engine/effect/primitives/MarkPrimitives.java
- b5ccg/src/b5ccg/engine/CardEffects.java
- b5ccg/resources/cards/premiure.json (Vorlon Enhancement entry)
- b5ccg/resources/effects/effects-v0.json

No .java, .json, rulebook or census file was edited.

## Blockers

### Primary blocker: B5-0103 dependency

The acceptance clause for B5-0107 states: "the v0 vocabulary expresses the printed card, the schema has a traits field, and the effect data is re-derived from the corrected pool after B5-0103."

B5-0103 ("Card-pool rewrite from the diff") is OPEN in the ledger and has no report or claim. Its scope is `resources`. The current card pool (premiere.json / deluxe.json) still carries the old paraphrase text, not the printed text. The task text itself notes that "the card pool has no traits field at all, so a printed trait cannot be carried."

Because B5-0103 is not DONE, the "corrected pool" the acceptance names does not exist, and the effect data cannot be re-derived from it. This row is therefore blocked by an upstream dependency outside this session's scope.

Reading applied: literal reading of the acceptance clause. Rejected reading: treat "re-derived from the corrected pool after B5-0103" as a future instruction rather than a hard prerequisite. The literal reading is the one that changes the fewest files and risks the least: it stops short of producing effect data that would have to be thrown away or silently revised once B5-0103 lands.

Kind: MECHANICAL. The documents decide the acceptance clause literally requires B5-0103 to be DONE first.

### Secondary observation: pre-existing red gate

RUN_TESTS=1 sh compile.sh exits 1 with failing-name set:
  - b5ccg.engine.HeadlessUnimplementedTextTripwire
  - b5ccg.model.EffectCensusChecker

This is the same red gate that blocked B5-0098 earlier in this session. The failures are outside the baseline recorded in AGENTS.md section 4 (AES, AIJ, MINES-fleet, MINES-roundtrip). This row changed no code, so the red gate is not caused by this work.

## What would unblock the row

1. B5-0103 must be flipped to DONE (card-pool rewrite complete, pool carries printed text and traits fields).
2. The pre-existing gate failures must be repaired by their owners.

Once both are true, the remaining work is:
- add missing primitives (mark requirement, stat-threshold condition, replacement operation) to the v0 registry;
- add a `traits` field to the effect-entry schema;
- re-derive effect data from the corrected pool.

## Advisory interpretation

The dependency chain is advisory pending independent assessment. A later reviewer from a different model family should confirm that the literal reading of the acceptance clause is correct, or decide that the effect data should be derived from the current pool with a clear re-derivation note for after B5-0103.

## Contracts

- run-dup-census.ps1: PASS (0 duplicates)
- check-citations.ps1: PASS
- lint-ledger.ps1: PASS (112 rows)
