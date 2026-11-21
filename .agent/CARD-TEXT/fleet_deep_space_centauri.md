---
document:
  title: "Printed text of fleet_deep_space_centauri read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-dots-3-note-preview-free-01", version: "dots-3-note-preview-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Deep Space Fleet (Centauri).jpg.gif"
  pool_record: {id: "fleet_deep_space_centauri", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Deep Space Fleet (Centauri)

## Printed text (transcribed verbatim)

Reading method: native image read of the resolved scan at 1x (per .agent/VISION.md vision test, PASS). No cropping or upscaling needed; all type lines and the flavour box were legible at native resolution. The rules box is EMPTY on this card - there is no rules text printed.

Title: Deep Space Fleet
Type line: Centauri Fleet
Printed numbers: M5 (military strength, left of art), 6 (cost, bottom right)
Printed traits: Multiple.
Rules text: (none - the rules box is blank)

Flavour text:
In 2259, a Narn colony in Quadrant 14, near Centauri space, was attacked and destroyed by the Shadows. A Centauri fleet moved into the area, and was encountered by responding Narn ships. The Centauri were blamed for the attack.

## Illegible regions

- none

## Pool record text (current, quoted)

> {"id": "fleet_deep_space_centauri", "set": "premiere", "title": "Deep Space Fleet (Centauri)", "type": "FLEET", "subtype": "FLEET_CENTAURI", "rarity": "FIXED", "faction": "CENTAURI", "cost": 6, "text": "Centauri deep-space patrol fleet.", "extra": ["military=3", "fleetClass=DEEP_SPACE"]}

## Verdict

CHANGED - the pool invents a rules-text paraphrase ("Centauri deep-space patrol fleet.") that the printed card does not carry; the printed card's rules box is blank, and the real content is the flavour block and the "Multiple." trait.

Differences (printed versus pool):

1. text: printed (blank - no rules text on the card), pool "Centauri deep-space patrol fleet.". The pool's text is a paraphrase with no printed counterpart.
2. flavour: printed "In 2259, a Narn colony in Quadrant 14, near Centauri space, was attacked and destroyed by the Shadows. A Centauri fleet moved into the area, and was encountered by responding Narn ships. The Centauri were blamed for the attack." - the pool carries no flavour field at all.
3. printed trait: "Multiple." - the pool has no traits field at all (0 of 446 records carry one), so this printed trait is not represented anywhere in the pool record.
4. military: printed M5, pool extra "military=3". The printed strength digit reads 5; the pool records 3.

Checked and not a difference: title ("Deep Space Fleet (Centauri)"), type (FLEET), subtype (FLEET_CENTAURI), rarity (FIXED), faction (CENTAURI), cost (6), fleetClass (DEEP_SPACE) all agree.

## Proposed corrected record

```json
{
  "id": "fleet_deep_space_centauri",
  "set": "premiere",
  "title": "Deep Space Fleet (Centauri)",
  "type": "FLEET",
  "subtype": "FLEET_CENTAURI",
  "rarity": "FIXED",
  "faction": "CENTAURI",
  "cost": 6,
  "military": 5,
  "fleetClass": "DEEP_SPACE",
  "traits": ["Multiple"],
  "text": "",
  "flavour": "In 2259, a Narn colony in Quadrant 14, near Centauri space, was attacked and destroyed by the Shadows. A Centauri fleet moved into the area, and was encountered by responding Narn ships. The Centauri were blamed for the attack."
}
```