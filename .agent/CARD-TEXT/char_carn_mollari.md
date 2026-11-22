---
document:
  title: "Printed text of char_carn_mollari read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Carn Mollari.jpg.gif"
  pool_record: {id: "char_carn_mollari", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Found a mis-read chip digit in the original printed-numbers line, a rules/flavour mis-split, a mis-transcribed proper noun, and recorded two body-text words as UNRESOLVED; documented in the appended rescan section. Original transcription preserved verbatim."}
---

# Carn Mollari

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Carn Mollari
Type line: Centauri Character
Printed numbers: 01, 4
Printed traits: Centauri Character

Rules text:
Cam Mollari is the nephew of Londo Mollari. Cam wanted to join the Centauri military, but Londo had him assigned to the agricultural colony on Raghesh III.

Flavour text:
None.

## Illegible regions

- none

## Pool record text (current, quoted)

> While Carn Mollari is in your Inner Circle, gain 1 extra Influence when you win a Diplomacy conflict.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Cam Mollari is the nephew of Londo Mollari. Cam wanted to join the Centauri military, but Londo had him assigned to the agricultural colony on Raghesh III.", pool "While Carn Mollari is in your Inner Circle, gain 1 extra Influence when you win a Diplomacy conflict.".

Checked and not a difference: title (Carn Mollari) agrees; type (Centauri Character) agrees.

## Proposed corrected record

```json
{"id":"char_carn_mollari","type":"CENTAURI_CHARACTER","text":"Cam Mollari is the nephew of Londo Mollari. Cam wanted to join the Centauri military, but Londo had him assigned to the agricultural colony on Raghesh III."}
```

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode). Method: native full-card read; crops under
`.agent/CARD-TEXT/.work-b53/crops/` — `char_carn_mollari-full2x.png` (whole card, 2x bicubic),
`char_carn_mollari-left12x.png` (left strip x0-90 y30-260, 12x bicubic),
`char_carn_mollari-left12nn.png` (same region, 12x nearest-neighbour, independent render),
plus session text crops `char_carn_mollari-text6x.png` (flavour block, 6x),
`char_carn_mollari-line10x.png` and `char_carn_mollari-line28x.png` (flavour line re-reads),
`char_carn_mollari-word12x.png` / `-word12e.png` and `char_carn_mollari-word2-12x.png`
(16x render dropped oversized; 12x kept) — per-letter zooms of the two blurred name instances.
Source 17,760 bytes, 305x439, JPEG bytes despite the `.jpg.gif` name; a byte-identical duplicate
exists at `sorted\char_carn_mollari.gif` and was not read separately.

Badge-count line: TWO printed badges on the left edge (upper), plus the cost orb.

Occupancy map: two capsule chips stacked on the left edge above mid-height — top chip green,
lower chip blue; nothing below them on the strip; right edge carries the cost orb only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| green chip (top) | DIGIT 1 | native, full2x, left12x and left12nn all read 1; the small ring to the digit's left is the stat-glyph disc, not a digit 0 |
| blue chip (lower) | DIGIT 1 | native, full2x, left12x and left12nn all read 1; disc ring likewise not a digit |
| green chip's disc glyph | UNRESOLVED as a letterform | the round disc is not a digit; letterform is a blob at 12x in both renders; colour family green matches the convention other v2 records corroborate (green=Diplomacy top, blue=Intrigue upper-middle) |
| blue chip's disc glyph | UNRESOLVED as a letterform | same letterform problem; colour family blue = Intrigue by the corroborated colour convention |
| psi chip (purple) | PROVEN-ABSENT | no purple capsule in the left strip at 12x (maximum scale tried) |
| leadership chip (orange) | PROVEN-ABSENT | no orange capsule in the left strip at 12x |
| cost orb | DIGIT 4 | native and full2x agree; the glyph reads 4 plainly at full2x |

Verbatim qualifier line: none — this card prints no large centred qualifier line and no
"Multiple." word anywhere.

