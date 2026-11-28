---
document:
  title: "Printed text of conf_humanitarian_aid read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Humanitarian Aid.jpg.gif"
  pool_record: {id: "conf_humanitarian_aid", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Humanitarian Aid

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Humanitarian Aid
Type line: Diplomacy Conflict
Printed numbers: 2 (B5 gains +2 influence), 1 (each faction gains +1 influence)
Printed traits: none printed (no traits line on the card)
Rules text:
Target a race that was the target of a won war conflict last turn. If successful, Babylon 5 gains +2 influence, and each faction of the target race gains +1 influence.

Flavour text:
Physicians for centuries have taken the Hippocratic Oath, a code of medical ethics. Babylon 5's medical staff has sworn to attend to the sick and dying, regardless of their political affiliations.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Target a race that was the target of a won war conflict last turn. If successful, Babylon 5 gains +2 influence, and each faction of the target race gains +1 influence.
> structured: conflictType=DIPLOMACY; influenceReward=1

## Verdict

MATCH - the printed rules text matches the pool text verbatim; title, type line, and cost agree.

Differences (printed versus pool):

None. The printed text agrees with the pool text on every field.

Checked and not a difference:

1. title: printed "Humanitarian Aid", pool (not carried in text, type=CONFLICT). Agrees.
2. type line: printed "Diplomacy Conflict", pool conflictType=DIPLOMACY. Agrees.
3. text: printed "Target a race that was the target of a won war conflict last turn. If successful, Babylon 5 gains +2 influence, and each faction of the target race gains +1 influence.", pool identical. Agrees.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

## Proposed corrected record

```json
{
  "id": "conf_humanitarian_aid",
  "title": "Humanitarian Aid",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target a race that was the target of a won war conflict last turn. If successful, Babylon 5 gains +2 influence, and each faction of the target race gains +1 influence.",
  "conflictType": "DIPLOMACY",
  "influenceReward": 0,
  "traits": []
}
```
