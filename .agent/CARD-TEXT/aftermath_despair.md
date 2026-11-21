---
document:
  title: "Printed text of aftermath_despair read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Despair.jpg.gif"
  pool_record: {id: "aftermath_despair", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Despair

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Despair
Type line: Lost Aftermath
Printed numbers: 1 (-1 to each ability), 0 (minimum 0)
Printed traits: none printed (no traits line on the card)
Rules text:
Target a player with a Doom Mark. Whenever the player loses a conflict, all of his characters have -1 to each ability on the following turn (minimum 0).

Flavour text:
The Narn people fought a long war of liberation to finally free their homeworld from Centauri occupation. But the Centauri are on the move again, backed by the Shadows, intent on reclaiming Narn. Survival against such forces may be impossible.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play on an opponent after they lose any conflict. That opponent loses 2 Influence.
> structured: triggerCondition=LOST

## Verdict

CHANGED - the printed text (Target player with Doom Mark; characters get -1 to each ability next turn) differs completely from the pool text (opponent loses 2 Influence). Related timing but different mechanics.

Differences (printed versus pool):

1. title: printed "Despair", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Lost Aftermath", pool type=AFTERMATH (triggerCondition=LOST). PARTIAL: aligns but printed is more specific.
3. text: printed "Target a player with a Doom Mark. Whenever the player loses a conflict, all of his characters have -1 to each ability on the following turn (minimum 0).", pool "Play on an opponent after they lose any conflict. That opponent loses 2 Influence." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_despair",
  "title": "Despair",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target a player with a Doom Mark. Whenever the player loses a conflict, all of his characters have -1 to each ability on the following turn (minimum 0).",
  "triggerCondition": "LOST",
  "traits": []
}
```
