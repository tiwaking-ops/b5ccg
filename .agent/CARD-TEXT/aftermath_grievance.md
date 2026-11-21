---
document:
  title: "Printed text of aftermath_grievance read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-03", version: "solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Grievance.jpg.gif"
  pool_record: {id: "aftermath_grievance", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Grievance

## Printed text (transcribed verbatim)

Reading method: full-resolution image, no cropping, no upscaling.

Title: Grievance
Type line: Won Aftermath
Printed numbers: 1 (influence lost and gained)
Printed traits: none

Rules text:
Target the winner of the conflict.
Hold a Babylon 5 vote.
If the vote passes, target loses 1 influence,
while you and Babylon 5 gain 1 influence.
If the vote fails, you lose 1 influence.
(Discard this aftermath after play.)

Flavour text:
The Babylon 5 Advisory Council can mediate disputes between the races, by mutual consent. Of course, that assumes the loser will honor the decision of the Council.

## Illegible regions
None.

## Pool record text (current, quoted)

> id: aftermath_grievance
> title: Grievance
> type: AFTERMATH
> subtype: AFTERMATCH_WON
> rarity: UNCOMMON
> faction: ANY
> set: PREMIERE
> imageKey: grievance
> text: "Play after winning any conflict. One opponent must discard 1 card."
> triggerCondition: WON

## Verdict

CHANGED - printed rules text differs from the pool paraphrase on every behaviour field.

Differences (printed versus pool):

1. Rules text: printed "Target the winner of the conflict. Hold a Babylon 5 vote. If the vote passes, target loses 1 influence, while you and Babylon 5 gain 1 influence. If the vote fails, you lose 1 influence. (Discard this aftermath after play.)", pool "Play after winning any conflict. One opponent must discard 1 card."
2. triggerCondition: printed none explicit on the card; pool triggerCondition=WON.

Checked and not a difference: title ("Grievance"), type (AFTERMATH).

## Proposed corrected record

```json
{
  "id": "aftermath_grievance",
  "title": "Grievance",
  "type": "AFTERMATH",
  "subtype": "AFTERMATCH_WON",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "grievance",
  "text": "Target the winner of the conflict. Hold a Babylon 5 vote. If the vote passes, target loses 1 influence, while you and Babylon 5 gain 1 influence. If the vote fails, you lose 1 influence. (Discard this aftermath after play.)",
  "triggerCondition": "WON"
}
```
