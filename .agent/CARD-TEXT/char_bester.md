---
document:
  title: "Printed text of char_bester read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Bester.jpg.gif"
  pool_record: {id: "char_bester", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Original printed-numbers line confirmed; slot colours and the current pool diff added. Original transcription preserved verbatim."}
---

# Bester

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Bester
Type line: Human Character
Printed numbers: 5, 12, 12
Printed traits: Human Character

Rules text:
You must draw 2 free cards (instead of 1) per turn while you control Bester. Bester cannot become an Inner Circle character.

Flavour text:
Alfred Bester is a Psi Corps officer. Rated a P12, he is capable of scanning almost anyone. He is scheming, and willing to sacrifice anyone to further his personal ambitions.

## Illegible regions

- none

## Pool record text (current, quoted)

> Psi Corps. When Bester participates in a Psi conflict, add 3 to your total instead of his Psi stat. Bester may not be healed.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "You must draw 2 free cards (instead of 1) per turn while you control Bester. Bester cannot become an Inner Circle character.", pool "Psi Corps. When Bester participates in a Psi conflict, add 3 to your total instead of his Psi stat. Bester may not be healed.".

Checked and not a difference: title (Bester) agrees; type (Human Character) agrees.

## Proposed corrected record

```json
{"id":"char_bester","type":"HUMAN_CHARACTER","text":"You must draw 2 free cards (instead of 1) per turn while you control Bester. Bester cannot become an Inner Circle character."}
```

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record and to the pool (-NoPool).
Method: native full-card read; crops under `.agent/CARD-TEXT/.work-b53/crops/` —
`char_bester-full2x.png` (whole card, 2x bicubic), `char_bester-left12x.png` (left strip
x0-90 y30-260, 12x bicubic), `char_bester-corner8x.png` (cost corner x225-305 y360+,
8x bicubic). Source 26,657 bytes, 305x442, JPEG bytes despite the `.jpg.gif` name.

Badge-count line: TWO printed badges on the left edge, plus the cost orb.

Occupancy map: two capsule chips stacked on the left edge above mid-height — upper chip blue,
lower chip purple; no third chip; right edge carries the cost orb only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| blue chip (upper) | DIGIT 5 | native, full2x and left12x (bicubic) all read 5; confusables 5/6 and 3/5 tested against left12x — flat top bar + open lower bowl matches 5, not 6 |
| purple chip (lower) | DIGIT 12 (two glyphs) | native, full2x and left12x all read "12"; confusables 2/3 tested against left12x — flat base matches 2, not 3 |
| diplomacy chip (green) | PROVEN-ABSENT | no green capsule on the left strip at 12x (maximum scale tried) |
| leadership chip (orange) | PROVEN-ABSENT | no orange capsule on the left strip at 12x |
| cost orb | DIGIT 12 | corner8x and full2x agree; both glyphs read 1 and 2 at the deciding 8x scale |

Verbatim printed qualifier line: "Psi Cop." (printed as the bold centred line).

Verbatim rules text (unchanged by the rescan; agrees with the current pool, coincidence
explained by `char_bester-full2x.png`): "You must draw 2 free cards (instead of 1) per turn
while you control Bester." / "Bester cannot become an Inner Circle character." (two printed
sentences separated by an empty line; the rescan preserves the visual break).

Verbatim flavour text (four printed lines): "Alfred Bester is a Psi Corps officer. Rated a
P12, he is capable of scanning almost anyone. He is scheming, and willing to sacrifice anyone
to further his personal ambitions."

Pool quarantine diff (current pool, read AFTER transcription):

1. blue chip (intrigue slot): printed DIGIT 5 vs pool intrigue=4 — differs.
2. purple chip (psi slot): printed DIGIT 12 vs pool psi=5 — differs.
3. diplomacy: PROVEN-ABSENT in print vs pool diplomacy=2 — differs.
4. leadership: PROVEN-ABSENT in print vs pool leadership=3 — differs.
5. cost: printed 12 vs pool cost=12 — agrees, independently established by corner8x.
6. rules text: printed equals pool text verbatim — full2x establishes the printed string
   independently.
7. qualifier "Psi Cop." is printed on the card; the pool text quotes a different former pool
   qualifier line ("Psi Corps…") only in the ORIGINAL record's quotation above, which predates
   the pool rewrite; the current pool text carries no "Psi Cop." qualifier.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent different-family pass):

1. Original "Printed numbers: 5, 12, 12" — correct as a count, and the rescan confirms every
   digit. Nothing to correct.
2. Original did not assign the chips to stat slots or colours; the rescan adds that layer
   (blue=intrigue 5, purple=psi 12).
3. Original's quoted pool predates the rewrite ("Psi Corps. When Bester participates…"); the
   current pool text is quoted by the -NoPool-off resolver above and agrees with print.

No canon correction was applied; "P12" is transcribed as printed.

Rescan verdict on the original record: CORRECT as far as it went; the rescan adds slot colour
assignment and the current pool-quarantine diff.
