---
document:
  title: "Printed text of fleet_deep_space_human read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-dots-3-note-preview-free-01", version: "dots-3-note-preview-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Deep Space Fleet (Human).jpg.gif"
  pool_record: {id: "fleet_deep_space_human", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Deep Space Fleet (Human)

## Printed text (transcribed verbatim)

Reading method: native image read of the resolved scan at 1x (per .agent/VISION.md vision test, PASS). No cropping or upscaling needed; all type lines and the rules box were legible at native resolution.

Title: Deep Space Fleet
Type line: Human Fleet
Printed numbers: M5 (military strength, left of art), 6 (cost, bottom right)
Printed traits: Multiple.
Rules text:
It takes 4 jumps to get to Babylon 5 from Earth. Fast fleets can make it in three jumps by using a shortcut through Sirius.

Flavour text: (none printed - the flavour box is blank)

## Illegible regions

- none

## Pool record text (current, quoted)

> {"id": "fleet_deep_space_human", "set": "premiere", "title": "Deep Space Fleet (Human)", "type": "FLEET", "subtype": "FLEET_HUMAN", "rarity": "FIXED", "faction": "HUMAN", "cost": 6, "text": "Human deep-space patrol fleet.", "extra": ["military=3", "fleetClass=DEEP_SPACE"]}

## Verdict

CHANGED - the pool's text is a generic paraphrase ("Human deep-space patrol fleet."); the printed card carries real rules text about jump distances instead.

Differences (printed versus pool):

1. text: printed "It takes 4 jumps to get to Babylon 5 from Earth. Fast fleets can make it in three jumps by using a shortcut through Sirius.", pool "Human deep-space patrol fleet.".
2. printed trait: "Multiple." - the pool has no traits field at all (0 of 446 records carry one), so this printed trait is not represented anywhere in the pool record.
3. military: printed M5, pool extra "military=3". The printed strength digit reads 5; the pool records 3.

Checked and not a difference: title ("Deep Space Fleet (Human)"), type (FLEET), subtype (FLEET_HUMAN), rarity (FIXED), faction (HUMAN), cost (6), fleetClass (DEEP_SPACE) all agree.

## Proposed corrected record

```json
{
  "id": "fleet_deep_space_human",
  "set": "premiere",
  "title": "Deep Space Fleet (Human)",
  "type": "FLEET",
  "subtype": "FLEET_HUMAN",
  "rarity": "FIXED",
  "faction": "HUMAN",
  "cost": 6,
  "military": 5,
  "fleetClass": "DEEP_SPACE",
  "traits": ["Multiple"],
  "text": "It takes 4 jumps to get to Babylon 5 from Earth. Fast fleets can make it in three jumps by using a shortcut through Sirius."
}
```