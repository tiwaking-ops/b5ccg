---
document:
  title: "Printed text of agenda_finish_the_war read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Finish the War.jpg.gif"
  pool_record: {id: "agenda_finish_the_war", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Finish the War

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Finish the War
Type line: Minbari Agenda
Printed numbers: 1 influence, 1 tension, 5 tension
Printed traits: none printed as traits
Rules text:
Once per turn you may lose 1 influence
to raise your tension toward the Humans by 1.
If your tension toward the Humans is at 5,
you may declare war conflicts against human factions
and they may declare war conflicts against you.

Flavour text:
The Minbari could have easily won the war, at the Battle of the Line.
They suddenly surrendered. No one knows quite why.
There is still great resentment among the warrior caste,
many of whom wish to continue the war.

## Illegible regions

none

## Pool record text (current, quoted)

> text: Minbari only. Win Condition: Reach 20 Influence. Ongoing: Your Military conflicts against Human players gain +3.
> structured: isMajorAgenda=False; winCondition=INFLUENCE_20

## Verdict

CHANGED - printed text does not match pool record on any field.

Differences (printed versus pool):

1. text: printed "Once per turn you may lose 1 influence to raise your tension toward the Humans by 1. If your tension toward the Humans is at 5, you may declare war conflicts against human factions and they may declare war conflicts against you.", pool "Minbari only. Win Condition: Reach 20 Influence. Ongoing: Your Military conflicts against Human players gain +3."
2. structured: printed text has no winCondition statement; pool carries winCondition=INFLUENCE_20.

Checked and not a difference:

- title: printed "Finish the War", pool id agenda_finish_the_war — agrees.
- type restriction: printed type line reads "Minbari Agenda"; pool carries "Minbari only" restriction — equivalent.

## Proposed corrected record

```json
{
  "id": "agenda_finish_the_war",
  "title": "Finish the War",
  "type": "AGENDA",
  "cost": null,
  "text": "Once per turn you may lose 1 influence to raise your tension toward the Humans by 1. If your tension toward the Humans is at 5, you may declare war conflicts against human factions and they may declare war conflicts against you.",
  "flavour": "The Minbari could have easily won the war, at the Battle of the Line. They suddenly surrendered. No one knows quite why. There is still great resentment among the warrior caste, many of whom wish to continue the war.",
  "structured": {
    "isMajorAgenda": false,
    "winCondition": "none_printed",
    "raceRestriction": "Minbari"
  },
  "traits": [],
  "printedNumbers": ["1", "1", "5"]
}
```
