---
document:
  title: "Printed text of fleet_drazi_sunhawk read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-dots-3-note-preview-free-01", version: "dots-3-note-preview-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Drazi Sunhawk.jpg.gif"
  pool_record: {id: "fleet_drazi_sunhawk", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Drazi Sunhawk

## Printed text (transcribed verbatim)

Reading method: native image read of the resolved scan at 1x (per .agent/VISION.md vision test, PASS). No cropping or upscaling needed; all type lines and the rules box were legible at native resolution.

Title: Drazi Sunhawk
Type line: Non-Aligned Fleet
Printed numbers: M4 (military strength, left of art), 4 (cost, bottom right)
Printed traits: Multiple.
Rules text:
Any player may sponsor this fleet at double normal influence cost. If Drazi Sunhawk becomes damaged, discard it during the next draw round.

Flavour text:
Alliance with the minor star powers among the Non-Aligned worlds can be a major asset to a fleet.

## Illegible regions

- none

## Pool record text (current, quoted)

> {"id": "fleet_drazi_sunhawk", "set": "premiere", "title": "Drazi Sunhawk", "type": "FLEET", "subtype": "FLEET_NON_ALIGNED", "rarity": "COMMON", "faction": "NON_ALIGNED", "cost": 4, "text": "Drazi warships. May be played by any faction. While in play, this faction's Military conflicts gain +1.", "extra": ["military=3", "fleetClass=DRAZI"]}

## Verdict

CHANGED - the pool's text is a paraphrase that invents two effects the printed card does not carry ("May be played by any faction", "this faction's Military conflicts gain +1"); the printed card says "Any player may sponsor this fleet at double normal influence cost" and carries a damage-discard clause instead.

Differences (printed versus pool):

1. text: printed "Any player may sponsor this fleet at double normal influence cost. If Drazi Sunhawk becomes damaged, discard it during the next draw round.", pool "Drazi warships. May be played by any faction. While in play, this faction's Military conflicts gain +1.". The pool's "May be played by any faction" and "Military conflicts gain +1" have no printed counterpart; the printed "double normal influence cost" and the damage-discard clause have no pool counterpart.
2. flavour: printed "Alliance with the minor star powers among the Non-Aligned worlds can be a major asset to a fleet." - the pool carries no flavour field at all.
3. printed trait: "Multiple." - the pool has no traits field at all (0 of 446 records carry one), so this printed trait is not represented anywhere in the pool record.
4. military: printed M4, pool extra "military=3". The printed strength digit reads 4; the pool records 3.

Checked and not a difference: title ("Drazi Sunhawk"), type (FLEET), subtype (FLEET_NON_ALIGNED), rarity (COMMON), faction (NON_ALIGNED), cost (4), fleetClass (DRAZI) all agree.

## Proposed corrected record

```json
{
  "id": "fleet_drazi_sunhawk",
  "set": "premiere",
  "title": "Drazi Sunhawk",
  "type": "FLEET",
  "subtype": "FLEET_NON_ALIGNED",
  "rarity": "COMMON",
  "faction": "NON_ALIGNED",
  "cost": 4,
  "military": 4,
  "fleetClass": "DRAZI",
  "traits": ["Multiple"],
  "text": "Any player may sponsor this fleet at double normal influence cost. If Drazi Sunhawk becomes damaged, discard it during the next draw round.",
  "flavour": "Alliance with the minor star powers among the Non-Aligned worlds can be a major asset to a fleet."
}
```