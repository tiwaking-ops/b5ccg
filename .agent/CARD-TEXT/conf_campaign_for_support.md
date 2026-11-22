---
document:
  title: "Printed text of conf_campaign_for_support read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Campaign for Support.jpg.gif"
  pool_record: {id: "conf_campaign_for_support", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
---

# Campaign for Support

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Campaign for Support
Type line: Diplomacy Conflict
Printed numbers: none visible
Printed traits: Diplomacy Conflict

Rules text:
Any player may be supported in this conflict. Whichever player generates the highest total gains an influence bonus on the next turn equal to the amount by which he exceeded the next highest total. This influence may only be applied to sponsor a new character, and it does not count as power.

Flavour text:
Any successful leader must have the support of the masses. Even a dictator will ultimately fall without the backing of his people.

## Illegible regions

- none

## Pool record text (current, quoted)

> Diplomacy conflict. Winner gains 2 Influence.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. type line: printed "Diplomacy Conflict", pool "Diplomacy conflict conflict" (pool record describes a different conflict type/content).
2. rules text: printed "Any player may be supported in this conflict. Whichever player generates the highest total gains an influence bonus on the next turn equal to the amount by which he exceeded the next highest total. This influence may only be applied to sponsor a new character, and it does not count as power.", pool "Diplomacy conflict. Winner gains 2 Influence.".

Checked and not a difference: title (Campaign for Support) agrees.

## Proposed corrected record

```json
{"id":"conf_campaign_for_support","type":"DIPLOMACY CONFLICT","text":"Any player may be supported in this conflict. Whichever player generates the highest total gains an influence bonus on the next turn equal to the amount by which he exceeded the next highest total. This influence may only be applied to sponsor a new character, and it does not count as power."}
```
