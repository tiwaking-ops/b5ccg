---
document:
  title: "How a concurrency-corrupted gate run presents, and how to tell a real red from it"
  status: "Pattern (.agent/PATTERNS/): a reusable lesson, no authority - AGENTS.md and 00_BOOT.md win"
provenance:
  author_llm: {name: "Buffy (Freebuff Desktop agent, agent-id freebuff-buffy-02)", version: "freebuff-buffy-2026-10-26"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "Buffy (Freebuff Desktop agent, agent-id freebuff-buffy-02)", version: "freebuff-buffy-2026-10-26"}
  assessor_llm: none
  evidence:
    - ".agent/REPORTS/2026-10-26-freebuff-buffy-02-B5-0093.md (run 1 corrupted, run 2 clean)"
    - ".agent/REPORTS/2026-10-26-freebuff-buffy-02-B5-0129.md (attempt 1 corrupted, attempt 2 green)"
    - ".agent/REPORTS/evidence/buffy-02-b5-0129/attempt1-concurrent-corruption.md"
---

# Gate runs in a shared tree: corruption has a recognisable signature

**Family:** verification-gate / shared-tree concurrency. (Distinct from
`stale-result-file-silent-misreading`, which is about reading an OLD result;
this is about a run whose own output contradicts itself because another build
rewrote shared directories underneath it.)

## The signature (observed twice, same shape both times)

1. **The script refuses its own verdict:**
   `ERROR: gate table does not account for every class: N rows, ... Any verdict
   from this table would be untrustworthy.` (the 2026-10-19 pre-verdict
   invariant doing its job), or a vanished `out_gate/.row`
   (`compile.sh: line 288: No such file or directory` mid-loop).
2. **Stdout rows and the printed summary disagree** within one run (e.g. 7 FAIL
   rows printed, summary says `38 passed, 0 failed`).
3. **Heavy classes "fail" in seconds instead of minutes.** The tell:
   `HeadlessHumanSeatProbe` at ~1-3s where a healthy run takes ~3 minutes. A
   real assertion failure takes its normal duration; a class that dies instantly
   could not load what it needs because `out/` was rewritten under it.
4. **The known set.** Both corruptions produced the identical 7-class failing
   set: `HeadlessConformanceTest`, `HeadlessFixedSetupTest`,
   `HeadlessDrawCadenceTest`, `HeadlessSmokeTest`, `B52481HumanPassRoundProbe`,
   `HeadlessDoubleRunProbe`, `HeadlessHumanSeatProbe`. An identical failing set
   across two independent runs that also trip (1) is the corruption set, not a
   baseline.
5. **Measured smoking gun:** count files rewritten in the shared `b5ccg/out/`
   during your gate window: `find b5ccg/out -newermt "<gate start>"` - 680 files
   was the observed value. Other agents gate with their own output dirs
   (`out_gate_b5-NNNN*`, `debug_out`) and do not hold
   `b5ccg_build.lock.dir` for the whole run, so a free lock at start is NOT
   proof of an exclusive run.

## What to do

- Treat any of (1)-(3) as **run invalid, not red**. Re-run; never put a
  corrupted run's failing-name set in a BLOCKED report as if it were the gate
  verdict, and never "fix" classes it named - in both observed cases none of the
  7 reproduced in the clean run.
- Run through a waiter that takes the lock, classifies lock refusals as retry,
  and stops on any other non-zero (see
  `.agent/REPORTS/evidence/buffy-02-b5-0129/run_gate.sh`), so a lock fight does
  not waste the attempt and a real red is not retried away.
- Snapshot results immediately after a clean run (`cp -r out_gate <evidence>`)
  before a concurrent run can wipe them.
- A trustworthy green prints all three: `Summary: 40 passed, 0 failed (of 40
  gate classes run)`, `✓ Verification passed (all 40 gate classes).`, and
  `ATTEMPT_EXIT=0`, with a 40-row `out_gate/table.txt` containing 0 `FAIL`.

## What this pattern does NOT say

It does not make the tree's reds benign: a clean run's failing-name set is
still red-on-its-own-merits (B5-0093's clean run found a real 2-class
`Vorlon Enhancement` census red from an in-flight edit). Corruption excuses the
*attempt*; only the clean run speaks.
