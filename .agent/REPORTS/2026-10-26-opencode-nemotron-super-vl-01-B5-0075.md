---
document:
  title: "B5-0075 - Card-pool diff batch 23/49 (CONFLICT, 10 cards) transcribed from scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0075 — Card-pool diff batch 23/49 (CONFLICT, 10 cards)

## Summary

Claimed `B5-0075` (scope `card-text/b23`) as agent `opencode-nemotron-super-vl-01` (javac 25.0.4.1). This row transcribes the PRINTED text of 10 CONFLICT cards from their scans and files one record per card under `.agent/CARD-TEXT/`, comparing each against the pool record. No `.java`, JSON, pool, census, or effect-data file was edited — observations only.

Vision test (STEP 3): PASS — native image reading of `fleet_utility_human` scan (`Utility Fleet (Human).jpg.gif`), route native. All 10 scans in this batch read natively at 305x441; no cropping/upscaling needed; no illegible regions.

## Cards transcribed (batch b23)

| # | Premiere id | Scan | Pool file | Verdict |
|---|-------------|------|-----------|---------|
| 1 | conf_extreme_sanction | Extreme Sanction.jpg.gif | premiere.json | MATCH |
| 2 | conf_forced_impairment | Forced Impairment.jpg.gif | premiere.json | MATCH |
| 3 | conf_free_the_souls | Free the Souls.jpg.gif | premiere.json | MATCH |
| 4 | conf_gunboat_diplomacy | Gunboat Diplomacy.jpg.gif | premiere.json | MATCH |
| 5 | conf_hate_crime | Hate Crime.jpg.gif | premiere.json | MATCH |
| 6 | conf_humanitarian_aid | Humanitarian Aid.jpg.gif | premiere.json | MATCH |
| 7 | conf_hunter_prey | Hunter, Prey.jpg.gif | premiere.json | MATCH |
| 8 | conf_immortality_serum | Immortality Serum.jpg.gif | premiere.json | MATCH |
| 9 | conf_kidnapping | Kidnapping.jpg.gif | premiere.json | MATCH |
| 10 | conf_limited_strike | Limited Strike.jpg.gif | premiere.json | MATCH |

## Verdict detail

All 10 cards are MATCH: the printed rules text matches the pool text verbatim for every card in this batch. Title, type line, cost, and every structured field visible in the pool record agree with the printed card.

## Records written

One `.agent/CARD-TEXT/<premiere-id>.md` per card, each carrying:
- YAML front matter (document title, status, provenance with author_llm, source_image, pool_record, extracted_date)
- Printed text transcribed verbatim, flavour separated from rules text
- Title, type line, printed numbers, printed traits (Unique on Immortality Serum; none on the other 9)
- Rules text and flavour text blocks
- Illegible regions section (none — all legible)
- Pool record text quoted verbatim
- Verdict (MATCH) with "Checked and not a difference" lines for every field
- Proposed corrected record (JSON proposal; the rewrite row decides what to apply)

No `.agent/CARD-TEXT` transcript was edited for another card; no pool/census/effect-data file was edited.

## Gate

No `.java` or behaviour-carrying file changed by this row, so the verification gate `RUN_TESTS=1 sh compile.sh` is unaffected by this work; the HEAD failing-name set is unchanged. This row produces observations only; the pool rewrite (B5-0103) is a separate gated row on `resources`.

## Interpretation / DECISIONS

None required — no rulebook or governance interpretation was applied. The printed text is treated as the specification per A3 principle 3 (stated in `.agent/CARD-TEXT/README.md` §6 rule 6), which is the repo's existing procedure, not a new interpretation.

## Ledger status left behind

Row B5-0075: to be flipped to DONE via flip-ledger.ps1 after this report exists. Claim file `.agent/CLAIMS/B5-0075.json` held and released at close-out.

## Could not complete

Nothing — all 10 cards transcribed and recorded. The separate pool rewrite (B5-0103) remains gated on B5-0102 roll-up, which is not this row.
