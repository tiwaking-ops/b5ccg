---
document:
  title: "Printed text of event_moral_quandary read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Moral Quandry.jpg.gif"
  pool_record: {id: "event_moral_quandary", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Moral Quandary

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Moral Quandary
Type line: Event
Printed numbers: 1 (discard 1 card), 1 (lose 1 Influence), cost number "1" printed in red circle at bottom-right corner
Printed traits: none printed (no traits line on the card)
Rules text:
Target a character. The target character is rotated for no effect. The owner of the character may negate this event by applying influence equal to the character's cost.

Flavour text:
Adira Tyree really does care for Londo Mollari, but as a slave the only way she can win her freedom is to obtain Londo's Purple Files for her master, Trakis. She scans Londo's mind to obtain the triple cipher for his files.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play any time. One opponent must choose: discard 1 card or lose 1 Influence.

## Verdict

CHANGED - the printed text is a character-rotation effect with an influence-negation option; the pool text describes an opponent forced choice (discard 1 card or lose 1 influence). Different mechanics.

Differences (printed versus pool):

1. title: printed "Moral Quandary", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Target a character. The target character is rotated for no effect. The owner of the character may negate this event by applying influence equal to the character's cost.", pool "Play any time. One opponent must choose: discard 1 card or lose 1 Influence." DIFFERS.
4. cost: printed cost=1 (red circle "1" at bottom-right), pool cost= (blank). DIFFERS.
5. play timing: printed card states no "Play any time" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line.

## Proposed corrected record

```json
{
  "id": "event_moral_quandary",
  "title": "Moral Quandary",
  "type": "EVENT",
  "cost": 1,
  "text": "Target a character. The target character is rotated for no effect. The owner of the character may negate this event by applying influence equal to the character's cost.",
  "traits": []
}
```
