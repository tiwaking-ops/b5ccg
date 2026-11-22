---
document:
  title: "Printed text of event_destiny_fulfilled read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Destiny Fulfilled.jpg.gif"
  pool_record: {id: "event_destiny_fulfilled", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Destiny Fulfilled

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Destiny Fulfilled
Type line: Event
Printed numbers: +1 per Destiny Mark, +5 influence, +5 influence, 11 (total), 1 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
For the rest of the turn, all your ambassador's
abilities increase by +1 for each Destiny Mark he
has. For an additional 5 influence, all your other
characters gain +1 to each of their abilities for
Destiny Mark they have. For an additional 5 influence
(11 total) this card becomes an enhancement
for your ambassador (with the bonus fixed at play).

Flavour text:
"You are the Hand."
—Kohr

## Illegible regions

- "Destiny Mark they have": appears to be missing a plural marker ("Marks"). Recorded as printed.

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "For the rest of the turn, all your ambassador's abilities increase by +1 for each Destiny Mark he has. For an additional 5 influence, all your other characters gain +1 to each of their abilities for Destiny Mark they have. For an additional 5 influence (11 total) this card becomes an enhancement for your ambassador (with the bonus fixed at play).", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "1" in corner circle and describes an enhancement transformation.

Checked and not a difference:

- title: printed "Destiny Fulfilled", pool id event_destiny_fulfilled — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_destiny_fulfilled",
  "title": "Destiny Fulfilled",
  "type": "EVENT",
  "cost": 1,
  "text": "For the rest of the turn, all your ambassador's abilities increase by +1 for each Destiny Mark he has. For an additional 5 influence, all your other characters gain +1 to each of their abilities for Destiny Mark they have. For an additional 5 influence (11 total) this card becomes an enhancement for your ambassador (with the bonus fixed at play).",
  "flavour": "\"You are the Hand.\" —Kohr",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1", "5", "5", "11", "1"]
}
```
