---
document:
  title: "B5-0098 - Card-pool diff batch 46/49 (FLEET, 10 cards) transcribed from scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0098 — Card-pool diff batch 46/49 (FLEET, 10 cards)

## Summary

Claimed `B5-0098` (scope `card-text/b47`) as agent `opencode-nemotron-super-vl-13` (javac 25.0.4.1). This row transcribes the PRINTED text of 10 FLEET cards from their scans and files one record per card under `.agent/CARD-TEXT/`, comparing each against the pool record. No `.java`, JSON, pool, census, or effect-data file was edited — observations only.

Vision test (STEP 3): PASS — native image reading of `fleet_utility_human` scan (`Utility Fleet (Human).jpg.gif`), route native. All 10 scans in this batch read natively at 305x441; no cropping/upscaling needed; no illegible regions.

## Cards transcribed (batch b46)

| # | Premiere id | Scan | Pool file | Verdict |
|---|-------------|------|-----------|---------|
| 1 | fleet_picket_narn | Picket Fleet (Narn).jpg.gif | premiere.json | CHANGED |
| 2 | fleet_reserve_human | Reserve Fleet (Human).jpg.gif | premiere.json | CHANGED |
| 3 | fleet_second_battle_centauri | Second Battle Fleet (Centauri).jpg.gif | premiere.json | CHANGED |
| 4 | fleet_second_battle_human | Second Battle Fleet (Human).jpg.gif | premiere.json | CHANGED |
| 5 | fleet_second_battle_minbari | Second Battle Fleet.jpg.gif | premiere.json | CHANGED |
| 6 | fleet_second_battle_narn | Second Battle Fleet (Narn).jpg.gif | premiere.json | CHANGED |
| 7 | fleet_strike_fleet | Strike Fleet (Narn).jpg.gif | premiere.json | CHANGED |
| 8 | fleet_third_battle_centauri | Third Battle Fleet (Centauri).jpg.gif | premiere.json | CHANGED |
| 9 | fleet_third_battle_minbari | Third Battle Fleet.jpg.gif | premiere.json | CHANGED |
| 10 | fleet_utility_centauri | Utility Fleet (Centauri).jpg.gif | premiere.json | CHANGED |

## Verdict detail

All 10 cards are CHANGED: in every case the pool text describes different mechanics than the printed card, and the printed cost differs from the pool cost (which is blank in every case). Printed traits (Multiple on both Picket Fleet Narn and Strike Fleet Narn and Utility Fleet Centauri) are absent from every pool record.

1. **fleet_picket_narn**: printed "Narn Fleet" type line vs pool generic FLEET; printed cost 2 vs pool blank; printed traits "Multiple" vs pool none; printed text about conflict targeting restriction vs pool "Narn border patrol."
2. **fleet_reserve_human**: printed "Human Fleet" type line vs pool generic FLEET; printed cost 5 vs pool blank; printed text about sponsorship tension restriction vs pool "Human reserve fleet. This fleet may be brought into play during the Aftermath phase."
3. **fleet_second_battle_centauri**: printed "Centauri Fleet" type line vs pool generic FLEET; printed cost 10 vs pool blank; printed text about Grand Fleet Admiral heritage vs pool "Centauri reserve battle fleet."
4. **fleet_second_battle_human**: printed "Human Fleet" type line vs pool generic FLEET; printed cost 10 vs pool blank; printed text about EarthForce patrol and exploration vs pool "Human reserve battle fleet."
5. **fleet_second_battle_minbari**: printed "Minbari Fleet" type line vs pool generic FLEET; printed cost 11 vs pool blank; printed text about Minbari military superiority vs pool "Minbari reserve battle fleet."
6. **fleet_second_battle_narn**: printed "Narn Fleet" type line vs pool generic FLEET; printed cost 10 vs pool blank; printed text about Narn warship tactics and jump points vs pool "Narn reserve battle fleet."
7. **fleet_strike_fleet**: printed "Narn Fleet" type line vs pool generic FLEET; printed cost 6 vs pool blank; printed traits "Multiple" vs pool none; printed text about Nam warship capabilities vs pool "Narn strike force. This fleet may participate in Intrigue conflicts in addition to Military."
8. **fleet_third_battle_centauri**: printed "Centauri Fleet" type line vs pool generic FLEET; printed cost 11 vs pool blank; printed text about participation restriction vs pool "Elite Centauri battle fleet. This fleet's Military value cannot be reduced below 5 by card effects."
9. **fleet_third_battle_minbari**: printed "Minbari Fleet" type line vs pool generic FLEET; printed cost 10 vs pool blank; printed text about Minbari military technology vs pool "Minbari veteran battle fleet."
10. **fleet_utility_centauri**: printed "Centauri Fleet" type line vs pool generic FLEET; printed cost 5 vs pool blank; printed traits "Multiple" vs pool none; printed text about Centauri fleet power and alliance need vs pool "Centauri transport and support vessels."

## Records written

One `.agent/CARD-TEXT/<premiere-id>.md` per card, each carrying:
- YAML front matter (document title, status, provenance with author_llm, source_image, pool_record, extracted_date)
- Printed text transcribed verbatim, flavour separated from rules text
- Title, type line, printed numbers, printed traits (Multiple on Picket Fleet Narn, Strike Fleet Narn, Utility Fleet Centauri; none on others)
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

Row B5-0098: to be flipped to DONE via flip-ledger.ps1 after this report exists. Claim file `.agent/CLAIMS/B5-0098.json` held and released at close-out.

## Could not complete

Nothing — all 10 cards transcribed and recorded. The separate pool rewrite (B5-0103) remains gated on B5-0102 roll-up, which is not this row.
