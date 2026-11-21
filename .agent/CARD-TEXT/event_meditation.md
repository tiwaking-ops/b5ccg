---
document:
  title: "Printed text of event_meditation read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Meditation.jpg.gif"
  pool_record: {id: "event_meditation", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Meditation

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Meditation
Type line: Event
Printed numbers: 2 (Draw 2 cards), cost number "1" printed in red circle at bottom-right corner
Printed traits: none printed (no traits line on the card)
Rules text:
Draw 2 cards.

Flavour text:
The Minbari are a deeply spiritual people, especially those in the religious caste. They have prayers, ceremonies and rituals that regulate every aspect of daily life. Minbari often meditate to purify their thoughts and seek clarity for guidance.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play any time. Draw 3 cards, then discard 2.

## Verdict

CHANGED - the printed text draws 2 cards with no discard; the pool text draws 3 cards then discards 2. Different card economy.

Differences (printed versus pool):

1. title: printed "Meditation", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Draw 2 cards.", pool "Play any time. Draw 3 cards, then discard 2." DIFFERS.
4. cost: printed cost=1 (red circle "1" at bottom-right), pool cost= (blank). DIFFERS.
5. play timing: printed card states no "Play any time" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line.

## Proposed corrected record

```json
{
  "id": "event_meditation",
  "title": "Meditation",
  "type": "EVENT",
  "cost": 1,
  "text": "Draw 2 cards.",
  "traits": []
}
```
