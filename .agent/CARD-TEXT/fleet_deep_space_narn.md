---
document:
  title: "Printed text of fleet_deep_space_narn read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-dots-3-note-preview-free-01", version: "dots-3-note-preview-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Deep Space Fleet (Narn).jpg.gif"
  pool_record: {id: "fleet_deep_space_narn", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Deep Space Fleet (Narn)

## Printed text (transcribed verbatim)

Reading method: native image read of the resolved scan at 1x (per .agent/VISION.md vision test, PASS). No cropping or upscaling needed; all type lines and the flavour box were legible at native resolution. The rules box is EMPTY on this card - there is no rules text printed.

Title: Deep Space Fleet
Type line: Narn Fleet
Printed numbers: M4 (military strength, left of art), 5 (cost, bottom right)
Printed traits: Multiple.
Rules text: (none - the rules box is blank)

Flavour text:
The Narn Regime has deployed deep space ships that may be sent to investigate planets or other phenomena that may pose a threat. A Narn war cruiser sent to Z'Ha'Dum in early 2259 never returned.

## Illegible regions

- none

## Pool record text (current, quoted)

> {"id": "fleet_deep_space_narn", "set": "premiere", "title": "Deep Space Fleet (Narn)", "type": "FLEET", "subtype": "FLEET_NARN", "rarity": "FIXED", "faction": "NARN", "cost": 5, "text": "Narn deep-space patrol fleet.", "extra": ["military=3", "fleetClass=DEEP_SPACE"]}

## Verdict

CHANGED - the pool invents a rules-text paraphrase ("Narn deep-space patrol fleet.") that the printed card does not carry; the printed card's rules box is blank, and the real content is the flavour block and the "Multiple." trait.

Differences (printed versus pool):

1. text: printed (blank - no rules text on the card), pool "Narn deep-space patrol fleet.". The pool's text is a paraphrase with no printed counterpart.
2. flavour: printed "The Narn Regime has deployed deep space ships that may be sent to investigate planets or other phenomena that may pose a threat. A Narn war cruiser sent to Z'Ha'Dum in early 2259 never returned." - the pool carries no flavour field at all.
3. printed trait: "Multiple." - the pool has no traits field at all (0 of 446 records carry one), so this printed trait is not represented anywhere in the pool record.
4. military: printed M4, pool extra "military=3". The printed strength digit reads 4; the pool records 3.

Checked and not a difference: title ("Deep Space Fleet (Narn)"), type (FLEET), subtype (FLEET_NARN), rarity (FIXED), faction (NARN), cost (5), fleetClass (DEEP_SPACE) all agree.

## Proposed corrected record

```json
{
  "id": "fleet_deep_space_narn",
  "set": "premiere",
  "title": "Deep Space Fleet (Narn)",
  "type": "FLEET",
  "subtype": "FLEET_NARN",
  "rarity": "FIXED",
  "faction": "NARN",
  "cost": 5,
  "military": 4,
  "fleetClass": "DEEP_SPACE",
  "traits": ["Multiple"],
  "text": "",
  "flavour": "The Narn Regime has deployed deep space ships that may be sent to investigate planets or other phenomena that may pose a threat. A Narn war cruiser sent to Z'Ha'Dum in early 2259 never returned."
}
```