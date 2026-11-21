---
document:
  title: "Printed text of conf_demonstrative_victory read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Demonstrative Victory.jpg.gif"
  pool_record: {id: "conf_demonstrative_victory", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Demonstrative Victory

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Demonstrative Victory
Type line: Diplomacy Conflict
Printed numbers: 10 (threshold), +1 influence, +1 additional influence per 10 strength
Printed traits: none printed as traits
Rules text:
Any player may be supported in this conflict.
Any player who generates a total of 10 or more
below the highest generated total may not gain more
than 1 influence per turn for the rest of the game.
If any player suffers this effect, the conflict becomes
a global aftermath affecting their factions.
This effect is negated for any player if his homeworld is in play.

Flavour text:
When the Power capture the Narn Homeworld, Londo Mollari has
ambassador G'Kar stripped of his position on the Babylon 5 Advisory Council,
and Nam is declared a protectorate of the Centauri Republic.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Any player may be supported in this conflict. Any player who generates a total of 10 or more below the highest generated total may not gain more than 1 influence per turn for the rest of the game. If any player suffers this effect, the conflict becomes a global aftermath affecting their factions. This effect is negated for any player if his homeworld is in play.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Demonstrative Victory", pool id conf_demonstrative_victory — agrees.
- type: printed "Diplomacy Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_demonstrative_victory",
  "title": "Demonstrative Victory",
  "type": "CONFLICT",
  "cost": null,
  "text": "Any player may be supported in this conflict. Any player who generates a total of 10 or more below the highest generated total may not gain more than 1 influence per turn for the rest of the game. If any player suffers this effect, the conflict becomes a global aftermath affecting their factions. This effect is negated for any player if his homeworld is in play.",
  "flavour": "When the Power capture the Narn Homeworld, Londo Mollari has ambassador G'Kar stripped of his position on the Babylon 5 Advisory Council, and Nam is declared a protectorate of the Centauri Republic.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["10", "+1", "+1", "10"]
}
```
