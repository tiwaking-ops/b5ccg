---
document:
  title: "Printed text of event_sortie read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Sortie.jpg.gif"
  pool_record: {id: "event_sortie", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Sortie

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Sortie
Type line: Event
Printed numbers: 1/5 (apply opposition equal to 1/5 of Military rating)
Printed traits: none printed (no traits line on the card)
Rules text:
Target any location. The target location may rotate to apply opposition equal to 1/5 of its Military rating to one Military conflict of your choice which targets a card in the location's faction, or its faction as a whole.

Flavour text:
Each planet often has a garrison force which, when the time is right, may be just enough to tip the scales in a conflict.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play during a Military conflict. Your fleets gain +1 Military for each fleet you have committed to this conflict.

## Verdict

CHANGED - the printed text is a location-based opposition application keyed to 1/5 of Military rating; the pool text describes a fleet Military boost during a Military conflict. Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Sortie", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Target any location. The target location may rotate to apply opposition equal to 1/5 of its Military rating to one Military conflict of your choice which targets a card in the location's faction, or its faction as a whole.", pool "Play during a Military conflict. Your fleets gain +1 Military for each fleet you have committed to this conflict." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.
5. play timing: printed card states no "Play during a Military conflict" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line, cost.

## Proposed corrected record

```json
{
  "id": "event_sortie",
  "title": "Sortie",
  "type": "EVENT",
  "cost": null,
  "text": "Target any location. The target location may rotate to apply opposition equal to 1/5 of its Military rating to one Military conflict of your choice which targets a card in the location's faction, or its faction as a whole.",
  "traits": []
}
```
