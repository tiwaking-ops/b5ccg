---
document:
  title: "Printed text of conf_kidnapping read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Kidnapping.jpg.gif"
  pool_record: {id: "conf_kidnapping", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Kidnapping

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Kidnapping
Type line: Intrigue Conflict
Printed numbers: none (no digits printed on the card)
Printed traits: none printed (no traits line on the card)
Rules text:
Target one character. If you win the conflict, that character suffers damage equal to the amount by which you won the conflict. If you fail, your ambassador gains a Doom Mark.

Flavour text:
There are several reasons a government may wish to kidnap someone. These range from seeking for interrogation, to capturing traitorous members of one's own race, to simply eliminating an opponent who has become too much of a nuisance.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Target one character. If you win the conflict, that character suffers damage equal to the amount by which you won the conflict. If you fail, your ambassador gains a Doom Mark.
> structured: conflictType=INTRIGUE; influenceReward=2

## Verdict

MATCH - the printed rules text matches the pool text verbatim; title, type line, and cost agree.

Differences (printed versus pool):

None. The printed text agrees with the pool text on every field.

Checked and not a difference:

1. title: printed "Kidnapping", pool (not carried in text, type=CONFLICT). Agrees.
2. type line: printed "Intrigue Conflict", pool conflictType=INTRIGUE. Agrees.
3. text: printed "Target one character. If you win the conflict, that character suffers damage equal to the amount by which you won the conflict. If you fail, your ambassador gains a Doom Mark.", pool identical. Agrees.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

## Proposed corrected record

```json
{
  "id": "conf_kidnapping",
  "title": "Kidnapping",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target one character. If you win the conflict, that character suffers damage equal to the amount by which you won the conflict. If you fail, your ambassador gains a Doom Mark.",
  "conflictType": "INTRIGUE",
  "influenceReward": 2,
  "traits": []
}
```
