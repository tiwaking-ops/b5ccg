---
document:
  title: "Printed text of conf_limited_strike read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Limited Strike.jpg.gif"
  pool_record: {id: "conf_limited_strike", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Limited Strike

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Limited Strike
Type line: Military Conflict
Printed numbers: 3 (tension of 3 or higher), 1 (tensions increase by 1), 1 (B5 loses 1 influence), 2 (target loses 2 influence), 10 (win by 10 or more), 1 (gain +1 influence)
Printed traits: none printed (no traits line on the card)
Rules text:
Target a player with whom you have a tension of 3 or higher. No other player may participate in the conflict. Tensions between the two races increase by 1. Babylon 5 loses 1 influence. If uncontested, your target loses 2 influence. Gain +1 influence if you win the conflict by 10 or more.

Flavour text:
A sudden directed strike that is well-timed can cripple an opponent before a war even begins. This kind of probing attack can expose an enemy who is ripe for conquest.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Target a player with whom you have a tension of 3 or higher. No other player may participate in the conflict. Tensions between the two races increase by 1. Babylon 5 loses 1 influence. If uncontested, your target loses 2 influence. Gain +1 influence if you win the conflict by 10 or more.
> structured: conflictType=MILITARY; influenceReward=1; participation=@{cardTypes=System.Object[]; fleetSubtypes=System.Object[]}

## Verdict

MATCH - the printed rules text matches the pool text verbatim; title, type line, and cost agree.

Differences (printed versus pool):

None. The printed text agrees with the pool text on every field.

Checked and not a difference:

1. title: printed "Limited Strike", pool (not carried in text, type=CONFLICT). Agrees.
2. type line: printed "Military Conflict", pool conflictType=MILITARY. Agrees.
3. text: printed "Target a player with whom you have a tension of 3 or higher. No other player may participate in the conflict. Tensions between the two races increase by 1. Babylon 5 loses 1 influence. If uncontested, your target loses 2 influence. Gain +1 influence if you win the conflict by 10 or more.", pool identical. Agrees.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

## Proposed corrected record

```json
{
  "id": "conf_limited_strike",
  "title": "Limited Strike",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target a player with whom you have a tension of 3 or higher. No other player may participate in the conflict. Tensions between the two races increase by 1. Babylon 5 loses 1 influence. If uncontested, your target loses 2 influence. Gain +1 influence if you win the conflict by 10 or more.",
  "conflictType": "MILITARY",
  "influenceReward": 1,
  "traits": []
}
```
