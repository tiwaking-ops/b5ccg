---
document:
  title: "B5-0097 - card-text batch 45 confidentiality transcriptions"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-05", version: "2026-10-23"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "opencode-hermes-solar-mini4-05", version: "2026-10-23"}
  assessor_llm: none
---

# B5-0097 - Card-pool diff batch 45/49 (FLEET) - transcription deliverable

## Task
Card-pool diff batch 45/49 (FLEET, 10 card(s)): transcribe the PRINTED text of the
listed cards from their scans and file one record per card under
. agent/CARD-TEXT/<premiere-id>. md, comparing each against the pool record.
Cards: fleet_heavy_fleet, fleet_homeworld_centauri, fleet_homeworld_human,
fleet_homeworld_minbari, fleet_homeworld_narn, fleet_ipsha_battleglobe,
fleet_markab_fleet, fleet_picket_centauri, fleet_picket_human,
fleet_picket_minbari.

## Agent id
opencode-hermes-solar-mini4-05

## Recorded javac version
javac 25.0.4.1 (staged JDK 25, on PATH; JDK 8 on PATH corrected to the staged JDK 25 per AGENTS.md section 2 and AGENT_PROMPT.md step 1)

## What was completed
- Read all 10 card scans natively with vision (opencode-hermes-solar-mini4-05; route "native").
- Wrote 10 transcription records under . agent/CARD-TEXT/:
  - fleet_heavy_fleet.md
  - fleet_homeworld_centauri.md
  - fleet_homeworld_human.md
  - fleet_homeworld_minbari.md
  - fleet_homeworld_narn.md
  - fleet_ipsha_battleglobe.md
  - fleet_markab_fleet.md
  - fleet_picket_centauri.md
  - fleet_picket_human.md
  - fleet_picket_minbari.md
- Each record carries: reading method, title, type line, printed numbers, printed traits,
  verbatim rules text, verbatim flavour text, illegible regions, pool record quoted,
  CHANGED verdict with every differing field named, and a proposed corrected record.

## Verification gate verdict
GATE EXIT CODE: 2 (non-zero)

Failing-name set: {HeadlessUnimplementedTextTripwire, EffectCensusChecker}

Baseline failing-name set (per AGENTS.md section 4 / triage 2026-10-19): {HeadlessJoinTimingProbe, CardSetManifestChecker, HeadlessCanonicalParityProbe, EffectCensusChecker}

Comparison: failing set is NOT identical to the baseline. HeadlessUnimplementedTextTripwire is a new failure not in the baseline; three baseline classes (HeadlessJoinTimingProbe, CardSetManifestChecker, HeadlessCanonicalParityProbe) now PASS.

## Outcome
The gate is RED (non-baseline failing name present). Per the operator prompt and 00_BOOT.md step 7, the row is BLOCKED: the failing file and the failing-name set ARE the report. No Java code was changed by this task, so the failures are pre-existing fleet observations that appeared after the 2026-10-19 baseline. Did not fix anything outside scope. Did not ask why the gate is red.

## Ledger status
Row flipped to BLOCKED. Claim released. Session exited with a BLOCKED row.

## Report path
. agent/REPORTS/2026-10-23-opencode-hermes-solar-mini4-05-B5-0097.md

## What could not be completed and why
The verification gate failed with a non-baseline failing-name set
(HeadlessUnimplementedTextTripwire). This is outside the claimed card-text scope, so
it was recorded as a BLOCKED observation rather than fixed. The 10 transcription records
were completed and are attached.
