---
document:
  title: "Printed text of fleet_warleaders_fleet read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-agent-01", version: "z-ai/glm-5.3-flash-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Warleaders Fleet.jpg.gif"
  pool_record: {id: "fleet_warleaders_fleet", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
---

# Warleader's Fleet

## Printed text (transcribed verbatim)

Reading method: native image read of the 305x441 scan; the text box was re-read from two horizontal crop strips upscaled ~4x (LANCZOS) with a contrast pass. The military disc was read from a false-colour pixel map (1 px = 1 cell, red-channel keyed) because the plain render's specular highlight sits on the digit: the false-colour map shows two stacked dark loops with a light waist - the digit 8. Digit rendering was calibrated against other discs read in the same session, which is method, not a carried-over transcription.

Title: Warleader's Fleet
Type line: Minbari Fleet
Printed numbers: cost 12 (red disc, bottom-right); military 8 (red disc, left edge); 350 in the flavour text ("350 terawatts"). No other digits outside those regions.
Printed traits: none - no trait line is printed between the banner and the rules text.
Rules text:
None of your Minbari fleets except the Warleader's Fleet or the Grey Council Fleet may participate in any conflict while the Warleader's Fleet is ready.

Flavour text:
A Minbari cruiser is armed with particle beam weapons with a maximum of 350 terawatts. The warship also has a magnetic pulse tractor beam that can be used to pull objects aboard, such as an enemy fighter.

## Illegible regions

- none. All print legible at the magnifications used.

## Pool record text (current, quoted)

> text: Warleader Shakiri's personal command. +2 Military when Warleader Shakiri is in play.
> structured: military=8; fleetClass=WARLEADERS

(Deluxe duplicate `de_fleet_warleaders_fleet` carries the same text with one appended sentence: "(Deluxe text change: bonus is now unconditional +3 Military.)" - an editor's annotation about a printing change, not printed text on either scan.)

## Verdict

CHANGED - the printed text and the pool text are different behaviours: the printed card is a participation restriction, while the pool carries a Warleader Shakiri Military bonus that is nowhere on the card.

Differences (printed versus pool):

1. text: printed "None of your Minbari fleets except the Warleader's Fleet or the Grey Council Fleet may participate in any conflict while the Warleader's Fleet is ready.", pool "Warleader Shakiri's personal command. +2 Military when Warleader Shakiri is in play." DIFFERS. The printed card grants no Military bonus and does not mention Warleader Shakiri; the printed behaviour is a participation restriction on other Minbari fleets. No structured field carries the restriction in the pool.
2. Deluxe annotation: the deluxe pool text's appended "(Deluxe text change: bonus is now unconditional +3 Military.)" has no printed counterpart on either scan (this record's scan is the printing shown above); it is an annotation to be carried as an unverified claim by the rewrite row, if at all.

Checked and not a difference: military (printed 8, pool 8); cost (printed 12, pool 12); title (printed "Warleader's Fleet", pool "Warleader's Fleet"); type (printed "Minbari Fleet" banner, pool type=FLEET / faction MINBARI - consistent); traits (printed none, pool none - the pool has no traits field and the card prints no trait, so nothing is missing).

## Proposed corrected record

```json
{
  "id": "fleet_warleaders_fleet",
  "title": "Warleader's Fleet",
  "type": "FLEET",
  "cost": 12,
  "text": "None of your Minbari fleets except the Warleader's Fleet or the Grey Council Fleet may participate in any conflict while the Warleader's Fleet is ready.",
  "military": 8,
  "fleetClass": "WARLEADERS"
}
```
