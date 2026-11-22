---
document:
  title: "Printed text of event_liquidating_assets read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Liquidating Assets.jpg.gif"
  pool_record: {id: "event_liquidating_assets", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Liquidating Assets

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Liquidating Assets
Type line: Event
Printed numbers: 5 (+5 influence current turn), 1 (+1 influence resolution round)
Printed traits: none printed (no traits line on the card)
Rules text:
If all other players agree, you gain +5 influence to apply during the current turn (only). If you gain this influence, all other players permanently gain +1 influence during the resolution round.

Flavour text:
There's an old Earth saying. "There's no such thing as a free lunch." Those who must make a difficult choice have to accept the consequences.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play any time. Discard up to 3 cards from your hand. Gain 1 Influence for each card discarded.

## Verdict

CHANGED - the printed text is a consensus-based influence grant (+5 current turn, +1 permanent for others); the pool text describes discarding cards for influence. Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Liquidating Assets", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "If all other players agree, you gain +5 influence to apply during the current turn (only). If you gain this influence, all other players permanently gain +1 influence during the resolution round.", pool "Play any time. Discard up to 3 cards from your hand. Gain 1 Influence for each card discarded." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.
5. play timing: printed card states no "Play any time" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line, cost.

## Proposed corrected record

```json
{
  "id": "event_liquidating_assets",
  "title": "Liquidating Assets",
  "type": "EVENT",
  "cost": null,
  "text": "If all other players agree, you gain +5 influence to apply during the current turn (only). If you gain this influence, all other players permanently gain +1 influence during the resolution round.",
  "traits": []
}
```
