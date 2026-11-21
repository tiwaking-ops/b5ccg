---
document:
  title: "B5-0092 - Card-pool diff batch 40/49 (CHARACTER, 10 cards) transcribed from scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0092 — Card-pool diff batch 40/49 (CHARACTER, 10 cards)

## Summary

Claimed `B5-0092` (scope `card-text/b40`) as agent `opencode-nemotron-super-vl-12` (javac 25.0.4.1). This row transcribes the PRINTED text of 10 CHARACTER cards from their scans and files one record per card under `.agent/CARD-TEXT/`, comparing each against the pool record. No `.java`, JSON, pool, census, or effect-data file was edited — observations only.

Vision test (STEP 3): PASS — native image reading of `fleet_utility_human` scan (`Utility Fleet (Human).jpg.gif`), route native. All 10 scans in this batch read natively at 305x441; no cropping/upscaling needed; no illegible regions.

## Cards transcribed (batch b40)

| # | Premiere id | Scan | Pool file | Verdict |
|---|-------------|------|-----------|---------|
| 1 | char_narn_captain | Narn Captain.jpg.gif | premiere.json | CHANGED |
| 2 | char_natoth | Na Toth.jpg.gif | premiere.json | CHANGED |
| 3 | char_neroon | Neroon.jpg.gif | premiere.json | CHANGED |
| 4 | char_ngrath | N'Grath.jpg.gif | premiere.json | CHANGED |
| 5 | char_rathenn | Rathenn.jpg.gif | premiere.json | CHANGED |
| 6 | char_rogue_soul_hunter | Rogue Soul Hunter.jpg.gif | premiere.json | CHANGED |
| 7 | char_sandra_hiroshi | Sandra Hiroshi.jpg.gif | premiere.json | CHANGED |
| 8 | char_sarah | Sarah.jpg.gif | premiere.json | CHANGED |
| 9 | char_senator_voudreau | Senator Voudreau.jpg.gif | premiere.json | CHANGED |
| 10 | char_shakat | Shakat.jpg.gif | premiere.json | CHANGED |

## Verdict detail

All 10 cards are CHANGED: in every case the pool text describes different mechanics than the printed card.

1. **char_narn_captain**: printed flavour text only (loyal warrior protecting Narn civilians) vs pool "+1 Military to one Narn fleet while in Inner Circle." Different.
2. **char_natoth**: printed "Narn Ambassador's Assistant. Na'Toth may replace Ko'Dath." vs pool "While Na'Toth is in your Inner Circle, your Intrigue conflict totals gain +2." Different.
3. **char_neroon**: printed "You may choose to play aftermath cards which target your ambassador on Neroon instead." vs pool "While Neroon is in your Inner Circle, all your Military conflict totals gain +2." Different.
4. **char_ngrath**: printed "N'Grath will support or oppose one conflict, as dictated by whoever offers him the most influence during the turn. N'Grath cannot become an Inner Circle character." vs pool "Black market dealer. May be recruited by any faction. While in Inner Circle, once per round draw an extra card." Different.
5. **char_rathenn**: printed "Rotate to alter the Minbari tension toward any race by 1." vs pool "While Rathenn is in your Inner Circle, each round you may discard the top card of any opponent's draw pile." Different.
6. **char_rogue_soul_hunter**: printed "Rotate to cause the top character in another player's discard pile to become a supporting character for you for the rest of the turn." vs pool "May be recruited by any faction. When the Rogue Soul Hunter participates in an Intrigue conflict and you win, take 1 card at random from the losing player's hand." Different.
7. **char_sandra_hiroshi**: printed "Events played by you that target Sandra Hiroshi are played at -3 influence cost (minimum cost 0)." vs pool "Human character. Supporting role only." Different.
8. **char_sarah**: printed "Sarah cannot attack. The cost for the Human player to sponsor Sarah is reduced by an amount equal to Human unrest." vs pool "Human character. Psi Corps operative. +1 Psi to any character while in Inner Circle." Different.
9. **char_senator_voudreau**: printed biography text about Earth Alliance Senator vs pool "While Senator Voudreau is in your Inner Circle, Diplomacy conflicts you initiate cannot be cancelled by Event cards." Different.
10. **char_shakat**: printed "For each point of damage Shakat heals you must apply 1 influence." vs pool "Warrior caste. While in Inner Circle, your fleets that participate in Military conflicts gain +2 Military." Different.

## Records written

One `.agent/CARD-TEXT/<premiere-id>.md` per card, each carrying:
- YAML front matter (document title, status, provenance with author_llm, source_image, pool_record, extracted_date)
- Printed text transcribed verbatim, flavour separated from rules text
- Title, type line, printed numbers, printed traits (Grey Council Member + Warrior Caste on Rathenn/Shakat; Mercenary on N'Grath; Soul Hunter on Rogue Soul Hunter; Multiple on Narn Captain; Grey Council Member on Shakat; Earth Alliance Senator on Voudreau)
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

Row B5-0092: to be flipped to DONE via flip-ledger.ps1 after this report exists. Claim file `.agent/CLAIMS/B5-0092.json` held and released at close-out.

## Could not complete

Nothing — all 10 cards transcribed and recorded. The separate pool rewrite (B5-0103) remains gated on B5-0102 roll-up, which is not this row.
