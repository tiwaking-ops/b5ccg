---
document:
  title: "Printed text of aftermath_personal_enemies read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Personnal Enemies.jpg.gif"
  pool_record: {id: "aftermath_personal_enemies", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Personal Enemies

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Personal Enemies
Type line: Lost Aftermath
Printed numbers: 1 (apply 1 influence)
Printed traits: none printed (no traits line on the card)
Rules text:
Target the ambassador. The ambassador's controller must apply 1 influence to rotate his ambassador during his action.

Flavour text:
There is an old earth saying, "Friends come and go, but enemies accumulate." This is especially true for one who dabbles in galactic politics.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play on an opponent after they lose any conflict. One of your characters gains +1 to all stats when opposing that player this round.
> structured: triggerCondition=LOST

## Verdict

CHANGED - the printed text differs completely from the pool text: printed makes the ambassador's controller spend 1 influence to rotate the ambassador; pool grants a character +1 to all stats when opposing a player.

Differences (printed versus pool):

1. title: printed "Personal Enemies", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Lost Aftermath", pool type=AFTERMATH (triggerCondition=LOST). PARTIAL: aligns but printed is more specific.
3. text: printed "Target the ambassador. The ambassador's controller must apply 1 influence to rotate his ambassador during his action.", pool "Play on an opponent after they lose any conflict. One of your characters gains +1 to all stats when opposing that player this round." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_personal_enemies",
  "title": "Personal Enemies",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target the ambassador. The ambassador's controller must apply 1 influence to rotate his ambassador during his action.",
  "triggerCondition": "LOST",
  "traits": []
}
```
