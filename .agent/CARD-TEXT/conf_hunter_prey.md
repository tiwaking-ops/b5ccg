---
document:
  title: "Printed text of conf_hunter_prey read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Hunter, Prey.jpg.gif"
  pool_record: {id: "conf_hunter_prey", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Hunter, Prey

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Hunter, Prey
Type line: Intrigue Conflict
Printed numbers: 2 (apply 2 Intrigue support or opposition)
Printed traits: none printed (no traits line on the card)
Rules text:
If successful, this card becomes a faction enhancement which you can rotate to apply 2 Intrigue support or opposition to any Intrigue conflict.

Flavour text:
Babylon 5 security officers are required to take into custody anyone who is wanted by the law. As Babylon 5 is drawn into the intrigue surrounding EarthGov, they may have to choose sides and hide renegades, betraying their oath of allegiance.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: If successful, this card becomes a faction enhancement which you can rotate to apply 2 Intrigue support or opposition to any Intrigue conflict.
> structured: conflictType=INTRIGUE; influenceReward=1

## Verdict

MATCH - the printed rules text matches the pool text verbatim; title, type line, and cost agree.

Differences (printed versus pool):

None. The printed text agrees with the pool text on every field.

Checked and not a difference:

1. title: printed "Hunter, Prey", pool (not carried in text, type=CONFLICT). Agrees.
2. type line: printed "Intrigue Conflict", pool conflictType=INTRIGUE. Agrees.
3. text: printed "If successful, this card becomes a faction enhancement which you can rotate to apply 2 Intrigue support or opposition to any Intrigue conflict.", pool identical. Agrees.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

## Proposed corrected record

```json
{
  "id": "conf_hunter_prey",
  "title": "Hunter, Prey",
  "type": "CONFLICT",
  "cost": null,
  "text": "If successful, this card becomes a faction enhancement which you can rotate to apply 2 Intrigue support or opposition to any Intrigue conflict.",
  "conflictType": "INTRIGUE",
  "influenceReward": 1,
  "traits": []
}
```
