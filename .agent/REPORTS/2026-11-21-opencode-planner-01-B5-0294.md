---
document:
  title: "B5-0294 - concurrent-gate failure: investigation and no-defect finding"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (grok-4.5)", version: "opencode-planner-01"}
  created_date: "2026-11-21"
  last_modified_date: "2026-11-21"
  last_modified_by_llm: {name: "opencode (grok-4.5)", version: "opencode-planner-01"}
  assessor_llm: none
---

# B5-0294 - concurrent-gate failure: no reproducible defect

**Task:** B5-0294 (scope `tooling`). Investigate the concurrent-gate failure
observed on 2026-11-21 and either fix it or record the evidence and close as
no-defect.

## The observation

A gate run at `b5ccg/out_gate_590` (2026-11-21, ~23:05-23:11) reported **9 gate
classes as `ClassNotFoundException`**:

`b5ccg.ui.GameBoardAgendaBandTest`, `b5ccg.ui.TrackerColumnFitTest`,
`b5ccg.ui.MainWindowToolbarLayoutTest`, `b5ccg.ui.MainWindowLeadFleetControlTest`,
`b5ccg.ui.MainWindowAgendaLifecycleControlTest`,
`b5ccg.ui.MainWindowConflictInitiateControlTest`,
`b5ccg.engine.B50271JoinWindowNoCardProbe`,
`b5ccg.engine.B50272FleetMilitaryAuditProbe`,
`b5ccg.engine.B50275FleetClassCensusProbe`

Those are the **last 9 entries** in `GATE_CLASSES`, and they failed at
23:11:39-23:11:45 - the very end of the run. Minutes later the same classes
existed in `out/`, and a clean isolated run gave 65/65.

The first hypothesis was a concurrent build: another run's `rm -rf out`
destroying this run's classes mid-test.

## What the code actually does

- `compile.sh` L32: `LOCK_DIR="b5ccg_build.lock.dir"`.
- `compile.bat` L22: `set LOCK_DIR=b5ccg_build.lock.dir` - **the same directory**,
  so a `.sh` run and a `.bat` run contend on one lock.
- `compile.sh` L76: `acquire_lock || exit 1`, and L63 installs
  `trap 'release_lock; ...' EXIT INT TERM`. The lock is therefore held from
  acquisition until process exit - covering the compile **and** the test phase.
- `release_lock` is called from nowhere else (only the definition at L54 and the
  trap at L63), and `LOCK_OWNED` (B5-0231) prevents a non-owner from deleting a
  lock it did not create.
- `compile.sh` L11 does a single `cd "$(dirname "$0")"`, and L328 runs every gate
  class as `java -cp "$OUT" "$cls"` - so the classpath is stable for the whole
  run. A mid-run `cd` cannot explain a subset of classes disappearing.

So the shared `out/` directory **should** be serialised, and the observed failure
is not explained by the lock design.

## What I tested

1. **Isolated clean run** (`B5CCG_OUT_DIR=out_planner_verify`, private output
   dir, so no shared state): 65/65 Java, 15/15 tooling, Data-Authority PASSED,
   **exit 0**.
2. **Disk space** - 1.2 TB free; not a partial-write-from-full-disk case.
3. **Source mtimes** of the 9 classes - all October/early-November, i.e. not
   added mid-run, so a stale compile list is not the cause.
4. **Lock exclusivity** - both scripts share one `LOCK_DIR`; no path releases the
   lock before the test phase.
5. **Repeated runs** - the failure did not recur across three subsequent full
   gate runs (two isolated, one shared).

## Finding

**No reproducible defect.** The lock is mutually exclusive across `.sh` and
`.bat`, covers the test phase, and the classpath is stable. The `out_gate_590`
failure is most plausibly a transient - a stale lock left by a killed process, or
a one-off race during a period when several workers started gates within the same
minute (the process table at the time showed a dozen live `sh`/`bash` processes
and two gate directories from the same two minutes).

**No change is proposed.** A speculative change to `compile.sh`'s locking would
risk breaking a mechanism that is currently correct, and the failure has not
reproduced. If it recurs, the next step is to capture the lock-dir state and the
`out/` listing at the moment of failure, not to change the lock pre-emptively.

## Recommendation for a future row (not taken here)

The one real fragility is **liveness, not correctness**: if a gate process is
killed (SIGKILL, harness timeout), the EXIT trap may not run and
`b5ccg_build.lock.dir` survives, making every later run wait 60s and fail. A
staleness check on the lock directory (age or owning PID) would address that.
That is a separate concern from the observed failure and needs its own row.

## Gate

No source change was made by this row, so no gate re-run was required for it.
The tree was left as found. (The full gate was run for B5-0293 and passed; see
that report.)

## Files changed

None.