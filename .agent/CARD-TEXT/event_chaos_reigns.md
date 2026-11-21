---
document:
  title: "Printed text of event_chaos_reigns read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Chaos Reigns.jpg.gif"
  pool_record: {id: "event_chaos_reigns", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Chaos Reigns

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Chaos Reigns
Type line: Event
Printed numbers: 2 Shadow Marks; 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Requires 2 Shadow Marks to play.
Shuffle your hand into your deck.
Draw a new hand of cards, equal in size
to the number of Shadow Marks you have.
All other players with Shadow Marks
may do the same.

Flavour text:
The Shadows use an interesting battle strategy.
Attacks apparently occur at random,
with no pattern or purpose.
Their real intent is to drive survivors and refugees
into one sector, where the final killing blow can be dealt.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Requires 2 Shadow Marks to play. Shuffle your hand into your deck. Draw a new hand of cards, equal in size to the number of Shadow Marks you have. All other players with Shadow Marks may do the same.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card requires 2 Shadow Marks and has cost "1" in corner circle.

Checked and not a difference:

- title: printed "Chaos Reigns", pool id event_chaos_reigns — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_chaos_reigns",
  "title": "Chaos Reigns",
  "type": "EVENT",
  "cost": 1,
  "text": "Requires 2 Shadow Marks to play. Shuffle your hand into your deck. Draw a new hand of cards, equal in size to the number of Shadow Marks you have. All other players with Shadow Marks may do the same.",
  "flavour": "The Shadows use an interesting battle strategy. Attacks apparently occur at random, with no pattern or purpose. Their real intent is to drive survivors and refugees into one sector, where the final killing blow can be dealt.",
  "structured": {
    "requiresShadowMarks": 2
  },
  "traits": [],
  "printedNumbers": ["2", "1"]
}
```
