---
document:
  title: "B5-0213 Starter transcription batch fleet (part 1, 10 cards)"
  status: "Observation (.agent/REPORTS/): an observation, not authority"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
  last_modified_date: "2026-11-08"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
---

# B5-0213 — Starter transcription batch fleet (part 1, 10 cards)

## Scope

resources, docs

## Cards reconciled (10)

All 10 fleet cards were absent from scan-data.json. Scan-data records added for each, and pool text aligned to printed scan text where different:

| Card | Title | Change |
|------|-------|--------|
| `fleet_colonial_centauri` | Colonial Fleet (Centauri) | Text→scan text ("Can only participate..."); military 2→4; flavor_text added |
| `fleet_colonial_human` | Colonial Fleet (Human) | Text→scan text; military 2→4; flavor_text added |
| `fleet_colonial_minbari` | Colonial Fleet (Minbari) | Text→scan text ("Can only participate in conflicts targeting you."); military 3→6; rarity COMMON→FIXED; flavor_text added |
| `fleet_colonial_narn` | Colonial Fleet (Narn) | Text→scan text; military 2→4; flavor_text added |
| `fleet_deep_space_centauri` | Deep Space Fleet (Centauri) | Text→"" (blank rules box); military 3→5; flavor_text added |
| `fleet_deep_space_human` | Deep Space Fleet (Human) | Text→scan text ("It takes 4 jumps..."); military 3→5; flavor box blank (none printed) |
| `fleet_deep_space_narn` | Deep Space Fleet (Narn) | Text→"" (blank rules box); military 3→4; flavor_text added |
| `fleet_first_battle_centauri` | First Battle Fleet (Centauri) | Text→scan text ("Like most warships..."); military 5→7 |
| `fleet_first_battle_human` | First Battle Fleet (Human) | Text→"Multiple."; cost 8→10; rarity FIXED→UNCOMMON; flavor box OCR-garbled (recorded as-is) |
| `fleet_first_battle_minbari` | First Battle Fleet (Minbari) | Text→scan text ("Minbari warships have stealth..."); military 9 unchanged |

No text change was purely line-break formatting in this batch — all cards had substantive diffs.

## scan-data.json

Added 10 scan-data records (PREMIERE printing) with SHA-256 hashes, byte sizes, pixel dimensions, printFields (rulesText, flavorText, printedNumbers, printedTraits), poolComparison, and extractionProvenance.

## No behavior changes

Per AGENTS.md §4: "Do not add behavior." This batch is purely text/stat reconciliation; no effects-v0, census, or Java source changes.

## Notes

- Scan reads relied on B5-0230 durable transcriptions in `.agent/CARD-TEXT/*.md`.
- fleet_first_battle_human flavor text was OCR-garbled ("EarthForce shaves rot o-9 First to keep the peace..."); recorded as-is from the CARD-TEXT transcription.
- fleet_first_battle_minbari scan text uses "stealth" without quotes (scan shows plain text, not quoted "stealth").
- All changes uncommitted. `premiere.json` not deleted.

## Next

Release claim; unblock B5-0214 (fleet batch part 2, 9 cards).