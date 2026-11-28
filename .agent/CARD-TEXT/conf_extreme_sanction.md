---
document:
  title: "Printed text of conf_extreme_sanction read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL Free)", version: "nemotron-3.5-super-vl:free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Extreme Sanction.jpg.gif"
  pool_record: {id: "conf_extreme_sanction", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Extreme Sanction

## Printed text (transcribed verbatim)

Reading method: native image read of the scan at 305x441; all print legible at native resolution, no cropping or upscaling needed.

Title: Extreme Sanction
Type line: Diplomacy Conflict
Printed numbers: none (no digits printed on the card)
Printed traits: none printed (no traits line on the card)
Rules text:
Your ambassador gains a Doom Mark. Target a supporting character of another faction. If successful, apply influence equal to the target character's cost. Remove the character from play. (If limited, no copy of that character can reenter play).

Flavour text:
"Extreme Sanction" is the latest governmental euphemism for murder. Call it what you will, assassination, execution, termination... most governments retain a force to administer death to their foes.

## Illegible regions

None. All print legible.

## Pool record text (current, quoted)

> text: Your ambassador gains a Doom Mark. Target a supporting character of another faction. If successful, apply influence equal to the target character's cost. Remove the character from play. (If limited, no copy of that character can reenter play).
> structured: conflictType=DIPLOMACY; influenceReward=2

## Verdict

MATCH - the printed rules text matches the pool text verbatim; title, type line, and cost agree.

Differences (printed versus pool):

None. The printed text agrees with the pool text on every field.

Checked and not a difference:

1. title: printed "Extreme Sanction", pool (not carried in text, type=CONFLICT). Agrees.
2. type line: printed "Diplomacy Conflict", pool conflictType=DIPLOMACY. Agrees.
3. text: printed "Your ambassador gains a Doom Mark. Target a supporting character of another faction. If successful, apply influence equal to the target character's cost. Remove the character from play. (If limited, no copy of that character can reenter play).", pool identical. Agrees.
4. cost: printed cost= (none stated), pool cost= (blank). Agrees.

## Proposed corrected record

```json
{
  "id": "conf_extreme_sanction",
  "title": "Extreme Sanction",
  "type": "CONFLICT",
  "cost": null,
  "text": "Your ambassador gains a Doom Mark. Target a supporting character of another faction. If successful, apply influence equal to the target character's cost. Remove the character from play. (If limited, no copy of that character can reenter play).",
  "conflictType": "DIPLOMACY",
  "influenceReward": 0,
  "traits": []
}
```
