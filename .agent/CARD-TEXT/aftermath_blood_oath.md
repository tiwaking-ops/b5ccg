---
document:
  title: "Printed text of aftermath_blood_oath read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Blood Oath.jpg.gif"
  pool_record: {id: "aftermath_blood_oath", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Blood Oath

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Blood Oath
Type line: Lost Aftermath
Printed numbers: 2 (conflicts gain +2)
Printed traits: none printed (no traits line on the card)
Rules text:
Target a participant character, and choose a player whose character opposed the conflict. The target participant character gains a Strife Mark when attacking characters controlled by that player.

Flavour text:
The Shon'Kar is a Narn blood oath against an enemy, and is sometimes even extended to the target's family and friends.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after losing any conflict. Declare a Blood Oath against the winner; your conflicts against them gain +2 for the rest of the game.
> structured: triggerCondition=LOST

## Verdict

CHANGED - the printed text (target participant gains a Strife Mark when attacking characters controlled by opposing player) differs completely from the pool text (Declare a Blood Oath against the winner; your conflicts against them gain +2). Related theme but different mechanics.

Differences (printed versus pool):

1. title: printed "Blood Oath", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Lost Aftermath", pool type=AFTERMATH (triggerCondition=LOST). PARTIAL: aligns but printed is more specific.
3. text: printed "Target a participant character, and choose a player whose character opposed the conflict. The target participant character gains a Strife Mark when attacking characters controlled by that player.", pool "Play after losing any conflict. Declare a Blood Oath against the winner; your conflicts against them gain +2 for the rest of the game." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_blood_oath",
  "title": "Blood Oath",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target a participant character, and choose a player whose character opposed the conflict. The target participant character gains a Strife Mark when attacking characters controlled by that player.",
  "triggerCondition": "LOST",
  "traits": []
}
```
