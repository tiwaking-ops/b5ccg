---
document:
  title: "Printed text of aftermath_older_but_wiser read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Older But Wiser.jpg.gif"
  pool_record: {id: "aftermath_older_but_wiser", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Older but Wiser

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Older but Wiser
Type line: Diplomacy Participant Aftermath
Printed numbers: 1 (+1 Diplomacy)
Printed traits: none printed (no traits line on the card)
Rules text:
Participant character gains +1 Diplomacy.

Flavour text:
"...apparently there is still a spark of decency in your genetic code. It's not much of a foundation, I'll grant you that, but it's a start." — G'Kar to Londo Mollari

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after participating in a Diplomacy conflict. Draw 1 card.
> structured: triggerCondition=DIPLOMACY_PARTICIPANT

## Verdict

CHANGED - the printed text differs completely from the pool text: printed grants +1 Diplomacy to a participant character; pool makes the player draw 1 card.

Differences (printed versus pool):

1. title: printed "Older but Wiser", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Diplomacy Participant Aftermath", pool type=AFTERMATH (triggerCondition=DIPLOMACY_PARTICIPANT). PARTIAL: aligns but printed is more specific.
3. text: printed "Participant character gains +1 Diplomacy.", pool "Play after participating in a Diplomacy conflict. Draw 1 card." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_older_but_wiser",
  "title": "Older but Wiser",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Participant character gains +1 Diplomacy.",
  "triggerCondition": "DIPLOMACY_PARTICIPANT",
  "traits": []
}
```
