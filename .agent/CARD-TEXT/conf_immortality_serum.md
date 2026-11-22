---
document:
  title: "Printed text of conf_immortality_serum read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Immortality Serum.jpg.gif"
  pool_record: {id: "conf_immortality_serum", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Immortality Serum

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Immortality Serum
Type line: Diplomacy Conflict
Printed numbers: 2 (most support gains +2 influence), 2 (B5 loses 2 influence), 1 (tensions increase by 1)
Printed traits: Unique (printed as the first word of the rules text)
Rules text:
Unique. Any player may be supported in this conflict. Whichever player has the most support gains +2 influence and all players' tensions toward that player increase by 1. Any player may use Military to support the conflict. If this is done, Babylon 5 loses 2 influence, and all players' tensions toward the player who first uses Military increase by 1.

Flavour text:
Deathwalker attempted to use one possible method of immortality, which required the death of other sentient beings, to sow strife among those who destroyed her race.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Unique. Any player may be supported in this conflict. Whichever player has the most support gains +2 influence and all players' tensions toward that player increase by 1. Any player may use Military to support the conflict. If this is done, Babylon 5 loses 2 influence, and all players' tensions toward the player who first uses Military increase by 1.
> structured: conflictType=DIPLOMACY; influenceReward=4; participation=@{mustCommitAmbassador=True}

## Verdict

MATCH - the printed rules text matches the pool text verbatim; title, type line, and cost agree.

Differences (printed versus pool):

None. The printed text agrees with the pool text on every field.

Checked and not a difference:

1. title: printed "Immortality Serum", pool (not carried in text, type=CONFLICT). Agrees.
2. type line: printed "Diplomacy Conflict", pool conflictType=DIPLOMACY. Agrees.
3. text: printed "Unique. Any player may be supported in this conflict. Whichever player has the most support gains +2 influence and all players' tensions toward that player increase by 1. Any player may use Military to support the conflict. If this is done, Babylon 5 loses 2 influence, and all players' tensions toward the player who first uses Military increase by 1.", pool identical. Agrees.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

## Proposed corrected record

```json
{
  "id": "conf_immortality_serum",
  "title": "Immortality Serum",
  "type": "CONFLICT",
  "cost": null,
  "text": "Unique. Any player may be supported in this conflict. Whichever player has the most support gains +2 influence and all players' tensions toward that player increase by 1. Any player may use Military to support the conflict. If this is done, Babylon 5 loses 2 influence, and all players' tensions toward the player who first uses Military increase by 1.",
  "conflictType": "DIPLOMACY",
  "influenceReward": 4,
  "traits": ["Unique"],
  "participation": {
    "mustCommitAmbassador": true
  }
}
```
