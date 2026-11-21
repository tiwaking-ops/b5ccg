---
document:
  title: "Printed text of event_the_price_of_power read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\The Price of Power.jpg.gif"
  pool_record: {id: "event_the_price_of_power", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# The Price of Power

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: The Price of Power
Type line: Event
Printed numbers: 7 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Target a player.
He must discard a character he controls
or he does not gain any influence
from conflicts this turn.

Flavour text:
As a political figure's power grows,
he often becomes increasingly isolated
and loses close friends.
Sometimes, ruthless politics can
have unforeseen, lethal consequences.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target a player. He must discard a character he controls or he does not gain any influence from conflicts this turn.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "7" in corner circle.

Checked and not a difference:

- title: printed "The Price of Power", pool id event_the_price_of_power — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_the_price_of_power",
  "title": "The Price of Power",
  "type": "EVENT",
  "cost": 7,
  "text": "Target a player. He must discard a character he controls or he does not gain any influence from conflicts this turn.",
  "flavour": "As a political figure's power grows, he often becomes increasingly isolated and loses close friends. Sometimes, ruthless politics can have unforeseen, lethal consequences.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["7"]
}
```
