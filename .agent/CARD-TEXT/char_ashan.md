---
document:
  title: "Printed text of char_ashan read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Ashan.jpg.gif"
  pool_record: {id: "char_ashan", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Found a double-counted cost digit in the original printed-numbers line and a rules/flavour mis-split; documented in the appended rescan section. Original transcription preserved verbatim."}
---

# Ashan

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Ashan
Type line: Minbari Character
Printed numbers: 1, 1, 4, 4
Printed traits: Minbari Character

Rules text:
Religious Caste.
Ashan is a member of the Third Fane of Chudomo. Under orders from his sect, he will lie about Captain Sheridan to gain revenge against the hated "Starkiller".

Flavour text:
None.

## Illegible regions

- none

## Pool record text (current, quoted)

> Minbari character. Supporting role only.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Religious Caste. Ashan is a member of the Third Fane of Chudomo. Under orders from his sect, he will lie about Captain Sheridan to gain revenge against the hated "Starkiller".", pool "Minbari character. Supporting role only.".

Checked and not a difference: title (Ashan) agrees; type (Minbari Character) agrees.

## Proposed corrected record

```json
{"id":"char_ashan","type":"MINBARI_CHARACTER","text":"Religious Caste. Ashan is a member of the Third Fane of Chudomo. Under orders from his sect, he will lie about Captain Sheridan to gain revenge against the hated "Starkiller"."}
```

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode). Method: native full-card read; crops under
`.agent/CARD-TEXT/.work-b53/crops/` — `char_ashan-full2x.png` (whole card, 2x bicubic),
`char_ashan-left12x.png` (left strip x0-90 y30-260, 12x bicubic),
`char_ashan-left12nn.png` (same region, 12x nearest-neighbour, independent render).
Source 19,959 bytes, 305x441, JPEG bytes despite the `.jpg.gif` name; a byte-identical duplicate
exists at `sorted\char_ashan.gif` and was not read separately.

Badge-count line: TWO printed badges on the left edge (upper-middle), plus the cost orb.

Occupancy map: two capsule chips stacked on the left edge above mid-height — top chip green,
lower chip blue; nothing below them on the strip; right edge carries the cost orb only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| green chip (top) | DIGIT 1 | native, full2x, left12x (bicubic) and left12nn (nearest) all read 1; confusables 1/7 tested — the narrow vertical glyph with no descender flag matches 1 |
| blue chip (lower) | DIGIT 1 | native, full2x, left12x and left12nn all read 1 |
| green chip's disc glyph | DIGIT-ADJACENT letter D, UNRESOLVED as a letterform | the round disc glyph is not a digit; it faces as a "D" at full2x but the 12x crops do not sharpen the letterform (letters are not in the named confusable set; recorded as observed) |
| blue chip's disc glyph | UNRESOLVED as a letterform | reads round — "D" or "I" cannot be separated at any scale tried; not a digit; recorded as observed. Colour family blue, matching the convention other v2 records corroborate (green=Diplomacy top, blue=Intrigue upper-middle) |
| psi chip (purple) | PROVEN-ABSENT | no purple capsule in the left strip at 12x (maximum scale tried) |
| leadership chip (orange) | PROVEN-ABSENT | no orange capsule in the left strip at 12x |
| cost orb | DIGIT 4 | native and full2x agree; confusable 4/1 ruled out by the open-top glyph at full2x |

Verbatim printed qualifier line: "Religious Caste." (printed as the large centred line; no
"Multiple." word appears anywhere on the card).

Verbatim flavour text (the card's paragraph block below the divider; the original record lists
this as rules text and "None" as flavour):
"Ashan is a member of the Third Fane of Chudomo. Under orders from his sect, he will lie about
Captain Sheridan to gain revenge against the hated 'Starkiller'."
(The card prints the name in double quotes: "Starkiller" with straight quotes.)

Pool quarantine diff (current pool, read AFTER transcription):

1. green chip (diplomacy slot): printed DIGIT 1 vs pool diplomacy=2 — differs.
2. blue chip (intrigue slot): printed DIGIT 1 vs pool intrigue=2 — differs.
3. psi: PROVEN-ABSENT vs pool psi=1 — differs (the pool asserts a stat the card does not print).
4. leadership: PROVEN-ABSENT vs pool leadership=1 — differs.
5. cost: printed 4 vs pool cost=4 — agrees, independently established by native and full2x.
6. trait line: printed "Religious Caste." only vs pool text opening "Religious Caste. Multiple." —
   the "Multiple." qualifier is not printed on this scan.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent different-family pass):

1. Original "Printed numbers: 1, 1, 4, 4" — the rescan reads two chip digits (1, 1) and ONE
   printed 4 (the cost orb). No second 4 appears at any scale tried.
2. Original lists the Ashan paragraph as rules text and flavour as "None."; the card prints a
   divider line between "Religious Caste." and the paragraph, and the paragraph is the flavour
   block. "Religious Caste." is the printed qualifier line, not the rules text body.
3. Original's quoted pool ("Minbari character. Supporting role only.") was the pool state on
   2026-10-23; the pool record has since been populated (values quoted in the diff above).

No canon correction was applied; "Chudomo" and "Starkiller" are transcribed as printed.

Rescan verdict on the original record: SUBSTANTIVELY WRONG on the printed-numbers field (a cost
digit double-counted) and on the rules/flavour split; its text transcription of the paragraph
itself is verbatim-identical to this pass.
