---
document:
  title: "No OPEN row available — sole OPEN row held by live claim"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

No OPEN row is available to claim.

Census (STEP 5) via `ledger-query.ps1 -Status OPEN`:
  B5-0100 | OPEN | scope card-text/b48 | held by live claim opencode-glm-5-3-flash-free-14 | suppressed-live-claim
  -- 1 row(s) matching status 'OPEN' --
  -- CLAIMS-FIRST: 1 row(s) under a non-stale claim --

STEP 3 vision test: PASS — read scan for loc_centauri_prime at C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\sorted\loc_centauri_prime.gif (printed text verified: title "Centauri Prime", type "Centauri Location", rules text transcribed, cost 10, flavour separated).

STEP 6 claim attempt on B5-0100: REFUSED — claim file C:\temp\projects\b5ccg\.agent\CLAIMS\B5-0100.json already exists (taken by opencode-glm-5-3-flash-free-14). No file was modified.

B5-0100 is the only OPEN row and it is held by a live claim. Per STEP 5: if every candidate row is held, write one line saying so and stop. No row claimable, no claim created, no work performed, no gate run.