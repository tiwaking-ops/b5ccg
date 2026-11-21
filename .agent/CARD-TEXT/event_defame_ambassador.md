---
document:
  title: "Printed text of event_defame_ambassador read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Defame Ambassador.jpg.gif"
  pool_record: {id: "event_defame_ambassador", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Defame Ambassador

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Defame Ambassador
Type line: Event
Printed numbers: 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
All of the target ambassador's
abilities are halved.
This effect expires at the end of he turn.

Flavour text:
"The Centauri government will not tolerate such insults
It's a mockery, it doesn't even have any... attributes."
"So you feel like you're being
symbolically cast... in a bad light?"
— Susan Ivanova replies to Londo Mollari

## Illegible regions

- "end of he turn": the word "he" appears to be a misprint for "the". Recorded as printed; region is legible but likely contains a printing error.

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "All of the target ambassador's abilities are halved. This effect expires at the end of he turn.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle.

Checked and not a difference:

- title: printed "Defame Ambassador", pool id event_defame_ambassador — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_defame_ambassador",
  "title": "Defame Ambassador",
  "type": "EVENT",
  "cost": 1,
  "text": "All of the target ambassador's abilities are halved. This effect expires at the end of he turn.",
  "flavour": "\"The Centauri government will not tolerate such insults It's a mockery, it doesn't even have any... attributes.\" \"So you feel like you're being symbolically cast... in a bad light?\" — Susan Ivanova replies to Londo Mollari",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
