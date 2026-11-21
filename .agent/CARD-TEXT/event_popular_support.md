---
document:
  title: "Printed text of event_popular_support read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Popular Support.jpg.gif"
  pool_record: {id: "event_popular_support", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Popular Support

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Popular Support
Type line: Event
Printed numbers: +2 Diplomacy, +1 Diplomacy per Destiny Mark, 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Target character gains
+2 Diplomacy for the turn.
In addition, he gains +1 Diplomacy
for each Destiny Mark he has.

Flavour text:
Popular support is necessary for any great leader.
Words are hollow without the
widespread backing of the masses.
On a confined station such as Babylon 5, a mass
uprising would quickly lead to chaos and bloodshed.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target character gains +2 Diplomacy for the turn. In addition, he gains +1 Diplomacy for each Destiny Mark he has.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "Popular Support", pool id event_popular_support — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_popular_support",
  "title": "Popular Support",
  "type": "EVENT",
  "cost": 1,
  "text": "Target character gains +2 Diplomacy for the turn. In addition, he gains +1 Diplomacy for each Destiny Mark he has.",
  "flavour": "Popular support is necessary for any great leader. Words are hollow without the widespread backing of the masses. On a confined station such as Babylon 5, a mass uprising would quickly lead to chaos and bloodshed.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+2", "+1", "1"]
}
```
