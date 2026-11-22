---
document:
  title: "Printed text of aftermath_it_will_be_his_undoing read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-08)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\It Will Be His Undoing.jpg.gif"
  pool_record: {id: "aftermath_it_will_be_his_undoing", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# It Will Be His Undoing

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: It Will Be His Undoing
Type line: Lost Aftermath
Printed numbers: 1 influence
Printed traits: none printed as traits
Rules text:
Target player loses 1 influence
for each Doom Mark he has.
Purge all his Doom Marks.
(Discard this aftermath after play.)

Flavour text:
Morden, a Shadow agent, offers Londo what seems
to be a compelling offer — his "associates" will help the Centauri
restore their military dominance in exchange for unspecified favors.
It's a deal he can't resist — but he should.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target player loses 1 influence for each Doom Mark he has. Purge all his Doom Marks. (Discard this aftermath after play.)", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "It Will Be His Undoing", pool id aftermath_it_will_be_his_undoing — agrees.
- type: printed "Lost Aftermath"; pool type AFTERMATH — agrees.

## Proposed corrected record

```json
{
  "id": "aftermath_it_will_be_his_undoing",
  "title": "It Will Be His Undoing",
  "type": "AFTERMATH",
  "cost": null,
  "text": "Target player loses 1 influence for each Doom Mark he has. Purge all his Doom Marks. (Discard this aftermath after play.)",
  "flavour": "Morden, a Shadow agent, offers Londo what seems to be a compelling offer — his \"associates\" will help the Centauri restore their military dominance in exchange for unspecified favors. It's a deal he can't resist — but he should.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["1"]
}
```
