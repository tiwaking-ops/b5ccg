---
document:
  title: "Printed text of fleet_vree_saucers read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-agent-01", version: "z-ai/glm-5.3-flash-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Vree Saucers.jpg.gif"
  pool_record: {id: "fleet_vree_saucers", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Vree Saucers

## Printed text (transcribed verbatim)

Reading method: native image read of the 305x441 scan; the text box was re-read from two horizontal crop strips upscaled ~4x (LANCZOS) with a contrast pass. The military disc was read from a false-colour pixel map (1 px = 1 cell, red-channel keyed) because the plain render's specular highlight sits on the digit; digit rendering was calibrated against other discs read in the same session, which is method, not a carried-over transcription.

Title: Vree Saucers
Type line: Non-Aligned Fleet
Printed numbers: cost 5 (red disc, bottom-right); military 3 (red disc, left edge); the digit 1 inside the rules text ("1 point of damage"). No other digits outside those regions.
Printed traits: none - no trait line is printed between the banner and the rules text.
Rules text:
Any player may sponsor this fleet at double normal influence cost. While ready, any fleet that attacks one of your fleets suffers 1 point of damage after the attack is resolved.

Flavour text:
The Non-Aligned Worlds, while too small to pose a serious threat individually, may have to be taken seriously if they combine forces.

## Illegible regions

- none. All print legible at the magnifications used.

## Pool record text (current, quoted)

> text: Vree warships. May be played by any faction. Rotate: add 2 to your Intrigue conflict total instead of Military.
> structured: military=3; fleetClass=VREE

(Deluxe duplicate `de_fleet_vree_saucers` carries the same text, military and cost.)

## Verdict

CHANGED - the printed text and the pool text are different behaviours: the printed card grants a double-cost sponsorship and post-attack damage, while the pool carries a Rotate Intrigue bonus that is nowhere on the card.

Differences (printed versus pool):

1. text: printed "Any player may sponsor this fleet at double normal influence cost. While ready, any fleet that attacks one of your fleets suffers 1 point of damage after the attack is resolved.", pool "Vree warships. May be played by any faction. Rotate: add 2 to your Intrigue conflict total instead of Military." DIFFERS. The pool's Rotate power is not printed anywhere on the card; the printed behaviours (double influence cost to sponsor; 1 damage after attack) are absent from the pool. The pool's structured fields carry no Intrigue bonus field, so the false behaviour lives only in the text.

Checked and not a difference: military (printed 3, pool 3); cost (printed 5, pool 5); title (printed "Vree Saucers", pool "Vree Saucers"); type (printed "Non-Aligned Fleet" banner, pool type=FLEET / faction NON_ALIGNED - consistent); traits (printed none, pool none - the pool has no traits field and the card prints no trait, so nothing is missing).

## Proposed corrected record

```json
{
  "id": "fleet_vree_saucers",
  "title": "Vree Saucers",
  "type": "FLEET",
  "cost": 5,
  "text": "Any player may sponsor this fleet at double normal influence cost. While ready, any fleet that attacks one of your fleets suffers 1 point of damage after the attack is resolved.",
  "military": 3,
  "fleetClass": "VREE"
}
```
