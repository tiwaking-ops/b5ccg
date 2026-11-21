---
document:
  title: "Printed text of conf_telepathic_scan read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Telepathic Scan.jpg.gif"
  pool_record: {id: "conf_telepathic_scan", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Telepathic Scan

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Telepathic Scan
Type line: Psi Conflict
Printed numbers: base Psi score
Printed traits: none printed as traits
Rules text:
Target another player.
If successful, the target player must show you
a number of random cards from his hand equal to
the base Psi score of the character you first rotated
to support the conflict (up to his entire hand).
Select and discard one of the cards.

Flavour text:
Telepaths can scan the minds of others with lesser psi abilities.
A powerful telepath, such as a Psi Cop,
can block out scans by lesser telepaths.
Within the Psi Corps, telepaths are known as "Teeps".

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target another player. If successful, the target player must show you a number of random cards from his hand equal to the base Psi score of the character you first rotated to support the conflict (up to his entire hand). Select and discard one of the cards.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Telepathic Scan", pool id conf_telepathic_scan — agrees.
- type: printed "Psi Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_telepathic_scan",
  "title": "Telepathic Scan",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target another player. If successful, the target player must show you a number of random cards from his hand equal to the base Psi score of the character you first rotated to support the conflict (up to his entire hand). Select and discard one of the cards.",
  "flavour": "Telepaths can scan the minds of others with lesser psi abilities. A powerful telepath, such as a Psi Cop, can block out scans by lesser telepaths. Within the Psi Corps, telepaths are known as \"Teeps\".",
  "structured": {},
  "traits": [],
  "printedNumbers": []
}
```
