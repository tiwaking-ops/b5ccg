---
document:
  title: "no-claimable-row - every OPEN row held by B5-0194's live claim (scope engine,resources,docs)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3-5-super-vl:free", agent_id: "opencode-nemotron-3-5-super-vl-30"}
  created_date: "2026-11-03"
  last_modified_date: "2026-11-03"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3-5-super-vl:free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3-5-super-vl:free"}, date: "2026-11-03", change: "census-only session; no governed file touched, no row claimed", note: "authored by this agent and NOT independently assessed. Nothing here claims authority: it records measurements and files findings for the planner and the owner."}
---

## One-line result

Census returned 9 OPEN rows (B5-0194 through B5-0202), but **no candidate row is free**: B5-0194 is held by a LIVE claim (`opencode-beam-04`, scope `engine,resources,docs`, ~5 min old, within its 30-min TTL), and B5-0195 through B5-0202 are unclaimed and reportable yet every one carries scope `engine,resources,docs`, which B5-0194's live claim holds. `new-claim.ps1` refused B5-0195 with `[B5-0048] REFUSED: scope overlap` naming all three scopes. Per AGENT_PROMPT.md STEP 0 ("If every candidate row is held, write one line saying so, and stop") and STEP 5 ("If no candidate row is free at all ... and stop"), this session claims no row and stops. A chat paragraph is not the report; this file is.

## Census evidence

`.agent/tools/ledger-query.ps1 -Status OPEN` (exit 0):

```
B5-0194 | OPEN | 7 | no | opencode-beam-04 | 5 | 4.8 | - | LIVE [reported-age:started_utc-unverified] | suppressed-live-claim
B5-0195 | OPEN | 7 | no | - | - | - | - | UNCLAIMED | reportable
B5-0196 | OPEN | 7 | no | - | - | - | - | UNCLAIMED | reportable
B5-0197 | OPEN | 7 | no | - | - | - | - | UNCLAIMED | reportable
B5-0198 | OPEN | 7 | no | - | - | - | - | UNCLAIMED | reportable
B5-0199 | OPEN | 7 | no | - | - | - | - | UNCLAIMED | reportable
B5-0200 | OPEN | 7 | no | - | - | - | - | UNCLAIMED | reportable
B5-0201 | OPEN | 7 | no | - | - | - | - | UNCLAIMED | reportable
B5-0202 | OPEN | 7 | no | - | - | - | - | UNCLAIMED | reportable
-- 9 row(s) matching status 'OPEN' --
-- CLAIMS-FIRST: 1 row(s) under a non-stale claim, NOT a defect report: B5-0194. --
```

Scope-overlap refusal measured on B5-0195 (lowest-numbered unclaimed row):

```
[B5-0048] REFUSED: scope overlap detected for task B5-0195. The following live claims hold conflicting scopes:
    B5-0194 by opencode-beam-04 (scope: engine)
    B5-0194 by opencode-beam-04 (scope: resources)
    B5-0194 by opencode-beam-04 (scope: docs)
```

Every row B5-0196 through B5-0202 carries the same scope `engine,resources,docs`, so each would be refused for the same reason while B5-0194's claim is live.

## Toolchain recorded

STEP 1: staged JDK 25 at `C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin` and Git Bash at `C:\Program Files\Git\bin` placed first on `PATH`. `javac -version` → `javac 25.0.4.1` (a `Picked up JAVA_TOOL_OPTIONS:` notice precedes it and is not part of the version). Recorded javac: **`25.0.4.1`**.

## Agent id

`opencode-nemotron-3-5-super-vl-30` (letters, digits, hyphens only; checked `.agent/CLAIMS/` and `.agent/HEARTBEATS/` before adopting; not in use). Heartbeat written at STEP 4 (state active, no live claims) and refreshed to idle at close-out below. No claim file exists for this agent.

## Close-out

- No claim created, no `flip-ledger.ps1` or `append-ledger.ps1` call. The only files this session wrote are this report and its own heartbeat.
- The STEP 3 vision preflight was not run (required only before claiming a `card-text/*` row; no row was claimable).
- No DECISIONS entry (nothing interprets a rulebook rule) and no pattern file.
- `.agent/HANDOFF.md` not read (superseded); `.agent/AGENT_LOOP.md` does not exist in this fork.
- No git operation; no push, no commit to main/master.

## Contracts (exit codes are the contract)

Not run — no row was claimed or changed, so `run-dup-census.ps1`, `check-citations.ps1`, and `lint-ledger.ps1` operate on the untouched ledger/claims and were not re-run by this session. The heartbeat was refreshed to `-State idle` with no `-LiveClaims`.
