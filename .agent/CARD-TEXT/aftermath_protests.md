---
document:
  title: "Printed text of aftermath_protests read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Protests.jpg.gif"
  pool_record: {id: "aftermath_protests", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Protests

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Protests
Type line: Lost Aftermath
Printed numbers: 4 (unrest of 4 or 5), 5 (unrest of 4 or 5), 0 (ability drops to 0), 4 (unrest drops below 4)
Printed traits: none printed (no traits line on the card)
Rules text:
Target ambassador's race must have unrest of 4 or 5. Target ambassador's highest ability drops to 0. Discard this card if the race's unrest drops below 4.

Flavour text:
Mass political protests appear to be primarily a human behavior, probably due to their political system being based on the will of the people.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play on an opponent after they lose a Diplomacy conflict. All other players gain 1 Influence.
> structured: triggerCondition=LOST

## Verdict

CHANGED - the printed text differs completely from the pool text: printed targets an ambassador's race with unrest 4-5, drops their highest ability to 0, and discards if unrest drops below 4; pool grants all other players 1 Influence after losing a Diplomacy conflict.

Differences (printed versus pool):

1. title: printed "Protests", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Lost Aftermath", pool type=AFTERMATH (triggerCondition=LOST). PARTIAL: aligns but printed is more specific.
3. text: printed "Target ambassador's race must have unrest of 4 or 5. Target ambassador's highest ability drops to 0. Discard this card if the race's unrest drops below 4.", pool "Play on an opponent after they lose a Diplomacy conflict. All other players gain 1 Influence." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_protests",
  "title": "Protests",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target ambassador's race must have unrest of 4 or 5. Target ambassador's highest ability drops to 0. Discard this card if the race's unrest drops below 4.",
  "triggerCondition": "LOST",
  "traits": []
}
```
