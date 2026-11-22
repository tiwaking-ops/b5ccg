---
document:
  title: "Printed text of agenda_growth_in_chaos read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Growth in Chaos.jpg.gif"
  pool_record: {id: "agenda_growth_in_chaos", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Growth in Chaos

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Growth in Chaos
Type line: Centauri Agenda
Printed numbers: +1 Leadership per Shadow Mark, 2 Shadow Marks as 1 power
Printed traits: none printed as traits
Rules text:
Your ambassador gains a Shadow Mark.
The cost for you to play cards requiring
Shadow Marks is reduced by 1 for each Shadow Mark you have.
You may rotate this agenda to give
a character +1 Leadership per Shadow Mark you have.
Count each 2 Shadow Marks you have as 1 power.

Flavour text:
The Shadows believe that the younger races
can only grow stronger through forced evolution.
To that end, they infiltrate the governments of these
races and push them into war against one another.
The survivors, theoretically, will emerge stronger.

## Illegible regions

none

## Pool record text (current, quoted)

> text: Centauri only. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence whenever any player loses an Intrigue conflict.
> structured: isMajorAgenda=False; winCondition=INFLUENCE_20

## Verdict

CHANGED - printed text does not match pool record on any field.

Differences (printed versus pool):

1. text: printed "Your ambassador gains a Shadow Mark. The cost for you to play cards requiring Shadow Marks is reduced by 1 for each Shadow Mark you have. You may rotate this agenda to give a character +1 Leadership per Shadow Mark you have. Count each 2 Shadow Marks you have as 1 power.", pool "Centauri only. Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence whenever any player loses an Intrigue conflict."
2. structured: printed text has no winCondition statement; pool carries winCondition=INFLUENCE_20.

Checked and not a difference:

- title: printed "Growth in Chaos", pool id agenda_growth_in_chaos — agrees.
- type restriction: printed type line reads "Centauri Agenda"; pool carries "Centauri only" — equivalent.

## Proposed corrected record

```json
{
  "id": "agenda_growth_in_chaos",
  "title": "Growth in Chaos",
  "type": "AGENDA",
  "cost": null,
  "text": "Your ambassador gains a Shadow Mark. The cost for you to play cards requiring Shadow Marks is reduced by 1 for each Shadow Mark you have. You may rotate this agenda to give a character +1 Leadership per Shadow Mark you have. Count each 2 Shadow Marks you have as 1 power.",
  "flavour": "The Shadows believe that the younger races can only grow stronger through forced evolution. To that end, they infiltrate the governments of these races and push them into war against one another. The survivors, theoretically, will emerge stronger.",
  "structured": {
    "isMajorAgenda": false,
    "winCondition": "none_printed",
    "raceRestriction": "Centauri"
  },
  "traits": [],
  "printedNumbers": ["1", "2"]
}
```
