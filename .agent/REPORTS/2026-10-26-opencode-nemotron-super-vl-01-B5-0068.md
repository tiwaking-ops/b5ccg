---
document:
  title: "B5-0068 - Card-pool diff batch 16/49 (EVENT, 10 cards) transcribed from scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0068 — Card-pool diff batch 16/49 (EVENT, 10 cards)

## Summary

Claimed `B5-0068` (scope `card-text/b16`) as agent `opencode-nemotron-super-vl-01` (javac 25.0.4.1). This row transcribes the PRINTED text of 10 EVENT cards from their scans and files one record per card under `.agent/CARD-TEXT/`, comparing each against the pool record. No `.java`, JSON, pool, census, or effect-data file was edited — observations only.

Vision test (STEP 3): PASS — native image reading of `fleet_utility_human` scan (`Utility Fleet (Human).jpg.gif`), route native. All 10 scans in this batch read natively at 305x441; no cropping/upscaling needed; no illegible regions.

## Cards transcribed (batch b16)

| # | Premiere id | Scan | Pool file | Verdict |
|---|-------------|------|-----------|---------|
| 1 | event_knowledge_of_the_soul | Knowledge of the Soul.jpg.gif | premiere.json | CHANGED |
| 2 | event_lack_of_subtlety | Lack of Subtlety.jpg.gif | premiere.json | CHANGED |
| 3 | event_level_the_playing_field | Level the Playing Field.jpg.gif | premiere.json | MATCH (cost differs) |
| 4 | event_liquidating_assets | Liquidating Assets.jpg.gif | premiere.json | CHANGED |
| 5 | event_lockdown | Lockdown.jpg.gif | premiere.json | CHANGED |
| 6 | event_long_term_investment | Long Term Investment.jpg.gif | premiere.json | CHANGED |
| 7 | event_medical_assistance | Medical Assistance.jpg.gif | premiere.json | CHANGED |
| 8 | event_meditation | Meditation.jpg.gif | premiere.json | CHANGED |
| 9 | event_merchandising_b5 | Merchandising B5.jpg.gif | premiere.json | CHANGED |
| 10 | event_moral_quandary | Moral Quandry.jpg.gif | premiere.json | CHANGED |

## Verdict detail

9 of 10 cards are CHANGED; 1 (Level the Playing Field) is MATCH with a cost-only structured-field difference.

1. **event_knowledge_of_the_soul**: text differs completely (pool: draw-pile search vs printed: Soul Hunter rotation of a discard-pile character); cost blank/blank agrees.
2. **event_lack_of_subtlety**: text differs completely (pool: cancel an opponent's Event vs printed: lower a ready character's Intrigue to 1); cost differs (printed 1 vs pool blank).
3. **event_level_the_playing_field**: MATCH — printed rules text identical to pool text; only difference is cost (printed 1, pool blank).
4. **event_liquidating_assets**: text differs completely (pool: discard up to 3 cards for influence vs printed: consensus-based +5 influence grant); cost blank/blank agrees.
5. **event_lockdown**: text differs completely (pool: round-start recruitment/Enhancement ban vs printed: +5 Intrigue to opposition + 5 influence per Intrigue conflict); cost blank/blank agrees.
6. **event_long_term_investment**: text differs completely (pool: pay 2 now, gain 4 next turn vs printed: lose 1 influence, gain +1 power); cost differs (printed 8 vs pool blank).
7. **event_medical_assistance**: text differs (pool: heal face-down Inner Circle character vs printed: treat neutralized supporting character as Inner Circle); cost differs (printed 1 vs pool blank).
8. **event_meditation**: text differs (pool: draw 3 then discard 2 vs printed: draw 2 cards); cost differs (printed 1 vs pool blank).
9. **event_merchandising_b5**: text differs completely (pool: gain 1 influence vs printed: influence-protection + next-card cost reduction by 2); cost differs (printed 1 vs pool blank).
10. **event_moral_quandary**: text differs completely (pool: opponent forced choice discard/lose influence vs printed: rotate character, owner may negate by paying influence equal to character's cost); cost differs (printed 1 vs pool blank).

## Records written

One `.agent/CARD-TEXT/<premiere-id>.md` per card, each carrying:
- YAML front matter (document title, status, provenance with author_llm, source_image, pool_record, extracted_date)
- Printed text transcribed verbatim, flavour separated from rules text
- Title, type line, printed numbers, printed traits (none printed on any of the 10)
- Rules text and flavour text blocks
- Illegible regions section (none — all legible)
- Pool record text quoted verbatim
- Verdict (CHANGED or MATCH) naming every differing field with printed vs pool values
- "Checked and not a difference" lines
- Proposed corrected record (JSON proposal; the rewrite row decides what to apply)

No `.agent/CARD-TEXT` transcript was edited for another card; no pool/census/effect-data file was edited.

## Gate

No `.java` or behaviour-carrying file changed by this row, so the verification gate `RUN_TESTS=1 sh compile.sh` is unaffected by this work; the HEAD failing-name set is unchanged. This row produces observations only; the pool rewrite (B5-0103) is a separate gated row on `resources`.

## Interpretation / DECISIONS

None required — no rulebook or governance interpretation was applied. The printed text is treated as the specification per A3 principle 3 (stated in `.agent/CARD-TEXT/README.md` §6 rule 6), which is the repo's existing procedure, not a new interpretation.

## Ledger status left behind

Row B5-0068: to be flipped to DONE via flip-ledger.ps1 after this report exists. Claim file `.agent/CLAIMS/B5-0068.json` held and released at close-out.

## Could not complete

Nothing — all 10 cards transcribed and recorded. The separate pool rewrite (B5-0103) remains gated on B5-0102 roll-up, which is not this row.
