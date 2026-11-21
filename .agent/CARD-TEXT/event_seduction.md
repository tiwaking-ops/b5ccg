---
document:
  title: "Printed text of event_seduction read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Seduction.jpg.gif"
  pool_record: {id: "event_seduction", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Seduction

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Seduction
Type line: Event
Printed numbers: 1 (reduce Intrigue by 1 per influence applied), 1 (minimum of 1)
Printed traits: none printed (no traits line on the card)
Rules text:
Target a character. Character's Intrigue is reduced for the rest of the turn by 1 per influence you apply (to a minimum of 1).

Flavour text:
Seduction is a tried and true weapon in the espionage arsenal. It can be used merely to "distract" an official to set someone up for blackmail, or simply to persuade the target to listen to another side's point of view.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play any time. One opponent's Inner Circle character temporarily joins your side for one conflict this round.

## Verdict

CHANGED - the printed text is an Intrigue-reduction effect keyed to influence applied; the pool text describes an Inner Circle character temporarily joining your side. Unrelated mechanics.

Differences (printed versus pool):

1. title: printed "Seduction", pool (not carried in text, type=EVENT). Agrees.
2. type line: printed "Event", pool type=EVENT. Agrees.
3. text: printed "Target a character. Character's Intrigue is reduced for the rest of the turn by 1 per influence you apply (to a minimum of 1).", pool "Play any time. One opponent's Inner Circle character temporarily joins your side for one conflict this round." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.
5. play timing: printed card states no "Play any time" timing, pool carries it. DIFFERS.

Checked and not a difference: title, type line, cost.

## Proposed corrected record

```json
{
  "id": "event_seduction",
  "title": "Seduction",
  "type": "EVENT",
  "cost": null,
  "text": "Target a character. Character's Intrigue is reduced for the rest of the turn by 1 per influence you apply (to a minimum of 1).",
  "traits": []
}
```
