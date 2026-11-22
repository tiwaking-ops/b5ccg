---
document:
  title: "Printed text of event_armistice read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Armistice.jpg.gif"
  pool_record: {id: "event_armistice", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Armistice

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Armistice
Type line: Event
Printed numbers: 4 (in rules text)
Printed traits: none printed as traits
Rules text:
Rotate your ambassador.
If the mutual tensions of two
races at war are each below 4,
the war ends during the draw round.

Flavour text:
Although some believe that war is inevitable,
after war comes and people face the reality of its horror,
they find the common ground for peace they dd not believe existed.

## Illegible regions

- "dd not believe existed": the word "dd" appears to be a misprint for "did". Recorded as printed.

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Rotate your ambassador. If the mutual tensions of two races at war are each below 4, the war ends during the draw round.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has number "4" in rules text.

Checked and not a difference:

- title: printed "Armistice", pool id event_armistice — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_armistice",
  "title": "Armistice",
  "type": "EVENT",
  "cost": null,
  "text": "Rotate your ambassador. If the mutual tensions of two races at war are each below 4, the war ends during the draw round.",
  "flavour": "Although some believe that war is inevitable, after war comes and people face the reality of its horror, they find the common ground for peace they dd not believe existed.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["4"]
}
```
