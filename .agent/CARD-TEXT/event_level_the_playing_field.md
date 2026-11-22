---
document:
  title: "Printed text of event_level_the_playing_field read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Level the Playing Field.jpg.gif"
  pool_record: {id: "event_level_the_playing_field", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Level the Playing Field

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Level the Playing Field
Type line: Event
Printed numbers: cost number "1" printed in red circle at bottom-right corner
Printed traits: none printed (no traits line on the card)
Rules text:
Target character or fleet may apply its highest ability to support or oppose one conflict of your choice (no matter which ability would normally be appropriate.)

Flavour text:
The future belongs to telepaths. And I intend to make sure that future happens, one way or the other. - Bester

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Target character or fleet may apply its highest ability to support or oppose one conflict of your choice (no matter which ability would normally be appropriate.)

## Verdict

MATCH - the printed rules text matches the pool text verbatim; title, type line, and cost agree. The only difference observed is the pool carries no cost field while the card prints cost 1; that is a structured-field difference rather than a text difference.

Differences (printed versus pool):

1. title: printed "Level the Playing Field", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Target character or fleet may apply its highest ability to support or oppose one conflict of your choice (no matter which ability would normally be appropriate.)", pool identical. Agrees.
4. cost: printed cost=1 (red circle "1" at bottom-right), pool cost= (blank). DIFFERS.

Checked and not a difference: title, type line, rules text (verbatim).

## Proposed corrected record

```json
{
  "id": "event_level_the_playing_field",
  "title": "Level the Playing Field",
  "type": "EVENT",
  "cost": 1,
  "text": "Target character or fleet may apply its highest ability to support or oppose one conflict of your choice (no matter which ability would normally be appropriate.)",
  "traits": []
}
```
