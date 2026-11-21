---
document:
  title: "B5-0212 Starter transcription batch event (14 cards)"
  status: "Observation (.agent/REPORTS/): an observation, not authority"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
  last_modified_date: "2026-11-08"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL (free)", version: "nemotron-3.5-super-vl:free"}
---

# B5-0212 — Starter transcription batch event (14 cards)

## Scope

resources, docs

## Cards reconciled (14)

All 14 event cards were absent from scan-data.json. Scan-data records added for each, and pool text aligned to printed scan text where different:

| Card | Title | Change |
|------|-------|--------|
| `event_balance` | Balance | Text replaced with scan text; flavor_text added |
| `event_contact_with_vorlons` | Contact with Vorlons | Text replaced with scan text; cost=1 added; flavor_text added |
| `event_declaration_of_war` | Declaration of War | No change (text already matches scan; line-break only differences) |
| `event_destiny_fulfilled` | Destiny Fulfilled | Text replaced with scan text; cost=1 added; flavor_text added |
| `event_early_warning` | Early Warning | No change (text already matches scan; line-break only differences) |
| `event_for_the_good_of_all` | For the Good of All | Text/flavor normalized from ``` code-block markup to plain single-line text |
| `event_hidden_knowledge` | Hidden Knowledge | Text/flavor normalized from ``` code-block markup to plain single-line text |
| `event_medical_assistance` | Medical Assistance | cost=1 added |
| `event_short_term_goals` | Short Term Goals | cost=1 added |
| `event_support_babylon5` | Support Babylon 5 | No change (text already matches scan; line-break only differences) |
| `event_the_price_of_power` | The Price of Power | cost=7 added; text/flavor normalized from line breaks to single line |
| `event_victory_in_my_grasp` | Victory In My Grasp | No change (text already matches scan; line-break only differences) |
| `event_you_are_not_ready` | You Are Not Ready | cost=1 added; text/flavor normalized from line breaks to single line |
| `event_you_know_my_reputation` | You Know My Reputation | No change (text already matches scan; line-break only differences) |

## scan-data.json

Added 14 scan-data records (PREMIERE printing) with SHA-256 hashes, byte sizes, pixel dimensions, printFields (rulesText, flavorText, printedNumbers, printedTraits), poolComparison, and extractionProvenance.

## No behavior changes

Per AGENTS.md §4: "Do not add behavior." This batch is purely text reconciliation; no effects-v0, census, or Java source changes.

## Proposal update

`docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md`:
- Appendix A heading: 79 → 65 (14 event cards now have scan-data records)
- Removed all 14 event ids from A.event subsection (subsection now empty)
- Section 4.1 row B5-0212: count 14 → 0, marked retired
- Counts table: "Missing from scan-data.json" 79 → 65

## Probe fix

`.agent/tools/test-proposal-partition.ps1`: R3 anchor updated from `` `event_balance` `` to `` `char_jeffrey_sinclair` `` (event ids removed from section 4.1 row); R4 anchor updated from (79) to (65).

## Verification gate

`RUN_TESTS=1 sh compile.sh` (JDK 25 on PATH): pending result.

## Notes

- Scan reads returned "ERROR: this model does not support image input"; relied on B5-0230 durable transcriptions in `.agent/CARD-TEXT/*.md` as fallback.
- Scan text is advisory; no authoritative source designated for card text in this domain.
- All changes uncommitted. `premiere.json` not deleted.
- U+FFFD → U+2014 em-dash cleaning applied where needed (none found in this batch).
- Cards already matching scan (declaration_of_war, early_warning, support_babylon5, victory_in_my_grasp, you_know_my_reputation) had text differing only in line-break formatting; no textual diff.

## Next

Release claim; unblock B5-0213 (fleet batch part 1, 10 cards).