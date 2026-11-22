---
document:
  title: "Printed text of event_decisive_tactics read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Decisive Tactics.jpg.gif"
  pool_record: {id: "event_decisive_tactics", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Decisive Tactics

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Decisive Tactics
Type line: Event
Printed numbers: +2 Leadership, +1 Leadership, 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Target character gains
+2 Leadership for this turn.
Target character gains an additional +1
Leadership for each Destiny Mark he has.

Flavour text:
Legend has it that the Shadows are invincible. But they're not.
With advanced technology, such as that
provided by the Vorlons, and with a brilliant
tactical leader, it's possible to outwit
and even defeat a Shadow capital ship.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target character gains +2 Leadership for this turn. Target character gains an additional +1 Leadership for each Destiny Mark he has.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "Decisive Tactics", pool id event_decisive_tactics — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_decisive_tactics",
  "title": "Decisive Tactics",
  "type": "EVENT",
  "cost": 1,
  "text": "Target character gains +2 Leadership for this turn. Target character gains an additional +1 Leadership for each Destiny Mark he has.",
  "flavour": "Legend has it that the Shadows are invincible. But they're not. With advanced technology, such as that provided by the Vorlons, and with a brilliant tactical leader, it's possible to outwit and even defeat a Shadow capital ship.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+2", "+1", "1"]
}
```
