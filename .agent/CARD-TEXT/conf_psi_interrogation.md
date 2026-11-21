---
document:
  title: "Printed text of conf_psi_interrogation read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Psi Interrogation.jpg.gif"
  pool_record: {id: "conf_psi_interrogation", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Psi Interrogation

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Psi Interrogation
Type line: Intrigue Conflict
Printed numbers: 0 (Psi threshold)
Printed traits: none printed as traits
Rules text:
If you do not support with at least one
character with Psi above 0, this conflict fails.
Psi may be used as Intrigue in this conflict.
If successful, reveal all
hidden agendas besides your own.

Flavour text:
Telepaths are restricted from making unauthorized scans.
However, covert struggles frequently bend the concept of authorization.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "If you do not support with at least one character with Psi above 0, this conflict fails. Psi may be used as Intrigue in this conflict. If successful, reveal all hidden agendas besides your own.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Psi Interrogation", pool id conf_psi_interrogation — agrees.
- type: printed "Intrigue Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_psi_interrogation",
  "title": "Psi Interrogation",
  "type": "CONFLICT",
  "cost": null,
  "text": "If you do not support with at least one character with Psi above 0, this conflict fails. Psi may be used as Intrigue in this conflict. If successful, reveal all hidden agendas besides your own.",
  "flavour": "Telepaths are restricted from making unauthorized scans. However, covert struggles frequently bend the concept of authorization.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["0"]
}
```
