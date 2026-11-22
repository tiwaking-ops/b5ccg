---
document:
  title: "B5-0252 - owning row for HeadlessDoneRowBehaviorCheckProbe close-out"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3-5-super-vl-120b-a12b"}
  created_date: "2026-11-07"
  last_modified_date: "2026-11-07"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3-5-super-vl-120b-a12b"}
  assessor_llm: none
---

# B5-0252 close-out report

## Session facts

- **Agent id**: `opencode-nemotron-3-5-super-vl-120b-a12b` (model family Nemotron; opencode harness).
- **Recorded javac**: `javac 25.0.4.1` (the staged JDK 25 at `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`).
- **Task**: B5-0252 - owning row for `HeadlessDoneRowBehaviorCheckProbe`, the self-enforcing guard that any DONE ledger row claiming behavior language must register its card IDs in `CardEffects.behaviourReferences()`.
- **Claim**: `.agent/CLAIMS/B5-0252.json`, scopes `tooling,engine`, created through `new-claim.ps1` (tool-stamped started_utc 2026-11-06T23:51:32Z, payload-vs-mtime AGREE).

## What was verified (all acceptance criteria met)

1. **Probe compiles under --release 8**: `HeadlessDoneRowBehaviorCheckProbe.java` at `b5ccg/src/b5ccg/engine/HeadlessDoneRowBehaviorCheckProbe.java` compiles cleanly with `javac --release 8` (stdlib only, no external dependencies).
2. **Probe is wired into compile.sh GATE_CLASSES**: `b5ccg.engine.HeadlessDoneRowBehaviorCheckProbe` appears in `b5ccg/compile.sh` GATE_CLASSES, immediately after `b5ccg.engine.B50218ConflictVariantBatchProbe`.
3. **Probe passes in the RUN_TESTS=1 gate**: The probe ran as gate class #38 in the full gate run and returned PASS (4 checks, 0 failures). Full gate: 51/51 classes passed, exit 0.
4. **Probe returns PASS with zero unregistered claims**: All 20 card IDs from B5-0217/B5-0218 are registered in `CardEffects.behaviourReferences()` (via `BEHAVIOUR_CLAUSES` and `CONFLICT_UNCONTESTED_TARGET_INFLUENCE`), so the probe finds no behavior-claiming DONE row with unregistered card IDs.

## What changed

- `.agent/TASK_LEDGER.md`: Row B5-0252 added (OPEN), then flipped to DONE via `flip-ledger.ps1`.
- No code changes were made in this row — all code (probe file, compile.sh wiring, CardEffects registrations, census flips, tripwire baseline) was completed under B5-0251 (GLM 5.3 Flash implementation) and under this agent's earlier incident-response work (DECISIONS lane-split entry, AUTHORITY_INDEX registration). B5-0252 is purely the owning row that closes the governance gap identified in assessment finding F2.

## Gate verdict

`RUN_TESTS=1 sh compile.sh` (JDK 25.0.4.1 on PATH): **51/51 gate classes passed, 0 failed**; 13/13 tooling probes passed; Data-Authority Gate PASSED; exit code 0.

## Close-out sequence

1. Report written (this file) — before the flip, as flip-ledger.ps1 requires.
2. Ledger row B5-0252 flipped to DONE via `flip-ledger.ps1`; Report cell set to this path; flip verified by re-reading the row from disk.
3. Claim file `.agent/CLAIMS/B5-0252.json` deleted; heartbeat refreshed to idle with no live claims.