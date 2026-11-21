---
document:
  title: "Printed text of event_vorlon_rescue read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Vorlon Rescue.jpg.gif"
  pool_record: {id: "event_vorlon_rescue", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Vorlon Rescue

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Vorlon Rescue
Type line: Event
Printed numbers: 2 Vorlon Marks threshold, 2 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Requires 2 or more Vorlon Marks on the target
neutralized participant Inner Circle character.
The character becomes rotated (if ready),
unneutralized with no damage. Discard any
enhancement or aftermath targeting this character
which can cause damage to this character.

Flavour text:
"We were never away."
—Kosh

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Requires 2 or more Vorlon Marks on the target neutralized participant Inner Circle character. The character becomes rotated (if ready), unneutralized with no damage. Discard any enhancement or aftermath targeting this character which can cause damage to this character.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "2" in corner circle.

Checked and not a difference:

- title: printed "Vorlon Rescue", pool id event_vorlon_rescue — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_vorlon_rescue",
  "title": "Vorlon Rescue",
  "type": "EVENT",
  "cost": 2,
  "text": "Requires 2 or more Vorlon Marks on the target neutralized participant Inner Circle character. The character becomes rotated (if ready), unneutralized with no damage. Discard any enhancement or aftermath targeting this character which can cause damage to this character.",
  "flavour": "\"We were never away.\" —Kosh",
  "structured": {},
  "traits": [],
  "printedNumbers": ["2", "2"]
}
```
