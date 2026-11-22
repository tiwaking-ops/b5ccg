---
document:
  title: "Printed text of aftermath_glory read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-03", version: "solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Glory.jpg.gif"
  pool_record: {id: "aftermath_glory", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Glory

## Printed text (transcribed verbatim)

Reading method: full-resolution image, no cropping, no upscaling.

Title: Glory
Type line: Won Diplomacy or Military Aftermath
Printed numbers: none
Printed traits: none

Rules text:
Target ambassador gains a Destiny Mark.

Flavour text:
As a former warship captain and now military governor of Babylon 5, John Sheridan is experienced in rallying his troops to follow his lead during times of crisis. This skill is critical for any leader to achieve victory.

## Illegible regions
None.

## Pool record text (current, quoted)

> id: aftermath_glory
> title: Glory
> type: AFTERMATH
> subtype: AFTERMATCH_WON
> rarity: RARE
> faction: ANY
> set: PREMIERE
> imageKey: glory
> text: "Play after winning a Diplomacy or Military conflict. Gain 2 Influence."
> triggerCondition: WON

## Verdict

CHANGED - printed rules text differs from the pool paraphrase on every behaviour field.

Differences (printed versus pool):

1. Rules text: printed "Target ambassador gains a Destiny Mark.", pool "Play after winning a Diplomacy or Military conflict. Gain 2 Influence."
2. triggerCondition: printed none explicit on the card; pool triggerCondition=WON.

Checked and not a difference: title ("Glory"), type (AFTERMATH).

## Proposed corrected record

```json
{
  "id": "aftermath_glory",
  "title": "Glory",
  "type": "AFTERMATH",
  "subtype": "AFTERMATCH_WON",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "glory",
  "text": "Target ambassador gains a Destiny Mark.",
  "triggerCondition": "WON"
}
```
