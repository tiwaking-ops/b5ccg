---
document:
  title: "Printed text of aftermath_racial_hatred read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Racial Hatred.jpg.gif"
  pool_record: {id: "aftermath_racial_hatred", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Racial Hatred

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Racial Hatred
Type line: Lost Aftermath
Printed numbers: 4 unrest threshold
Printed traits: none printed as traits
Rules text:
Target player must have
an unrest of 4 or more.
Player must discard all characters
he has in play who are not loyal
to his ambassador's race,
and may not sponsor any more.

Flavour text:
The blood feud between the Narn and
the Centauri goes back over 130 years,
to when the Centauri invaded and colonized the Narn homeworld.
Both sides swear that affairs can only be
settled with the extermination of the other.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target player must have an unrest of 4 or more. Player must discard all characters he has in play who are not loyal to his ambassador's race, and may not sponsor any more.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Racial Hatred", pool id aftermath_racial_hatred — agrees.
- type: printed "Lost Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_racial_hatred",
  "title": "Racial Hatred",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target player must have an unrest of 4 or more. Player must discard all characters he has in play who are not loyal to his ambassador's race, and may not sponsor any more.",
  "flavour": "The blood feud between the Narn and the Centauri goes back over 130 years, to when the Centauri invaded and colonized the Narn homeworld. Both sides swear that affairs can only be settled with the extermination of the other.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["4"]
}
```
