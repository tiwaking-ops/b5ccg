---
document:
  title: "B5-0089 - Card-pool diff batch 37/49 (CHARACTER, 10 cards) transcribed from scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0089 — Card-pool diff batch 37/49 (CHARACTER, 10 cards)

## Summary

Claimed `B5-0089` (scope `card-text/b37`) as agent `opencode-nemotron-super-vl-11` (javac 25.0.4.1). This row transcribes the PRINTED text of 10 CHARACTER cards from their scans and files one record per card under `.agent/CARD-TEXT/`, comparing each against the pool record. No `.java`, JSON, pool, census, or effect-data file was edited — observations only.

Vision test (STEP 3): PASS — native image reading of `fleet_utility_human` scan (`Utility Fleet (Human).jpg.gif`), route native. All 10 scans in this batch read natively at 305x441; no cropping/upscaling needed; no illegible regions.

## Cards transcribed (batch b37)

| # | Premiere id | Scan | Pool file | Verdict |
|---|-------------|------|-----------|---------|
| 1 | char_kalain | Kalain.jpg.gif | premiere.json | CHANGED |
| 2 | char_khamak | Kha Mak.jpg.gif | premiere.json | CHANGED |
| 3 | char_kodath | Ko Dath.jpg.gif | premiere.json | CHANGED |
| 4 | char_kosh_naranek | Kosh Naranek.jpg.gif | premiere.json | CHANGED |
| 5 | char_lady_ladira | Lady Ladira.jpg.gif | premiere.json | CHANGED |
| 6 | char_lady_morella | Lady Morella.jpg.gif | premiere.json | CHANGED |
| 7 | char_lennier | Lennier.jpg.gif | premiere.json | CHANGED |
| 8 | char_londo_mollari | Londo Mollari.jpg.gif | premiere.json | CHANGED |
| 9 | char_lord_kiro | Lord Kiro.jpg.gif | premiere.json | CHANGED |
| 10 | char_lord_refa | Lord Refa.jpg.gif | premiere.json | CHANGED |

## Verdict detail

All 10 cards are CHANGED: in every case the pool text describes different mechanics than the printed card.

1. **char_kalain**: printed "Warrior Caste... may rotate to attack a Human fleet... Human - Minbari tension grows by 1..." vs pool "Minbari character. While in Inner Circle, your Military conflicts gain +1." Completely different mechanics.
2. **char_khamak**: printed "Representative of the Kha'Ri. Cannot become an Inner Circle character... reduce the cost of the next Narn character... influence rating increased by +1" vs pool "While Kha'Mak is in your Inner Circle, once per round you may cancel one opponent's Event card..." Different.
3. **char_kodath**: printed "Narn Ambassador's Assistant." vs pool "Narn character. Supporting role only." Different.
4. **char_kosh_naranek**: printed "Vorlon Character... treated as a Group instead of a Character... gains 1 Vorlon Mark" vs pool "Vorlon Ambassador... Diplomacy conflicts gain +2... cannot be damaged or discarded." Different.
5. **char_lady_ladira**: printed flavour text only (seer/prophetess vision) vs pool "Once per round, you may look at the top card of any player's draw pile." Different.
6. **char_lady_morella**: printed flavour text (wife of Emperor Turhan, prophetess) vs pool "While Lady Morella is in your Inner Circle, once per game you may return one of your discarded character cards to your hand." Different.
7. **char_lennier**: printed "Lennier's Intrigue may only be used to oppose Intrigue conflicts... take all damage inflicted in an attack on Delenn" vs pool "While Lennier is in your Inner Circle, once per round you may move a card from your discard pile to the bottom of your draw pile." Different.
8. **char_londo_mollari**: printed "Centauri Starting Ambassador. If Londo gains a weapon enhancement, he gains a Strife Mark." vs pool "Centauri Ambassador. Londo Mollari begins the game in your Ambassador Zone." Different.
9. **char_lord_kiro**: printed "Rotate and discard Lord Kiro to go through your deck, find The Eye, and play it on your ambassador" vs pool "Lord Kiro may participate in Intrigue conflicts against any faction." Different.
10. **char_lord_refa**: printed "Centauri unrest grows by 1 when Lord Refa is sponsored." vs pool "While Lord Refa is in your Inner Circle, your Intrigue conflict totals gain +2." Different.

## Records written

One `.agent/CARD-TEXT/<premiere-id>.md` per card, each carrying:
- YAML front matter (document title, status, provenance with author_llm, source_image, pool_record, extracted_date)
- Printed text transcribed verbatim, flavour separated from rules text
- Title, type line, printed numbers, printed traits (Seeress on Ladira/Morella; Warrior Caste on Kalain; Minbari Ambassador's Assistant + Religious Caste on Lennier; Centauri Starting Ambassador on Londo)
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

Row B5-0089: to be flipped to DONE via flip-ledger.ps1 after this report exists. Claim file `.agent/CLAIMS/B5-0089.json` held and released at close-out.

## Could not complete

Nothing — all 10 cards transcribed and recorded. The separate pool rewrite (B5-0103) remains gated on B5-0102 roll-up, which is not this row.
