---
document:
  title: "Printed text of event_secret_vorlon_aid read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Secret Vorlon Aid.jpg.gif"
  pool_record: {id: "event_secret_vorlon_aid", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Secret Vorlon Aid

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Secret Vorlon Aid
Type line: Event
Printed numbers: 2 (Vorlon Marks), 5 (+5 Intrigue), 3 (3 Influence if Kosh Naranek in Inner Circle)
Printed traits: none printed (no traits line on the card)
Rules text:
Rotate a character with 2 Vorlon Marks. Apply +5 Intrigue to support or oppose an Intrigue conflict.

Flavour text:
"It sang to me." — Dr. Everett Jacobs

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play any time. Gain 2 Influence. If Kosh Naranek is in your Inner Circle, gain 3 Influence instead.

## Verdict

CHANGED - the printed text is a Vorlon Mark rotation + Intrigue application effect; the pool text describes an Influence grant conditional on Kosh Naranek. Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Secret Vorlon Aid", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Rotate a character with 2 Vorlon Marks. Apply +5 Intrigue to support or oppose an Intrigue conflict.", pool "Play any time. Gain 2 Influence. If Kosh Naranek is in your Inner Circle, gain 3 Influence instead." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.
5. play timing: printed card states no "Play any time" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line, cost.

## Proposed corrected record

```json
{
  "id": "event_secret_vorlon_aid",
  "title": "Secret Vorlon Aid",
  "type": "EVENT",
  "cost": null,
  "text": "Rotate a character with 2 Vorlon Marks. Apply +5 Intrigue to support or oppose an Intrigue conflict.",
  "traits": []
}
```
