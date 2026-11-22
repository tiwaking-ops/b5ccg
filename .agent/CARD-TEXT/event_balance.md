---
document:
  title: "Printed text of event_balance read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Balance.jpg.gif"
  pool_record: {id: "event_balance", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Balance

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Balance
Type line: Event
Printed numbers: none printed as numbers in rules text
Printed traits: none printed as traits
Rules text:
No player may apply more influence
during the turn than the current influence rating
of the least influential player.

Flavour text:
Blood cries out for blood. The feud between
the Centauri and the Narn has lasted for over 100 years.
Millions have died during their wars,
and neither side will trust the other to make peace.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "No player may apply more influence during the turn than the current influence rating of the least influential player.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Balance", pool id event_balance — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_balance",
  "title": "Balance",
  "type": "EVENT",
  "cost": null,
  "text": "No player may apply more influence during the turn than the current influence rating of the least influential player.",
  "flavour": "Blood cries out for blood. The feud between the Centauri and the Narn has lasted for over 100 years. Millions have died during their wars, and neither side will trust the other to make peace.",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
