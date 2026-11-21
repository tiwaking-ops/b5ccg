---
document:
  title: "Printed text of conf_hate_crime read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Hate Crime.jpg.gif"
  pool_record: {id: "conf_hate_crime", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Hate Crime

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Hate Crime
Type line: Intrigue Conflict
Printed numbers: 5 (each 5 strength), 5 (B5 loses 1 influence per 5), 10 (succeed by 10 or more)
Printed traits: none printed (no traits line on the card)
Rules text:
Target another player's supporting character. For each 5 strength by which this conflict succeeds, Babylon 5 loses 1 influence. If you succeed by 10 or more, discard target supporting character.

Flavour text:
Small Human extremist groups loathe alien races, and want Earth to adopt an isolationist policy. A radical group called the Homeguard attacks public alien figures to undermine the goals of Babylon 5.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Target another player's supporting character. For each 5 strength by which this conflict succeeds, Babylon 5 loses 1 influence. If you succeed by 10 or more, discard target supporting character.
> structured: conflictType=INTRIGUE; influenceReward=2

## Verdict

MATCH - the printed rules text matches the pool text verbatim; title, type line, and cost agree.

Differences (printed versus pool):

None. The printed text agrees with the pool text on every field.

Checked and not a difference:

1. title: printed "Hate Crime", pool (not carried in text, type=CONFLICT). Agrees.
2. type line: printed "Intrigue Conflict", pool conflictType=INTRIGUE. Agrees.
3. text: printed "Target another player's supporting character. For each 5 strength by which this conflict succeeds, Babylon 5 loses 1 influence. If you succeed by 10 or more, discard target supporting character.", pool identical. Agrees.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

## Proposed corrected record

```json
{
  "id": "conf_hate_crime",
  "title": "Hate Crime",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target another player's supporting character. For each 5 strength by which this conflict succeeds, Babylon 5 loses 1 influence. If you succeed by 10 or more, discard target supporting character.",
  "conflictType": "INTRIGUE",
  "influenceReward": 2,
  "traits": []
}
```
