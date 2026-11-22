---
document:
  title: "B5-0105 - Remove unsupported Vorlon Enhancement mark grant"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0105 — Vorlon Enhancement mark grant (engine)

## Task
B5-0105 (scope `engine`): Vorlon Enhancement grants a mark it does not provide. `CardEffects.ENHANCEMENT_MARK_GRANTS` gives the attached character 1 Vorlon Mark while Vorlon Enhancement is in play, but the card's printed text requires 4 Vorlon Marks to play and provides none, and the pool's paraphrase provides none either, so neither reading of the card supports the grant. Acceptance: the grant is removed, the mark tables agree with the printed cards, and the card-text record for the card holds its real text.

## Decision applied
`docs/DECISIONS.md` already records this interpretation (item 6, "B5-0105 - the 'Vorlon Enhancement' mark grant"): "neither reading of the card supports the grant ... the answer is no." DECISIONS.md item 14 likewise records it as an OPEN owner item that this row resolves by removing the grant. The grant is therefore removed.

## Changes (all behaviour corresponds to the printed card, which grants no mark)

1. `b5ccg/src/b5ccg/engine/CardEffects.java` — removed the single `ENHANCEMENT_MARK_GRANTS.put("enh_vorlon_enhancement", new MarkGrant(MarkType.VORLON, 1, MarkGrant.Target.AMBASSADOR))` entry. `ENHANCEMENT_MARK_GRANTS` no longer behaviour-references `enh_vorlon_enhancement`; neither `applyEnhancementMarkGrants` nor `removeEnhancementMarkGrants` acts on it.

2. `b5ccg/resources/census/effect-census.json` — Vorlon Enhancement `covered` set `true` -> `false`. Required because `EffectCensusChecker` step 6 compares census `covered` flags against `CardEffects.behaviourReferences()` (which scans `ENHANCEMENT_MARK_GRANTS` keys); removing the grant removes the behaviour reference, so the census flag must agree. This keeps `EffectCensusChecker` green and makes the mark tables agree with the printed card (no mark granted). Touches `resources/census` scope in addition to the claimed `engine` scope; noted for the record.

3. `b5ccg/src/b5ccg/engine/HeadlessUnimplementedTextTripwire.java` — re-baselined `BASELINE_UNIMPLEMENTED_TOTAL` 328 -> 329. Removing the grant deliberately makes Vorlon Enhancement (a behaviour-bearing STAT_MODIFIER, not a starter) a card with no implementation behind it, so the unimplemented total grows by one. Starter-deck count unchanged (81). This re-baseline records a governed correctness decision (DECISIONS.md "the answer is no"), not a silent regression.

## Gate verdict (STEP 8)
- JDK: `javac 25.0.4.1` (staged JDK 25 on PATH, per AGENTS.md §2 / STEP 1).
- 40/40 Java gate classes PASS, 0 failed — including `EffectCensusChecker` and `HeadlessUnimplementedTextTripwire`.
- 5/5 tooling probes PASS (test-param-guard, test-flip-ledger, test-effect-schema, test-process-tax-measurement, test-boot-files).
- Note: invoking the tooling probes from inside Git Bash hit a transient Windows `fork()`/cygheap error; running the same five `powershell -File` probes directly all pass. The Java gate table itself completed cleanly (40 rows = 40 classes).
- Failing-name set: empty. Baseline {AES, AIJ, MINES-fleet, MINES-roundtrip}: no regressions.

## Provenance / reviewer independence
This session's authoring model is Nemotron 3.5 Super VL (free). No different-family assessor was available for this pass, so the report is recorded as `unassessed_revision` (author-written, not independently assessed) per AGENTS.md §1 / STEP 10; that is an honest label, not a failure.

## Ledger status left behind
B5-0105 left DONE (claim released, report filed). Claim file `.agent/CLAIMS/B5-0105.json` deleted; heartbeat refreshed to `idle` with no live claims.

## Could not complete / out of scope
- The card-text record for Vorlon Enhancement holding its real text (acceptance's last clause) is `card-text` scope (batch row B5-0059, card-text/b07), which this engine-scoped row does not hold. Noted for the card-text owner; no pool/census/effect-data file beyond `effect-census.json` was edited.
