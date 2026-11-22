---
document:
  title: "Printed text of event_lockdown read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Lockdown.jpg.gif"
  pool_record: {id: "event_lockdown", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Lockdown

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Lockdown
Type line: Event
Printed numbers: 5 (+5 Intrigue added to opposition total), 5 (influence per Intrigue conflict)
Printed traits: none printed (no traits line on the card)
Rules text:
All Intrigue conflicts have +5 Intrigue added to their opposition total. You must apply 5 influence per Intrigue conflict in play.

Flavour text:
Ambassadors are given a great deal of leeway in their daily activities, because offending their risks stranded diplomatic reactions. Still, even an ambassador can go too far, and diplomatic privilege will not cover the most heinous of crimes.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play at start of round. No player may recruit characters or play Enhancements this round.

## Verdict

CHANGED - the printed text is an Intrigue-conflict opposition boost with an influence cost per conflict; the pool text describes a round-start recruitment/Enhancement ban. Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Lockdown", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "All Intrigue conflicts have +5 Intrigue added to their opposition total. You must apply 5 influence per Intrigue conflict in play.", pool "Play at start of round. No player may recruit characters or play Enhancements this round." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.
5. play timing: printed card states no "Play at start of round" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line, cost.

## Proposed corrected record

```json
{
  "id": "event_lockdown",
  "title": "Lockdown",
  "type": "EVENT",
  "cost": null,
  "text": "All Intrigue conflicts have +5 Intrigue added to their opposition total. You must apply 5 influence per Intrigue conflict in play.",
  "traits": []
}
```
