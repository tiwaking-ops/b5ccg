---
document:
  title: "Printed text of aftermath_casualty_reports read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Casualty Reports.jpg.gif"
  pool_record: {id: "aftermath_casualty_reports", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Casualty Reports

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Casualty Reports
Type line: Military Participant Aftermath
Printed numbers: 1 (one card), 1 (one tragedy)
Printed traits: none printed (no traits line on the card)
Rules text:
Each player with a participant supporting character who led a fleet in the conflict must discard one of those characters. (Discard this aftermath after play.)

Flavour text:
Senior officers rely on casualty figures to know how badly their troop strength has been depleted. One tragedy of war is that lost lives are reduced to impersonal numbers.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Play after a Military conflict. Each player who participated must rotate one fleet. Gain 1 Influence.
> structured: triggerCondition=MILITARY_PARTICIPANT

## Verdict

CHANGED - the printed text (each player with participant supporting character who led a fleet must discard one of those characters) differs completely from the pool text (Play after a Military conflict. Each player who participated must rotate one fleet. Gain 1 Influence.). Related domain but different mechanics.

Differences (printed versus pool):

1. title: printed "Casualty Reports", pool (not carried in text, type=AFTERMATH). Agrees.
2. type line: printed "Military Participant Aftermath", pool type=AFTERMATH (triggerCondition=MILITARY_PARTICIPANT). PARTIAL: aligns but printed is more specific.
3. text: printed "Each player with a participant supporting character who led a fleet in the conflict must discard one of those characters. (Discard this aftermath after play.)", pool "Play after a Military conflict. Each player who participated must rotate one fleet. Gain 1 Influence." DIFFERS.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

Checked and not a difference: title, cost.

## Proposed corrected record

```json
{
  "id": "aftermath_casualty_reports",
  "title": "Casualty Reports",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Each player with a participant supporting character who led a fleet in the conflict must discard one of those characters. (Discard this aftermath after play.)",
  "triggerCondition": "MILITARY_PARTICIPANT",
  "traits": []
}
```
