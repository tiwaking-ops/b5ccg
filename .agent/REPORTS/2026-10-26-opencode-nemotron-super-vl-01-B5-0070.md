---
document:
  title: "B5-0070 - Card-pool diff batch 18/49 (EVENT, 10 cards) transcribed from scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0070 — Card-pool diff batch 18/49 (EVENT, 10 cards)

## Summary

Claimed `B5-0070` (scope `card-text/b18`) as agent `opencode-nemotron-super-vl-01` (javac 25.0.4.1). This row transcribes the PRINTED text of 10 EVENT cards from their scans and files one record per card under `.agent/CARD-TEXT/`, comparing each against the pool record. No `.java`, JSON, pool, census, or effect-data file was edited — observations only.

Vision test (STEP 3): PASS — native image reading of `fleet_utility_human` scan (`Utility Fleet (Human).jpg.gif`), route native. All 10 scans in this batch read natively at 305x441; no cropping/upscaling needed; no illegible regions.

## Cards transcribed (batch b18)

| # | Premiere id | Scan | Pool file | Verdict |
|---|-------------|------|-----------|---------|
| 1 | event_secret_vorlon_aid | Secret Vorlon Aid.jpg.gif | premiere.json | CHANGED |
| 2 | event_seduction | Seduction.jpg.gif | premiere.json | CHANGED |
| 3 | event_self_doubt | Self Doubt.jpg.gif | premiere.json | CHANGED |
| 4 | event_shadow_strike | Shadow Strike.jpg.gif | premiere.json | CHANGED |
| 5 | event_short_term_goals | Short Term Goals.jpg.gif | premiere.json | CHANGED |
| 6 | event_short_term_investment | Short Term Investment.jpg.gif | premiere.json | CHANGED |
| 7 | event_sneak_attack | Sneak Attack.jpg.gif | premiere.json | CHANGED |
| 8 | event_sortie | Sortie.jpg.gif | premiere.json | CHANGED |
| 9 | event_special_ops | Special Ops.jpg.gif | premiere.json | CHANGED |
| 10 | event_strafing_run | Strafing Run.jpg.gif | premiere.json | CHANGED |

## Verdict detail

All 10 cards are CHANGED: in every case the pool text describes different mechanics than the printed card.

1. **event_secret_vorlon_aid**: text differs completely (pool: Gain 2/3 Influence conditional on Kosh Naranek vs printed: Rotate a character with 2 Vorlon Marks, apply +5 Intrigue to an Intrigue conflict). cost blank/blank agrees.
2. **event_seduction**: text differs completely (pool: opponent's Inner Circle character joins your side vs printed: reduce target character's Intrigue by 1 per influence applied, min 1). cost blank/blank agrees.
3. **event_self_doubt**: text differs completely (pool: opposing character loses 2 primary stat during a conflict vs printed: rotate a supporting character for no effect). cost differs (printed 1 vs pool blank).
4. **event_shadow_strike**: text differs completely (pool: Add 4 to your total, no healing if lose vs printed: requires 2 Shadow Marks, target fleet, apply influence equal to its Military, neutralize if Military not greater than Shadow influence). cost differs (printed 2 Shadow Marks gate vs pool blank).
5. **event_short_term_goals**: text differs (pool: Gain 1 Influence immediately vs printed: Purge a Destiny Mark, Gain +1 influence — pool omits the Destiny Mark gate). cost differs (printed 1 vs pool blank).
6. **event_short_term_investment**: text differs completely (pool: Pay 1 Influence, gain 2 Influence next round vs printed: apply any amount, gain +1 per 3 applied next turn only, not toward power). cost blank/blank agrees.
7. **event_sneak_attack**: text differs completely (pool: opponent cannot play Event cards in response vs printed: apply influence equal to cost of another player's fleet, rotate that fleet). cost blank/blank agrees.
8. **event_sortie**: text differs completely (pool: fleets gain +1 Military per committed fleet vs printed: target location rotates to apply opposition equal to 1/5 of Military rating). cost blank/blank agrees.
9. **event_special_ops**: text differs completely (pool: Add 3 to your Intrigue total vs printed: all players may use Military to support or oppose a target Intrigue conflict). cost differs (printed 1 vs pool blank).
10. **event_strafing_run**: text differs completely (pool: loser's highest Military fleet rotated vs printed: all your fleets do +1 damage this turn when they attack). cost differs (printed 1 vs pool blank).

## Records written

One `.agent/CARD-TEXT/<premiere-id>.md` per card, each carrying:
- YAML front matter (document title, status, provenance with author_llm, source_image, pool_record, extracted_date)
- Printed text transcribed verbatim, flavour separated from rules text
- Title, type line, printed numbers, printed traits (none printed on any of the 10)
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

Row B5-0070: to be flipped to DONE via flip-ledger.ps1 after this report exists. Claim file `.agent/CLAIMS/B5-0070.json` held and released at close-out.

## Could not complete

Nothing — all 10 cards transcribed and recorded. The separate pool rewrite (B5-0103) remains gated on B5-0102 roll-up, which is not this row.
