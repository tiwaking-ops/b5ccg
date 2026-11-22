---
document:
  title: "Printed text of agenda_defense_in_depth read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Defense of Depth.jpg.gif"
  pool_record: {id: "agenda_defense_in_depth", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Defense in Depth

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible. Note: scan filename is "Defense of Depth" but the card's printed title reads "Defense in Depth".

Title: Defense in Depth
Type line: Agenda
Printed numbers: +2 Military, +5 Military, +1 influence rating
Printed traits: none printed as traits
Rules text:
All of your fleets gain +2 Military
while you are the target of a Military conflict.
All of your locations gain +5 Military.
Your influence rating is increased by 1
for each location of your race you control.

Flavour text:
Babylon 5's Starfury squadrons are launched from
cobra bays running along the fuselage of the station.
Centurial force launches the fighters
into space after they're dropped from the bay.
Four squadrons are stationed on Babylon 5.

## Illegible regions

none

## Pool record text (current, quoted)

> text: Win Condition: Reach 20 Influence. Ongoing: When an opponent targets your character with a conflict, you may rotate this Agenda to add 2 to your defense total.
> structured: isMajorAgenda=False; winCondition=INFLUENCE_20

## Verdict

CHANGED - printed text does not match pool record on any field.

Differences (printed versus pool):

1. text: printed "All of your fleets gain +2 Military while you are the target of a Military conflict. All of your locations gain +5 Military. Your influence rating is increased by 1 for each location of your race you control.", pool "Win Condition: Reach 20 Influence. Ongoing: When an opponent targets your character with a conflict, you may rotate this Agenda to add 2 to your defense total."
2. structured: printed text has no winCondition statement; pool carries winCondition=INFLUENCE_20.

Checked and not a difference:

- title: printed "Defense in Depth", pool id agenda_defense_in_depth — agrees.
- type: printed "Agenda"; pool type AGENDA — agrees.

## Proposed corrected record

```json
{
  "id": "agenda_defense_in_depth",
  "title": "Defense in Depth",
  "type": "AGENDA",
  "cost": null,
  "text": "All of your fleets gain +2 Military while you are the target of a Military conflict. All of your locations gain +5 Military. Your influence rating is increased by 1 for each location of your race you control.",
  "flavour": "Babylon 5's Starfury squadrons are launched from cobra bays running along the fuselage of the station. Centurial force launches the fighters into space after they're dropped from the bay. Four squadrons are stationed on Babylon 5.",
  "structured": {
    "isMajorAgenda": false,
    "winCondition": "none_printed"
  },
  "traits": [],
  "printedNumbers": ["+2", "+5", "+1"]
}
```
