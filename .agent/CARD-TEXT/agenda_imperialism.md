---
document:
  title: "Printed text of agenda_imperialism read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Imperialism.jpg.gif"
  pool_record: {id: "agenda_imperialism", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Imperialism

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Imperialism
Type line: Agenda
Printed numbers: +2 Leadership, +2 influence per location, 2 influence
Printed traits: none printed as traits
Rules text:
Your ambassador gains +2 Leadership.
Gain +2 influence for each location
you capture. Lose 2 influence if a
location you control is captured.
You may use captured locations
as if they were your own.

Flavour text:
The Centauri Republic was
once known as the Lion of the Stars.

## Illegible regions

none

## Pool record text (current, quoted)

> text: Win Condition: Reach 20 Influence. Ongoing: Your Military conflicts reward 1 additional Influence when won.
> structured: isMajorAgenda=False; winCondition=INFLUENCE_20

## Verdict

CHANGED - printed text does not match pool record on any field.

Differences (printed versus pool):

1. text: printed "Your ambassador gains +2 Leadership. Gain +2 influence for each location you capture. Lose 2 influence if a location you control is captured. You may use captured locations as if they were your own.", pool "Win Condition: Reach 20 Influence. Ongoing: Your Military conflicts reward 1 additional Influence when won."
2. structured: printed text has no winCondition statement; pool carries winCondition=INFLUENCE_20.

Checked and not a difference:

- title: printed "Imperialism", pool id agenda_imperialism — agrees.
- type: printed "Agenda"; pool type AGENDA — agrees.

## Proposed corrected record

```json
{
  "id": "agenda_imperialism",
  "title": "Imperialism",
  "type": "AGENDA",
  "cost": null,
  "text": "Your ambassador gains +2 Leadership. Gain +2 influence for each location you capture. Lose 2 influence if a location you control is captured. You may use captured locations as if they were your own.",
  "flavour": "The Centauri Republic was once known as the Lion of the Stars.",
  "structured": {
    "isMajorAgenda": false,
    "winCondition": "none_printed"
  },
  "traits": [],
  "printedNumbers": ["+2", "+2", "2"]
}
```
