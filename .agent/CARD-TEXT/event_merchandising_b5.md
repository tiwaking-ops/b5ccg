---
document:
  title: "Printed text of event_merchandising_b5 read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Merchandising B5.jpg.gif"
  pool_record: {id: "event_merchandising_b5", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Merchandising B5

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Merchandising B5
Type line: Event
Printed numbers: 2 (next card cost reduced by 2 influence), 0 (minimum of 0), cost number "1" printed in red circle at bottom-right corner
Printed traits: none printed (no traits line on the card)
Rules text:
Babylon 5 cannot lose any more influence this turn. The next card you play is reduced in cost by 2 influence (to a minimum of 0).

Flavour text:
The Babylon 5 Emporium in the Zocalo sells merchandise for the avid station memorabilia collector. Shirts, caps, dolls, a great card game, models, alien masks - and teddy bears! 20% off for station personnel. BUY NOW before Sheridan closes it down.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play any time. Gain 1 Influence.

## Verdict

CHANGED - the printed text is an influence-protection plus cost-reduction effect; the pool text describes gaining 1 influence. Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Merchandising B5", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Babylon 5 cannot lose any more influence this turn. The next card you play is reduced in cost by 2 influence (to a minimum of 0).", pool "Play any time. Gain 1 Influence." DIFFERS.
4. cost: printed cost=1 (red circle "1" at bottom-right), pool cost= (blank). DIFFERS.
5. play timing: printed card states no "Play any time" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line.

## Proposed corrected record

```json
{
  "id": "event_merchandising_b5",
  "title": "Merchandising B5",
  "type": "EVENT",
  "cost": 1,
  "text": "Babylon 5 cannot lose any more influence this turn. The next card you play is reduced in cost by 2 influence (to a minimum of 0).",
  "traits": []
}
```
