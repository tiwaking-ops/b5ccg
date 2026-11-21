---
document:
  title: "Printed text of event_change_of_plans read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Change of Plans.jpg.gif"
  pool_record: {id: "event_change_of_plans", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Change of Plans

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Change of Plans
Type line: Event
Printed numbers: 2 influence per targeted character
Printed traits: none printed as traits
Rules text:
Target all of your characters who are currently
participants in the one conflict. Apply 2 influence per
targeted character. Ready the targeted characters.
The support or opposition of those characters
no longer applies to the conflict.
They cannot participate in the same conflict again.

Flavour text:
No plan survives contact with the enemy.
When a situation alters dramatically, it may be time
to gather your wits and change your plans.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Target all of your characters who are currently participants in the one conflict. Apply 2 influence per targeted character. Ready the targeted characters. The support or opposition of those characters no longer applies to the conflict. They cannot participate in the same conflict again.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Change of Plans", pool id event_change_of_plans — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_change_of_plans",
  "title": "Change of Plans",
  "type": "EVENT",
  "cost": null,
  "text": "Target all of your characters who are currently participants in the one conflict. Apply 2 influence per targeted character. Ready the targeted characters. The support or opposition of those characters no longer applies to the conflict. They cannot participate in the same conflict again.",
  "flavour": "No plan survives contact with the enemy. When a situation alters dramatically, it may be time to gather your wits and change your plans.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["2"]
}
```
