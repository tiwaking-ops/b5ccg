---
document:
  title: "Printed text of event_declaration_of_war read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Declaration of War.jpg.gif"
  pool_record: {id: "event_declaration_of_war", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Declaration of War

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Declaration of War
Type line: Event
Printed numbers: 5 (tension threshold)
Printed traits: none printed as traits
Rules text:
Requires a tension of 5
toward the target race.
Rotate your ambassador.
Your race and the target race are at war.

Flavour text:
"They have crossed the line we cannot allow them to cross."
"As a result, two hours ago my government officially declared war..."
"Our hope for peace is over. We are now at War. We are now at War."
—Ambassador G'Kar

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Requires a tension of 5 toward the target race. Rotate your ambassador. Your race and the target race are at war.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Declaration of War", pool id event_declaration_of_war — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_declaration_of_war",
  "title": "Declaration of War",
  "type": "EVENT",
  "cost": null,
  "text": "Requires a tension of 5 toward the target race. Rotate your ambassador. Your race and the target race are at war.",
  "flavour": "\"They have crossed the line we cannot allow them to cross.\" \"As a result, two hours ago my government officially declared war...\" \"Our hope for peace is over. We are now at War. We are now at War.\" —Ambassador G'Kar",
  "structured": {},
  "traits": [],
  "printedNumbers": ["5"]
}
```
