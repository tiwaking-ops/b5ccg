---
document:
  title: "Printed text of char_centauri_telepath read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Centauri Telepath.jpg.gif"
  pool_record: {id: "char_centauri_telepath", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Found stat-glyph discs mis-read as leading digit 0s in the original printed-numbers line and a stale pool quote; text transcription verified verbatim-identical. Documented in the appended rescan section. Original transcription preserved verbatim."}
---

# Centauri Telepath

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Centauri Telepath
Type line: Centauri Character
Printed numbers: 01, 05, 7
Printed traits: Centauri Character

Rules text:
Rotate Centauri Telepath to look at 3 random cards from one player's hand. You may place one of these cards on top of his deck.

Flavour text:
Unlike the commercial branch of the Psi Corps, telepaths are routinely used by Centauri political figures to obtain information without the consent of the person being scanned.

## Illegible regions

- none

## Pool record text (current, quoted)

> Centauri Telepath may participate in Psi conflicts as a supporting character.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Rotate Centauri Telepath to look at 3 random cards from one player's hand. You may place one of these cards on top of his deck.", pool "Centauri Telepath may participate in Psi conflicts as a supporting character.".

Checked and not a difference: title (Centauri Telepath) agrees; type (Centauri Character) agrees.

## Proposed corrected record

```json
{"id":"char_centauri_telepath","type":"CENTAURI_CHARACTER","text":"Rotate Centauri Telepath to look at 3 random cards from one player's hand. You may place one of these cards on top of his deck."}
```

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode; digits transcribed before find-card-scan.ps1 was run in
default mode, then re-verified from the crops after the pool lookup — same values both passes).
Method: native full-card read; crops under `.agent/CARD-TEXT/.work-b53/crops/` —
`char_centauri_telepath-full2x.png` (whole card, 2x bicubic),
`char_centauri_telepath-left6x.png` (left strip x0-90 y30-260, 6x bicubic),
`char_centauri_telepath-left12x.png` (same region, 12x bicubic),
`char_centauri_telepath-left12nn.png` (same region, 12x nearest-neighbour, independent render),
`char_centauri_telepath-corner8x.png` (cost orb). Source 21,530 bytes, 305x439, JPEG bytes
despite the `.jpg.gif` name; no duplicate listed by find-card-scan.ps1 for this title.

Badge-count line: TWO printed chips on the left edge, plus the cost orb.

Occupancy map: two capsule chips on the left edge — blue at upper-middle height, purple below
it; no green above the blue chip, no orange anywhere on the strip; right edge carries the cost
orb only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| blue chip (Intrigue slot) | DIGIT 1 | native, full2x, left12x and left12nn all read 1; confusables 1/7 tested — the plain vertical stroke matches 1 |
| blue chip's disc glyph | UNRESOLVED as a letterform | the round disc left of the chip is not a digit; letterform is a blob at 12x in both renders; colour family blue = Intrigue by the corroborated colour convention |
| purple chip (Psi slot) | DIGIT 5 | native, full2x, left12x and left12nn all read 5; confusables 5/3/8 tested — the flat top bar with the open lower bowl matches 5, not 3 (3 has no flat top) or 8 |
| purple chip's disc glyph | UNRESOLVED as a letterform | round disc left of the chip; letterform is a blob at 12x in both renders; colour family purple = Psi by the corroborated colour convention |
| green chip (Diplomacy) | PROVEN-ABSENT | no green capsule anywhere in the left strip at 12x (maximum scale tried) |
| leadership chip (orange) | PROVEN-ABSENT | no orange capsule in the left strip at 12x |
| cost orb | DIGIT 7 | native, full2x and corner8x agree; the glyph reads 7 plainly at 8x |

Verbatim rules text (above the divider):
"Rotate Centauri Telepath to look at 3 random cards from one player's hand. You may place one
of these cards on top of his deck."

Verbatim flavour text (below the divider):
"Unlike the commercial branch of the Psi Corps, telepaths are routinely used by Centauri
political figures to obtain information without the consent of the person being scanned."

Pool quarantine diff (current pool, read AFTER transcription):

1. diplomacy: PROVEN-ABSENT vs pool diplomacy=1 — differs.
2. intrigue (blue chip): printed DIGIT 1 vs pool intrigue=2 — differs.
3. psi (purple chip): printed DIGIT 5 vs pool psi=3 — differs.
4. leadership: PROVEN-ABSENT vs pool leadership=1 — differs.
5. cost: printed 7 vs pool cost=7 — agrees, independently established by native, full2x and
   corner8x.
6. text: printed rules text agrees with the current pool text VERBATIM; the flavour block and
   the printed stat distribution are not represented in the pool record.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent pass):

1. Original "Printed numbers: 01, 05, 7" — the rescan reads chip digits 1 and 5 and cost 7. The
   "0"s are the stat-glyph discs, not digits; no zero is printed in either chip.
2. Original's quoted pool ("Centauri Telepath may participate in Psi conflicts as a supporting
   character.") was the pool state on 2026-10-23; the pool record has since been populated and
   its text now matches the printed rules text verbatim (values quoted in the diff above).
3. Original's rules/flavour split and both text blocks verified verbatim-identical by this
   pass — no corrigendum on those fields.

Rescan mapping note: find-card-scan.ps1 (2026-10-30) maps this scan's title to
`de_char_centauri_telepath` (DELUXE) as well; the premiere pool record
`char_centauri_telepath` quoted above remains the comparison target for B5-0171 scope b53.

Rescan verdict on the original record: SUBSTANTIVELY WRONG ONLY on the printed-numbers field
(the stat-glyph discs read as digit 0s) and on the stale pool quote; its text transcription is
verbatim-identical to this pass. Note the printed stat distribution (intrigue 1, psi 5, no
diplomacy or leadership) differs from the pool's structured stats (diplomacy=1, intrigue=2,
psi=3, leadership=1) on every stat slot; per the v2 protocol the printed card is the evidence
and the pool diff above records the conflict without resolving it.
