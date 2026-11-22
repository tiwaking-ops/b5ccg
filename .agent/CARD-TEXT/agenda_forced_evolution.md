---
document:
  title: "Printed text of agenda_forced_evolution read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Forced Evolution.jpg.gif"
  pool_record: {id: "agenda_forced_evolution", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Forced Evolution

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Forced Evolution
Type line: Major Agenda
Printed numbers: 5 Shadow Marks, 1 influence per turn, 1 fleet, 1 Shadow Mark
Printed traits: none printed as traits
Rules text:
Requires 5 Shadow Marks. Count the Shadow's
influence minus the Vorlon's influence as power.
You may transfer 1 influence per turn to the Shadows.
Rotate agenda and apply target fleet's influence cost
to neutralize 1 fleet with Military less than Shadow
influence; purge 1 Shadow Mark from your faction.

Flavour text:
"It's really simple.
You bring two sides together. They fight. A lot of them die.
But those who survive are stronger, smarter and better."
— Justin

## Illegible regions

none

## Pool record text (current, quoted)

> text: Major Agenda. Win Condition: Have the most characters in your Inner Circle. Ongoing: Characters you recruit cost 1 less Influence.
> structured: isMajorAgenda=True; winCondition=MOST_INNER_CIRCLE

## Verdict

CHANGED - printed text does not match pool record on any field.

Differences (printed versus pool):

1. text: printed "Requires 5 Shadow Marks. Count the Shadow's influence minus the Vorlon's influence as power. You may transfer 1 influence per turn to the Shadows. Rotate agenda and apply target fleet's influence cost to neutralize 1 fleet with Military less than Shadow influence; purge 1 Shadow Mark from your faction.", pool "Major Agenda. Win Condition: Have the most characters in your Inner Circle. Ongoing: Characters you recruit cost 1 less Influence."
2. structured: printed text has no winCondition statement; pool carries winCondition=MOST_INNER_CIRCLE.

Checked and not a difference:

- title: printed "Forced Evolution", pool id agenda_forced_evolution — agrees.
- isMajorAgenda: printed type line reads "Major Agenda"; pool carries isMajorAgenda=True — agrees.

## Proposed corrected record

```json
{
  "id": "agenda_forced_evolution",
  "title": "Forced Evolution",
  "type": "AGENDA",
  "cost": null,
  "text": "Requires 5 Shadow Marks. Count the Shadow's influence minus the Vorlon's influence as power. You may transfer 1 influence per turn to the Shadows. Rotate agenda and apply target fleet's influence cost to neutralize 1 fleet with Military less than Shadow influence; purge 1 Shadow Mark from your faction.",
  "flavour": "\"It's really simple. You bring two sides together. They fight. A lot of them die. But those who survive are stronger, smarter and better.\" — Justin",
  "structured": {
    "isMajorAgenda": true,
    "winCondition": "none_printed"
  },
  "traits": [],
  "printedNumbers": ["5", "1", "1", "1"]
}
```
