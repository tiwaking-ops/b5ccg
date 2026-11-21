---
document:
  title: "Printed text of fleet_utility_narn read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-agent-01", version: "z-ai/glm-5.3-flash-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Narn).jpg.gif"
  pool_record: {id: "fleet_utility_narn", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Utility Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the 305x441 scan; the text box was re-read from two horizontal crop strips upscaled ~4x (LANCZOS) with a contrast pass, and flavour line 3 re-read twice more at word and line magnification (see Illegible regions). The military disc was read from a false-colour pixel map (1 px = 1 cell, red-channel keyed) because the plain render's specular highlight sits on the digit; digit rendering was calibrated against other discs read in the same session, which is method, not a carried-over transcription.

Title: Utility Fleet
Type line: Narn Fleet
Printed numbers: cost 4 (red disc, bottom-right); military 3 (red disc, left edge). No other digits outside those two discs.
Printed traits: Multiple.
Rules text:
None - the text box holds a horizontal divider with the flavour paragraph below it; the card prints no rules text.

Flavour text:
The Narn military is usually wise enough not to concentrate its entire fleet at one location, where all its ships could be destroyed. But if attrited to the point where desperation is an option, they may take the risk.

## Illegible regions

- flavour line 3, the word after "But if": MARGINAL. At ~8x magnification the glyphs render as "attnited" - an a-t-t-?-i-t-e-d string in which the fourth letter is fused. Candidates: "attrited" (r+i fuse into an n-like shape at this resolution; a real word; fits the sentence - worn down to the point where desperation is an option, they may take the risk); "attended" and "attained" (both fail the visible glyph string and the sentence). ADOPTED: "attrited". The verdict below does not depend on this word: the card prints no rules text and the pool text differs regardless of which candidate is correct.

## Pool record text (current, quoted)

> text: Narn transport and support vessels.
> structured: military=1; fleetClass=UTILITY

(Deluxe duplicate `de_fleet_utility_narn` carries the same text, military and cost.)

## Verdict

CHANGED - the printed military differs from the pool's, the pool text paraphrases a card that prints no rules text, and the printed trait is absent from the pool.

Differences (printed versus pool):

1. military: printed 3, pool 1.
2. text: printed card carries no rules text (its text box is divider + flavour only, quoted above); pool "Narn transport and support vessels." DIFFERS - the pool text is a paraphrase with no printed counterpart.
3. traits: printed "Multiple.", pool has no traits field. DIFFERS.

Checked and not a difference: cost (printed 4, pool 4); title (printed "Utility Fleet"; pool "Utility Fleet (Narn)" - the parenthetical is a pool-side disambiguator for the two same-titled Utility Fleet cards and is not printed); type (printed "Narn Fleet" banner, pool type=FLEET / faction NARN - consistent); fleetClass UTILITY is consistent with a utility fleet card (no printed counter-glyph to check it against).

## Proposed corrected record

```json
{
  "id": "fleet_utility_narn",
  "title": "Utility Fleet",
  "type": "FLEET",
  "cost": 4,
  "text": "",
  "traits": ["Multiple"],
  "military": 3,
  "fleetClass": "UTILITY"
}
```

`text` is empty because the card prints no rules text; the flavour paragraph is quoted above and is not a rules field.
