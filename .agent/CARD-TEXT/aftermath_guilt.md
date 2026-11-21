---
document:
  title: "Printed text of aftermath_guilt read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-03", version: "solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Guilt.jpg.gif"
  pool_record: {id: "aftermath_guilt", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Guilt

## Printed text (transcribed verbatim)

Reading method: full-resolution image, no cropping, no upscaling.

Title: Guilt
Type line: Won Military Participant Aftermath
Printed numbers: none
Printed traits: none

Rules text:
Target a character who led a fleet that made an attack during the conflict.
Any fleets the character leads may not attack.

Flavour text:
All Londo Mollari ever really wanted was for his people to restore their glory days, when they were the dominant power in their part of the galaxy. He must face the consequences of his actions, when millions die to fulfill his vision.

## Illegible regions
None.

## Pool record text (current, quoted)

> id: aftermath_guilt
> title: Guilt
> type: AFTERMATH
> subtype: AFTERMATCH_WON_MILITARY
> rarity: UNCOMMON
> faction: ANY
> set: PREMIERE
> imageKey: guilt
> text: "Play on an opponent after they win a Military conflict. That opponent loses 1 Influence."
> triggerCondition: WON_MILITARY

## Verdict

CHANGED - printed rules text differs from the pool paraphrase on every behaviour field.

Differences (printed versus pool):

1. Rules text: printed "Target a character who led a fleet that made an attack during the conflict. Any fleets the character leads may not attack.", pool "Play on an opponent after they win a Military conflict. That opponent loses 1 Influence."
2. triggerCondition: printed none explicit on the card; pool triggerCondition=WON_MILITARY.

Checked and not a difference: title ("Guilt"), type (AFTERMATH).

## Proposed corrected record

```json
{
  "id": "aftermath_guilt",
  "title": "Guilt",
  "type": "AFTERMATH",
  "subtype": "AFTERMATCH_WON_MILITARY",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "guilt",
  "text": "Target a character who led a fleet that made an attack during the conflict. Any fleets the character leads may not attack.",
  "triggerCondition": "WON_MILITARY"
}
```
