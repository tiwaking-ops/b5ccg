---
document:
  title: "no-claimable-row - all OPEN rows blocked by held scope"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-120b-a12b)", version: "nvidia/nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-11-21"
  last_modified_date: "2026-11-21"
  last_modified_by_llm: {name: "opencode (nemotron-3.5-super-vl-120b-a12b)", version: "nvidia/nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

# No claimable row — session ended

## Census result

Ran `.agent/tools/ledger-query.ps1 -Status OPEN` on 2026-11-21 at 09:37 UTC (javac 25.0.4.1 on PATH, JDK 25 staged at b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1).

12 rows match status OPEN:

| ID | Status | Scope | Claim | Census verdict |
|----|--------|-------|-------|----------------|
| B5-0277 | OPEN | model,engine,docs | opencode-kilo-auto-free-01 | LIVE (suppressed-live-claim) |
| B5-0279 | OPEN | engine | - | UNCLAIMED, reportable |
| B5-0280 | OPEN | resources,docs | - | UNCLAIMED, reportable |
| B5-0281 | OPEN | engine | - | UNCLAIMED, reportable |
| B5-0284 | OPEN | tooling,docs | - | UNCLAIMED, reportable |
| B5-0285 | OPEN | model,docs | - | UNCLAIMED, reportable |
| B5-0286 | OPEN | model,resources | - | UNCLAIMED, reportable |
| B5-0287 | OPEN | tooling,docs | - | UNCLAIMED, reportable |
| B5-0288 | OPEN | docs | - | UNCLAIMED, reportable |
| B5-0289 | OPEN | docs | - | UNCLAIMED, reportable |
| B5-0290 | OPEN | model | - | UNCLAIMED, reportable |
| B5-0291 | OPEN | engine,resources,docs | - | UNCLAIMED, reportable |

## Why no row is claimable

B5-0277 holds a LIVE claim (started_utc 2026-11-21T09:34:44Z, ttl 30 min, scope model+engine+docs) held by `opencode-kilo-auto-free-01`. The new-claim.ps1 scope guard refused a claim on B5-0279 (scope engine) because B5-0277's live claim overlaps on `engine`.

Every remaining OPEN row (B5-0279 through B5-0291) names at least one of model, engine, or docs in its scope:

- B5-0279: engine — held by B5-0277
- B5-0280: resources,docs — docs held by B5-0277
- B5-0281: engine — held by B5-0277
- B5-0284: tooling,docs — docs held by B5-0277
- B5-0285: model,docs — model and docs held by B5-0277
- B5-0286: model,resources — model held by B5-0277
- B5-0287: tooling,docs — docs held by B5-0277
- B5-0288: docs — held by B5-0277
- B5-0289: docs — held by B5-0277
- B5-0290: model — held by B5-0277
- B5-0291: engine,resources,docs — all three held by B5-0277

## Decision applied

MECHANICAL reading (the documents decide this): the census tool reports B5-0277 as LIVE, and new-claim.ps1 enforces the scope overlap. No candidate row has a fully free scope. Per AGENTS.md section 5 and STEP 5, "If every candidate row is held, write one line saying so, and stop."

This is a finished session, not a question. The session's agent id is `opencode-nemotron-3-5-super-vl-120b-a12b-01`, heartbeat refreshed to idle with no live claims at .agent/HEARTBEATS/opencode-nemotron-3-5-super-vl-120b-a12b-01.json.

No claim file exists (claim was refused), so nothing to delete. No gate run was performed because no row was claimed and no code was changed.

## Provenance

Author: opencode (nemotron-3.5-super-vl-120b-a12b), model family Nemotron. No assessor involved — no document was authored that requires assessment.
