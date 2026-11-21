---
document:
  title: "Printed text of aftermath_enrage read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-03", version: "solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Enrage.jpg.gif"
  pool_record: {id: "aftermath_enrage", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Enrage

## Printed text (transcribed verbatim)

Reading method: full-resolution image, no cropping, no upscaling.

Title: Enrage
Type line: Lost Diplomacy Aftermath
Printed numbers: 1 (influence per turn)
Printed traits: none

Rules text:
Target ambassador must apply 1 influence each turn at the beginning of the action round, or his Diplomacy ability for the turn is 0.

Flavour text:
As Londo Mollari gains more power, he becomes increasingly strident and demanding. With the military might of the Centauri fleet to back him up (and the support of the Shadows), he seems less amenable to reason.

## Illegible regions
None.

## Pool record text (current, quoted)

> id: aftermath_enrage
> title: Enrage
> type: AFTERMATH
> subtype: AFTERMATCH_LOST_DIPLOMACY
> rarity: UNCOMMON
> faction: ANY
> set: PREMIERE
> imageKey: enrage
> text: "Play after losing a Diplomacy conflict. Immediately initiate a free Military conflict against the winner."
> triggerCondition: LOST_DIPLOMACY

## Verdict

CHANGED - printed rules text differs from the pool paraphrase on every behaviour field.

Differences (printed versus pool):

1. Rules text: printed "Target ambassador must apply 1 influence each turn at the beginning of the action round, or his Diplomacy ability for the turn is 0.", pool "Play after losing a Diplomacy conflict. Immediately initiate a free Military conflict against the winner."
2. triggerCondition: printed none explicit on the card; pool triggerCondition=LOST_DIPLOMACY.

Checked and not a difference: title ("Enrage"), type (AFTERMATH).

## Proposed corrected record

```json
{
  "id": "aftermath_enrage",
  "title": "Enrage",
  "type": "AFTERMATH",
  "subtype": "AFTERMATCH_LOST_DIPLOMACY",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "enrage",
  "text": "Target ambassador must apply 1 influence each turn at the beginning of the action round, or his Diplomacy ability for the turn is 0.",
  "triggerCondition": "LOST_DIPLOMACY"
}
```
