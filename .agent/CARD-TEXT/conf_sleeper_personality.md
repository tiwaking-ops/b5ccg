---
document:
  title: "Printed text of conf_sleeper_personality read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl-06)", version: "nemotron-3.5-super-vl-120b-a12b"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Sleeper Personality.jpg.gif"
  pool_record: {id: "conf_sleeper_personality", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Sleeper Personality

## Printed text (transcribed verbatim)

Reading method: read directly from scan at native resolution; text box fully legible.

Title: Sleeper Personality
Type line: Conflict
Printed numbers: 10 (Psi win threshold)
Printed traits: none printed as traits
Rules text:
Initiates both an Intrigue and a Psi conflict
targeting one Inner Circle character who is not
an ambassador. If both conflicts are successful,
the target is demoted to a supporting character.
In addition, if you win the Psi conflict by 10 or more,
the target becomes your supporting character
until he is discarded.

Flavour text:
A Psi Corps brainwashing technique implants an
alternate personality deep within a victim's psyche.
It is controlled by the transmission of a code word.
Once the code is sent telepathically, the victim's
personality is destroyed and a new one emerges.

## Illegible regions

none

## Pool record text (current, quoted)

> text: (empty)
> structured: (empty)

## Verdict

CHANGED - pool record is empty; printed card has full rules text.

Differences (printed versus pool):

1. text: printed "Initiates both an Intrigue and a Psi conflict targeting one Inner Circle character who is not an ambassador. If both conflicts are successful, the target is demoted to a supporting character. In addition, if you win the Psi conflict by 10 or more, the target becomes your supporting character until he is discarded.", pool empty.
2. flavour: printed flavour text present; pool empty.

Checked and not a difference:

- title: printed "Sleeper Personality", pool id conf_sleeper_personality — agrees.
- type: printed "Conflict"; pool type CONFLICT — agrees.

## Proposed corrected record

```json
{
  "id": "conf_sleeper_personality",
  "title": "Sleeper Personality",
  "type": "CONFLICT",
  "cost": null,
  "text": "Initiates both an Intrigue and a Psi conflict targeting one Inner Circle character who is not an ambassador. If both conflicts are successful, the target is demoted to a supporting character. In addition, if you win the Psi conflict by 10 or more, the target becomes your supporting character until he is discarded.",
  "flavour": "A Psi Corps brainwashing technique implants an alternate personality deep within a victim's psyche. It is controlled by the transmission of a code word. Once the code is sent telepathically, the victim's personality is destroyed and a new one emerges.",
  "structured": {},
  "traits": [],
  "printedNumbers": ["10"]
}
```
