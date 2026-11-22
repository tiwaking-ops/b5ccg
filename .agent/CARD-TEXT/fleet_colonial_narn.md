---
document:
  title: "Printed text of fleet_colonial_narn read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-dots-3-note-preview-free-01", version: "dots-3-note-preview-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Colonial Fleet (Narn).jpg.gif"
  pool_record: {id: "fleet_colonial_narn", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Colonial Fleet (Narn)

## Printed text (transcribed verbatim)

Reading method: native image read of the resolved scan at 1x (per .agent/VISION.md vision test, PASS). No cropping or upscaling needed; all type lines and the rules box were legible at native resolution.

Title: Colonial Fleet
Type line: Narn Fleet
Printed numbers: M4 (military strength, left of art), 4 (cost, bottom right)
Printed traits: Multiple.
Rules text:
Can only participate in conflicts targeting you unless you are at war.

Flavour text:
Many Narn colonies are on the border with Centauri space, and have changed hands during the conflicts between those two empires. The Narn fleet must be on the alert to protect its territories.

## Illegible regions

- none

## Pool record text (current, quoted)

> {"id": "fleet_colonial_narn", "set": "premiere", "title": "Colonial Fleet (Narn)", "type": "FLEET", "subtype": "FLEET_NARN", "rarity": "FIXED", "faction": "NARN", "cost": 4, "text": "Narn colonial defense fleet.", "extra": ["military=2", "fleetClass=COLONIAL"]}

## Verdict

CHANGED - the pool's text is a generic paraphrase ("Narn colonial defense fleet."); the printed card carries a participation restriction and a flavour block instead.

Differences (printed versus pool):

1. text: printed "Can only participate in conflicts targeting you unless you are at war.", pool "Narn colonial defense fleet.".
2. flavour: printed "Many Narn colonies are on the border with Centauri space, and have changed hands during the conflicts between those two empires. The Narn fleet must be on the alert to protect its territories." - the pool carries no flavour field at all.
3. printed trait: "Multiple." - the pool has no traits field at all (0 of 446 records carry one), so this printed trait is not represented anywhere in the pool record.
4. military: printed M4, pool extra "military=2". The printed strength digit reads 4; the pool records 2.

Checked and not a difference: title ("Colonial Fleet (Narn)"), type (FLEET), subtype (FLEET_NARN), rarity (FIXED), faction (NARN), cost (4), fleetClass (COLONIAL) all agree.

## Proposed corrected record

```json
{
  "id": "fleet_colonial_narn",
  "set": "premiere",
  "title": "Colonial Fleet (Narn)",
  "type": "FLEET",
  "subtype": "FLEET_NARN",
  "rarity": "FIXED",
  "faction": "NARN",
  "cost": 4,
  "military": 4,
  "fleetClass": "COLONIAL",
  "traits": ["Multiple"],
  "text": "Can only participate in conflicts targeting you unless you are at war.",
  "flavour": "Many Narn colonies are on the border with Centauri space, and have changed hands during the conflicts between those two empires. The Narn fleet must be on the alert to protect its territories."
}
```