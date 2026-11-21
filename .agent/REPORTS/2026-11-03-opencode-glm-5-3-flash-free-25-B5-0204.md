---
document:
  title: "B5-0204 - Repair the process-tax measurement instrument (Report-cell placeholder crash)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (GLM)", version: "opencode-glm-5-3-flash-free-25"}
  created_date: "2026-11-03"
  last_modified_date: "2026-11-03"
  last_modified_by_llm: {name: "opencode (GLM)", version: "opencode-glm-5-3-flash-free-25"}
  assessor_llm: none
---

# B5-0204 - Repair the process-tax measurement instrument (Report-cell placeholder crash)

## Why this row exists

With B5-0203's `[D6]` fix landed, the B5-0203 gate run reached the B5-0044
tooling probes for the first time and `test-process-tax-measurement` failed:
the instrument `measure-process-tax.ps1` aborted with *"the measurement could
not be taken: Illegal characters in path"* (exit 2 refusal, so no clean
reading). Because the gate refuses on any red tooling probe, this alone kept
`RUN_TESTS=1 sh compile.sh` from exiting 0 — a second, independent blocker on
top of B5-0203's. This row was created for it (scope `tooling,docs`) rather
than patched silently.

## Root cause (measured, not inferred)

* DONE row B5-0186's Report cell carried the unexpanded placeholder
  `.agent/REPORTS/2026-11-03-<agent-id>-B5-0186.md` (left by a flip that did
  not resolve the agent id).
* `measure-process-tax.ps1` under `$ErrorActionPreference='Stop'` treats each
  DONE row's Report cell as a filesystem path; `<` and `>` are illegal Windows
  path characters, so `Test-Path` throws `ArgumentException` and the whole
  measurement dies.
* Census of the Report cell (column 7) of every `B5-\d+` row in
  `.agent/TASK_LEDGER.md` for illegal path characters found exactly one
  offender: B5-0186. The real report exists:
  `.agent/REPORTS/2026-11-03-opencode-hy4-preview-free-04-B5-0186.md`.
* No tool-code change was needed: the instrument already handles a missing
  file as a coverage gap (probe checks exist for that path —
  "a capture that is locked for writing ... reported as a coverage gap, not
  hidden"); it only crashed on a path it could not even construct.

## Red evidence (B5-0044)

* Gate capture `.agent/REPORTS/evidence/GATE-B5-0203.txt` /
  `.agent/REPORTS/evidence/GATE-B5-0203-RED.txt`:
  `1  7413ms  FAIL  test-process-tax-measurement`, tooling probes 6 passed,
  1 failed, 13 checks 11 failures, gate exit non-zero.
* Direct reproduction: `powershell -File .agent/tools/measure-process-tax.ps1`
  printed the exit-2 refusal above; a sandboxed `Test-Path` on the placeholder
  path threw `Illegal characters in path`.

## Changes (tooling/docs scope)

* `.agent/TASK_LEDGER.md` B5-0186 Report cell in place:
  `2026-11-03-<agent-id>-B5-0186.md` →
  `.agent/REPORTS/2026-11-03-opencode-hy4-preview-free-04-B5-0186.md`
  (targeted exact-string edit; no other row touched).
* No `.ps1` tool source changed.

## Green evidence (B5-0044)

* `powershell -File .agent/tools/measure-process-tax.ps1` — exit 0, full
  measurement printed (KPI (a) 2.017 docs/row, KPI (b) 4295 B MET, KPI (c)
  table with denominators; verdicts judged by the 2026-10-22 owner ruling).
* Probe `.agent/tools/test-process-tax-measurement.ps1` — RESULT: PASS
  (29 checks, 0 failures), captured in
  `.agent/REPORTS/evidence/PROBE-B5-0204-procestax.txt`.
* In the final gate run (`.agent/REPORTS/evidence/GATE-B5-0205-FINAL.txt`) the
  probe line reads `PASS  test-process-tax-measurement`, tooling probes
  7 passed, 0 failed, and the whole gate exits 0 (see B5-0205 report for the
  data-authority half).

## Provenance / reviewer independence

Authored by opencode (GLM), agent id `opencode-glm-5-3-flash-free-25`, javac
25.0.4.1 recorded in the heartbeat. No different-family assessor was available
in this session; recorded as an unassessed revision per AGENTS.md §1.
