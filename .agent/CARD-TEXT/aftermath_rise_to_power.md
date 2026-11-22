---
document:
  title: "Printed text of aftermath_rise_to_power read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Rise to Power.jpg.gif"
  pool_record: {id: "aftermath_rise_to_power", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Rise to Power

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Rise to Power
Type line: Won Military Aftermath
Printed numbers: 3 Intrigue, +1 influence per mark purged
Printed traits: none printed as traits
Rules text:
Rotate your ambassador and one other
character you control with at least 3 Intrigue.
Purge up to two Destiny Marks from your
ambassador. Gain 1 influence for each mark
purged. Ambassador gains a Doom Mark.

Flavour text:
"Sorry, I wasn't thinking.
It felt very natural, though."
—Londo Mollan

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Rotate your ambassador and one other character you control with at least 3 Intrigue. Purge up to two Destiny Marks from your ambassador. Gain 1 influence for each mark purged. Ambassador gains a Doom Mark.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Rise to Power", pool id aftermath_rise_to_power — agrees.
- type: printed "Won Military Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_rise_to_power",
  "title": "Rise to Power",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Rotate your ambassador and one other character you control with at least 3 Intrigue. Purge up to two Destiny Marks from your ambassador. Gain 1 influence for each mark purged. Ambassador gains a Doom Mark.",
  "flavour": "\"Sorry, I wasn't thinking.\" \"It felt very natural, though.\" —Londo Mollan",
  "structured": {},
  "traits": [],
  "printedNumbers": ["3", "+1"]
}
```
