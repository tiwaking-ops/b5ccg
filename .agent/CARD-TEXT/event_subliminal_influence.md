---
document:
  title: "Printed text of event_subliminal_influence read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Subliminal Influence.jpg.gif"
  pool_record: {id: "event_subliminal_influence", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Subliminal Influence

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Subliminal Influence
Type line: Event
Printed numbers: 1 (up or down), 9 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
You may move each of your tension ratings
and your unrest level up or down 1.

Flavour text:
The Psi Corps runs advertisements (Psi Corps is your friend)
on galactic news and entertainment channels to portray the
organization's recruiting efforts in a positive light.
The Psi Corps is not above planting subliminal
messages (Trust the Corps) in their ads.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "You may move each of your tension ratings and your unrest level up or down 1.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "9" in corner circle.

Checked and not a difference:

- title: printed "Subliminal Influence", pool id event_subliminal_influence — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_subliminal_influence",
  "title": "Subliminal Influence",
  "type": "EVENT",
  "cost": 9,
  "text": "You may move each of your tension ratings and your unrest level up or down 1.",
  "flavour": "The Psi Corps runs advertisements (Psi Corps is your friend) on galactic news and entertainment channels to portray the organization's recruiting efforts in a positive light. The Psi Corps is not above planting subliminal messages (Trust the Corps) in their ads.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1", "9"]
}
```
