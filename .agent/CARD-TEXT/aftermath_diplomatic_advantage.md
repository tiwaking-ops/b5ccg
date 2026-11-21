---
document:
  title: "Printed text of aftermath_diplomatic_advantage read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Diplomatic Advantage.jpg.gif"
  pool_record: {id: "aftermath_diplomatic_advantage", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Diplomatic Advantage

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Diplomatic Advantage
Type line: Won Diplomacy Aftermath
Printed numbers: 10 (won the conflict by 10 or more strength), 2 (draw 2 free cards), 1 (instead of 1)
Printed traits: none printed (no traits line on the card)
Rules text:
Play on your ambassador. You must have won the conflict by 10 or more strength. You may draw 2 free cards instead of 1 during the draw round.

Flavour text:
Backed by a powerful military bent on galactic conquest, the Narn hold a tactical advantage in Babylon 5 Advisory Council deliberations.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after winning a Diplomacy conflict. Gain 2 Influence and draw 1 card.
> structured: triggerCondition=WON_DIPLOMACY

## Verdict

CHANGED - the printed text (Play on your ambassador; won by 10+ strength; draw 2 free cards instead of 1) differs from the pool text (Play after winning a Diplomacy conflict. Gain 2 Influence and draw 1 card.). Related trigger but different effects.

Differences (printed versus pool):

1. title: printed "Diplomatic Advantage", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Won Diplomacy Aftermath", pool type=AFTERMATH (triggerCondition=WON_DIPLOMACY). PARTIAL: aligns but printed is more specific.
3. text: printed "Play on your ambassador. You must have won the conflict by 10 or more strength. You may draw 2 free cards instead of 1 during the draw round.", pool "Play after winning a Diplomacy conflict. Gain 2 Influence and draw 1 card." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_diplomatic_advantage",
  "title": "Diplomatic Advantage",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Play on your ambassador. You must have won the conflict by 10 or more strength. You may draw 2 free cards instead of 1 during the draw round.",
  "triggerCondition": "WON_DIPLOMACY",
  "traits": []
}
```
