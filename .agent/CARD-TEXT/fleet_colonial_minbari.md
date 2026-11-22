---
document:
  title: "Printed text of fleet_colonial_minbari read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-dots-3-note-preview-free-01", version: "dots-3-note-preview-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Colonial Fleet.jpg.gif"
  pool_record: {id: "fleet_colonial_minbari", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Colonial Fleet (Minbari)

## Printed text (transcribed verbatim)

Reading method: native image read of the resolved scan at 1x (per .agent/VISION.md vision test, PASS). No cropping or upscaling needed; all type lines and the rules box were legible at native resolution.

Title: Colonial Fleet
Type line: Minbari Fleet
Printed numbers: M6 (military strength, left of art), 6 (cost, bottom right)
Printed traits: none printed (no separate trait line)
Rules text:
Can only participate in conflicts targeting you.

Flavour text:
Like many great ships its size, a Minbari war cruiser is capable of forming its own jump point. It does not, therefore, require a jump gate to enter hyperspace.

## Illegible regions

- none

## Pool record text (current, quoted)

> {"id": "fleet_colonial_minbari", "set": "premiere", "title": "Colonial Fleet (Minbari)", "type": "FLEET", "subtype": "FLEET_MINBARI", "rarity": "COMMON", "faction": "MINBARI", "cost": 6, "text": "Minbari colonial defense fleet.", "extra": ["military=3", "fleetClass=COLONIAL"]}

## Verdict

CHANGED - the pool's text is a generic paraphrase ("Minbari colonial defense fleet."); the printed card carries a participation restriction, a flavour block, and no "Multiple." trait.

Differences (printed versus pool):

1. text: printed "Can only participate in conflicts targeting you.", pool "Minbari colonial defense fleet.".
2. flavour: printed "Like many great ships its size, a Minbari war cruiser is capable of forming its own jump point. It does not, therefore, require a jump gate to enter hyperspace." - the pool carries no flavour field at all.
3. printed trait: none. Note the printed card does NOT carry "Multiple." (unlike the other Colonial Fleets), so the pool must not be attributed one either.
4. military: printed M6, pool extra "military=3". The printed strength digit reads 6; the pool records 3.
5. rarity: printed FIXED (no rarity banner on the card, consistent with the FIXED Colonial Fleet set), pool records "COMMON". The card shows no rarity marking; the pool's COMMON is not supported by the scan.

Checked and not a difference: title ("Colonial Fleet (Minbari)"), type (FLEET), subtype (FLEET_MINBARI), faction (MINBARI), cost (6), fleetClass (COLONIAL) all agree.

## Proposed corrected record

```json
{
  "id": "fleet_colonial_minbari",
  "set": "premiere",
  "title": "Colonial Fleet (Minbari)",
  "type": "FLEET",
  "subtype": "FLEET_MINBARI",
  "rarity": "FIXED",
  "faction": "MINBARI",
  "cost": 6,
  "military": 6,
  "fleetClass": "COLONIAL",
  "text": "Can only participate in conflicts targeting you.",
  "flavour": "Like many great ships its size, a Minbari war cruiser is capable of forming its own jump point. It does not, therefore, require a jump gate to enter hyperspace."
}
```