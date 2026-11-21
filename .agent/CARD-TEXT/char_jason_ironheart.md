---
document:
  title: "Printed text of char_jason_ironheart read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl)", version: "nemotron-3.5-super-vl-10"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Jason Ironheart.jpg.gif"
  pool_record: {id: "char_jason_ironheart", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Transcription verified verbatim-identical on every field, including the P disc glyph and digits 10; only the pool quote was stale. Documented in the appended rescan section. Original transcription preserved verbatim."}
---

# Jason Ironheart

## Printed text (transcribed verbatim)

Reading method: read full card at native resolution; title, type line, trait, cost, rules text and flavour text all legible. The left-edge badge was re-confirmed in the 2026-10-26 verification pass from a 14x-22x LANCZOS crop of the badge column (`.agent/CARD-TEXT/.work-b36/badge-ironheart.png`).

Title: Jason Ironheart
Type line: Neutral Character
Printed numbers:
- cost 10 (bottom-right orb)
- left-edge badge: ONE capsule reading **P10** - a circled letter "P" glyph followed by the digits 10, on a purple/magenta capsule. Only one badge is printed on this card (see Verification pass).
Printed traits: Unique.
Rules text:
Jason Ironheart gains +2 Psi during each ready round.
If Jason Ironheart's Psi is 20 or higher during the resolution round, discard him.
Jason Ironheart cannot become an Inner Circle character.

Flavour text:
Jason Ironheart was once a P-10 telepath.
Altered by a military experiment intended to increase his powers,
Ironheart went on the run from the Psi Corps.
He is evolving into a higher life form with powers far beyond those of Humans.

## Illegible regions

- Circled glyph inside the left-edge badge: the glyph is legible as the letter **P** at 14x (this is the one badge in the batch whose glyph could be resolved). Whether "P" is a stat initial (Psi) is an interpretation - the card prints no stat label - so no badge-to-stat binding is adopted; the printed facts are: one purple capsule, circled glyph P, digits 10.
- Everything else on the card is legible.

## Pool record text (current, quoted)

> premiere: id char_jason_ironheart, type CHARACTER, subtype CHARACTER_NEUTRAL, faction NEUTRAL, set PREMIERE, cost 10, diplomacy 2, intrigue 2, psi 8, leadership 1, isAmbassador false, text "Psi mutant. May be recruited by any faction. While in Inner Circle, your Psi conflicts gain +4. After winning a Psi conflict, Jason Ironheart is discarded."
> deluxe: none (Premiere-only card; no de_char_jason_ironheart record exists).

## Verdict

CHANGED - title/type/cost agree, but rules text, traits and stats differ from the pool record.

Differences (printed versus pool):

1. rules text: printed "Jason Ironheart gains +2 Psi during each ready round. If Jason Ironheart's Psi is 20 or higher during the resolution round, discard him. Jason Ironheart cannot become an Inner Circle character." vs pool "Psi mutant. May be recruited by any faction. While in Inner Circle, your Psi conflicts gain +4. After winning a Psi conflict, Jason Ironheart is discarded." — completely different.
2. traits: printed "Unique" vs pool has NO traits field at all (0 of 446 records carry traits).
3. stats: printed single badge digit 10 (purple capsule, circled glyph P) vs pool diplomacy 2, intrigue 2, psi 8, leadership 1 - the printed badge value 10 exceeds every pool stat (closest is psi 8), and while the P glyph plus purple colour points at Psi, the card prints no stat label. Cannot be reconciled from the card alone.

Checked and not a difference:

- title: "Jason Ironheart" agrees.
- type line: scan "Neutral Character" vs pool type CHARACTER / subtype CHARACTER_NEUTRAL — agrees.
- cost: 10 both — agrees.
- faction: scan Neutral vs pool faction NEUTRAL — agrees.

## Proposed corrected record

```json
{
  "id": "char_jason_ironheart",
  "title": "Jason Ironheart",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NEUTRAL",
  "rarity": "RARE",
  "faction": "NEUTRAL",
  "set": "PREMIERE",
  "imageKey": "jason_ironheart",
  "text": "Jason Ironheart gains +2 Psi during each ready round.\nIf Jason Ironheart's Psi is 20 or higher during the resolution round, discard him.\nJason Ironheart cannot become an Inner Circle character.",
  "diplomacy": 0,
  "intrigue": 0,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 10,
  "traits": ["Unique"]
}
```

No Deluxe record exists for Jason Ironheart; the proposed record covers the single Premiere printing.

## Verification pass (freebuff-buffy-01, 2026-10-26)

Independent re-read of the scan (native full card + 14x/22x badge crops, kept
in `.agent/CARD-TEXT/.work-b36/`). Corrections applied to this record, recorded
rather than hidden:

1. **The badge is ONE capsule, not two chips.** Crops of the whole left edge
   (y80-300) show a single purple capsule at y136-158; the adjacent dark
   ellipse is the art frame, not a second chip. The record previously said
   "two chips appear on left edge" with uncertain digits.
2. **The digits are 10, not uncertain.** The capsule reads P10: circled "P"
   glyph, then digits 1 and 0. The pool's psi 8 does not match the printed 10.

Advisory (pending different-family assessment, AGENTS.md section 1): author_llm
above remains the original transcriber; these edits were made by
freebuff-buffy-01 after an independent read of the same scan. Reading "P" as
Psi is an interpretation and is recorded as such, not as printed text.

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode; digits transcribed before find-card-scan.ps1 was run in
default mode, then re-verified from the crops after the pool lookup — same values both passes).
Method: native full-card read; crops under `.agent/CARD-TEXT/.work-b53/crops/` —
`char_jason_ironheart-full2x.png` (whole card, 2x bicubic),
`char_jason_ironheart-left6x.png` (left strip x0-90 y30-260, 6x bicubic),
`char_jason_ironheart-left12x.png` (same region, 12x bicubic),
`char_jason_ironheart-left12nn.png` (same region, 12x nearest-neighbour, independent render),
`char_jason_ironheart-corner8x.png` (cost orb). Source 23,134 bytes, 305x437, JPEG bytes despite
the `.jpg.gif` name; find-card-scan.ps1 lists a byte-identical duplicate
`sorted\char_jason_ironheart.gif` (same 23,134 bytes) — same scan, single source image.

