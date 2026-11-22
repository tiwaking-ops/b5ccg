---
document:
  title: "Printed text of event_short_term_investment read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Short Term Investment.jpg.gif"
  pool_record: {id: "event_short_term_investment", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Short Term Investment

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Short Term Investment
Type line: Event
Printed numbers: 3 (for each 3 influence applied), 1 (gain +1 influence for next turn only)
Printed traits: none printed (no traits line on the card)
Rules text:
Apply any amount of influence. For each 3 influence you apply, you gain +1 influence for the next turn only. This additional influence does not count toward power.

Flavour text:
Sometimes, securing a new trade agreement or merchant contract can have an immediate payoff. The advantage of this type of deal is that your assets are tied down only briefly, and are once again ready to be tapped.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play any time. Pay 1 Influence; gain 2 Influence at the start of next round.

## Verdict

CHANGED - the printed text is a tiered influence-for-influence conversion (1 per 3 applied, next turn only, not toward power); the pool text describes a fixed 1-for-2 deferred influence loan. Different mechanics.

Differences (printed versus pool):

1. title: printed "Short Term Investment", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Apply any amount of influence. For each 3 influence you apply, you gain +1 influence for the next turn only. This additional influence does not count toward power.", pool "Play any time. Pay 1 Influence; gain 2 Influence at the start of next round." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.
5. play timing: printed card states no "Play any time" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line, cost.

## Proposed corrected record

```json
{
  "id": "event_short_term_investment",
  "title": "Short Term Investment",
  "type": "EVENT",
  "cost": null,
  "text": "Apply any amount of influence. For each 3 influence you apply, you gain +1 influence for the next turn only. This additional influence does not count toward power.",
  "traits": []
}
```
