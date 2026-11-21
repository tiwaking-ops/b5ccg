---
document:
  title: "Printed text of event_avert_incident read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Avert Incident.jpg.gif"
  pool_record: {id: "event_avert_incident", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Avert Incident

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Avert Incident
Type line: Event
Printed numbers: 4 (in bottom-right corner circle)
Printed traits: none printed as traits
Rules text:
Tension levels toward your race
cannot increase for the rest of the turn.

Flavour text:
Babylon 5 station security are deployed to keep the peace.
During not conditions, the commanding officer may
declare a lockdown and employ Security
to keep residents in their quarters.

## Illegible regions

- "During not conditions": appears to be a misprint for "During hot conditions" or similar. Recorded as printed; region is legible but likely contains a printing error.

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Tension levels toward your race cannot increase for the rest of the turn.", pool empty.
2. flavour: printed flavour text present; pool empty.
3. structured: pool empty; printed card has cost "4" in corner circle.

Checked and not a difference:

- title: printed "Avert Incident", pool id event_avert_incident — agrees.
- type: printed "Event"; pool type EVENT — agrees.

## Proposed corrected record

```json
{
  "id": "event_avert_incident",
  "title": "Avert Incident",
  "type": "EVENT",
  "cost": 4,
  "text": "Tension levels toward your race cannot increase for the rest of the turn.",
  "flavour": "Babylon 5 station security are deployed to keep the peace. During not conditions, the commanding officer may declare a lockdown and employ Security to keep residents in their quarters.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["4"]
}
```
