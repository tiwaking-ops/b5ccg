---
document:
  title: "Printed text of event_short_term_goals read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Short Term Goals.jpg.gif"
  pool_record: {id: "event_short_term_goals", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Short Term Goals

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Short Term Goals
Type line: Event
Printed numbers: 1 (+1 influence), cost number "1" printed in red circle at bottom-right corner
Printed traits: none printed (no traits line on the card)
Rules text:
Purge a Destiny Mark. Gain +1 influence.

Flavour text:
Those who hold power must guard it carefully. Wasting their power on short term gain or on foolish objectives may lose it.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play any time. Gain 1 Influence immediately.

## Verdict

CHANGED - the printed text requires purging a Destiny Mark to gain +1 influence; the pool text grants +1 influence immediately with no prerequisite. The pool omits the Destiny Mark gate.

Differences (printed versus pool):

1. title: printed "Short Term Goals", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Purge a Destiny Mark. Gain +1 influence.", pool "Play any time. Gain 1 Influence immediately." DIFFERS (printed adds the "Purge a Destiny Mark" prerequisite).
4. cost: printed cost=1 (red circle "1" at bottom-right), pool cost= (blank). DIFFERS.
5. play timing: printed card states no "Play any time" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line.

## Proposed corrected record

```json
{
  "id": "event_short_term_goals",
  "title": "Short Term Goals",
  "type": "EVENT",
  "cost": 1,
  "text": "Purge a Destiny Mark. Gain +1 influence.",
  "traits": []
}
```
