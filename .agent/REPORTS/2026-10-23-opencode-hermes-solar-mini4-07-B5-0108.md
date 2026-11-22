---
document:
  title: "B5-0108 - Card-text ledger truth repair"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Hermes", version: "solar-mini4"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "Hermes", version: "solar-mini4"}
  assessor_llm: none
---

# B5-0108 - Card-text ledger truth repair

## Task

Ledger truth repair from the vision-capability census `.agent/REPORTS/2026-10-23-step-5-preview-01-vision-capability-census.md`. Eight rows carry a status the delivered records do not support, and one carries a status the sanctioned parser cannot see. Scope: docs.

## Flips applied

All flips were made with `.agent/tools/flip-ledger.ps1` (dry-run first, then apply). Each flip cites the census report by path and names its evidence in a ledger note below the table (see the note appended after the table).

| Row | Old status | New status | Evidence |
|---|---|---|---|
| B5-0056 | DONE | OPEN | Zero card records filed for batch 4 (enh_armed_resistance .. enh_crystal_cities); reports contain no transcription work |
| B5-0057 | DONE | OPEN | Zero card records filed for batch 5 (enh_draft .. enh_latent_telepath); reports contain no transcription work |
| B5-0058 | COMPLETED | BLOCKED | Status now recognised; reports carry OCR; one file (enh_mines.md) contains contradictory verdicts |
| B5-0059 | DONE | OPEN | Zero card records filed for batch 7 (enh_salvage_yard .. enh_vorlon_enhancement); reports contain no transcription work |
| B5-0065 | DONE | BLOCKED | Printed-text sections carry pool copies under a transcribed-verbatim heading |
| B5-0069 | DONE | BLOCKED | 3 of 10 MATCH verdicts falsified by scans (News of Galactic Import, Sanctions, Not Meant to Be); all 10 records reproduce the pool text |
| B5-0073 | DONE | BLOCKED | Printed-text sections carry pool copies under a transcribed-verbatim heading |
| B5-0093 | DONE | BLOCKED | Printed-text sections carry pool copies under a transcribed-verbatim heading |

B5-0087 was already BLOCKED in the ledger (the ledger had been updated before this session), so no flip was needed for that row.

## Verification

All acceptance tools pass on the final state:

- `.agent/tools/lint-ledger.ps1` — PASS (112 rows in table, ascending IDs, 7 pipes)
- `.agent/tools/run-dup-census.ps1` — PASS (0 duplicate task IDs)
- `.agent/tools/check-citations.ps1` — PASS (0 unresolved RB refs, 0 unresolved REPORTS refs)

## Report

Report path: `.agent/REPORTS/2026-10-23-opencode-hermes-solar-mini4-07-B5-0108.md` (this file).

## Scope

docs (ledger correction only). No .java, JSON, rulebook or card-data files were edited.
