---
document:
  title: "B5-0049 - rule-coverage.ps1 exits 2 with gate log not found"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-05)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-05)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Task: B5-0049 (scope: tooling)

**Acceptance:** the tool runs to completion and prints the coverage of the cited rule IDs against docs/RULE_COVERAGE_MAP.md, and the gate log it reads is named in the output.

## Defect found

`.agent/tools/rule-coverage.ps1` exited 2 with `[WP-18c] EXIT 2: gate log not found: <unset>`, so no coverage report could be produced at all.

Root cause: when `-GateLog` was not passed, auto-discovery of the newest `*_gate.log` in the repo root was placed **after** `[System.IO.File]::ReadAllLines($GateLog)` (the read at the top of the gate-log section). With `$GateLog` unset, `ReadAllLines` received a null path and crashed before any fallback could run.

A secondary defect: map check names were compared raw against normalized gate-log keys. Gate log `[TAG] description: PASS/FAIL` lines were normalized (e.g. `[GRP] ...` -> `[...` by `Normalize-CheckName`), but map entries were looked up un-normalized, so even a populated gate log reported all 83 mapped checks as "not in the gate log".

## Change made (small diff, tooling scope only)

1. Moved gate-log auto-discovery to **before** `ReadAllLines`, so an unset `-GateLog` resolves to the newest `*_gate.log` first. If no gate log exists anywhere, exit 2 prints `gate log not found: <unset>` and advises how to capture one.
2. Normalized map `CheckName` through `Normalize-CheckName` before the `ContainsKey` lookup against the gate-log dictionary, so `[TAG]`-prefixed map entries match their normalized gate-log keys.

## Verification

- `rule-coverage.ps1 -GateLog _b5-0013_gate.log` exits 0, names the gate log, prints coverage (22.8%, 13 covered / 57 denominator).
- `rule-coverage.ps1` (no args, auto-discovery) exits 0, names `b5-0067-me3_gate.log`, prints coverage.
- Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 `javac 25.0.4.1` on PATH, Git Bash) exits 0: 40 gate classes passed, 0 failed; 4 tooling probes passed, 0 failed.

## Scope note

Pure tooling fix under `.agent/tools/`; no `.java`, JSON, census, or rulebook changes. No DECISIONS.md entry required (no rule interpretation). No new `.md` at repo root.

## Claim released

B5-0049 left DONE after report write + ledger flip. Claim file deleted, heartbeat refreshed to idle.
