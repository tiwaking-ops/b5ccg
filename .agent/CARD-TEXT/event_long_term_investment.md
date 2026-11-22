---
document:
  title: "Printed text of event_long_term_investment read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Long Term Investment.jpg.gif"
  pool_record: {id: "event_long_term_investment", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Long Term Investment

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Long Term Investment
Type line: Event
Printed numbers: 1 (lose 1 influence), +1 (gain +1 power), cost number "8" printed in red circle at bottom-right corner
Printed traits: none printed (no traits line on the card)
Rules text:
Lose 1 influence. Gain +1 power.

Flavour text:
A commercial telepath is assigned by Psi Corps to Babylon 5. For a fee, business people can hire a telepath to read the mind of a fellow haggler - but only with the permission of the person being scanned.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play any time. Pay 2 Influence now; gain 4 Influence at the start of your next turn.

## Verdict

CHANGED - the printed text is an influence-for-power trade (lose 1 influence, gain +1 power); the pool text describes a deferred influence loan (pay 2 now, gain 4 next turn). Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Long Term Investment", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Lose 1 influence. Gain +1 power.", pool "Play any time. Pay 2 Influence now; gain 4 Influence at the start of your next turn." DIFFERS.
4. cost: printed cost=8 (red circle "8" at bottom-right), pool cost= (blank). DIFFERS.
5. play timing: printed card states no "Play any time" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line.

## Proposed corrected record

```json
{
  "id": "event_long_term_investment",
  "title": "Long Term Investment",
  "type": "EVENT",
  "cost": 8,
  "text": "Lose 1 influence. Gain +1 power.",
  "traits": []
}
```
