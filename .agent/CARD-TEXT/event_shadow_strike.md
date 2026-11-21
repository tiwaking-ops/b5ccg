---
document:
  title: "Printed text of event_shadow_strike read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Shadow Strike.jpg.gif"
  pool_record: {id: "event_shadow_strike", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Shadow Strike

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Shadow Strike
Type line: Event
Printed numbers: 2 (Shadow Marks required to play), cost number at bottom-right (partially obscured, appears to be a red circle)
Printed traits: none printed (no traits line on the card)
Rules text:
Requires 2 Shadow Marks to play. Target a fleet. Apply an amount of influence equal to the target fleet's current Military. If target fleet's current Military is not greater than current Shadow influence, neutralize it.

Flavour text:
The Shadows' long-range military strategy is to set the lesser powers against one another. If they ally with the Shadows and set upon their neighbors, then perhaps the Shadows will leave them alone. History has shown this to be a foolish assumption.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play during a conflict. Add 4 to your total. Your characters cannot be healed after this conflict if you lose.

## Verdict

CHANGED - the printed text is a Shadow Mark-gated fleet neutralization effect; the pool text describes adding +4 to a total with a healing restriction. Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Shadow Strike", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Requires 2 Shadow Marks to play. Target a fleet. Apply an amount of influence equal to the target fleet's current Military. If target fleet's current Military is not greater than current Shadow influence, neutralize it.", pool "Play during a conflict. Add 4 to your total. Your characters cannot be healed after this conflict if you lose." DIFFERS.
4. cost: printed cost=2 Shadow Marks (gate requirement), pool cost= (blank). DIFFERS.
5. play timing: printed card states no "Play during a conflict" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line.

## Proposed corrected record

```json
{
  "id": "event_shadow_strike",
  "title": "Shadow Strike",
  "type": "EVENT",
  "cost": null,
  "text": "Requires 2 Shadow Marks to play. Target a fleet. Apply an amount of influence equal to the target fleet's current Military. If target fleet's current Military is not greater than current Shadow influence, neutralize it.",
  "traits": []
}
```
