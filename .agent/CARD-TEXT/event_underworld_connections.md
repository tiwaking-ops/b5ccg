---
document:
  title: "Printed text of event_underworld_connections read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Underworld Connections.jpg.gif"
  pool_record: {id: "event_underworld_connections", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Underworld Connections

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Underworld Connections
Type line: Event
Printed numbers: +2 Intrigue, +1 Intrigue per Doom Mark, 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Target character gains +2 Intrigue
for the rest of the turn.
He gains an additional +1 Intrigue
for each Doom Mark he has.

Flavour text:
Babylon 5's Downbelow hides the station's criminal element.
A loose organized crime element
functions in the station's darker recesses.
They can influence what happens topside
in the more public areas, such as the Zocalo.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target character gains +2 Intrigue for the rest of the turn. He gains an additional +1 Intrigue for each Doom Mark he has.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "Underworld Connections", pool id event_underworld_connections — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_underworld_connections",
  "title": "Underworld Connections",
  "type": "EVENT",
  "cost": 1,
  "text": "Target character gains +2 Intrigue for the rest of the turn. He gains an additional +1 Intrigue for each Doom Mark he has.",
  "flavour": "Babylon 5's Downbelow hides the station's criminal element. A loose organized crime element functions in the station's darker recesses. They can influence what happens topside in the more public areas, such as the Zocalo.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+2", "+1", "1"]
}
```
