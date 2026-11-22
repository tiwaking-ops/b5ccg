---
document:
  title: "Printed text of aftermath_paying_for_sins read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Paying for Sins.jpg.gif"
  pool_record: {id: "aftermath_paying_for_sins", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Paying for Sins

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Paying for Sins
Type line: Lost Intrigue Aftermath
Printed numbers: none (no digits printed on the card)
Printed traits: none printed (no traits line on the card)
Rules text:
Target a participant Inner Circle character, besides the ambassador, who has a Doom Mark. Discard the target character. (Discard this aftermath after play.)

Flavour text:
"Sooner or later you would do it to me." — Londo Mollari

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play on an opponent after they lose an Intrigue conflict. That opponent must rotate their highest-Intrigue character.
> structured: triggerCondition=LOST_INTRIGUE

## Verdict

CHANGED - the printed text differs completely from the pool text: printed discards a participant Inner Circle character with a Doom Mark (not the ambassador); pool rotates an opponent's highest-Intrigue character after losing an Intrigue conflict.

Differences (printed versus pool):

1. title: printed "Paying for Sins", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Lost Intrigue Aftermath", pool type=AFTERMATH (triggerCondition=LOST_INTRIGUE). PARTIAL: aligns but printed is more specific.
3. text: printed "Target a participant Inner Circle character, besides the ambassador, who has a Doom Mark. Discard the target character. (Discard this aftermath after play.)", pool "Play on an opponent after they lose an Intrigue conflict. That opponent must rotate their highest-Intrigue character." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_paying_for_sins",
  "title": "Paying for Sins",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target a participant Inner Circle character, besides the ambassador, who has a Doom Mark. Discard the target character. (Discard this aftermath after play.)",
  "triggerCondition": "LOST_INTRIGUE",
  "traits": []
}
```
