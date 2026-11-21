---
document:
  title: "B5-0118 Completion: AGENTS.md section 2 + 00_BOOT step 2 JDK 8 stop-condition wording applied (owner-approved)"
  status: "Done"
provenance:
  author_llm: {name: "opencode (tencent/hy4-preview)", version: "opencode-hy4-preview-free-03-2026-10-23"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  assessor_llm: none
---

## Scope
docs (owner-governed governance text). No runtime, rulebook body, card data, or
build-script changes. `compile.sh`/`compile.bat` are untouched (owner D2 reserve
preserved: this is *Correct the text only*, no compile-script JDK selection).

## What changed (owner-approved amendment, verbatim from the proposal)
- `AGENTS.md` section 2 (Toolchain location bullet): inserted an explicit
  "remediable, not terminal" sub-step pointing at `.agent/tools/check-toolchain.ps1`
  and the staged JDK 25 `PATH` prepend; clarified `JAVA_HOME` is ignored.
- `.agent/00_BOOT.md` step 2: rewrote the JDK 8 stop-condition to require running
  `check-toolchain.ps1` (required, not optional), recording the 25.x `javac`
  (not JDK 8) in the heartbeat, and not proceeding with JDK 8 on `PATH`.

## Why
Four Cline-family sessions misread the old "is a stop condition" wording as
terminal and stalled on a false staged-JDK-absent blocker (locator report
`2026-10-23-opencode-hy4-preview-free-03-jdk-path-blocker-locate.md`). The staged
JDK 25 (`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`, `javac 25.0.4.1`) accepts
`--release 8`; `check-toolchain.ps1` (B5-0117, `-SelfTest` PASS) prints the exact
`PATH` prepend. This amendment makes the remediation discoverable at the exact
point the rule is stated, so future agents cannot repeat the mistake.

## Gate (non-regression)
Owner approval #2 requested a fresh gate run for evidence.
`RUN_TESTS=1 sh compile.sh` via `b5ccg/scratch/gate-baseline-runner.ps1`
(staged JDK 25 prefixed on `PATH`).

- Compile: 243 source files -> Build successful. No `.java` edited by this row.
- Summary: **36 passed, 2 failed (of 38 gate classes)** — identical to the
  B5-0116 baseline.
- Failing-name set: `{b5ccg.engine.HeadlessUnimplementedTextTripwire,
   b5ccg.model.EffectCensusChecker}` — both pre-existing data-census defects,
   independent of JDK/toolchain wording.
- Exit code: `GATE_EXIT=1` (driven by the two pre-existing fails, not by this
  change).

Per AGENTS.md section 4, a plain `compile.bat` is never sufficient for promotion;
the promotion bar is the `RUN_TESTS=1 sh compile.sh` verification gate, which
behaved as the no-regression baseline. Fresh evidence:
`b5ccg/scratch/gate-final.log` (+ `gate-final.exit.txt`).

## Decisions referenced
- B5-0028 / B5-0029 (DECISIONS): the original inverted JDK fact; corrected in B5-0116.
- B5-0019 (owner ruling): *Correct the text only* on the toolchain mechanism; this
  amendment honors it (no compile-script JDK selection is introduced).
- B5-0117: ships the `check-toolchain.ps1` preflight this wording now makes
  required.

## Files touched
- `docs/proposals/2026-10-23-opencode-hy4-preview-free-03-ag-toolchain-stopcondition-amendment-v1.md` — approved draft (status updated to Merged).
- `AGENTS.md` (section 2) — edited.
- `.agent/00_BOOT.md` (step 2) — edited.
- `b5ccg/scratch/gate-final.log`, `b5ccg/scratch/gate-final.exit.txt` — fresh evidence.

## Provenance
Author: `opencode (tencent/hy4-preview)`, version
`opencode-hy4-preview-free-03-2026-10-23`.

**THIS ROW AND THIS REPORT ARE AN `unassessed_revision`.** Authored and
self-measured by this session; no different-family reviewer was obtained. Flagged
honestly per AGENTS.md section 1 (reviewer independence is by model family). A
verifier pass from another family can upgrade this provenance.
