---
document:
  title: "Printed text of char_centauri_captain read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Centauri Captain.jpg.gif"
  pool_record: {id: "char_centauri_captain", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Found a mis-read chip digit, a dropped letter in the flavour transcription ('buff' vs printed 'bluff'), a printed punctuation mark not present on the card (period after 'years'), and a stale pool quote. Documented in the appended rescan section. Original transcription preserved verbatim."}
---

# Centauri Captain

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Centauri Captain
Type line: Centauri Character
Printed numbers: 02, 3
Printed traits: Centauri Character

Rules text:
Multiple.

Flavour text:
Centauri war cruiser captains are typically well-seasoned, thanks to the many Centauri campaigns over the years. Some are quick on the trigger, while others may back down if their buff is called.

## Illegible regions

- none

## Pool record text (current, quoted)

> Generic Centauri captain. +1 Military to one Centauri fleet while in Inner Circle.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Multiple.", pool "Generic Centauri captain. +1 Military to one Centauri fleet while in Inner Circle.".

Checked and not a difference: title (Centauri Captain) agrees; type (Centauri Character) agrees.

## Proposed corrected record

```json
{"id":"char_centauri_captain","type":"CENTAURI_CHARACTER","text":"Multiple."}
```

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode). Method: native full-card read; crops under
`.agent/CARD-TEXT/.work-b53/crops/` — `char_centauri_captain-full2x.png` (whole card, 2x
bicubic), `char_centauri_captain-left12x.png` (left strip x0-90 y30-260, 12x bicubic),
`char_centauri_captain-left12nn.png` (same region, 12x nearest-neighbour, independent render),
`char_centauri_captain-chip12x.png` (chip zoom, 11x bicubic), `char_centauri_captain-text6x.png`
(flavour block, 6x), `char_centauri_captain-line2tail7x.png`, `char_centauri_captain-line3tail8x.png`
and `char_centauri_captain-bluff10x.png` (punctuation and word zooms), `char_centauri_captain-corner8x.png`
(cost orb). Source 24,363 bytes, 305x439, JPEG bytes despite the `.jpg.gif` name; no duplicate
listed by find-card-scan.ps1 for this title.

Badge-count line: ONE printed badge on the left edge (middle height — lower than the top-slot
chips seen on most other cards in this batch), plus the cost orb.

Occupancy map: one capsule chip on the left edge at mid height — orange; nothing below it on
the strip; right edge carries the cost orb only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| orange chip (mid strip, only chip) | DIGIT 2 | native, full2x, left12x, left12nn and the dedicated 11x chip zoom all read 2; the style-set number glyphs match the 2 seen on `char_centauri_aide` |
| orange chip's disc glyph | UNRESOLVED as a letterform | the round disc is not a digit; letterform is a blob at 11x; colour orange = Leadership by the corroborated colour convention |
| green chip (Diplomacy) | PROVEN-ABSENT | no green capsule in the left strip at 12x (maximum scale tried) |
| blue chip (Intrigue) | PROVEN-ABSENT | no blue capsule in the left strip at 12x |
| psi chip (purple) | PROVEN-ABSENT | no purple capsule in the left strip at 12x |
| cost orb | DIGIT 3 | native, full2x and corner8x agree; the glyph reads 3 plainly at 8x |

Verbatim rules text (the large centred qualifier line above the divider): "Multiple."

Verbatim flavour text (below the divider):
"Centauri war cruiser captains are typically well-seasoned, thanks to the many Centauri
campaigns over the years Some are quick on the trigger, while others may back down if their
bluff is called."

Punctuation notes (recorded as printed, not silently repaired):

1. No terminal punctuation resolves after "years" at 7x, 8x or corner8x — while the comma after
   "seasoned" (corner8x "seasoned,"), the comma after "trigger" (`char_centauri_captain-line3tail8x.png`)
   and the period after "called" (corner8x, text6x) all DO resolve in the same scan. The absence
   is real at print level; "years" is transcribed without a trailing period, with a candidate
   period below resolution noted here rather than inserted.
2. "bluff" — the word prints with the narrow ascender between "b" and "ff" ('l' visible at
   `char_centauri_captain-bluff10x.png`).

Pool quarantine diff (current pool, read AFTER transcription):

1. orange chip (leadership slot): printed DIGIT 2 vs pool leadership=3 — differs.
2. diplomacy: PROVEN-ABSENT vs pool diplomacy=1 — differs.
3. intrigue: PROVEN-ABSENT vs pool intrigue=1 — differs.
4. psi: PROVEN-ABSENT vs pool psi=0 — agrees.
5. cost: printed 3 vs pool cost=3 — agrees, independently established by native, full2x and
   corner8x.
6. text: printed "Multiple." agrees with the current pool text VERBATIM; the flavour block and
   the absent-stat line are not represented in the pool record.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent pass):

1. Original "Printed numbers: 02, 3" — the rescan reads chip digit 2 and cost 3. The leading
   "0" is the stat-glyph disc, not a digit; no zero is printed in the chip.
2. Original transcribes "their buff is called"; the card prints "their bluff is called" — the
   print shows the 'l' ascender at bluff10x.
3. Original transcribes "over the years. Some"; no period is printed there (see punctuation
   note 1) — the original inserted a punctuation mark the card does not show.
4. Original's quoted pool ("Generic Centauri captain. +1 Military to one Centauri fleet while
   in Inner Circle.") was the pool state on 2026-10-23; the pool record has since been populated
   (values quoted in the diff above).

Rescan mapping note: find-card-scan.ps1 (2026-10-30) maps this scan's title to
`de_char_centauri_captain` (DELUXE) as well; the premiere pool record `char_centauri_captain`
quoted above remains the comparison target for B5-0171 scope b53.

Rescan verdict on the original record: SUBSTANTIVELY WRONG on the printed-numbers field (the
stat-glyph disc read as a digit 0), on "buff"/"bluff", on the inserted period, and on the stale
pool quote; its rules/flavour split and "Multiple." line are verbatim-identical to this pass.
