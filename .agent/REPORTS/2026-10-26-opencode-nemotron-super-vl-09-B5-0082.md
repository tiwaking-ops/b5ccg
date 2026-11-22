---
document:
  title: "B5-0082 - Card-pool diff batch 30/49 (AFTERMATH, 10 cards) transcribed from scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0082 — Card-pool diff batch 30/49 (AFTERMATH, 10 cards)

## Summary

Claimed `B5-0082` (scope `card-text/b30`) as agent `opencode-nemotron-super-vl-09` (javac 25.0.4.1). This row transcribes the PRINTED text of 10 AFTERMATH cards from their scans and files one record per card under `.agent/CARD-TEXT/`, comparing each against the pool record. No `.java`, JSON, pool, census, or effect-data file was edited — observations only.

Vision test (STEP 3): PASS — native image reading of `fleet_utility_human` scan (`Utility Fleet (Human).jpg.gif`), route native. All 10 scans in this batch read natively at 305x441; no cropping/upscaling needed; no illegible regions.

## Cards transcribed (batch b30)

| # | Premiere id | Scan | Pool file | Verdict |
|---|-------------|------|-----------|---------|
| 1 | aftermath_negotiated_surrender | Negotiated Surrender.jpg.gif | premiere.json | CHANGED |
| 2 | aftermath_news_of_defeat | News of Defeat.jpg.gif | premiere.json | CHANGED |
| 3 | aftermath_nightmares | Nightmares.jpg.gif | premiere.json | CHANGED |
| 4 | aftermath_no_escape | No Escape.jpg.gif | premiere.json | CHANGED |
| 5 | aftermath_older_but_wiser | Older But Wiser.jpg.gif | premiere.json | CHANGED |
| 6 | aftermath_paying_for_sins | Paying for Sins.jpg.gif | premiere.json | CHANGED |
| 7 | aftermath_personal_enemies | Personnal Enemies.jpg.gif | premiere.json | CHANGED |
| 8 | aftermath_personal_involvement | Personal Involvement.jpg.gif | premiere.json | CHANGED |
| 9 | aftermath_personal_sacrifice | Personal Sacrifice.jpg.gif | premiere.json | CHANGED |
| 10 | aftermath_protests | Protests.jpg.gif | premiere.json | CHANGED |

## Verdict detail

All 10 cards are CHANGED: in every case the pool text describes different mechanics than the printed card.

1. **aftermath_negotiated_surrender**: printed "Target both parties in a war conflict. Reduce both parties' tension toward each other to 4 and end the war..." vs pool "Play after a Military conflict. The loser may keep one fleet from being rotated. Gain 1 Influence." Completely different.
2. **aftermath_news_of_defeat**: printed "Target a player who lost a fleet in the conflict. His ambassador loses 1 point from an ability of your choice." vs pool "Play after a Military conflict. The loser must discard 1 card." Different.
3. **aftermath_nightmares**: printed "Target participant character gains a Doom Mark." vs pool "Play on an opponent after they lose any conflict. That opponent must skip drawing a card at end of this round." Different.
4. **aftermath_no_escape**: printed "Discard one participant fleet that received at least half its printed military ability in damage during the turn." vs pool "Play after a Military conflict. The loser may not withdraw any fleets; all committed fleets are rotated." Different.
5. **aftermath_older_but_wiser**: printed "Participant character gains +1 Diplomacy." vs pool "Play after participating in a Diplomacy conflict. Draw 1 card." Different.
6. **aftermath_paying_for_sins**: printed "Target a participant Inner Circle character, besides the ambassador, who has a Doom Mark. Discard the target character." vs pool "Play on an opponent after they lose an Intrigue conflict. That opponent must rotate their highest-Intrigue character." Different.
7. **aftermath_personal_enemies**: printed "Target the ambassador. The ambassador's controller must apply 1 influence to rotate his ambassador during his action." vs pool "Play on an opponent after they lose any conflict. One of your characters gains +1 to all stats when opposing that player this round." Different.
8. **aftermath_personal_involvement**: printed "Discard a neutralized participant Inner Circle character. Cannot target an ambassador." vs pool "Play after losing any conflict. Draw 1 card." Different.
9. **aftermath_personal_sacrifice**: printed "Target your participant ambassador. The amount of damage required to neutralize your ambassador drops by 2..." vs pool "Play after winning any conflict. Gain 1 Influence." Different.
10. **aftermath_protests**: printed "Target ambassador's race must have unrest of 4 or 5. Target ambassador's highest ability drops to 0." vs pool "Play on an opponent after they lose a Diplomacy conflict. All other players gain 1 Influence." Different.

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

Row B5-0082: to be flipped to DONE via flip-ledger.ps1 after this report exists. Claim file `.agent/CLAIMS/B5-0082.json` held and released at close-out.

## Could not complete

Nothing — all 10 cards transcribed and recorded. The separate pool rewrite (B5-0103) remains gated on B5-0102 roll-up, which is not this row.
