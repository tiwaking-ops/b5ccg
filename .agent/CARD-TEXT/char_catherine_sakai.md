---
document:
  title: "Printed text of char_catherine_sakai read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Catherine Sakai.jpg.gif"
  pool_record: {id: "char_catherine_sakai", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-23"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Found a mis-read chip digit in the original printed-numbers line and a stale pool quote; the original rules/flavour split and text transcription verified verbatim-identical. Documented in the appended rescan section. Original transcription preserved verbatim."}
---

# Catherine Sakai

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan.

Title: Catherine Sakai
Type line: Neutral Character
Printed numbers: 01, 5
Printed traits: Neutral Character

Rules text:
Rotate Catherine Sakai and apply 5 influence.
Go through your deck until you find the first location.
Put the location in your hand and shuffle your deck.

Flavour text:
Catherine Sakai attended the EarthForce Academy.
A skilled pilot, she now surveys planets in her small craft, the Skydancer.
She is the fiancee of Jeffrey Sinclair.

## Illegible regions

- none

## Pool record text (current, quoted)

> Neutral character. Catherine Sakai may be recruited by any faction. While in Inner Circle, draw 1 additional card per round.

## Verdict

CHANGED - printed text differs from pool on every substantive field.

Differences (printed versus pool):
1. rules text: printed "Rotate Catherine Sakai and apply 5 influence. Go through your deck until you find the first location. Put the location in your hand and shuffle your deck.", pool "Neutral character. Catherine Sakai may be recruited by any faction. While in Inner Circle, draw 1 additional card per round.".

Checked and not a difference: title (Catherine Sakai) agrees; type (Neutral Character) agrees.

## Proposed corrected record

```json
{"id":"char_catherine_sakai","type":"NEUTRAL_CHARACTER","text":"Rotate Catherine Sakai and apply 5 influence. Go through your deck until you find the first location. Put the location in your hand and shuffle your deck."}
```

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode). Method: native full-card read; crops under
`.agent/CARD-TEXT/.work-b53/crops/` — `char_catherine_sakai-full2x.png` (whole card, 2x bicubic),
`char_catherine_sakai-left12x.png` (left strip x0-90 y30-260, 12x bicubic),
`char_catherine_sakai-left12nn.png` (same region, 12x nearest-neighbour, independent render),
`char_catherine_sakai-text6x.png` (flavour block, 6x). Source 27,994 bytes, 305x447, JPEG bytes
despite the `.jpg.gif` name; no duplicate listed by find-card-scan.ps1 for this title.

Badge-count line: ONE printed badge on the left edge (upper), plus the cost orb.

Occupancy map: one capsule chip on the left edge at upper height — green; nothing below it on
the strip; right edge carries the cost orb only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| green chip (top) | DIGIT 1 | native, full2x, left12x and left12nn all read 1; confusables 1/7 tested — the narrow vertical glyph with the small flag matches 1 |
| green chip's disc glyph | UNRESOLVED as a letterform | the round disc is not a digit; letterform is a blob at 12x in both renders; colour family green = Diplomacy by the corroborated colour convention |
| blue chip (Intrigue) | PROVEN-ABSENT | no blue capsule in the left strip at 12x (maximum scale tried) — this card prints only its Diplomacy stat |
| psi chip (purple) | PROVEN-ABSENT | no purple capsule in the left strip at 12x |
| leadership chip (orange) | PROVEN-ABSENT | no orange capsule in the left strip at 12x |
| cost orb | DIGIT 5 | native and full2x agree |

Verbatim qualifier line: none — no large centred qualifier or trait word appears above the rules
paragraph; the type line "Neutral Character" is the only printed trait line.

Verbatim rules text (above the divider):
"Rotate Catherine Sakai and apply 5 influence. Go through your deck until you find the first
location. Put the location in your hand and shuffle your deck."
(the full2x text block confirms the digit 5; no confusable ambiguity at that scale)

Verbatim flavour text (below the divider):
"Catherine Sakai attended the EarthForce Academy. A skilled pilot, she now surveys planets in
her small craft, the Skydancer. She is the fiancee of Jeffrey Sinclair."
("EarthForce" prints as one word with a capital F at text6x; no accent discernible over
"fiancee" at 6x — recorded as printed.)

Pool quarantine diff (current pool, read AFTER transcription):

1. green chip (diplomacy slot): printed DIGIT 1 vs pool diplomacy=3 — differs.
2. intrigue: PROVEN-ABSENT vs pool intrigue=3 — differs (the pool asserts a stat the card does
   not print; the card prints only the green chip).
3. psi: PROVEN-ABSENT vs pool psi=0 — agrees.
4. leadership: PROVEN-ABSENT vs pool leadership=2 — differs.
5. cost: printed 5 vs pool cost=5 — agrees, independently established by native and full2x.
6. text: printed rules text matches the current pool text VERBATIM (also matches the original
   record's transcription, which therefore survives this pass); the flavour block and the
   single-chip stat line are not represented in the pool record at all.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent pass):

1. Original "Printed numbers: 01, 5" — the rescan reads chip digit 1 and cost 5. The leading
   "0" is the stat-glyph disc, not a digit; no zero is printed in the chip.
2. Original's quoted pool ("Neutral character. Catherine Sakai may be recruited by any faction.
   While in Inner Circle, draw 1 additional card per round.") was the pool state on
   2026-10-23; the pool record has since been populated and its text now matches the printed
   rules text verbatim (values quoted in the diff above).
3. Original's rules/flavour split and both text blocks verified verbatim-identical by this
   pass — no corrigendum on those fields (this original record is one of the accurate ones on
   transcription).

Rescan mapping note: find-card-scan.ps1 (2026-10-30) maps this scan's title to
`de_char_catherine_sakai` (DELUXE) as well; the premiere pool record `char_catherine_sakai`
quoted above remains the comparison target for B5-0171 scope b53, and the DELUXE duplicate is
out of this task's lane.

Rescan verdict on the original record: SUBSTANTIVELY WRONG ONLY on the printed-numbers field
(the stat-glyph disc read as a digit 0) and on the stale pool quote; its text transcription and
rules/flavour split are verbatim-identical to this pass.