Badge-count line: ONE printed chip on the left edge, plus the cost orb.

Occupancy map: one capsule chip on the left edge at mid height — purple; nothing above or
below it on the strip; right edge carries the cost orb only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| purple chip (Psi slot) | DIGIT 10 (two digits inside the capsule) | native, full2x, left12x and left12nn all read 1 then 0; confusables tested — the left glyph is a plain vertical stroke with a small top flag (1), the right a closed oval (0); not 8, not 18 (the first glyph has the 1's flag) |
| purple chip's disc glyph | DIGIT-CONTRACT EXCEPTION: resolved as the letter P | unlike every other chip in this batch, the disc letterform is legible at 12x in both renders — a round bowl with a vertical stem (P); the original record's 14x/22x resolution of P is confirmed. P + purple = consistent with the Psi initial; the card still prints no stat label, so the P-to-Psi binding remains an interpretation, not printed text |
| green chip (Diplomacy) | PROVEN-ABSENT | no green capsule in the left strip at 12x (maximum scale tried) |
| blue chip (Intrigue) | PROVEN-ABSENT | no blue capsule in the left strip at 12x |
| leadership chip (orange) | PROVEN-ABSENT | no orange capsule in the left strip at 12x |
| cost orb | DIGIT 10 | native, full2x and corner8x agree; the orb reads 10 plainly at 8x |

Note on the disc glyph: this card is the corroborating case for the disc
interpretation used across this batch's rescans — here the disc glyph is
readable, and it is a LETTER (P), not a digit. That confirms the discs that
read as "0" elsewhere in the batch are stat-glyph initials, not leading zeros.

Verbatim rules text (the bold qualifier line, then the three rules sentences):
"Unique."
"Jason Ironheart gains +2 Psi during each ready round. If Jason Ironheart's Psi is 20 or higher
during the resolution round, discard him. Jason Ironheart cannot become an Inner Circle
character."

Verbatim flavour text (below the divider):
"Jason Ironheart was once a P-10 telepath. Altered by a military experiment intended to increase
his powers, Ironheart went on the run from the Psi Corps. He is evolving into a higher life form
with powers far beyond those of Humans."

Pool quarantine diff (current pool, read AFTER transcription):

1. diplomacy: PROVEN-ABSENT vs pool diplomacy=2 — differs.
2. intrigue: PROVEN-ABSENT vs pool intrigue=2 — differs.
3. purple chip (psi slot): printed DIGIT 10 vs pool psi=8 — differs.
4. leadership: PROVEN-ABSENT vs pool leadership=1 — differs.
5. cost: printed 10 vs pool cost=10 — agrees, independently established by native, full2x and
   corner8x.
6. traits: the pool carries structured traits "Unique"; the printed bold line "Unique." agrees
   in content.
7. text: the current pool text ("Unique. Jason Ironheart gains +2 Psi during each ready round.
   If Jason Ironheart's Psi is 20 or higher during the resolution round, discard him. Jason
   Ironheart cannot become an Inner Circle character.") agrees with the printed bold line +
   rules text VERBATIM; the flavour block and the printed stat distribution are not represented
   in the pool record.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent pass):

1. Original's quoted pool text ("Psi mutant. May be recruited by any faction. While in Inner
   Circle, your Psi conflicts gain +4. After winning a Psi conflict, Jason Ironheart is
   discarded.") was the pool state on 2026-10-26; the pool record has since been populated and
   its text now matches the printed rules text verbatim (values quoted in the diff above). The
   original's "deluxe: none" statement is superseded by the tool's PREMIERE mapping listing the
   sorted duplicate — no deluxe record exists; the premiere record remains the comparison
   target.
2. Every transcribed field (title, type line, badge P10, traits, rules text, flavour, cost)
   verified verbatim-identical by this pass — no other corrigendum. The freebuff-buffy-01
   one-capsule and digits-10 corrections are confirmed by this rescan.

Rescan mapping note: find-card-scan.ps1 (2026-10-30) maps this scan's title to
`char_jason_ironheart` (PREMIERE) and lists the byte-identical duplicate under `sorted\`; the
premiere pool record `char_jason_ironheart` quoted above remains the comparison target for
B5-0171 scope b53.

Rescan verdict on the original record: transcription VERBATIM-IDENTICAL to this pass on every
field (the only record in this batch with no transcription corrigendum); the sole finding is the
stale pool quote. The freebuff-buffy-01 verification pass holds.
