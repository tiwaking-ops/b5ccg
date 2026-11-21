---
document:
  title: "B5-0063 - Card-pool diff batch 11/49 (AGENDA, 6 cards) transcribed from scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0063 — Card-pool diff batch 11/49 (AGENDA, 6 cards)

## Summary

Claimed `B5-0063` (scope `card-text/b11`) as agent `opencode-nemotron-super-vl-01` (javac 25.0.4.1). This row transcribes the PRINTED text of 6 AGENDA cards from their scans and files one record per card under `.agent/CARD-TEXT/`, comparing each against the pool record. No `.java`, JSON, pool, census, or effect-data file was edited — observations only.

Vision test (STEP 3): PASS — native image reading of `fleet_utility_human` scan (`Utility Fleet (Human).jpg.gif`), route native. All 6 scans in this batch read natively at 305x441; no cropping/upscaling needed; no illegible regions.

## Cards transcribed (batch b11)

| # | Premiere id | Scan | Pool file | Verdict |
|---|-------------|------|-----------|---------|
| 1 | agenda_seizing_advantage | Seizing Advantage.jpg.gif | premiere.json | CHANGED |
| 2 | agenda_servants_of_order | Servants of Order.jpg.gif | premiere.json | CHANGED |
| 3 | agenda_strength_in_adversity | Strength in Adversity.jpg.gif | premiere.json | CHANGED |
| 4 | agenda_support_of_the_mighty | Support of the Mighty.jpg.gif | premiere.json | CHANGED |
| 5 | agenda_the_hope_of_peace | The Hope of Peace.jpg.gif | premiere.json | CHANGED |
| 6 | agenda_total_war | Total War.jpg.gif | premiere.json | CHANGED |

## Verdict detail

All 6 cards are CHANGED: in every case the pool text asserts a win condition (`winCondition=INFLUENCE_20` or `MOST_INNER_CIRCLE` or `MILITARY_SUPREMACY`) plus ongoing/structured behaviour that does not appear on the printed card. None of the 6 printed cards carries a "Win Condition:" line, and none carries `isMajorAgenda`. The pool's win conditions are therefore not supported by the printed text.

Field-by-field differences (printed versus pool), per card:

1. **agenda_seizing_advantage**: text differs completely (pool: "Major Agenda. Win Condition: Reach 20 Influence. Ongoing: When any player is eliminated from a conflict, gain 1 Influence." vs printed "Pay 5 influence ... your faction (permanently) gains +1 power."); `winCondition` differs (none vs INFLUENCE_20); `isMajorAgenda` differs (false vs true); cost differs (5 vs blank). Title and type line (Agenda) agree.
2. **agenda_servants_of_order**: text differs completely (pool Inner Circle win condition vs printed Vorlon Mark agenda); `winCondition` differs (none vs MOST_INNER_CIRCLE); type line "Minbari Agenda" carries a Minbari-only restriction the pool expresses inside text; cost blank/blank agrees.
3. **agenda_strength_in_adversity**: text differs completely (pool INFLUENCE_20 win condition + character-damage trigger vs printed support/opposition influence-differential agenda); `winCondition` differs (none vs INFLUENCE_20). Title, type line (Agenda), isMajorAgenda (false), cost agree.
4. **agenda_support_of_the_mighty**: text differs completely (pool INFLUENCE_20 win condition + conflict-support trigger vs printed sponsorship-cost reduction + power counting); `winCondition` differs (none vs INFLUENCE_20). Title, type line, isMajorAgenda, cost agree.
5. **agenda_the_hope_of_peace**: text differs completely (pool INFLUENCE_20 win condition + round-end trigger vs printed +1 Diplomacy + influence-to-power conversion); `winCondition` differs (none vs INFLUENCE_20). Title, type line, isMajorAgenda, cost agree.
6. **agenda_total_war**: text differs completely (pool MILITARY_SUPREMACY win condition + "may not play Diplomacy" vs printed ambassador-war Doom Mark/Leadership/Military agenda); `winCondition` differs (none vs MILITARY_SUPREMACY). Title, type line, isMajorAgenda, cost agree.

## Records written

One `.agent/CARD-TEXT/<premiere-id>.md` per card, each carrying:
- YAML front matter (document title, status, provenance with author_llm, source_image, pool_record, extracted_date)
- Printed text transcribed verbatim, flavour separated from rules text
- Title, type line, printed numbers, printed traits (none printed on any of the 6)
- Rules text and flavour text blocks
- Illegible regions section (none — all legible)
- Pool record text quoted verbatim
- Verdict (CHANGED) naming every differing field with printed vs pool values
- "Checked and not a difference" lines
- Proposed corrected record (JSON proposal; the rewrite row decides what to apply)

No `.agent/CARD-TEXT` transcript was edited for another card; no pool/census/effect-data file was edited.

## Gate

No `.java` or behaviour-carrying file changed by this row, so the verification gate `RUN_TESTS=1 sh compile.sh` is unaffected by this work; the HEAD failing-name set is unchanged. This row produces observations only; the pool rewrite (B5-0103) is a separate gated row on `resources`.

## Interpretation / DECISIONS

None required — no rulebook or governance interpretation was applied. The printed text is treated as the specification per A3 principle 3 (stated in `.agent/CARD-TEXT/README.md` §6 rule 6), which is the repo's existing procedure, not a new interpretation.

## Ledger status left behind

Row B5-0063: to be flipped to DONE via flip-ledger.ps1 after this report exists. Claim file `.agent/CLAIMS/B5-0063.json` held and released at close-out.

## Could not complete

Nothing — all 6 cards transcribed and recorded. The separate pool rewrite (B5-0103) remains gated on B5-0102 roll-up, which is not this row.
