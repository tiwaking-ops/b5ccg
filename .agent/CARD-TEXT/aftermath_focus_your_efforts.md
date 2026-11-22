---
document:
  title: "Printed text of aftermath_focus_your_efforts read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-03", version: "solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Focus Your Efforts.jpg.gif"
  pool_record: {id: "aftermath_focus_your_efforts", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Focus Your Efforts

## Printed text (transcribed verbatim)

Reading method: full-resolution image, no cropping, no upscaling.

Title: Focus Your Efforts
Type line: Won Aftermath
Printed numbers: 2 (two abilities reduced and raised)
Printed traits: none

Rules text:
Target one of your participant characters.
Reduce one of his abilities (of 2 or more) by 2,
and raise another of his abilities by 2.

Flavour text:
People are sometimes unaware of their ability to influence events. Respect, or fear, comes through the actual exercise of power. The consequences cannot always be foreseen.

## Illegible regions
None.

## Pool record text (current, quoted)

> id: aftermath_focus_your_efforts
> title: Focus Your Efforts
> type: AFTERMATH
> subtype: AFTERMATCH_WON
> rarity: UNCOMMON
> faction: ANY
> set: PREMIERE
> imageKey: focus_your_efforts
> text: "Play after winning any conflict. Move one card from your discard pile to your hand."
> triggerCondition: WON

## Verdict

CHANGED - printed rules text differs from the pool paraphrase on every behaviour field.

Differences (printed versus pool):

1. Rules text: printed "Target one of your participant characters. Reduce one of his abilities (of 2 or more) by 2, and raise another of his abilities by 2.", pool "Play after winning any conflict. Move one card from your discard pile to your hand."
2. triggerCondition: printed none explicit on the card; pool triggerCondition=WON.

Checked and not a difference: title ("Focus Your Efforts"), type (AFTERMATH).

## Proposed corrected record

```json
{
  "id": "aftermath_focus_your_efforts",
  "title": "Focus Your Efforts",
  "type": "AFTERMATH",
  "subtype": "AFTERMATCH_WON",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "focus_your_efforts",
  "text": "Target one of your participant characters. Reduce one of his abilities (of 2 or more) by 2, and raise another of his abilities by 2.",
  "triggerCondition": "WON"
}
```
