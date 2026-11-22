---
document:
  title: "Printed text of aftermath_public_apology read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Public Apology.jpg.gif"
  pool_record: {id: "aftermath_public_apology", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Public Apology

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Public Apology
Type line: Lost Military Aftermath
Printed numbers: 2, 1, 1
Printed traits: none printed as traits
Rules text:
If the initiator of the conflict neutralized another
player's fleet in an attack, his ambassador's printed
Diplomacy is reduced by 2, he loses 1 influence
and his unrest grows by 1.
The player whose fleet was attacked gains 1 influence.
(Discard this aftermath after play.)

Flavour text:
"I apologize. I am sorry... and I'm sorry I waited
as long as I did before I blew them all straight to Hell."
"As with everything else, it's the thought that counts."
—John Sheridan

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "If the initiator of the conflict neutralized another player's fleet in an attack, his ambassador's printed Diplomacy is reduced by 2, he loses 1 influence and his unrest grows by 1. The player whose fleet was attacked gains 1 influence.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Public Apology", pool id aftermath_public_apology — agrees.
- type: printed "Lost Military Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_public_apology",
  "title": "Public Apology",
  "type": "AFTERMATH",
  "cost": null,
  "text": "If the initiator of the conflict neutralized another player's fleet in an attack, his ambassador's printed Diplomacy is reduced by 2, he loses 1 influence and his unrest grows by 1. The player whose fleet was attacked gains 1 influence.",
  "flavour": "\"I apologize. I am sorry... and I'm sorry I waited as long as I did before I blew them all straight to Hell.\" \"As with everything else, it's the thought that counts.\" —John Sheridan",
  "structured": {},
  "traits": [],
  "printedNumbers": ["2", "1", "1"]
}
```
