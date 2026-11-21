---
document:
  title: "Printed text of conf_sponsor_rebels read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Sponsor Rebels.jpg.gif"
  pool_record: {id: "conf_sponsor_rebels", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Sponsor Rebels

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Sponsor Rebels
Type line: Intrigue Conflict
Printed numbers: /5 Military opposition, +2 Doom Marks
Printed traits: none printed as traits
Rules text:
Target one location. Apply the location's Military
divided by 5 as opposition. If successful, the
location is neutralized, and takes severe damage
equal to the amount by which the conflict succeeds.
The location heals as an Inner Circle
character until unneutralized. If you fail,
your ambassador gains 2 Doom Marks.

Flavour text:
During the Earth-Minbari War,
the Narn sold weapons to the Earth Alliance.
This doesn't mean, however, that
the Narn should expect Earth to reciprocate.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target one location. Apply the location's Military divided by 5 as opposition. If successful, the location is neutralized, and takes severe damage equal to the amount by which the conflict succeeds. The location heals as an Inner Circle character until unneutralized. If you fail, your ambassador gains 2 Doom Marks.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Sponsor Rebels", pool id conf_sponsor_rebels — agrees.
- type: printed "Intrigue Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_sponsor_rebels",
  "title": "Sponsor Rebels",
  "type": "CONFLICT",
  "cost": null,
  "text": "Target one location. Apply the location's Military divided by 5 as opposition. If successful, the location is neutralized, and takes severe damage equal to the amount by which the conflict succeeds. The location heals as an Inner Circle character until unneutralized. If you fail, your ambassador gains 2 Doom Marks.",
  "flavour": "During the Earth-Minbari War, the Narn sold weapons to the Earth Alliance. This doesn't mean, however, that the Narn should expect Earth to reciprocate.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["/5", "+2"]
}
```
