---
document:
  title: "Printed text of event_diplomatic_blunder read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Diplomatic Blunder.jpg.gif"
  pool_record: {id: "event_diplomatic_blunder", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Diplomatic Blunder

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Diplomatic Blunder
Type line: Event
Printed numbers: 1 (Diplomacy greater than 1, lowered to 1), 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Target ready character
with Diplomacy greater than 1
has his Diplomacy lowered to 1.
(Bonuses applied later this turn raise
the ability from the new base of 1.)
This effect expires at the end of the turn.

Flavour text:
"And when I become a god I will forgive you your rudeness,
Mollari, then my capacities will be... infinite."
"For now, I will simply try to forget it."
— Emperor Cartagia to Londo Mollari

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target ready character with Diplomacy greater than 1 has his Diplomacy lowered to 1. (Bonuses applied later this turn raise the ability from the new base of 1.) This effect expires at the end of the turn.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "Diplomatic Blunder", pool id event_diplomatic_blunder — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_diplomatic_blunder",
  "title": "Diplomatic Blunder",
  "type": "EVENT",
  "cost": 1,
  "text": "Target ready character with Diplomacy greater than 1 has his Diplomacy lowered to 1. (Bonuses applied later this turn raise the ability from the new base of 1.) This effect expires at the end of the turn.",
  "flavour": "\"And when I become a god I will forgive you your rudeness, Mollari, then my capacities will be... infinite.\" \"For now, I will simply try to forget it.\" — Emperor Cartagia to Londo Mollari",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1", "1"]
}
```
