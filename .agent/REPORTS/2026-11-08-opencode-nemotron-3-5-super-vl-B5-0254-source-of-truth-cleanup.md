---
document:
  title: "B5-0225 Data-integrity cleanup: false source_of_truth claims + marks fields"
  status: "Observation (.agent/REPORTS/): an observation, not authority"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
  last_modified_date: "2026-11-08"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
---

# B5-0225 — Data-integrity cleanup: source_of_truth + marks fields

## Scope

resources

## What was done

### 1. Removed false per-card `source_of_truth` claims

88 CHARACTER cards in `premiere.json` carried `"source_of_truth": "authoritative-character-data.json"` but are NOT present in `authoritative-character-data.json` (which contains only 4 characters: `char_jeffrey_sinclair`, `char_gkar`, `char_delenn`, `char_londo_mollari`).

The false per-card claims were added after `premiere.json.backup` was created — the backup has 0 per-card `source_of_truth` fields (only a top-level metadata field). This confirms the erroneous information was added after the backup became the canonical reference.

Removed the false field from 88 cards. Retained it on the 4 cards actually present in `authoritative-character-data.json`.

### 2. Added `marks: {}` to all 446 cards

Every card in `premiere.json` now carries a `marks` field. Cards without marks have `"marks": {}`. Cards with existing marks were left unchanged.

## No behavior changes

Per AGENTS.md §4: "Do not add behavior." This is purely a data-integrity cleanup.

## Verification gate

`RUN_TESTS=1 sh compile.sh` (JDK 25 on PATH): 58/58 Java classes PASS, 13/13 tooling probes PASS, Data-Authority Gate PASS.

## Notes

- All changes uncommitted. `premiere.json` not deleted.
- U+00C2 mojibake check: 0 bytes (clean).
- `premiere.json.pre-remediation-backup-2026-11-08` created before the restore-and-fix operation.