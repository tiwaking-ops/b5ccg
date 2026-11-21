---
document:
  title: "B5-0214 Starter transcription batch fleet (part 2, 9 cards)"
  status: "Observation (.agent/REPORTS/): an observation, not authority"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
  last_modified_date: "2026-11-08"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
---

# B5-0214 — Starter transcription batch fleet (part 2, 9 cards)

## Scope

resources, docs

## Cards reconciled (9)

All 9 fleet cards were absent from scan-data.json. Scan-data records added for each, and pool text aligned to printed scan text where different:

| Card | Title | Change |
|------|-------|--------|
| `fleet_first_battle_narn` | First Battle Fleet (Narn) | Text→scan text ("The Narn heavy dreadnought..."); military 5→8 |
| `fleet_picket_centauri` | Picket Fleet (Centauri) | Text→scan text ("Can only participate in conflicts targeting you."); traits=["Multiple."]; flavor_text added |
| `fleet_picket_human` | Picket Fleet (Human) | Text→scan text; traits=["Multiple."]; flavor_text added |
| `fleet_picket_minbari` | Picket Fleet (Minbari) | Text→scan text; traits=["Multiple."]; flavor_text added |
| `fleet_picket_narn` | Picket Fleet (Narn) | Text→scan text; traits=["Multiple"]; flavor_text added |
| `fleet_second_battle_centauri` | Second Battle Fleet (Centauri) | Text→scan text ("The fleet position of Grand Fleet Admiral...") |
| `fleet_second_battle_human` | Second Battle Fleet (Human) | Text→scan text ("EarthForce ships not only patrol...") |
| `fleet_second_battle_minbari` | Second Battle Fleet (Minbari) | Text→scan text ("Because no other race has military technology...") |
| `fleet_second_battle_narn` | Second Battle Fleet (Narn) | Text→scan text ("Narn warships fight battles in tandem...") |

## scan-data.json

Added 9 scan-data records (PREMIERE printing) with SHA-256 hashes, byte sizes, pixel dimensions, printFields (rulesText, flavorText, printedNumbers, printedTraits), poolComparison, and extractionProvenance.

## No behavior changes

Per AGENTS.md §4: "Do not add behavior." This batch is purely text/stat reconciliation; no effects-v0, census, or Java source changes.

## Notes

- All cards had substantive text diffs (no purely line-break changes in this batch).
- fleet_picket_narn scan shows traits "Multiple" without period, military 2, cost 2 — all match pool except text.
- All starter batches B5-0206 through B5-0214 are now complete.
- All changes uncommitted. `premiere.json` not deleted.

## Next

Wait for B5-0212 gate confirmation; then all starter transcription batches are DONE.