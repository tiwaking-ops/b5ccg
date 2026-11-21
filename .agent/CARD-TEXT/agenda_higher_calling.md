---
document:
  title: "Printed text of agenda_higher_calling read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Higher Calling.jpg.gif"
  pool_record: {id: "agenda_higher_calling", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Higher Calling

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Higher Calling
Type line: Agenda
Printed numbers: 2 Destiny Marks as 1 power, +4 to each ability
Printed traits: none printed as traits
Rules text:
Count each 2 Destiny Marks your
characters have as 1 power.
Your ambassador gains +4 to each of his abilities
while participating in any conflict which can result
in your faction gaining a Destiny Mark.
Shadow Marks and Vorlon Marks on all characters
for all factions count double.

Flavour text:
Some believe that the notions of good and evil boil down to
the answers to two questions — "Who are you?" and "What do you want?"
Not only are the answers, but indeed, the question answered first
may reveal a person's true self.

## Illegible regions

none

## Pool record text (current, quoted)

> text: Major Agenda. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence at the start of each round.
> structured: isMajorAgenda=True; winCondition=INFLUENCE_20

## Verdict

CHANGED - printed text does not match pool record on any field.

Differences (printed versus pool):

1. text: printed "Count each 2 Destiny Marks your characters have as 1 power. Your ambassador gains +4 to each of his abilities while participating in any conflict which can result in your faction gaining a Destiny Mark. Shadow Marks and Vorlon Marks on all characters for all factions count double.", pool "Major Agenda. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence at the start of each round."
2. structured: printed text has no winCondition statement; pool carries winCondition=INFLUENCE_20.

Checked and not a difference:

- title: printed "Higher Calling", pool id agenda_higher_calling — agrees.
- type: printed "Agenda"; pool type AGENDA — agrees.

## Proposed corrected record

```json
{
  "id": "agenda_higher_calling",
  "title": "Higher Calling",
  "type": "AGENDA",
  "cost": null,
  "text": "Count each 2 Destiny Marks your characters have as 1 power. Your ambassador gains +4 to each of his abilities while participating in any conflict which can result in your faction gaining a Destiny Mark. Shadow Marks and Vorlon Marks on all characters for all factions count double.",
  "flavour": "Some believe that the notions of good and evil boil down to the answers to two questions — \"Who are you?\" and \"What do you want?\" Not only are the answers, but indeed, the question answered first may reveal a person's true self.",
  "structured": {
    "isMajorAgenda": false,
    "winCondition": "none_printed"
  },
  "traits": [],
  "printedNumbers": ["2", "+4"]
}
```
