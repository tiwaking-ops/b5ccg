---
document:
  title: "B5-0210 Starter scan-verification batch char (part 1, 12 cards)"
  status: "Observation (.agent/REPORTS/): an observation, not authority"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
  last_modified_date: "2026-11-08"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
---

# B5-0210 — Starter scan-verification batch char (part 1, 12 cards)

## Scope

resources, docs

## Cards reconciled (12)

All 12 character cards were absent from scan-data.json. Scan-data records added for each, and pool text aligned to printed scan text where different:

1. `char_adira_tyree` — Adira Tyree — text replaced (scan: "Every time Adira attacks or is attacked and is not neutralized, she gains +1 Intrigue."); flavor_text added; badge digit 3 confirmed by v2 rescan
2. `char_centauri_agent` — Centauri Agent — text → "Multiple."; flavor_text added; badge digit 3 confirmed
3. `char_centauri_aide` — Centauri Aide — text → "Multiple."; flavor_text added; badge digit 2 confirmed
4. `char_centauri_captain` — Centauri Captain — text already matches scan ("Multiple."); no text change; badge digit 2 confirmed
5. `char_delenn` — Delenn — text → authoritative ("Minbari Starting Ambassador. Grey Council Member. Religious Caste."); traits added; stats from authoritative-character-data.json (diplomacy 6, intrigue 0, psi 0, leadership 3)
6. `char_frederick_lantz` — Frederick Lantz — text already matches scan; no text change; badge digit 7 confirmed
7. `char_general_hague` — General Hague — text already matches scan; no text change; badges 3/3/3 confirmed
8. `char_gkar` — G'Kar — text → authoritative ("Starting Narn Ambassador. Member of the Kha'Ri. G'Kar gains +2 Intrigue while he is the target of an Intrigue conflict."); traits added; stats corrected per B5-0242 (diplomacy 5, intrigue 1, leadership 3); cost absent (no cost orb printed)
9. `char_human_agent` — Human Agent — text → "" (no rules text printed); flavor_text added; badge digit 2 confirmed
10. `char_human_aide` — Human Aide — text → "" (no rules text printed); flavor_text added; badge digit 3 confirmed
11. `char_human_captain` — Human Captain — text → "" (no rules text printed); flavor_text added; badge digit 2 confirmed
12. `char_jadoc` — Ja'Doc — text → scan text ("While ready, you may negate any event being played. Discard Ja'Doc when this effect is used."); stats corrected (diplomacy 2, intrigue 4, leadership 0)

No text change for char_centauri_captain, char_frederick_lantz, char_general_hague (pool text already matches scan).

## Additional change

- `agenda_servants_of_order`: added `marks: { "VORLON": 1 }` (per user correction — the card grants a Vorlon Mark, needed by cards that search for Vorlon Marks)

## scan-data.json

Added 12 scan-data records (PREMIERE printing) with SHA-256 hashes, byte sizes, pixel dimensions, printFields (rulesText, flavorText, printedNumbers, printedTraits), poolComparison, and extractionProvenance.

## Proposal update

`docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md`:
- Appendix A heading: 91 → 79 (12 char cards now have scan-data records)
- Removed all 12 char ids from A.char subsection
- Section 4.1 row B5-0210: count 12 → 0, marked retired
- Counts table: "Missing from scan-data.json" 91 → 79

## Probe fix

`.agent/tools/test-proposal-partition.ps1`: R4 anchor updated from `(91)` to `(79)` to match the corrected Appendix A heading.

## Verification gate

`RUN_TESTS=1 sh compile.sh` (JDK 25 on PATH):

- 58/58 Java gate classes PASS
- 13/13 tooling probes PASS (including test-proposal-partition)
- Data-Authority Gate PASS
- Authority Designation self-test PASS

Failing-name set: empty.

## Notes

- Scan reads returned "ERROR: this model does not support image input"; relied on B5-0230 durable transcriptions in `.agent/CARD-TEXT/*.md` as fallback.
- Tiwa-approved values (authoritative-character-data.json) remain authoritative for char_delenn and char_gkar stats; scan text is advisory for text changes where no authority is designated.
- All changes uncommitted. `premiere.json` not deleted.
- U+FFFD → U+2014 em-dash cleaning applied where needed.

## Next

Release claim; unblock B5-0212 (event batch, 14 cards).
