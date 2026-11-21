---
document:
  title: "Printed text of event_affirm_alliance read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Affirm Alliance.jpg.gif"
  pool_record: {id: "event_affirm_alliance", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Affirm Alliance

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Affirm Alliance
Type line: Event
Printed numbers: none printed as numbers in rules text
Printed traits: none printed as traits
Rules text:
Rotate your ambassador to sponsor or
promote a character at a cost reduced
by half the ambassador's Diplomacy.

Flavour text:
Babylon 5 was founded as a place where the sentient races of the
known galaxy could meet in peace to work out their differences.
Heads of state visit Babylon 5 to reaffirm
alliances and their support for the station's goals.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Rotate your ambassador to sponsor or promote a character at a cost reduced by half the ambassador's Diplomacy.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Affirm Alliance", pool id event_affirm_alliance — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_affirm_alliance",
  "title": "Affirm Alliance",
  "type": "EVENT",
  "cost": null,
  "text": "Rotate your ambassador to sponsor or promote a character at a cost reduced by half the ambassador's Diplomacy.",
  "flavour": "Babylon 5 was founded as a place where the sentient races of the known galaxy could meet in peace to work out their differences. Heads of state visit Babylon 5 to reaffirm alliances and their support for the station's goals.",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
