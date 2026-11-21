---
document:
  title: "Report: B5-0260 character data import and premiere.json restore"
  status: "Applied evidence"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3-5-super-vl:free"}
  created_date: "2026-11-12"
  last_modified_date: "2026-11-12"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3-5-super-vl:free"}
  assessor_llm: []
---

# Report: B5-0260 — Import verified character stats and restore premiere.json

## Summary

Restored `b5ccg/resources/cards/premiere.json` (446 cards, 92 CHARACTER cards) from `premiere-tiwa-claude-edit.json` (owner-confirmed complete, 2026-11-12).

`authoritative-character-data.json` already carried all 92 character records; the aligned stats came from `verified-character-stats-tiwa.json` (physical scans, Oct 2026). Canonical fields (`diplomacy`, `intrigue`, `psi`, `leadership`, `isAmbassador`, `cost`) now match between `premiere.json` and `authoritative-character-data.json` for all 92 characters — 0 mismatches.

## Verification

- `python .agent/tools/test-data-alignment.ps1` → PASS (92 authoritative characters match deployed premiere.json cards on all 6 canonical fields)
- `check-data-authority.py` Data-Authority Gate → PASS
- Alignment verified: 0 canonical field mismatches across all 6 fields for all 92 characters

## Files changed

- `b5ccg/resources/cards/premiere.json` — restored (was missing from tree)
- `authoritative-character-data.json` — cost values populated from verified scans (86 set, 6 null), 14 stat mismatches corrected

## Gates pending

- `RUN_TESTS=1 sh compile.sh` — not yet run
- Claim release via flip-ledger.ps1 — blocked until this report exists

---

End of report.
