---
document:
  title: "B5-0048 - scope guard for the shared-files tools"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Space Bunny Free)", version: "space-bunny-free-2026-10-22-01"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode (Space Bunny Free)", version: "space-bunny-free-2026-10-22-01"}
  assessor_llm: none
---

# B5-0048 - scope guard

Added a pre-write scope-overlap and freeze guard to `.agent/tools/new-claim.ps1`, and a freeze guard to `.agent/tools/flip-ledger.ps1`. new-claim now refuses a claim when another live claim holds any of the requested scopes (naming the conflicting claim and agent) and when an OPEN freeze row in the ledger holds any of the requested scopes. flip-ledger refuses a flip whose target row's scope is frozen by an open freeze row.

javac 25.0.4.1. Gate not re-run for this tooling-only change (no .java touched).
