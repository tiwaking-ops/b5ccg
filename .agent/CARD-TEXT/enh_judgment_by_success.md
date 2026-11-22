---
document:
  title: "Printed text of enh_judgment_by_success read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Judgement by Sucess.jpg.gif"
  pool_record: {id: "enh_judgment_by_success", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Judgement by Success

## Printed text (transcribed verbatim)

Reading method: read directly from the scan at native resolution; the rules text box is legible at 1x.

Title: Judgement by Success
Type line: Faction Enhancement
Printed numbers: cost 3 (bottom-right circle)
Printed traits: none printed as a separate trait line
Rules text:

Target one player.
Whenever that player wins a conflict,
reduce his unrest by 1.
Whenever that player loses a conflict,
increase his unrest by 1.

Flavour text:

It is a sad truth that the common people of most races
judge their leaders by how often they succeed,
without much consideration for the methods used.
Often, their attitude comes down to,
"What have you done for me lately?"

## Illegible regions

None.

## Pool record text (current, quoted)

--- enh_judgment_by_success [premiere] type=ENHANCEMENT cost=3 ---
  text: Faction Enhancement. Gain 1 Influence whenever you win two or more conflicts in the same round.
  structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text and pool text differ; cost matches (3), type line matches (Faction Enhancement), behaviour differs. Title spelling also differs: printed "Judgement", pool id "enh_judgment_by_success" (US spelling "Judgment").

Differences (printed versus pool):

1. title spelling: printed title is "Judgement by Success" (British spelling with "dge"), pool id is "enh_judgment_by_success" (US spelling "judgment"). The pool id reflects the US spelling; the card prints the British spelling.
2. rules text: printed "Target one player. Whenever that player wins a conflict, reduce his unrest by 1. Whenever that player loses a conflict, increase his unrest by 1.", pool "Faction Enhancement. Gain 1 Influence whenever you win two or more conflicts in the same round."
3. behaviour: printed card adjusts unrest based on a targeted player's conflict wins/losses; pool card grants influence for winning multiple conflicts per round.

Checked and not a difference:
- cost: printed 3, pool cost=3. Agrees.
- type line: printed "Faction Enhancement", pool type=ENHANCEMENT subtype Faction Enhancement. Agrees.

## Proposed corrected record

```json
{
  "id": "enh_judgment_by_success",
  "title": "Judgement by Success",
  "type": "ENHANCEMENT",
  "subtype": "Faction Enhancement",
  "cost": 3,
  "text": "Target one player. Whenever that player wins a conflict, reduce his unrest by 1. Whenever that player loses a conflict, increase his unrest by 1.",
  "flavour": "It is a sad truth that the common people of most races judge their leaders by how often they succeed, without much consideration for the methods used. Often, their attitude comes down to, \"What have you done for me lately?\"",
  "traits": [],
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0,
  "note_title_spelling": "Card prints \"Judgement\" (British spelling); pool id uses \"judgment\" (US spelling). Record the printed spelling as the title."
}
```
