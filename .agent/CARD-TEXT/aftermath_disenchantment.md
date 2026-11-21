---
document:
  title: "Printed text of aftermath_disenchantment read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-hermes-solar-mini4-03", version: "solar-mini4:free"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Disenchantment.jpg.gif"
  pool_record: {id: "aftermath_disenchantment", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Disenchantment

## Printed text (transcribed verbatim)

Reading method: full-resolution image, no cropping, no upscaling.

Title: Disenchantment
Type line: AFTERMATCH
Printed numbers: none
Printed traits: none

Rules text:
Demote target participant Inner Circle character, other than an ambassador, to a supporting character.
The target character does not ready during the next ready round.
(Discard this aftermath after play.)

Flavour text:
Powerful events beyond the control of Babylon 5's command staff threaten to undermine the station's status. The military officers in charge must follow orders from Earth or face disciplinary action. The only other option is treason.

## Illegible regions
None.

## Pool record text (current, quoted)

> id: aftermath_disenchantment
> title: Disenchantment
> type: AFTERMATH
> subtype: AFTERMATCH_LOST
> rarity: UNCOMMON
> faction: ANY
> set: PREMIERE
> imageKey: disenchantment
> text: "Play on an opponent after they lose a Diplomacy conflict. That opponent loses 1 Influence."
> triggerCondition: LOST

## Verdict

CHANGED - printed rules text differs from the pool paraphrase on every behaviour field.

Differences (printed versus pool):

1. Rules text: printed "Demote target participant Inner Circle character, other than an ambassador, to a supporting character. The target character does not ready during the next ready round. (Discard this aftermath after play.)", pool "Play on an opponent after they lose a Diplomacy conflict. That opponent loses 1 Influence."
2. triggerCondition: printed none explicit on the card; pool triggerCondition=LOST.

Checked and not a difference: title ("Disenchantment"), type (AFTERMATH).

## Proposed corrected record

```json
{
  "id": "aftermath_disenchantment",
  "title": "Disenchantment",
  "type": "AFTERMATH",
  "subtype": "AFTERMATCH_LOST",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "disenchantment",
  "text": "Demote target participant Inner Circle character, other than an ambassador, to a supporting character. The target character does not ready during the next ready round. (Discard this aftermath after play.)",
  "triggerCondition": "LOST"
}
```
