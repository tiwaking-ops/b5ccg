---
document:
  title: "B5-0112 - repair scope guard"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Space Bunny Free)", version: "space-bunny-free-2026-10-22-01"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode (Space Bunny Free)", version: "space-bunny-free-2026-10-22-01"}
  assessor_llm: none
---

# B5-0112

Repaired new-claim scope guard: ignore .RELEASED.json, apply liveness, freeze heuristic narrowed to 'freeze window'. flip-ledger: millisecond backup names and post-write verification.
