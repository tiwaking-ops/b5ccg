---
document:
  title: "Printed text of event_strafing_run read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Strafing Run.jpg.gif"
  pool_record: {id: "event_strafing_run", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Strafing Run

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Strafing Run
Type line: Event
Printed numbers: 1 (+1 damage this turn), cost number "1" printed in red circle at bottom-right corner
Printed traits: none printed (no traits line on the card)
Rules text:
All of your fleets do +1 damage this turn when they attack.

Flavour text:
Although targeting sensors are standard equipment on all military assault ships, the best way to be sure is to get as close to the target as possible.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play during a Military conflict. The loser's highest Military fleet is rotated.

## Verdict

CHANGED - the printed text grants all your fleets +1 damage this turn when they attack; the pool text rotates the loser's highest Military fleet during a Military conflict. Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Strafing Run", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "All of your fleets do +1 damage this turn when they attack.", pool "Play during a Military conflict. The loser's highest Military fleet is rotated." DIFFERS.
4. cost: printed cost=1 (red circle "1" at bottom-right), pool cost= (blank). DIFFERS.
5. play timing: printed card states no "Play during a Military conflict" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line.

## Proposed corrected record

```json
{
  "id": "event_strafing_run",
  "title": "Strafing Run",
  "type": "EVENT",
  "cost": 1,
  "text": "All of your fleets do +1 damage this turn when they attack.",
  "traits": []
}
```
