---
document:
  title: "Printed text of event_the_opposition_rises read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\The Opposition Rises.jpg.gif"
  pool_record: {id: "event_the_opposition_rises", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# The Opposition Rises

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: The Opposition Rises
Type line: Event
Printed numbers: 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Target a player.
The cost for that player to sponsor any card
or play events increases by an amount
equal to his unrest for the rest of the turn.

Flavour text:
As each faction rises in prominence,
they acquire enemies both within
and outside of their own government.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target a player. The cost for that player to sponsor any card or play events increases by an amount equal to his unrest for the rest of the turn.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "The Opposition Rises", pool id event_the_opposition_rises — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_the_opposition_rises",
  "title": "The Opposition Rises",
  "type": "EVENT",
  "cost": 1,
  "text": "Target a player. The cost for that player to sponsor any card or play events increases by an amount equal to his unrest for the rest of the turn.",
  "flavour": "As each faction rises in prominence, they acquire enemies both within and outside of their own government.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
