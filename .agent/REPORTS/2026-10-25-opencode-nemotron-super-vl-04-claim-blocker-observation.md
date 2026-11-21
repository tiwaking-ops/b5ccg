---
document:
  title: "Claim blocker observation: new-claim.ps1 B5-0048 scope-overlap defect"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL 120B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Observation

No row could be claimed in this session. The `new-claim.ps1` tool (`.agent/tools/new-claim.ps1`) refuses every claim attempt with `[B5-0048] REFUSED: scope overlap detected`, even though no live claim holds any of the attempted scopes.

## Defect

File: `.agent/tools/new-claim.ps1`, lines 232-234 (B5-0048 scope-overlap guard).

The guard scans ALL `.json` files under `.agent/CLAIMS`, excluding only the current task's own `.json` and `.RELEASED.json`. It does NOT exclude `.RELEASED.json` files from OTHER tasks. Those released claim files are parsed as if they were live claims, producing false scope conflicts.

Measured: released claim files such as `B5-0026.RELEASED.json`, `B5-0027.RELEASED.json`, etc. (about two dozen files) are all scanned and treated as potential conflicts, even though they are released, not live.

## One-line fix candidate

In `new-claim.ps1` line 233-234, change the `Where-Object` filter to exclude ALL `.RELEASED.json` files, not just the current task's:

```powershell
Where-Object { $_.Name -ne ($TaskId + '.json') -and $_.Name -notmatch '\.RELEASED\.json$' }
```

## Scope

This is a tooling-scope defect. No row was claimed in this session, so the fix was not attempted (defect found outside any claimed scope, per STEP 0: "Do not fix it and do not ask about it").

## Rows attempted

- B5-0035 (scope: engine,tooling,resources,docs) — refused
- B5-0049 (scope: tooling) — refused
- B5-0061 (scope: card-text/b09) — refused

All refused for the same reason. The census showed 67 OPEN rows, all UNCLAIMED or stale-live-claim, but none could be claimed due to this tool defect.

## Session result

No claim made. No row worked. No row flipped. Heartbeat refreshed to `idle` with no live claims. Session ending without a claimed task.
