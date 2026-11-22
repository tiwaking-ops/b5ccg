---
document:
  title: "Printed text of char_centauri_agent read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Centauri Agent.jpg.gif"
  pool_record: {id: "char_centauri_agent", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Found a mis-read chip digit in the original printed-numbers line and a stale pool quote; text transcription verified verbatim-identical. Documented in the appended rescan section. Original transcription preserved verbatim."}
---

# Centauri Agent

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Centauri Agent
Type line: Centauri Character
Printed numbers: 03, 4
Printed traits: Centauri Character

Rules text:
Multiple.

Flavour text:
For hundreds of years, the Centauri government has been steeped in plots and intrigues. The old ways have returned, with powerful officials scheming against one another.

## Illegible regions

- none

## Pool record text (current, quoted)

> Generic Centauri agent.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Multiple.", pool "Generic Centauri agent.".

Checked and not a difference: title (Centauri Agent) agrees; type (Centauri Character) agrees.

## Proposed corrected record

```json
{"id":"char_centauri_agent","type":"CENTAURI_CHARACTER","text":"Multiple."}
```

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode). Method: native full-card read; crops under
`.agent/CARD-TEXT/.work-b53/crops/` — `char_centauri_agent-full2x.png` (whole card, 2x bicubic),
`char_centauri_agent-left12x.png` (left strip x0-90 y30-260, 12x bicubic),
`char_centauri_agent-left12nn.png` (same region, 12x nearest-neighbour, independent render),
`char_centauri_agent-text6x.png` (flavour block, 6x), `char_centauri_agent-corner8x.png`
(cost orb and line-end punctuation). Source 23,240 bytes, 305x441, JPEG bytes despite the
`.jpg.gif` name; no duplicate listed by find-card-scan.ps1 for this title.

Badge-count line: ONE printed badge on the left edge (upper), plus the cost orb.

Occupancy map: one capsule chip on the left edge at upper height — blue; nothing below it on
the strip; right edge carries the cost orb only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| blue chip (upper, only chip) | DIGIT 3 | native, full2x, left12x and left12nn all read 3; the small ring to the digit's left is the stat-glyph disc, not a digit 0 |
| blue chip's disc glyph | UNRESOLVED as a letterform | the round disc is not a digit; letterform is a blob at 12x in both renders; colour family blue = Intrigue by the corroborated colour convention |
| green chip (Diplomacy) | PROVEN-ABSENT | no green capsule in the left strip at 12x (maximum scale tried) |
| psi chip (purple) | PROVEN-ABSENT | no purple capsule in the left strip at 12x |
| leadership chip (orange) | PROVEN-ABSENT | no orange capsule in the left strip at 12x |
| cost orb | DIGIT 4 | native, full2x and corner8x agree; the glyph reads 4 plainly at 8x |

Verbatim rules text (the large centred qualifier line above the divider): "Multiple."

Verbatim flavour text (below the divider):
"For hundreds of years, the Centauri government has been steeped in plots and intrigues. The
old ways have returned, with powerful officials scheming against one another."
(the period after "intrigues" is visible in print — the line tail reads "es." at corner8x)

Pool quarantine diff (current pool, read AFTER transcription):

1. blue chip (intrigue slot): printed DIGIT 3 vs pool intrigue=2 — differs.
2. diplomacy: PROVEN-ABSENT vs pool diplomacy=1 — differs.
3. psi: PROVEN-ABSENT vs pool psi=0 — agrees.
4. leadership: PROVEN-ABSENT vs pool leadership=1 — differs.
5. cost: printed 4 vs pool cost=4 — agrees, independently established by native, full2x and
   corner8x.
6. text: printed "Multiple." agrees with the current pool text VERBATIM; the flavour block and
   the single-chip stat line are not represented in the pool record.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent pass):

1. Original "Printed numbers: 03, 4" — the rescan reads chip digit 3 and cost 4. The leading
   "0" is the stat-glyph disc, not a digit; no zero is printed in the chip.
2. Original's quoted pool ("Generic Centauri agent.") was the pool state on 2026-10-23; the
   pool record has since been populated and its text now matches the printed rules text
   verbatim (values quoted in the diff above).
3. Original's rules/flavour split, "Multiple." rules line and flavour paragraph verified
   verbatim-identical by this pass — no corrigendum on those fields.

Rescan mapping note: find-card-scan.ps1 (2026-10-30) maps this scan's title to
`de_char_centauri_agent` (DELUXE) as well; the premiere pool record `char_centauri_agent`
quoted above remains the comparison target for B5-0171 scope b53.

Rescan verdict on the original record: SUBSTANTIVELY WRONG ONLY on the printed-numbers field
(the stat-glyph disc read as a digit 0) and on the stale pool quote; its text transcription is
verbatim-identical to this pass.
