---
document:
  title: "Printed text of aftermath_refugees read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Refugees.jpg.gif"
  pool_record: {id: "aftermath_refugees", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Refugees

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Refugees
Type line: Won Military Aftermath
Printed numbers: 1 influence
Printed traits: none printed as traits
Rules text:
Play after a war conflict.
Target player loses 1 influence,
and Babylon 5 gains 1 influence.
(Discard this aftermath after play.)

Flavour text:
Babylon 5 is neutral territory for the settlement
of disputes between the various races.
Its command staff may decide
to offer sanctuary to victims of war,
which will gain influence with the afflicted race.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Play after a war conflict. Target player loses 1 influence, and Babylon 5 gains 1 influence.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Refugees", pool id aftermath_refugees — agrees.
- type: printed "Won Military Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_refugees",
  "title": "Refugees",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Play after a war conflict. Target player loses 1 influence, and Babylon 5 gains 1 influence.",
  "flavour": "Babylon 5 is neutral territory for the settlement of disputes between the various races. Its command staff may decide to offer sanctuary to victims of war, which will gain influence with the afflicted race.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
