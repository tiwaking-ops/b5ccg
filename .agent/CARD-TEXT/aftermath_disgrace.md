---
document:
  title: "Printed text of aftermath_disgrace read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-03", version: "solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Disgrace.jpg.gif"
  pool_record: {id: "aftermath_disgrace", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Disgrace

## Printed text (transcribed verbatim)

Reading method: full-resolution image, no cropping, no upscaling.

Title: Disgrace
Type line: Lost Military Aftermath
Printed numbers: none
Printed traits: none

Rules text:
Target a participating supporting character.
Fleets led by the character may not support or attack during conflicts initiated by his controller.

Flavour text:
Those who want the Centauri Republic to return to its glory days wish to crush the spirit of their enemies. They believe that, for too long, the Centauri have been a joke. They can feel powerful again only by demeaning those they have conquered.

## Illegible regions
None.

## Pool record text (current, quoted)

> id: aftermath_disgrace
> title: Disgrace
> type: AFTERMATH
> subtype: AFTERMATCH_LOST_MILITARY
> rarity: RARE
> faction: ANY
> set: PREMIERE
> imageKey: disgrace
> text: "Play on an opponent after they lose a Military conflict. That opponent's ambassador is rotated until healed."
> triggerCondition: LOST_MILITARY

## Verdict

CHANGED - printed rules text differs from the pool paraphrase on every behaviour field.

Differences (printed versus pool):

1. Rules text: printed "Target a participating supporting character. Fleets led by the character may not support or attack during conflicts initiated by his controller.", pool "Play on an opponent after they lose a Military conflict. That opponent's ambassador is rotated until healed."
2. triggerCondition: printed none explicit on the card; pool triggerCondition=LOST_MILITARY.

Checked and not a difference: title ("Disgrace"), type (AFTERMATH).

## Proposed corrected record

```json
{
  "id": "aftermath_disgrace",
  "title": "Disgrace",
  "type": "AFTERMATH",
  "subtype": "AFTERMATCH_LOST_MILITARY",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "disgrace",
  "text": "Target a participating supporting character. Fleets led by the character may not support or attack during conflicts initiated by his controller.",
  "triggerCondition": "LOST_MILITARY"
}
```
