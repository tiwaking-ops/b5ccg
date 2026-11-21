---
document:
  title: "Printed text of event_what_do_you_want read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\What Do You Want.jpg.gif"
  pool_record: {id: "event_what_do_you_want", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# What Do You Want?

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: What Do You Want?
Type line: Event
Printed numbers: +1 influence per mark taken
Printed traits: none printed as traits
Rules text:
Any player who wishes rotates his ambassador.
Each ambassador who
rotates gains a Shadow Mark.
The Shadows gain +1 influence
for each mark taken.

Flavour text:
A curious man named Morden visits the station and asks each
alien ambassador the question, "What do you want?"
He is actually a Shadow agent looking for
someone who can be easily corrupted.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Any player who wishes rotates his ambassador. Each ambassador who rotates gains a Shadow Mark. The Shadows gain +1 influence for each mark taken.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "What Do You Want?", pool id event_what_do_you_want — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_what_do_you_want",
  "title": "What Do You Want?",
  "type": "EVENT",
  "cost": null,
  "text": "Any player who wishes rotates his ambassador. Each ambassador who rotates gains a Shadow Mark. The Shadows gain +1 influence for each mark taken.",
  "flavour": "A curious man named Morden visits the station and asks each alien ambassador the question, \"What do you want?\" He is actually a Shadow agent looking for someone who can be easily corrupted.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["+1"]
}
```
