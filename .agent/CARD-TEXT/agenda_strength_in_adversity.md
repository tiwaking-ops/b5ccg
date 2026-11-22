---
document:
  title: "Printed text of agenda_strength_in_adversity read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Strength in Adversity.jpg.gif"
  pool_record: {id: "agenda_strength_in_adversity", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Strength in Adversity

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Strength in Adversity
Type line: Agenda
Printed numbers: 1 to 4 (the power window: "1 to 4 more power than you do")
Printed traits: none printed (no traits line on the card)
Rules text:
Rotate this agenda to apply support or opposition to any conflict. The amount applied is equal to the difference between the highest player influence rating minus your influence rating. If the player with the most power has 1 to 4 more power than you do, count the difference as power.

Flavour text:
Some people fold when their back is to the wall. Others see this as a challenge, and come at you stronger than ever.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence whenever one of your characters is damaged in a conflict.
> structured: isMajorAgenda=False; winCondition=INFLUENCE_20

## Verdict

CHANGED - the printed text is a support/opposition agenda keyed to influence differentials; the pool asserts an INFLUENCE_20 win condition and a character-damage trigger that do not appear on the card at all.

Differences (printed versus pool):

1. title: printed "Strength in Adversity", pool (not carried in text, type=AGENDA). Agrees.
2. type line: printed "Agenda", pool type=AGENDA. Agrees.
3. text: printed "Rotate this agenda to apply support or opposition to any conflict. The amount applied is equal to the difference between the highest player influence rating minus your influence rating. If the player with the most power has 1 to 4 more power than you do, count the difference as power.", pool "Win Condition: Reach 20 Influence. Ongoing: Gain 1 Influence whenever one of your characters is damaged in a conflict." DIFFERS.
4. winCondition: printed has no win condition, pool winCondition=INFLUENCE_20. DIFFERS.
5. isMajorAgenda: printed card is just "Agenda", pool isMajorAgenda=False. Agrees.
6. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, type line, isMajorAgenda, cost.

## Proposed corrected record

```json
{
  "id": "agenda_strength_in_adversity",
  "title": "Strength in Adversity",
  "type": "AGENDA",
  "cost": null,
  "text": "Rotate this agenda to apply support or opposition to any conflict. The amount applied is equal to the difference between the highest player influence rating minus your influence rating. If the player with the most power has 1 to 4 more power than you do, count the difference as power.",
  "isMajorAgenda": false,
  "winCondition": null,
  "traits": []
}
```
