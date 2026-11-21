---
document:
  title: "Printed text of agenda_as_it_was_meant_to_be read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\As It Was Meant To Be.jpg.gif"
  pool_record: {id: "agenda_as_it_was_meant_to_be", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# As It Was Meant To Be

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: As It Was Meant To Be
Type line: Major Agenda
Printed numbers: 1 power
Printed traits: none printed as traits
Rules text:
If the top card on your discard pile is
a character, enhancement, group or fleet
you may purge a Destiny Mark as an
action to put that card into your hand.
Your ambassador gains a Destiny Mark
each time you initiate and win a conflict.
Count each character you control with
a Destiny Mark as 1 power.

Flavour text:
Kosh wears an encounter suit to disguise his true appearance.
He claims that if he were seen, he
would be recognized by everyone.
But there's more to a Vorlon's true
appearance than Kosh admits.

## Illegible regions

none

## Pool record text (current, quoted)

> text: Major Agenda. Win Condition: Reach 20 Influence. Ongoing: Once per round, you may rotate this Agenda to force all other players to pass their next action.
> structured: isMajorAgenda=True; winCondition=INFLUENCE_20

## Verdict

CHANGED - printed text does not match pool record on any field.

Differences (printed versus pool):

1. text: printed "If the top card on your discard pile is a character, enhancement, group or fleet you may purge a Destiny Mark as an action to put that card into your hand. Your ambassador gains a Destiny Mark each time you initiate and win a conflict. Count each character you control with a Destiny Mark as 1 power.", pool "Major Agenda. Win Condition: Reach 20 Influence. Ongoing: Once per round, you may rotate this Agenda to force all other players to pass their next action."
2. structured: printed text has no winCondition=INFLUENCE_20 statement; pool carries winCondition=INFLUENCE_20.

Checked and not a difference:

- title: printed "As It Was Meant To Be", pool id agenda_as_it_was_meant_to_be — agrees.
- isMajorAgenda: printed type line reads "Major Agenda"; pool carries isMajorAgenda=True — agrees.

## Proposed corrected record

```json
{
  "id": "agenda_as_it_was_meant_to_be",
  "title": "As It Was Meant To Be",
  "type": "AGENDA",
  "cost": null,
  "text": "If the top card on your discard pile is a character, enhancement, group or fleet you may purge a Destiny Mark as an action to put that card into your hand. Your ambassador gains a Destiny Mark each time you initiate and win a conflict. Count each character you control with a Destiny Mark as 1 power.",
  "flavour": "Kosh wears an encounter suit to disguise his true appearance. He claims that if he were seen, he would be recognized by everyone. But there's more to a Vorlon's true appearance than Kosh admits.",
  "structured": {
    "isMajorAgenda": true,
    "winCondition": "none_printed"
  },
  "traits": [],
  "printedNumbers": ["1"]
}
```
