---
document:
  title: "Printed text of aftermath_nightmares read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Nightmares.jpg.gif"
  pool_record: {id: "aftermath_nightmares", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Nightmares

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Nightmares
Type line: Lost Aftermath
Printed numbers: none (no digits printed on the card)
Printed traits: none printed (no traits line on the card)
Rules text:
Target participant character gains a Doom Mark.

Flavour text:
"Oh my god! It's a trap!" — Jeffrey Sinclair, reliving the nightmare of Battle of the Line

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play on an opponent after they lose any conflict. That opponent must skip drawing a card at end of this round.
> structured: triggerCondition=LOST

## Verdict

CHANGED - the printed text differs completely from the pool text: printed grants a Doom Mark to a target participant character; pool makes an opponent skip drawing a card at end of round.

Differences (printed versus pool):

1. title: printed "Nightmares", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Lost Aftermath", pool type=AFTERMATH (triggerCondition=LOST). PARTIAL: aligns but printed is more specific.
3. text: printed "Target participant character gains a Doom Mark.", pool "Play on an opponent after they lose any conflict. That opponent must skip drawing a card at end of this round." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_nightmares",
  "title": "Nightmares",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target participant character gains a Doom Mark.",
  "triggerCondition": "LOST",
  "traits": []
}
```
