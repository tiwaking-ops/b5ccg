---
document:
  title: "Printed text of event_special_ops read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Special Ops.jpg.gif"
  pool_record: {id: "event_special_ops", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Special Ops

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Special Ops
Type line: Event
Printed numbers: cost number "1" printed in red circle at bottom-right corner
Printed traits: none printed (no traits line on the card)
Rules text:
All players may use Military to support or oppose a target Intrigue conflict.

Flavour text:
In addition to traditional assignments of defense or assault, military officers may find themselves assigned to special operations of a covert nature.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play before an Intrigue conflict. Add 3 to your Intrigue total.

## Verdict

CHANGED - the printed text lets all players use Military in a target Intrigue conflict; the pool text adds +3 to your Intrigue total before an Intrigue conflict. Different mechanics.

Differences (printed versus pool):

1. title: printed "Special Ops", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "All players may use Military to support or oppose a target Intrigue conflict.", pool "Play before an Intrigue conflict. Add 3 to your Intrigue total." DIFFERS.
4. cost: printed cost=1 (red circle "1" at bottom-right), pool cost= (blank). DIFFERS.
5. play timing: printed card states no "Play before an Intrigue conflict" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line.

## Proposed corrected record

```json
{
  "id": "event_special_ops",
  "title": "Special Ops",
  "type": "EVENT",
  "cost": 1,
  "text": "All players may use Military to support or oppose a target Intrigue conflict.",
  "traits": []
}
```
