---
document:
  title: "Printed text of aftermath_harvest_souls read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-03", version: "solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Harvest Souls.jpg.gif"
  pool_record: {id: "aftermath_harvest_souls", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Harvest Souls

## Printed text (transcribed verbatim)

Reading method: full-resolution image, no cropping, no upscaling.

Title: Harvest Souls
Type line: Participant Aftermath
Printed numbers: none
Printed traits: none

Rules text:
Rotate a Soul Hunter you control.
Your ambassador gains all the Destiny Marks
from all supporting characters
neutralized in the conflict.
(Discard this aftermath after play.)

Flavour text:
"I give you a great gift — to live forever, in here. I will be careful. You will hardly feel it when your body dies."
—The Soul Hunter

## Illegible regions
None.

## Pool record text (current, quoted)

> id: aftermath_harvest_souls
> title: Harvest Souls
> type: AFTERMATH
> subtype: AFTERMATCH_PARTICIPANT
> rarity: RARE
> faction: ANY
> set: PREMIERE
> imageKey: harvest_souls
> text: "Play after any conflict. Take 2 cards at random from the losing player's hand."
> triggerCondition: PARTICIPANT

## Verdict

CHANGED - printed rules text differs from the pool paraphrase on every behaviour field.

Differences (printed versus pool):

1. Rules text: printed "Rotate a Soul Hunter you control. Your ambassador gains all the Destiny Marks from all supporting characters neutralized in the conflict. (Discard this aftermath after play.)", pool "Play after any conflict. Take 2 cards at random from the losing player's hand."
2. triggerCondition: printed none explicit on the card; pool triggerCondition=PARTICIPANT.

Checked and not a difference: title ("Harvest Souls"), type (AFTERMATH).

## Proposed corrected record

```json
{
  "id": "aftermath_harvest_souls",
  "title": "Harvest Souls",
  "type": "AFTERMATH",
  "subtype": "AFTERMATCH_PARTICIPANT",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "harvest_souls",
  "text": "Rotate a Soul Hunter you control. Your ambassador gains all the Destiny Marks from all supporting characters neutralized in the conflict. (Discard this aftermath after play.)",
  "triggerCondition": "PARTICIPANT"
}
```
