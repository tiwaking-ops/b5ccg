---
document:
  title: "Printed text of event_self_doubt read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Self Doubt.jpg.gif"
  pool_record: {id: "event_self_doubt", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Self Doubt

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Self Doubt
Type line: Event
Printed numbers: cost number "1" printed in red circle at bottom-right corner
Printed traits: none printed (no traits line on the card)
Rules text:
Target a supporting character. Rotate the character for no effect.

Flavour text:
People change over time. A long-time friend's personality may change, or some hidden trait may manifest itself. This may result in self-doubt, which can paralyze even the most able leader.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play during any conflict. One opposing character loses 2 from their primary stat for this conflict.

## Verdict

CHANGED - the printed text rotates a supporting character for no effect; the pool text reduces an opposing character's primary stat by 2 during a conflict. Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Self Doubt", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Target a supporting character. Rotate the character for no effect.", pool "Play during any conflict. One opposing character loses 2 from their primary stat for this conflict." DIFFERS.
4. cost: printed cost=1 (red circle "1" at bottom-right), pool cost= (blank). DIFFERS.
5. play timing: printed card states no "Play during any conflict" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line.

## Proposed corrected record

```json
{
  "id": "event_self_doubt",
  "title": "Self Doubt",
  "type": "EVENT",
  "cost": 1,
  "text": "Target a supporting character. Rotate the character for no effect.",
  "traits": []
}
```
