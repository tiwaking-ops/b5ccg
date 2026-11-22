---
document:
  title: "Printed text of fleet_utility_human read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-agent-01", version: "z-ai/glm-5.3-flash-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif"
  pool_record: {id: "fleet_utility_human", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Utility Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the 305x441 scan; the text box was re-read from two horizontal crop strips upscaled ~4x (LANCZOS) with a contrast pass, and the word "Akdor" re-read once more at higher magnification. The military disc was read from a false-colour pixel map (1 px = 1 cell, red-channel keyed) because the plain render's specular highlight sits on the digit; the digit rendering was calibrated against other discs read in the same session, which is method, not a carried-over transcription.

Title: Utility Fleet
Type line: Human Fleet
Printed numbers: cost 5 (red disc, bottom-right); military 4 (red disc, left edge). No other digits outside those two discs.
Printed traits: Multiple.
Rules text:
None - the text box holds a horizontal divider with the flavour paragraph below it; the card prints no rules text.

Flavour text:
The assignments given EarthForce ships go beyond simple protection of political borders. Forces may be sent to support an ally facing internal threats, such as during the civil war on Akdor. It is in Earth's interest to maintain its alliances.

## Illegible regions

- none. The end of flavour line 4 was re-read at high magnification and reads clearly as "the civil war on Akdor."

## Pool record text (current, quoted)

> text: Human transport and support vessels.
> structured: military=1; fleetClass=UTILITY

(Deluxe duplicate `de_fleet_utility_human` carries the same text, military and cost.)

## Verdict

CHANGED - the printed military differs from the pool's, the pool text paraphrases a card that prints no rules text, and the printed trait is absent from the pool.

Differences (printed versus pool):

1. military: printed 4, pool 1.
2. text: printed card carries no rules text (its text box is divider + flavour only, quoted above); pool "Human transport and support vessels." DIFFERS - the pool text is a paraphrase with no printed counterpart.
3. traits: printed "Multiple.", pool has no traits field. DIFFERS.

Checked and not a difference: cost (printed 5, pool 5); title (printed "Utility Fleet"; pool "Utility Fleet (Human)" - the parenthetical is a pool-side disambiguator for the two same-titled Utility Fleet cards and is not printed); type (printed "Human Fleet" banner, pool type=FLEET / faction HUMAN - consistent); fleetClass UTILITY is consistent with a utility fleet card (no printed counter-glyph to check it against).

## Proposed corrected record

```json
{
  "id": "fleet_utility_human",
  "title": "Utility Fleet",
  "type": "FLEET",
  "cost": 5,
  "text": "",
  "traits": ["Multiple"],
  "military": 4,
  "fleetClass": "UTILITY"
}
```

`text` is empty because the card prints no rules text; the flavour paragraph is quoted above and is not a rules field.