Verbatim flavour text (the card's paragraph block below the divider; the original record lists
this as rules text and "None" as flavour), with word-level unresolved markers carried as
printed-resolution evidence:

"<Cam/Carn — UNRESOLVED> Mollari is the nephew of Londo Mollari. <Cam/Carn — UNRESOLVED>
wanted to join the Centauri military, but Londo had him assigned to the agricultural colony on
Ragesh III."

Unresolved-word notes (three-value contract does not cover letters; recorded per the
do-not-guess rule):

1. Both name instances (sentence 1's subject, sentence 2's subject) are 5-8-pixel letterforms
   in the print. The letter after "Ca" is a two-arch blob compatible with both "Cam" and
   "Carn" (fused "rn" reproduces the same two-arch appearance as "m") at every scale and render
   tried (6x/10x/12x/16x bicubic, 12x nearest-neighbour, contrast-stretched). UNRESOLVED,
   candidates "Cam" / "Carn"; deciding evidence `char_carn_mollari-word12x.png`,
   `char_carn_mollari-word12e.png`, `char_carn_mollari-word2-12x.png`.
2. The title line, printed in larger type, legibly reads "Carn Mollari" — recorded as printed,
   and NOT applied to the body instances (no canon correction).
3. The flavour surname on line 1 also sits at the threshold (final "ri."/"n." blob); recorded
   best-effort as "Mollari." with this flag rather than silently, deciding evidence
   `char_carn_mollari-tail14x.png`.

Pool quarantine diff (current pool, read AFTER transcription):

1. green chip (diplomacy slot): printed DIGIT 1 vs pool diplomacy=3 — differs.
2. blue chip (intrigue slot): printed DIGIT 1 vs pool intrigue=2 — differs.
3. psi: PROVEN-ABSENT vs pool psi=0 — agrees (pool also asserts no stat).
4. leadership: PROVEN-ABSENT vs pool leadership=2 — differs.
5. cost: printed 4 vs pool cost=4 — agrees, independently established by native and full2x.
6. text: printed "Centauri Character" type line and no "Multiple." word vs pool text
   "Centauri. Multiple." — the "Multiple." qualifier is not printed on this scan. The pool's
   structured stats (3/2/0/2) are asserted in the pool record and are not printed anywhere on
   the card as digits beyond the two chips and cost orb.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent pass):

1. Original "Printed numbers: 01, 4" — the rescan reads chip digits 1 and 1 and cost 4. The
   leading "0" is the stat-glyph disc, not a digit; no zero is printed in either chip.
2. Original lists the paragraph as rules text and flavour as "None."; the card prints a divider
   rule above the paragraph, and the paragraph is the flavour block. This card has no rules text.
3. Original transcribes "Raghesh III"; the card prints "Ragesh III" (no h after "Rage") at
   line28x/line10x — the original added a letter.
4. Original transcribes the two name instances as "Cam". This pass cannot separate "Cam" from
   "Carn" at print resolution, so the original's reading is within the UNRESOLVED candidate set;
   the corrigendum is the certainty, not the spelling.
5. Original's quoted pool ("While Carn Mollari is in your Inner Circle, gain 1 extra Influence
   when you win a Diplomacy conflict.") was the pool state on 2026-10-23; the pool record has
   since been populated (values quoted in the diff above). Note also this original quoted a
   Carn-named pool text into a record whose own body transcription reads "Cam" — an internal
   inconsistency the rescan resolves by quarantine, not by picking a side (see corrigendum 4).

No canon correction was applied; "Ragesh", "Centauri" and the title spelling "Carn Mollari" are
transcribed as printed.

Rescan verdict on the original record: SUBSTANTIVELY WRONG on the printed-numbers field (the
stat-glyph disc read as a digit 0), on the rules/flavour split, and on "Raghesh"; its two "Cam"
readings are uncertain-but-compatible (UNRESOLVED at print resolution); its pool quote was
stale.
