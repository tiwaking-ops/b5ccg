---
document:
  title: "Printed text of fleet_expeditionary_centauri read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-dots-3-note-preview-free-01", version: "dots-3-note-preview-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Expeditionary Fleet (Centauri).jpg.gif"
  pool_record: {id: "fleet_expeditionary_centauri", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-25"
---

# Expeditionary Fleet (Centauri)

## Printed text (transcribed verbatim)

Reading method: native image read of the resolved scan at 1x (per .agent/VISION.md vision test, PASS). No cropping or upscaling needed; all type lines and the rules box were legible at native resolution.

Title: Expeditionary Fleet
Type line: Centauri Fleet
Printed numbers: M5 (military strength, left of art), 7 (cost, bottom right)
Printed traits: none printed (no separate trait line)
Rules text:
If you have tension toward another race at 5, you may rotate this fleet to attack any fleet from that race. Fleets from that race may attack this fleet in return.

Flavour text:
If not restrained by the peaceful Emperor Turhan, the Centauri fleet can be a powerful instrument of war. Many leaders in the Centauri government lust for a return to the expansionist days of old.

## Illegible regions

- none

## Pool record text (current, quoted)

> {"id": "fleet_expeditionary_centauri", "set": "premiere", "title": "Expeditionary Fleet (Centauri)", "type": "FLEET", "subtype": "FLEET_CENTAURI", "rarity": "FIXED", "faction": "CENTAURI", "cost": 7, "text": "Centauri expeditionary force.", "extra": ["military=4", "fleetClass=EXPEDITIONARY"]}

## Verdict

CHANGED - the pool's text is a generic paraphrase ("Centauri expeditionary force."); the printed card carries real activation rules and a flavour block.

Differences (printed versus pool):

1. text: printed "If you have tension toward another race at 5, you may rotate this fleet to attack any fleet from that race. Fleets from that race may attack this fleet in return.", pool "Centauri expeditionary force.".
2. flavour: printed "If not restrained by the peaceful Emperor Turhan, the Centauri fleet can be a powerful instrument of war. Many leaders in the Centauri government lust for a return to the expansionist days of old." - the pool carries no flavour field at all.
3. printed trait: none. Note the printed card does NOT carry "Multiple." (unlike the Colonial and Deep Space Fleets), so the pool must not be attributed one either.
4. military: printed M5, pool extra "military=4". The printed strength digit reads 5; the pool records 4.

Checked and not a difference: title ("Expeditionary Fleet (Centauri)"), type (FLEET), subtype (FLEET_CENTAURI), rarity (FIXED), faction (CENTAURI), cost (7), fleetClass (EXPEDITIONARY) all agree.

## Proposed corrected record

```json
{
  "id": "fleet_expeditionary_centauri",
  "set": "premiere",
  "title": "Expeditionary Fleet (Centauri)",
  "type": "FLEET",
  "subtype": "FLEET_CENTAURI",
  "rarity": "FIXED",
  "faction": "CENTAURI",
  "cost": 7,
  "military": 5,
  "fleetClass": "EXPEDITIONARY",
  "text": "If you have tension toward another race at 5, you may rotate this fleet to attack any fleet from that race. Fleets from that race may attack this fleet in return.",
  "flavour": "If not restrained by the peaceful Emperor Turhan, the Centauri fleet can be a powerful instrument of war. Many leaders in the Centauri government lust for a return to the expansionist days of old."
}
```