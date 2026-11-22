---
document:
  title: "Printed text of aftermath_assigning_blame read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Assigning Blame.jpg.gif"
  pool_record: {id: "aftermath_assigning_blame", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Assigning Blame

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Assigning Blame
Type line: Lost Aftermath
Printed numbers: 2 (Target ambassador loses 2 Diplomacy)
Printed traits: none printed (no traits line on the card)
Rules text:
Target ambassador loses 2 Diplomacy.

Flavour text:
"Alright, straight up." "Whether you've found innocent or guilty, if this goes to trial you'll have to step down as commanding officer of Babylon 5, permanently." — G'Kar? (speaker unclear in scan)

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after losing any conflict. One opponent loses 1 Influence.
> structured: triggerCondition=LOST

## Verdict

CHANGED - the printed text (Target ambassador loses 2 Diplomacy) differs completely from the pool text (Play after losing any conflict. One opponent loses 1 Influence.). Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Assigning Blame", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Lost Aftermath", pool type=AFTERMATH (triggerCondition=LOST). PARTIAL: aligns but printed is more specific.
3. text: printed "Target ambassador loses 2 Diplomacy.", pool "Play after losing any conflict. One opponent loses 1 Influence." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_assigning_blame",
  "title": "Assigning Blame",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target ambassador loses 2 Diplomacy.",
  "triggerCondition": "LOST",
  "traits": []
}
```
