---
document:
  title: "Printed text of char_cynthia_torqueman read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Cynthia Torqueman.jpg.gif"
  pool_record: {id: "char_cynthia_torqueman", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Found the printed bold qualifier line 'Media character.' missing from the original rules transcription and a stale pool quote; digits and flavour verified. Documented in the appended rescan section. Original transcription preserved verbatim."}
---

# Cynthia Torqueman

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Cynthia Torqueman
Type line: Neutral Character
Printed numbers: 1, 5
Printed traits: Neutral Character

Rules text:
Rotate Cynthia Torqueman to support or oppose any number of conflicts at the same time. You decide whether she supports or opposes each conflict.

Flavour text:
"From its highly publicized debut three years ago, recent polls indicate a growing dissatisfaction with the time, money, and effort consumed by this space-borne community."
—Cynthia Torqueman, "36 Hours on Babylon 5".

## Illegible regions

- none

## Pool record text (current, quoted)

> ISN reporter. While in Inner Circle, once per round you may force one opponent to reveal the top card of their draw pile.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Rotate Cynthia Torqueman to support or oppose any number of conflicts at the same time. You decide whether she supports or opposes each conflict.", pool "ISN reporter. While in Inner Circle, once per round you may force one opponent to reveal the top card of their draw pile.".

Checked and not a difference: title (Cynthia Torqueman) agrees; type (Neutral Character) agrees.

## Proposed corrected record

```json
{"id":"char_cynthia_torqueman","type":"NEUTRAL_CHARACTER","text":"Rotate Cynthia Torqueman to support or oppose any number of conflicts at the same time. You decide whether she supports or opposes each conflict."}
```

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode; digits transcribed before find-card-scan.ps1 was run in
default mode, then re-verified from the crops after the pool lookup — same values both passes).
Method: native full-card read; crops under `.agent/CARD-TEXT/.work-b53/crops/` —
`char_cynthia_torqueman-full2x.png` (whole card, 2x bicubic),
`char_cynthia_torqueman-left6x.png` (left strip x0-90 y30-260, 6x bicubic),
`char_cynthia_torqueman-left12x.png` (same region, 12x bicubic),
`char_cynthia_torqueman-left12nn.png` (same region, 12x nearest-neighbour, independent render;
file read but payload exceeded the inline limit, so the 6x render carried the confirmation),
`char_cynthia_torqueman-corner8x.png` (cost orb). Source 30,199 bytes, 305x445, JPEG bytes
despite the `.jpg.gif` name; no duplicate listed by find-card-scan.ps1 for this title.

Badge-count line: ONE printed chip on the left edge, plus the cost orb.

Occupancy map: one capsule chip on the left edge at top height — green; nothing below it on
the strip; right edge carries the cost orb only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| green chip (top, only chip) | DIGIT 1 | native, full2x and left6x all read a single vertical stroke; left12x shows the same stroke slightly warp-rendered but consistent with 1; confusables 0/7 tested and excluded (no base bar, no top flag) |
| green chip's disc glyph | UNRESOLVED as a letterform | the round disc left of the chip is not a digit; letterform is a blob at 12x; colour family green = Diplomacy by the corroborated colour convention |
| blue chip (Intrigue) | PROVEN-ABSENT | no blue capsule in the left strip at 12x (maximum scale tried) |
| psi chip (purple) | PROVEN-ABSENT | no purple capsule in the left strip at 12x |
| leadership chip (orange) | PROVEN-ABSENT | no orange capsule in the left strip at 12x |
| cost orb | DIGIT 5 | native, full2x and corner8x agree; the glyph reads 5 plainly at 8x |

Verbatim rules text (the bold qualifier line above the rotate text, then the rotate text):
"Media character."
"Rotate Cynthia Torqueman to support or oppose any number of conflicts at the same time. You
decide whether she supports or opposes each conflict."

Verbatim flavour text (below the divider):
""From its highly publicized debut three years ago, recent polls indicate a growing
dissatisfaction with the time, money, and effort consumed by this space-borne community."
—Cynthia Torqueman, "36 Hours on Babylon 5"."

Pool quarantine diff (current pool, read AFTER transcription):

1. green chip (diplomacy slot): printed DIGIT 1 vs pool diplomacy=3 — differs.
2. intrigue: PROVEN-ABSENT vs pool intrigue=3 — differs.
3. psi: PROVEN-ABSENT vs pool psi=0 — agrees.
4. leadership: PROVEN-ABSENT vs pool leadership=1 — differs.
5. cost: printed 5 vs pool cost=5 — agrees, independently established by native, full2x and
   corner8x.
6. text: pool text matches the printed rotate text VERBATIM; the printed bold qualifier line
   "Media character." is not represented in the pool record, nor is the flavour block.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent pass):

1. Original rules text omits the printed bold qualifier line "Media character." printed between
   the type line and the rotate text — the rescan transcribes it as the first line of the rules
   text, matching the print.
2. Original's quoted pool ("ISN reporter. While in Inner Circle, once per round you may force
   one opponent to reveal the top card of their draw pile.") was the pool state on 2026-10-23;
   the pool record has since been populated and its text now matches the printed rotate text
   verbatim (values quoted in the diff above).
3. Original "Printed numbers: 1, 5" — agrees with the rescan (chip digit 1, cost 5); this
   original did not misread the stat-glyph disc as a 0. No corrigendum on that field.
4. Original flavour text block and attribution verified verbatim-identical by this pass — no
   corrigendum on those fields.

Rescan mapping note: find-card-scan.ps1 (2026-10-30) maps this scan's title to
`de_char_cynthia_torqueman` (DELUXE) as well; the premiere pool record
`char_cynthia_torqueman` quoted above remains the comparison target for B5-0171 scope b53.

Rescan verdict on the original record: SUBSTANTIVELY WRONG ONLY on the rules-text field (the
printed "Media character." qualifier line missing) and on the stale pool quote; its digits and
flavour transcription are verbatim-identical to this pass.
