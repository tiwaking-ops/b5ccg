---
document:
  title: "No claimable row (B5-0285 holds model,docs)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Beam 1.0)", version: "beam-1.0-501b-a23b"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (Beam 1.0)", version: "beam-1.0-501b-a23b"}
  assessor_llm: none
---

# No claimable row — opencode-beam-13d

Census (`ledger-query.ps1 -Status OPEN`) returned 6 OPEN rows: B5-0285, B5-0286, B5-0287, B5-0288,
B5-0289, B5-0291. B5-0285 is under a live claim held by `opencode-kimi-k2-free-01` (scope `model,docs`,
age ~10 min, under the 30-min TTL — not stale, not reaped). Every other OPEN row touches `model` or
`docs`, both held by that claim:

- B5-0286 scope `model,resources` — model held
- B5-0287 scope `tooling,docs` — docs held
- B5-0288 scope `docs,tooling` — docs held
- B5-0289 scope `docs` — docs held
- B5-0291 scope `engine,resources,docs` — docs held

No row with a fully free scope set exists, so no claim was created. Session stops here per the
unattended contract.