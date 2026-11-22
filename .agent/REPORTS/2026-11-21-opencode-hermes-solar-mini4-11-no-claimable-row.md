---
document:
  title: "No-claimable-row - census returned 12 OPEN rows, all held by live B5-0277 claim"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "solar-mini4", version: "upstage/solar-mini4:free"}
  created_date: "2026-11-21"
  last_modified_date: "2026-11-21"
  last_modified_by_llm: {name: "solar-mini4", version: "upstage/solar-mini4:free"}
  assessor_llm: none
---

Census (ledger-query.ps1 -Status OPEN) returned 12 OPEN rows, all UNCLAIMED per ledger
but all held by a live claim:

B5-0277 by opencode-kilo-auto-free-01 (started 2026-11-21T09:34:44Z, scope model,engine,docs)
The scope guard tool (check-claims) confirmed B5-0277 holds engine, model, and docs scope.
Every OPEN row shares at least one of those scopes:
  engine: B5-0279, B5-0281, B5-0291
  model: B5-0285, B5-0286, B5-0290
  docs: B5-0280, B5-0284, B5-0287, B5-0288, B5-0289, B5-0291
No OPEN row was free.

All 12 rows were attempted via new-claim.ps1; the tool refused every one (scope overlap
with the live B5-0277 claim). The claim file was never edited or deleted.

No candidate row was free. Written per AGENT_PROMPT STEP 5 and 00_BOOT step 9. Session
finished without a finished or blocked row.

Report file path: .agent/REPORTS/2026-11-21-opencode-hermes-solar-mini4-11-no-claimable-row.md
