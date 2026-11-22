---
document:
  title: "B5-0244 - the gate's tooling-probe set is now an invariant: a missing or removed probe fails the gate instead of being skipped silently"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free", family: "DeepSeek", agent_id: "opencode-deepseek-v4-1-flash-04"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}
  assessor_llm: none
  agent_id: "opencode-deepseek-v4-1-flash-04"
  claim: ".agent/CLAIMS/B5-0244-opencode-deepseek-v4-1-flash-04.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free"}, date: "2026-11-06", change: "the compile.sh completeness invariant, check-probe-set.ps1, test-probe-completeness.ps1 and this report", note: "no different-model-family reviewer ran over this revision in this session; recorded as unassessed per AGENTS.md section 1. The row itself was opened by the GLM pass-3 audit (B5-0238)."}
---

# Outcome: DONE

Task B5-0244, scope `tooling`. Agent id `opencode-deepseek-v4-1-flash-04`.
`javac -version` recorded verbatim at boot: `javac 25.0.4.1`.

## The defect (measured by the GLM pass-3 audit, B5-0238)

`b5ccg/compile.sh` declared its PowerShell probes in `TOOL_PROBES` and then ran
them with a silent skip:

```sh
for probe in $TOOL_PROBES; do
  [ -f "$probe" ] || continue          # a missing file is skipped, not reported
  ...
done
echo "Tooling probes: $TOOL_PASS passed, $TOOL_FAIL failed"
if [ "$TOOL_FAIL" -gt 0 ]; then exit 1; fi
```

and the whole block was guarded by
`if command -v powershell ... && [ -f "../.agent/tools/test-param-guard.ps1" ]; then`.
So the gate could not tell a complete probe run from a silently shrunk one:

* deleting a declared probe file -> it is skipped, the rest pass, `11 passed, 0
  failed`, exit 0;
* removing an entry from `TOOL_PROBES` -> it is never seen, same `11 passed`,
  exit 0;
* deleting `test-param-guard.ps1` -> the entire probe section is skipped, no
  summary line at all, exit 0.

A guard that cannot fail is not a guard. GLM measured the second case directly:
with `test-boot-files` removed from the list the gate printed `Tooling probes:
11 passed, 0 failed` and exited 0 on an otherwise clean tree.

## The fix

Three parts, all `tooling`:

1. **`.agent/tools/check-probe-set.ps1` (new).** The invariant as a callable
   check: every declared probe file must exist, and the declared count must
   equal `-Expected`. Exit 0 complete, 1 incomplete, 2 bad input.
2. **`.agent/tools/test-probe-completeness.ps1` (new, in `TOOL_PROBES`).** The
   probe: 8 checks, its own red state, described below.
3. **`b5ccg/compile.sh`.** The probe section now (a) is no longer gated on
   `test-param-guard.ps1` existing, so it cannot be skipped wholesale; (b) calls
   the checker *before* running any probe and exits 1 if the set is incomplete;
   (c) drops the silent-skip line; (d) counts the probes it actually ran and
   exits 1 if that is not `TOOL_PROBE_EXPECTED`; (e) adds
   `TOOL_PROBE_EXPECTED=13` next to `TOOL_PROBES`, so adding or retiring a probe
   is a single edit that must touch both.

The summary line `Tooling probes: N passed, M failed` is unchanged (other
readers quote it); a new line reports coverage.

## Red-then-green

`test-probe-completeness.ps1`, run standalone:

```
PASS  G live set of 13 passes (expected 13)
PASS  R1 a probe removed from the list is caught
PASS  R2 an inflated expected count is caught
PASS  R3 a nonexistent probe appended to the list is caught
PASS  R4 a missing probe file is caught even at the right count
PASS  S1 compile.sh calls check-probe-set.ps1
PASS  S2 live declared count 13 equals TOOL_PROBE_EXPECTED 13
PASS  S3 the silent missing-probe skip is gone from compile.sh
RESULT: PASS (8 checks, 0 failure(s))
```

R1-R4 exercise the real checker as a process; S1-S3 read `compile.sh` and
require the wiring. Without the fix the probe cannot pass: the checker does not
exist and S1/S3 fail.

The exact stanza `compile.sh` executes was also run with a mutated list (the
harness is byte-identical to lines 414-421 of the gate):

```
C1 one entry removed: FAIL-AS-REQUIRED (exit 1): FAIL: 12 probe(s) declared but 13 expected; update TOOL_PROBE_EXPECTED and this count together
C2 missing probe file: FAIL-AS-REQUIRED (exit 1): FAIL: 1 declared probe file(s) missing from disk: ../.agent/tools/no-such-probe-b50244.ps1
C3 live complete set: PASS (exit 0): PASS: 13 probes declared, all present, equal to the expected 13.
```

`sh -n b5ccg/compile.sh` is clean.

## Full gate

Run on the final close-out tree (after the row was flipped DONE and the claim
released), `RUN_TESTS=1 sh compile.sh`, exit 0:

```
Summary: 44 passed, 0 failed (of 44 gate classes run)
PASS: 13 probes declared, all present, equal to the expected 13.
Tooling probes: 13 passed, 0 failed
Tooling probe coverage: 13 of 13 declared probes ran
[PASS] Data-Authority Gate PASSED
[PASS] designation check has a proven red state (4 rejected, 2 accepted)
```

## Why this row has no DECISIONS entry

AGENTS.md section 4(3) requires a DECISIONS record for a *promotion*. This is a
harness invariant, not a proposal becoming truth, and it interprets no rulebook
text. The only sanctioned appender, `.agent/tools/new-decisions-entry.ps1`,
refuses a body that carries no resolving `RB:` id (it would need a citation that
does not exist for a gate change). Rather than manufacture one -- the practice
B5-0231, B5-0227 and the B5-0237 note all explicitly refuse -- the change is
recorded here and in the ledger row. The appender's inability to log a
non-interpretation decision is itself worth a row; it is why B5-0237 was left
`SUPERSEDED` rather than `DONE`.

## Not done here

* `b5ccg/compile.bat` runs no tooling probes at all (it has no `TOOL_PROBES`
  block), so it neither has the hole nor the fix. Aligning the two build
  entry points is a separate change.
* The invariant fires after the 44 Java gate classes, so a broken probe set is
  reported at the end of a ~6 minute run rather than at the start. Moving the
  existence/count check ahead of the class loop would fail faster; it also
  restructures the gate's output ordering, so it was left out.

## Reproduce

```
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/test-probe-completeness.ps1
# the checker on the live set (run from b5ccg/): pass
powershell -NoProfile -ExecutionPolicy Bypass -File ../.agent/tools/check-probe-set.ps1 -ProbeList "$(sed -n 's/^  TOOL_PROBES="\(.*\)"$/\1/p' compile.sh)" -Expected 13 -RepoRoot "$PWD"
RUN_TESTS=1 sh b5ccg/compile.sh    # expect "Tooling probes: 13 passed, 0 failed" and coverage 13 of 13
```
