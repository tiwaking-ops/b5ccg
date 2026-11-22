---
document:
  title: "Printed text of enh_fixed_in_their_ways read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Fixed in Their Ways.jpg.gif"
  pool_record: {id: "enh_fixed_in_their_ways", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Fixed in Their Ways

## Printed text (transcribed verbatim)

Reading method: read directly from the scan at native resolution; the rules text box is legible at 1x.

Title: Fixed in Their Ways
Type line: Faction Enhancement
Printed numbers: cost 4 (bottom-right circle); trait icon (Vorlon sunburst, bottom-left)
Printed traits: Vorlon (the sunburst trait icon is printed bottom-left)
Rules text:

Requires 1 Vorlon Mark to play. Target yourself.
Each turn in which you must discard a fleet due to a card
which required Shadow Marks to bring into play,
your ambassador gains 1 Vorlon Mark.
Your ambassador gains 1 Vorlon Mark when you sponsor this enhancement.

Flavour text:

The Vorlons have been called "lords of order".
They believe that they are responsible for guiding
the younger races, and can become impatient
when their directives are not followed.
It is not right to anger a Vorlon.

## Illegible regions

None.

## Pool record text (current, quoted)

--- enh_fixed_in_their_ways [premiere] type=ENHANCEMENT cost=4 ---
  text: Faction Enhancement. Your Influence costs for playing cards of your own faction are reduced by 1 (minimum 1).
  structured: diplomacyBonus=0; intrigueBonus=0; psiBonus=0; militaryBonus=0; leadershipBonus=0

## Verdict

CHANGED - printed text and pool text are entirely different cards sharing only the title/type/cost.

Differences (printed versus pool):

1. rules text: printed "Requires 1 Vorlon Mark to play. Target yourself. Each turn in which you must discard a fleet due to a card which required Shadow Marks to bring into play, your ambassador gains 1 Vorlon Mark. Your ambassador gains 1 Vorlon Mark when you sponsor this enhancement.", pool "Faction Enhancement. Your Influence costs for playing cards of your own faction are reduced by 1 (minimum 1)."
2. traits: printed card prints a Vorlon trait (sunburst icon bottom-left); pool has no traits field at all (0 of 446 records carry traits). The printed Vorlon trait is a finding.
3. cost mechanic: printed card costs 4 AND requires 1 Vorlon Mark to play; pool card costs 4 with no mark requirement.

Checked and not a difference:
- cost: printed 4, pool cost=4. Agrees.
- type line: printed "Faction Enhancement", pool type=ENHANCEMENT subtype Faction Enhancement. Agrees.
- title: printed "Fixed in Their Ways", pool id enh_fixed_in_their_ways / title Fixed in Their Ways. Agrees.

## Proposed corrected record

```json
{
  "id": "enh_fixed_in_their_ways",
  "title": "Fixed in Their Ways",
  "type": "ENHANCEMENT",
  "subtype": "Faction Enhancement",
  "cost": 4,
  "text": "Requires 1 Vorlon Mark to play. Target yourself. Each turn in which you must discard a fleet due to a card which required Shadow Marks to bring into play, your ambassador gains 1 Vorlon Mark. Your ambassador gains 1 Vorlon Mark when you sponsor this enhancement.",
  "flavour": "The Vorlons have been called \"lords of order\". They believe that they are responsible for guiding the younger races, and can become impatient when their directives are not followed. It is not right to anger a Vorlon.",
  "traits": ["Vorlon"],
  "diplomacyBonus": 0,
  "intrigueBonus": 0,
  "psiBonus": 0,
  "militaryBonus": 0,
  "leadershipBonus": 0
}
```
