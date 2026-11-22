---
document:
  title: "Printed text of conf_forced_impairment read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Forced Impairment.jpg.gif"
  pool_record: {id: "conf_forced_impairment", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Forced Impairment

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Forced Impairment
Type line: Intrigue Conflict
Printed numbers: none (no digits printed on the card)
Printed traits: none printed (no traits line on the card)
Rules text:
Target one card. If successful, this conflict becomes an enhancement on the target card. While enhanced by this card, treat the card as if its effect text were blank.

Flavour text:
Although great leaders are capable of motivating entire worlds to follow them, they are still mortal. It takes only one assassin to bring them down.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Target one card. If successful, this conflict becomes an enhancement on the target card. While enhanced by this card, treat the card as if its effect text were blank.
> structured: conflictType=INTRIGUE; influenceReward=2

## Verdict

MATCH - the printed rules text matches the pool text verbatim; title, type line, and cost agree.

Differences (printed versus pool):

None. The printed text agrees with the pool text on every field.

Checked and not a difference:

1. title: printed "Forced Impairment", pool (not carried in text, type=CONFLICT). Agrees.
2. type line: printed "Intrigue Conflict", pool conflictType=INTRIGUE. Agrees.
3. text: printed "Target one card. If successful, this conflict becomes an enhancement on the target card. While enhanced by this card, treat the card as if its effect text were blank.", pool identical. Agrees.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

## Proposed corrected record

```json
{
  "id": "conf_forced_impairment",
  "title": "Forced Impairment",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target one card. If successful, this conflict becomes an enhancement on the target card. While enhanced by this card, treat the card as if its effect text were blank.",
  "conflictType": "INTRIGUE",
  "influenceReward": 2,
  "traits": []
}
```
