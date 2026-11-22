# B5-0129 session gate attempt 1 - concurrency corruption (evidence preserved by transcription)

The raw log of this attempt was overwritten by attempt 2 of the same runner
(`: > "$LOG"` truncates at start), so the captured terminal output is transcribed
here verbatim as observed. Attempt 1 ran `RUN_TESTS=1 sh compile.sh` starting
2026-10-25T21:34:37Z (runner `.agent/REPORTS/evidence/buffy-02-b5-0129/run_gate.sh`).

## What attempt 1 printed (verbatim, in order)

```
Summary: 38 passed, 0 failed (of 40 gate classes run)
Total gate time: 126786ms
Per-class logs: out_gate/

ERROR: gate table does not account for every class: 38 rows,
       38 pass + 0 fail, expected 40 classes.
       Any verdict from this table would be untrustworthy.
ATTEMPT_EXIT=1
CLASSIFY=COMPLETED_NONZERO fails=7
1      10671ms  FAIL       b5ccg.engine.HeadlessConformanceTest
1      431ms    FAIL       b5ccg.engine.HeadlessFixedSetupTest
1      1227ms   FAIL       b5ccg.engine.HeadlessDrawCadenceTest
1      2224ms   FAIL       b5ccg.engine.HeadlessSmokeTest
1      2890ms   FAIL       b5ccg.engine.B52481HumanPassRoundProbe
1      1405ms   FAIL       b5ccg.engine.HeadlessDoubleRunProbe
1      1651ms   FAIL       b5ccg.engine.HeadlessHumanSeatProbe
```

(These lines were emitted both by the run's own stdout rows and appended by the
runner's classifier grep; the stdout summary and the stdout rows disagreed with
each other, which is itself the corruption signature.)

## Why this is corruption, not a verdict

1. **The script itself refuses the verdict**: "Any verdict from this table would
   be untrustworthy" - the pre-verdict invariant (added 2026-10-19, see
   `docs/DECISIONS.md` "Gate made trustworthy, then greened") caught a
   38-row/40-class table.
2. **The failing durations are crash signatures, not test failures**:
   `HeadlessHumanSeatProbe` completed in **1651ms** where a healthy run takes
   ~3 minutes (the operator prompt records it at ~3 min; session-1's clean run
   showed it passing in minutes). `HeadlessConformanceTest` at 10671ms with a
   FAIL, immediately re-run as PASS in 15345ms in attempt 2.
3. **A second build rewrote the shared `out/` mid-run**: at 21:41:47Z,
   `find b5ccg/out -newermt "2026-10-25 21:34"` counted **680 class files**
   written during my 21:34:37-21:36:47Z gate window. The lock directory was
   free at 21:41:47 (their build done), i.e. two builds overlapped; this tree
   carries other gate invocations with their own output dirs
   (`out_gate_b5-0107*`, `debug_out` at 21:05), so at least one other agent is
   gating concurrently without holding `b5ccg_build.lock.dir` throughout.
4. **Same signature as a known-corrupted run**: session 1 of this agent
   (B5-0093, report `.agent/REPORTS/2026-10-26-freebuff-buffy-02-B5-0093.md`)
   recorded an identical 7-class failing set under a concurrent wipe of
   `out_gate/`; none of those 7 reproduced in its clean isolated run.

Conclusion recorded in the session report: attempt 1 is a CONCURRENCY
ARTIFACT, not gate truth. The verdict for B5-0129 rests on the next clean run.
