---
document:
  title: "Printed text of char_jadoc read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl)", version: "nemotron-3.5-super-vl-10"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Ja Doc.jpg.gif"
  pool_record: {id: "char_jadoc", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Found the orange chip mis-slotted as 'intrigue, red' in the original printed-numbers line (colour is orange; orange = Leadership by the corroborated colour convention) and a stale pool quote; digits and text verified. Documented in the appended rescan section. Original transcription preserved verbatim."}
---

# Ja'Doc

## Printed text (transcribed verbatim)

Reading method: read full card at native resolution; title, type line, rules text, flavour text, cost and left-stat chips all legible.

Title: Ja'Doc
Type line: Narn Character
Printed numbers: cost 6 (bottom-right diamond); left-stat chips read as diplomacy 2 (green) and intrigue 4 (red); no Psi/leadership chip visibly printed on this card.
Printed traits: none printed as a separate trait line on this card (no "Multiple." or other trait word printed).
Rules text:
While ready, you may negate any event being played.
Discard Ja'Doc when this effect is used.

Flavour text:
Being in the right place at the right time can be extremely useful — or it can get you killed.

## Illegible regions

None. All regions legible.

## Pool record text (current, quoted)

> premiere: id char_jadoc, type CHARACTER, subtype CHARACTER_NARN, faction NARN, set PREMIERE, cost 6, diplomacy 1, intrigue 2, psi 0, leadership 2, isAmbassador false, text "Narn character. Supporting role only."
> deluxe (de_char_jadoc): same fields as premiere, cost 6, same text.

## Verdict

CHANGED - title/type/cost agree, but rules text, traits and stats differ from the pool record.

Differences (printed versus pool):

1. rules text: printed "While ready, you may negate any event being played. Discard Ja'Doc when this effect is used." vs pool "Narn character. Supporting role only." — completely different.
2. traits: printed NONE (no trait line on the card) vs pool has NO traits field at all (0 of 446 records carry traits) — neither carries traits; the pool's absence matches the card's absence here.
3. stats: printed left-stat chips read as diplomacy 2, intrigue 4 vs pool diplomacy 1, intrigue 2, psi 0, leadership 2 — the pool's four stat fields do not match the two chips printed (and the card prints no Psi/leadership chips at all).

Checked and not a difference:

- title: "Ja'Doc" agrees (premiere and deluxe both "Ja'Doc").
- type line: scan "Narn Character" vs pool type CHARACTER / subtype CHARACTER_NARN — agrees.
- cost: 6 both — agrees.
- faction: scan Narn vs pool faction NARN — agrees.

## Proposed corrected record

```json
{
  "id": "char_jadoc",
  "title": "Ja'Doc",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NARN",
  "rarity": "FIXED",
  "faction": "NARN",
  "set": "PREMIERE",
  "imageKey": "jadoc",
  "text": "While ready, you may negate any event being played.\nDiscard Ja'Doc when this effect is used.",
  "diplomacy": 2,
  "intrigue": 4,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 6
}
```

No `traits` field is proposed because the card prints no trait line — matching the pool's absence of a traits field.

The deluxe record (de_char_jadoc) carries the same printed text; its title/title-line/cost agree and the same fields (rules text, stats) are changed versus the pool.

## Verification pass (freebuff-buffy-01, 2026-10-26)

Independent re-read of the scan (native full card, and the cost corner checked
row-by-row). **No content corrections were needed** - title, type line, traits
(absent), rules text, flavour, cost 6 and the two badge digits {2, 4} all
re-read the same. Two notes, recorded rather than changed:

1. The flavour block is printed on TWO lines ("Being in the right place at the
   right time" / "can be extremely useful - or it can get you killed."); this
   record carries it as one sentence. Words are verbatim either way; the wrap
   is presentation only.
2. The stat names in parentheses ("diplomacy", "intrigue") are an inference
   from capsule colour - no stat label is printed and the circled glyph in
   each capsule is unresolved at this scan's resolution.

Advisory (pending different-family assessment, AGENTS.md section 1): author_llm
above remains the original transcriber; this pass was run by freebuff-buffy-01
after an independent read of the same scan.

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode; digits transcribed before find-card-scan.ps1 was run in
default mode, then re-verified from the crops after the pool lookup — same values both passes).
Method: native full-card read; crops under `.agent/CARD-TEXT/.work-b53/crops/` —
`char_jadoc-full2x.png` (whole card, 2x bicubic), `char_jadoc-left6x.png` (left strip x0-90
y30-260, 6x bicubic), `char_jadoc-left12x.png` (same region, 12x bicubic),
`char_jadoc-left12nn.png` (same region, 12x nearest-neighbour, independent render; file read
but payload exceeded the inline limit, so the 6x render carried the confirmation),
`char_jadoc-corner8x.png` (cost orb). Source 25,050 bytes, 305x438, JPEG bytes despite the
`.jpg.gif` name; no duplicate listed by find-card-scan.ps1 for this title.

Badge-count line: TWO printed chips on the left edge, plus the cost orb.

Occupancy map: two capsule chips on the left edge — green at top height, orange at lower
height; no blue between them, no purple anywhere on the strip; right edge carries the cost orb
only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| green chip (Diplomacy slot) | DIGIT 2 | native, full2x, left12x and left6x all read 2; confusables 2/7/3 tested — the flat-based glyph with the curved top matches 2 |
| green chip's disc glyph | UNRESOLVED as a letterform | the round disc left of the chip is not a digit; letterform is a blob at 12x; colour family green = Diplomacy by the corroborated colour convention |
| orange chip (Leadership slot) | DIGIT 4 | native, full2x, left12x and left6x all read 4; confusables 4/1 tested — the open-top triangle with the vertical stem matches 4; colour family orange = Leadership by the corroborated colour convention (NOT Intrigue: the Intrigue capsule is blue on the corroborated convention) |
| orange chip's disc glyph | UNRESOLVED as a letterform | round disc left of the chip; letterform is a blob at 12x |
| blue chip (Intrigue) | PROVEN-ABSENT | no blue capsule in the left strip at 12x (maximum scale tried) |
| psi chip (purple) | PROVEN-ABSENT | no purple capsule in the left strip at 12x |
| cost orb | DIGIT 6 | native, full2x and corner8x agree; the glyph reads 6 plainly at 8x |

Verbatim rules text:
"While ready, you may negate any event being played. Discard Ja'Doc when this effect is used."

Verbatim flavour text (below the divider):
"Being in the right place at the right time can be extremely useful — or it can get you killed."

Pool quarantine diff (current pool, read AFTER transcription):

1. green chip (diplomacy slot): printed DIGIT 2 vs pool diplomacy=1 — differs.
2. intrigue: PROVEN-ABSENT vs pool intrigue=2 — differs.
3. psi: PROVEN-ABSENT vs pool psi=0 — agrees.
4. orange chip (leadership slot): printed DIGIT 4 vs pool leadership=2 — differs.
5. cost: printed 6 vs pool cost=6 — agrees, independently established by native, full2x and
   corner8x.
6. traits: neither the card nor the pool prints traits — the absences match.
7. text: printed rules text agrees with the current pool text VERBATIM; the flavour block and
   the printed stat distribution are not represented in the pool record.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent pass):

1. Original "Printed numbers" line labels the lower chip "intrigue 4 (red)". The rescan reads
   that chip's colour as orange, and on the corroborated colour convention orange is the
   Leadership slot (Intrigue is blue). The original record itself flagged its stat names as a
   colour inference; this pass resolves the slot as Leadership. The digit 4 agrees.
2. Original's quoted pool text ("Narn character. Supporting role only.") was the pool state on
   2026-10-26; the pool record has since been populated and its text now matches the printed
   rules text verbatim (values quoted in the diff above).
3. Original rules text, flavour block, title, type line and cost verified verbatim-identical by
   this pass — no corrigendum on those fields. The original's "diamond" description of the cost
   orb is descriptive, not substantive.

Rescan mapping note: find-card-scan.ps1 (2026-10-30) maps this scan's title to
`de_char_jadoc` (DELUXE) as well; the premiere pool record `char_jadoc` quoted above remains
the comparison target for B5-0171 scope b53.

Rescan verdict on the original record: SUBSTANTIVELY WRONG ONLY on the slot naming of the
orange chip (intrigue/red; correctly Leadership/orange) and on the stale pool quote; its
digits, rules text and flavour transcription are verbatim-identical to this pass, and the
freebuff-buffy-01 verification pass holds.
