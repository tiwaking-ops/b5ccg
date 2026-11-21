---
document:
  title: "Printed text of conf_raid_shipping read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Raid Shipping.jpg.gif"
  pool_record: {id: "conf_raid_shipping", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Raid Shipping

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Raid Shipping
Type line: Military Conflict
Printed numbers: 1 influence lost by B5, 3 tension threshold, 1 influence lost per faction, 1 tension increase
Printed traits: none printed as traits
Rules text:
Babylon 5 loses 1 influence.
Target one race toward whom you have
a tension of at least 3. If successful,
factions of the target race lose 1 influence.
There is an additional Intrigue conflict.
If you do not succeed at the Intrigue conflict,
all players' tensions toward your race increase by 1.

Flavour text:
The development of inter-world trade is sometimes
faster than the advancement of inter-world diplomacy.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Babylon 5 loses 1 influence. Target one race toward whom you have a tension of at least 3. If successful, factions of the target race lose 1 influence. There is an additional Intrigue conflict. If you do not succeed at the Intrigue conflict, all players' tensions toward your race increase by 1.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Raid Shipping", pool id conf_raid_shipping — agrees.
- type: printed "Military Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_raid_shipping",
  "title": "Raid Shipping",
  "type": "CONFLICT",
  "cost": null,
  "text": "Babylon 5 loses 1 influence. Target one race toward whom you have a tension of at least 3. If successful, factions of the target race lose 1 influence. There is an additional Intrigue conflict. If you do not succeed at the Intrigue conflict, all players' tensions toward your race increase by 1.",
  "flavour": "The development of inter-world trade is sometimes faster than the advancement of inter-world diplomacy.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1", "3", "1", "1"]
}
```
