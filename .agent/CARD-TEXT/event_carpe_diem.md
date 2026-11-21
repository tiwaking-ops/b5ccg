---
document:
  title: "Printed text of event_carpe_diem read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Carpe Diem.jpg.gif"
  pool_record: {id: "event_carpe_diem", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Carpe Diem

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Carpe Diem
Type line: Event
Printed numbers: 5 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Each player may only play
Carpe Diem once per game.
Select an event in your discard pile.
Show that card to your opponents.
Put that event in your hand.

Flavour text:
An ancient Earth bard wrote
that "What's past is prologue."
The Minbari believe
that what's past may also be the future.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Each player may only play Carpe Diem once per game. Select an event in your discard pile. Show that card to your opponents. Put that event in your hand.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "5" in corner circle.

Checked and not a difference:

- title: printed "Carpe Diem", pool id event_carpe_diem — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_carpe_diem",
  "title": "Carpe Diem",
  "type": "EVENT",
  "cost": 5,
  "text": "Each player may only play Carpe Diem once per game. Select an event in your discard pile. Show that card to your opponents. Put that event in your hand.",
  "flavour": "An ancient Earth bard wrote that \"What's past is prologue.\" The Minbari believe that what's past may also be the future.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["5"]
}
```
