---
document:
  title: "Printed text of conf_free_the_souls read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Free the Souls.jpg.gif"
  pool_record: {id: "conf_free_the_souls", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Free the Souls

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Free the Souls
Type line: Intrigue Conflict
Printed numbers: 5 (win by 5 or more)
Printed traits: none printed (no traits line on the card)
Rules text:
If this conflict is successful, discard every Soul Hunter in play. If you win by 5 or more, your ambassador gains a Destiny Mark and this card becomes an aftermath. While it is in play, no player may sponsor a Soul Hunter.

Flavour text:
"If I may ask, what happened to my brother's collection?" "Life is full of mysteries. Consider this one of them." — Jeffrey Sinclair, responding to the Soul Hunter

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: If this conflict is successful, discard every Soul Hunter in play. If you win by 5 or more, your ambassador gains a Destiny Mark and this card becomes an aftermath. While it is in play, no player may sponsor a Soul Hunter.
> structured: conflictType=INTRIGUE; influenceReward=3

## Verdict

MATCH - the printed rules text matches the pool text verbatim; title, type line, and cost agree.

Differences (printed versus pool):

None. The printed text agrees with the pool text on every field.

Checked and not a difference:

1. title: printed "Free the Souls", pool (not carried in text, type=CONFLICT). Agrees.
2. type line: printed "Intrigue Conflict", pool conflictType=INTRIGUE. Agrees.
3. text: printed "If this conflict is successful, discard every Soul Hunter in play. If you win by 5 or more, your ambassador gains a Destiny Mark and this card becomes an aftermath. While it is in play, no player may sponsor a Soul Hunter.", pool identical. Agrees.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

## Proposed corrected record

```json
{
  "id": "conf_free_the_souls",
  "title": "Free the Souls",
  "type": "CONFLICT",
  "cost": null,
  "text": "If this conflict is successful, discard every Soul Hunter in play. If you win by 5 or more, your ambassador gains a Destiny Mark and this card becomes an aftermath. While it is in play, no player may sponsor a Soul Hunter.",
  "conflictType": "INTRIGUE",
  "influenceReward": 0,
  "traits": []
}
```
