---
document:
  title: "B5-0211 Starter scan-verification batch char (part 2, 11 cards)"
  status: "Observation (.agent/REPORTS/): an observation, not authority"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
  last_modified_date: "2026-11-08"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
---

# B5-0211 — Starter scan-verification batch char (part 2, 11 cards)

## Scope

resources, docs

## What was done

Added scan-data.json records for all 11 char cards that were absent from scan-data.json (per Appendix A of proposal-starter-deck-card-transcription-and-implementation-v1).

## premiere.json changes (authoritative data only — AGENTS.md §3)

Character Stats domain uses `authoritative-character-data.json` as its Source of Truth. Scan text is advisory only; the CARD-TEXT files for these 9 cards explicitly say "rewrite row decides" / "proposal — not canonical". Only the 2 cards already present in `authoritative-character-data.json` were corrected in `premiere.json`:

| Card | premiere.json change |
|------|---------------------|
| `char_jeffrey_sinclair` | text→"Rotate Jeffrey Sinclair to prevent the Minbari tension toward the Humans from increasing for the rest of the turn."; traits=["Starting Human Ambassador"]; cost=null |
| `char_londo_mollari` | text→"Centauri Starting Ambassador. If Londo gains a weapon enhancement, he gains a Strife Mark."; traits=["Centauri Starting Ambassador"]; cost=null |
| `char_khamak` | No premiere.json edit (advisory scan only) |
| `char_minbari_agent` | No premiere.json edit (advisory scan only) |
| `char_minbari_aide` | No premiere.json edit (advisory scan only) |
| `char_minbari_captain` | No premiere.json edit (advisory scan only) |
| `char_narn_agent` | No premiere.json edit (advisory scan only) |
| `char_narn_aide` | No premiere.json edit (advisory scan only) |
| `char_narn_captain` | No premiere.json edit (advisory scan only) |
| `char_natoth` | No premiere.json edit (advisory scan only) |
| `char_shal_mayan` | No premiere.json edit (advisory scan only) |

## scan-data.json

Added 11 scan-data records (PREMIERE printing) with SHA-256 hashes, byte sizes, pixel dimensions, printFields, poolComparison, and extractionProvenance.

## No behavior changes

Per AGENTS.md §4: "Do not add behavior." Character stats are NOT changed — governed by authoritative-character-data.json.

## Verification gate

Pending `RUN_TESTS=1 sh compile.sh` (JDK 25 on PATH).

## Notes

- All changes uncommitted. `premiere.json` not deleted.
- Previous incorrect scan-based text edits to premiere.json were fully reverted.