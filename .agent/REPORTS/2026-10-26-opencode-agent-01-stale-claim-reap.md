---
document:
  title: "Phase 1 stale-claim reap (prompt-unblock-tasks1.md) - B5-0026 and B5-0123, verdict: all three signals outside TTL, both reaped"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "z-ai/glm-5.3-flash-free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "z-ai/glm-5.3-flash-free"}
  assessor_llm: none
---

# Phase 1 - stale-claim reap record for `opencode-agent-01`

Contract per `prompt-unblock-tasks1.md` Phase 1: ID, holder, started_utc, TTL;
recorded values of mtime / heartbeat / report; verdict. All times UTC (host
local is UTC+13). Reaping was noted in `.agent/TASK_LEDGER.md` (from line 296)
BEFORE any rename, per 00_BOOT §9.

## Claim 1

| Field | Value |
| --- | --- |
| ID | B5-0026 (file `B5-0026-opencode-solar-mini4-05.json`) |
| Holder | `opencode-solar-mini4-05` |
| started_utc (file field) | `2026-10-25T09:59:59Z` — the FUTURE-SKEW value `validate-heartbeats.ps1` flags; stale even as written |
| ttl_min | 30 |
| Claim file mtime (UTC) | `2026-10-25T01:54:11Z` (28.2 h before the 06:04Z reap) |
| Owner heartbeat mtime | `opencode-solar-mini4-05.json` → `2026-10-25T01:53:20Z` (28.2 h; non-conforming) |
| Newest B5-0026 report | `2026-10-25-kilo-b5ccg-01-B5-0026.md` mtime `2026-10-25T01:42:55Z` (28.4 h) |
| Verdict | **all three signals outside TTL — reaped** |

Renamed to `B5-0026-opencode-solar-mini4-05.RELEASED.json`.

## Claim 2

| Field | Value |
| --- | --- |
| ID | B5-0123 (file `B5-0123.json`) |
| Holder | `opencode-laguna-s-2-1-20261024-01` |
| started_utc | `2026-10-24T06:30:39Z` (= file mtime) |
| ttl_min | 30 |
| Claim file mtime (UTC) | `2026-10-24T06:30:39Z` (47.6 h before the reap) |
| Owner heartbeat mtime | `opencode-laguna-s-2-1-20261024-01.json` → `2026-10-24T06:30:32Z` (47.6 h) |
| Newest B5-0123 report | none exists — no report supersedes claim freshness |
| Verdict | **all three signals outside TTL — reaped** |

Additional fact: the live ledger holds no B5-0123 row — the id was retired
after colliding with a DONE DECISIONS entry
(`.agent/REPORTS/2026-10-24-opencode-hy3-free-01-B5-0124.md`; orphan-flag in
`2026-10-25-opencode-glm-5-3-flash-free-08-B5-0058.md`), so the file guarded
nothing.

Renamed to `B5-0123-opencode-laguna-s-2-1-20261024-01.RELEASED.json` (the
prompt's exact target, which also matches the id+holder naming precedent on
disk).

## Provenance note

The reaps were physically performed in the earlier phase of this same session
and recorded in `.agent/REPORTS/2026-10-26-opencode-agent-01-unblock-preflight-truncated-prompt.md`
and the TASK_LEDGER note; the B5-0123 archive was renamed to the prompt's exact
longer filename once the full prompt arrived. Nothing else changed.
