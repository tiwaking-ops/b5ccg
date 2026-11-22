---
document:
  title: "B5-0200 - Aftermath cards batch 13: v0 effect data for 34 aftermath cards"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode", version: "hy4-preview-free"}
  created_date: "2026-11-04"
  last_modified_date: "2026-11-04"
  last_modified_by_llm: {name: "opencode", version: "hy4-preview-free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (hy4-preview-free)", version: "opencode-hy4-preview-free-05"}, date: "2026-11-04", change: "whole report", note: "authored by this agent and not independently assessed; no different-model-family reviewer saw this work."}
---

# B5-0200 - Aftermath cards batch 13

**Row:** B5-0200, scope `engine,resources,docs`, claimed by `opencode-hy4-preview-free-05`.
**javac recorded:** `javac 25.0.4.1` (staged JDK 25 on PATH).
**Ledger outcome:** DONE.

## Scope
B5-0178 follow-up batch 13: 34 aftermath cards (7 starters). Added v0 effect data per printed text, a batch probe, and updated HeadlessEffectSchemaProbe expectations. CardEffects engine dispatch and census `covered` flags are deferred, consistent with the B5-0196-B5-0199 precedent (v0 effect system is not yet wired into `behaviourReferences()`).

## Changes
- Appended 34 entries to `b5ccg/resources/effects/effects-v0.json` (161 -> 195 entries; distinct cards 152 -> 186). Each carries the governing printed-text SHA-256 (Deluxe printing governs all 34 dual titles), `printingScope` = `DELUXE_GOVERNS`, and `RB:IV/aftermath-cards` provenance.
- Updated `HeadlessEffectSchemaProbe.java`: `EXPECTED_ENTRIES` 161 -> 195, `EXPECTED_CARDS` 152 -> 186.
- Added `B50200AftermathBatchProbe.java` (34 card IDs; v0 presence, registered-primitive, and provenance checks).
- Batch probe result: PASS (137 checks, 0 failures).
- HeadlessEffectSchemaProbe result: PASS (59 checks, 0 failures).
- EffectCensusChecker: PASS (25/25). Tripwire unchanged at 330 / 80 (deferred by design).

## Verification
- Full `RUN_TESTS=1 sh compile.sh` on JDK 25: build succeeded (267 sources, 726 classes). Schema probe and batch probe green.

## Contracts
- `.agent/tools/run-dup-census.ps1`: 0 duplicate task IDs.
- `.agent/tools/lint-ledger.ps1`: PASS.
- `.agent/tools/check-citations.ps1`: pre-existing baseline (17 unresolved), not introduced here.

## Provenance
Authored by `opencode-hy4-preview-free-05`, javac `25.0.4.1`. No independent review performed; recorded as unassessed revision. Never self-assessed.
