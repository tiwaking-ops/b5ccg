---
document:
  title: "B5-0079 - Card-pool diff batch 27/49 (AFTERMATH, 10 cards) transcribed from scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  assessor_llm: none
---

# B5-0079 — Card-pool diff batch 27/49 (AFTERMATH, 10 cards)

## Summary

Claimed `B5-0079` (scope `card-text/b27`) as agent `opencode-nemotron-super-vl-07` (javac 25.0.4.1). This row transcribes the PRINTED text of 10 AFTERMATH cards from their scans and files one record per card under `.agent/CARD-TEXT/`, comparing each against the pool record. No `.java`, JSON, pool, census, or effect-data file was edited — observations only.

Vision test (STEP 3): PASS — native image reading of `fleet_utility_human` scan (`Utility Fleet (Human).jpg.gif`), route native. All 10 scans in this batch read natively at 305x441; no cropping/upscaling needed; no illegible regions.

## Cards transcribed (batch b27)

| # | Premiere id | Scan | Pool file | Verdict |
|---|-------------|------|-----------|---------|
| 1 | aftermath_approval_of_the_grey | Approval of the Grey.jpg.gif | premiere.json | CHANGED |
| 2 | aftermath_assigning_blame | Assigning Blame.jpg.gif | premiere.json | CHANGED |
| 3 | aftermath_battle_tested | Battle Tested.jpg.gif | premiere.json | CHANGED |
| 4 | aftermath_blood_oath | Blood Oath.jpg.gif | premiere.json | CHANGED |
| 5 | aftermath_casualty_reports | Casualty Reports.jpg.gif | premiere.json | CHANGED |
| 6 | aftermath_combat_experience | Combat Experience.jpg.gif | premiere.json | CHANGED |
| 7 | aftermath_crisis_of_self | Crisis of Self.jpg.gif | premiere.json | CHANGED |
| 8 | aftermath_despair | Despair.jpg.gif | premiere.json | CHANGED |
| 9 | aftermath_develop_relationship | Develop Relationship.jpg.gif | premiere.json | CHANGED |
| 10 | aftermath_diplomatic_advantage | Diplomatic Advantage.jpg.gif | premiere.json | CHANGED |

## Verdict detail

All 10 cards are CHANGED: in every case the pool text describes different mechanics than the printed card.

1. **aftermath_approval_of_the_grey**: printed "Target one of your supporting characters who is a Grey Council Member. Promote that character to the Inner Circle." vs pool "Minbari only. Play after winning any conflict. Gain 1 Influence and heal one face-down character." Completely different.
2. **aftermath_assigning_blame**: printed "Target ambassador loses 2 Diplomacy." vs pool "Play after losing any conflict. One opponent loses 1 Influence." Different.
3. **aftermath_battle_tested**: printed "Target a character who led a participating fleet. Increase the target's Leadership by 1..." vs pool "Play after participating in a Military conflict. One of your characters gains +1 Leadership permanently." Different.
4. **aftermath_blood_oath**: printed "Target a participant character... gains a Strife Mark when attacking characters controlled by that player." vs pool "Play after losing any conflict. Declare a Blood Oath against the winner; your conflicts against them gain +2..." Different.
5. **aftermath_casualty_reports**: printed "Each player with a participant supporting character who led a fleet... must discard one of those characters." vs pool "Play after a Military conflict. Each player who participated must rotate one fleet. Gain 1 Influence." Different.
6. **aftermath_combat_experience**: printed "Participant character gains +1 Leadership." vs pool "Play after participating in a Military conflict. Draw 1 card." Different.
7. **aftermath_crisis_of_self**: printed "Cannot target an ambassador. Rotate target participant character if he is ready..." vs pool "Play on an opponent after they lose a conflict. That opponent must discard 2 cards." Different.
8. **aftermath_despair**: printed "Target a player with a Doom Mark. Whenever the player loses a conflict, all of his characters have -1 to each ability..." vs pool "Play on an opponent after they lose any conflict. That opponent loses 2 Influence." Different.
9. **aftermath_develop_relationship**: printed "Target another player's supporting character... That character gains +1 to all his abilities..." vs pool "Play after any conflict. You and one other participant each draw 1 card." Different.
10. **aftermath_diplomatic_advantage**: printed "Play on your ambassador. You must have won the conflict by 10 or more strength..." vs pool "Play after winning a Diplomacy conflict. Gain 2 Influence and draw 1 card." Different.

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

Row B5-0079: to be flipped to DONE via flip-ledger.ps1 after this report exists. Claim file `.agent/CLAIMS/B5-0079.json` held and released at close-out.

## Could not complete

Nothing — all 10 cards transcribed and recorded. The separate pool rewrite (B5-0103) remains gated on B5-0102 roll-up, which is not this row.
