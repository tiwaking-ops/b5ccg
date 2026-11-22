---
document:
  title: "Printed text of event_lack_of_subtlety read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Lack of Subtlety.jpg.gif"
  pool_record: {id: "event_lack_of_subtlety", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Lack of Subtlety

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Lack of Subtlety
Type line: Event
Printed numbers: 1 (Intrigue threshold), 1 (new base Intrigue), cost number "1" printed in red circle at bottom-right corner
Printed traits: none printed (no traits line on the card)
Rules text:
Target ready character with Intrigue greater than 1 has his Intrigue lowered to 1. (Bonuses applied later this turn raise the ability from the new base of 1.) This effect expires at the end of the turn.

Flavour text:
A former ambassador may no longer officially appear as a representative at formal functions. He must surreptitiously contact the other alien ambassadors.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after an opponent plays an Event card. Cancel that card's effect.

## Verdict

CHANGED - the printed text is an Intrigue-lowering targeted effect expiring at end of turn; the pool text describes an Event-cancelling counterspell. Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Lack of Subtlety", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Target ready character with Intrigue greater than 1 has his Intrigue lowered to 1. (Bonuses applied later this turn raise the ability from the new base of 1.) This effect expires at the end of the turn.", pool "Play after an opponent plays an Event card. Cancel that card's effect." DIFFERS.
4. cost: printed cost=1 (red circle "1" at bottom-right), pool cost= (blank). DIFFERS.
5. play timing: printed card states no "Play after an opponent plays an Event card" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line.

## Proposed corrected record

```json
{
  "id": "event_lack_of_subtlety",
  "title": "Lack of Subtlety",
  "type": "EVENT",
  "cost": 1,
  "text": "Target ready character with Intrigue greater than 1 has his Intrigue lowered to 1. (Bonuses applied later this turn raise the ability from the new base of 1.) This effect expires at the end of the turn.",
  "traits": []
}
```
