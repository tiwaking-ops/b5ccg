---
document:
  title: "Printed text of char_hedronn read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl)", version: "nemotron-3.5-super-vl-10"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Hedronn.jpg.gif"
  pool_record: {id: "char_hedronn", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Found the flavour line mis-transcribed ('authorises Lenny' for printed 'authorizes Lennier'), the stat-glyph discs read as leading 0s in the printed-numbers line, and a stale pool quote; an owner-supplied flavour reading (2026-10-30) corroborated 'Babylon 5' and 'Minbari surrendered' at word level. Documented in the appended rescan section. Original transcription preserved verbatim."}
---

# Hedronn

## Printed text (transcribed verbatim)

Reading method: read full card at native resolution; title, type line, traits, rules text, flavour text and cost legible. Badges re-confirmed in the 2026-10-26 verification pass from a saturation colour profile and 10x crops of the badge column (`.agent/CARD-TEXT/.work-b36/`).

Title: Hedronn
Type line: Minbari Character
Printed numbers: cost 9 (bottom-right gem); left-edge badges: TWO capsules reading 06 (green) and 03 (**blue** - corrected from "red", see Verification pass); no Psi or leadership capsule is printed on this card.
Printed traits: Grey Council Member; Warrior Caste
Rules text:
Rotate Hedronn and target a Minbari character.
The target character rotates (for no effect).

Flavour text:
When Hedronn travels to Babylon 5, he claims
to be a member of the Ministry of Culture.
He authorises Lenny to tell the Humans
the truth about why the Minbari surrendered
at the Battle of the Line.

## Illegible regions

None. All regions legible.

## Pool record text (current, quoted)

> premiere: id char_hedronn, type CHARACTER, subtype CHARACTER_MINBARI, faction MINBARI, set PREMIERE, cost 9, diplomacy 4, intrigue 3, psi 2, leadership 3, isAmbassador false, text "While Hedronn is in your Inner Circle, Minbari faction Agendas cost 1 less Influence to play."
> deluxe: none (Premiere-only card; no de_char_hedronn record exists).

## Verdict

CHANGED - title/type/cost agree, but rules text, traits and stats all differ from the pool record.

Differences (printed versus pool):

1. rules text: printed "Rotate Hedronn and target a Minbari character. The target character rotates (for no effect)." vs pool "While Hedronn is in your Inner Circle, Minbari faction Agendas cost 1 less Influence to play." — completely different effect.
2. traits: printed "Grey Council Member", "Warrior Caste" vs pool has NO traits field at all (0 of 446 records carry traits).
3. stats: printed badge digits {6 (green), 3 (blue)} vs pool diplomacy 4, intrigue 3, psi 2, leadership 3 — the pool's four labelled stat fields do not match the two unlabelled badges printed (and the card prints no Psi/leadership capsule at all).

Checked and not a difference:

- title: "Hedronn" agrees.
- type line: scan "Minbari Character" vs pool type CHARACTER / subtype CHARACTER_MINBARI — agrees.
- cost: 9 both — agrees.
- faction: scan Minbari vs pool faction MINBARI — agrees.

## Proposed corrected record

```json
{
  "id": "char_hedronn",
  "title": "Hedronn",
  "type": "CHARACTER",
  "subtype": "CHARACTER_MINBARI",
  "rarity": "FIXED",
  "faction": "MINBARI",
  "set": "PREMIERE",
  "imageKey": "hedronn",
  "text": "Rotate Hedronn and target a Minbari character.\nThe target character rotates (for no effect).",
  "diplomacy": 6,
  "intrigue": 3,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 9,
  "traits": ["Grey Council Member", "Warrior Caste"]
}
```

No Deluxe record exists for Hedronn; the proposed record covers the single Premiere printing.

## Verification pass (freebuff-buffy-01, 2026-10-26)

Independent re-read of the scan (native full card + saturation colour profile
of the badge column + bright-pixel masks of the badges and the cost gem, kept
in `.agent/CARD-TEXT/.work-b36/`). Findings, recorded rather than hidden:

1. **Second badge colour corrected: blue, not red.** Mean RGB of the capsule
   at y104-121 is (70, 79, 127) - blue dominant - and the saturation profile
   classifies those rows as B, not R. The record previously read "intrigue 3
   (red)". The digit 3 is unchanged (re-read as 03).
2. **Cost digit re-checked, stays 9.** A gem is present at x277-304,
   y395-417 (the cost corner). The bright-pixel mask of its digit is
   contaminated by the gem's flame highlight and could not settle 6 vs 9
   unambiguously; the transcriber's native read (9) is retained, which also
   equals the pool's cost 9, so no difference turns on it. Recorded here
   rather than silently re-asserted.
3. Traits ("Grey Council Member.", "Warrior Caste."), rules text, flavour
   (five printed lines) and cost were re-read and match this record.

Advisory (pending different-family assessment, AGENTS.md section 1): author_llm
above remains the original transcriber; these edits were made by
freebuff-buffy-01 after an independent read of the same scan. The stat names
parenthesised in comparisons are an inference from capsule colour - no stat
label is printed and the circled glyph in each capsule is unresolved at this
scan's resolution.

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode; digits transcribed before find-card-scan.ps1 was run in
default mode, then re-verified from the crops after the pool lookup — same values both passes).
Method: native full-card read; crops under `.agent/CARD-TEXT/.work-b53/crops/` —
`char_hedronn-full2x.png` (whole card, 2x bicubic), `char_hedronn-left12x.png` (left strip
x0-90 y30-260, 12x bicubic), `char_hedronn-left12nn.png` (same region, 12x nearest-neighbour,
independent render), `char_hedronn-greendigit10x-enh.png` (green chip digit, 10x
contrast-stretched), `char_hedronn-corner8x.png` (cost orb), plus flavour-block crops
`char_hedronn-flavour6x.png` / `char_hedronn-flavour12x.png` and word-level enhanced crops
`char_hedronn-babylon8x-enh.png`, `char_hedronn-minbar8x-enh2.png`, `char_hedronn-lennier8x-enh3.png`.
Source 21,202 bytes, 305x439, JPEG bytes despite the `.jpg.gif` name; find-card-scan.ps1 lists a
byte-identical duplicate `sorted\char_hedronn.gif` (same 21,202 bytes) — same scan, single source
image.

Badge-count line: TWO printed chips on the left edge, plus the cost orb.

Occupancy map: two capsule chips on the left edge — green at top height, blue below it; no
purple anywhere on the strip, no orange anywhere on the strip; right edge carries the cost orb
only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| green chip (Diplomacy slot) | DIGIT 6 | native, full2x and left12x read 6; left12nn blocky between 6/8, so the digit went to a 10x contrast-stretched crop — single closed lower bowl with an open curved top stroke matches 6; an 8 would show two closed bowls with a waist pinch (compare G'Sten's green 8 in `char_gsten-left12x.png`) |
| green chip's disc glyph | UNRESOLVED as a letterform | the round disc left of the chip is not a digit; letterform is a blob at 12x; colour family green = Diplomacy by the corroborated colour convention |
| blue chip (Intrigue slot) | DIGIT 3 | native, full2x, left12x and left12nn all read 3; the freebuff-buffy-01 colour correction (blue, not red) is confirmed by this pass; colour family blue = Intrigue by the corroborated colour convention |
| blue chip's disc glyph | UNRESOLVED as a letterform | round disc left of the chip; letterform is a blob at 12x |
| psi chip (purple) | PROVEN-ABSENT | no purple capsule in the left strip at 12x (maximum scale tried) |
| leadership chip (orange) | PROVEN-ABSENT | no orange capsule in the left strip at 12x |
| cost orb | DIGIT 9 | native, full2x and corner8x agree; the glyph reads 9 plainly at 8x |

Verbatim rules text (the bold qualifier lines, then the rotate text):
"Grey Council Member."
"Warrior Caste."
"Rotate Hedronn and target a Minbari character. The target character rotates (for no effect)."

Verbatim flavour text (below the divider):
"When Hedronn travels to Babylon 5, he claims to be a member of the Ministry of Culture. He
authorizes Lennier to tell the Humans the truth about why the Minbari surrendered at the Battle
of the Line."

Flavour reading note (letter-level honesty): at the maximum scales tried the second letter of
"Babylon" and the trailing "i" of "Minbari" are JPEG mush — an 8x enhanced crop renders them
respectively s-like and absent ("Bsbylon", "Minban"). Word-level readings "Babylon 5" and
"Minbari surrendered" are corroborated by the original record and by owner input supplied in
chat on 2026-10-30; the word-level reading is adopted, the letter-level glyphs are recorded as
UNRESOLVED at this scan quality, and no print-typo claim is made. By contrast "authorizes
Lennier" IS resolved at glyph level: `char_hedronn-lennier8x-enh3.png` plainly shows
"…izes Lennier to tell the" (z, and Lennier with a final r), and the owner input corroborates it.

Pool quarantine diff (current pool, read AFTER transcription):

1. green chip (diplomacy slot): printed DIGIT 6 vs pool diplomacy=4 — differs.
2. blue chip (intrigue slot): printed DIGIT 3 vs pool intrigue=3 — agrees.
3. psi: PROVEN-ABSENT vs pool psi=2 — differs.
4. leadership: PROVEN-ABSENT vs pool leadership=3 — differs.
5. cost: printed 9 vs pool cost=9 — agrees, independently established by native, full2x and
   corner8x.
6. traits: printed bold lines "Grey Council Member." and "Warrior Caste." agree with the
   current pool's structured traits ("Grey Council Member Warrior Caste") in content; the pool
   carries them as a structured field, not as text.
7. text: the current pool text ("Grey Council Member. Warrior Caste. Rotate Hedronn and target
   a Minbari character. The target character rotates (for no effect).") agrees with the printed
   bold lines + rules text VERBATIM; the flavour block and the printed stat distribution are
   not represented in the pool record.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent pass):

1. Original flavour line "He authorises Lenny to tell the Humans" — the printed line reads
   "He authorizes Lennier to tell the Humans" (z spelling; "Lennier", not "Lenny"), per the 8x
   enhanced crop and owner input of 2026-10-30.
2. Original "Printed numbers" line "06 (green) and 03 (blue)" — the rescan reads chip digits 6
   and 3; the "0"s are the stat-glyph discs, not digits; no zero is printed in either chip.
3. Original's quoted pool text ("While Hedronn is in your Inner Circle, Minbari faction Agendas
   cost 1 less Influence to play.") was the pool state on 2026-10-26; the pool record has since
   been populated and its text now matches the printed rules text verbatim (values quoted in
   the diff above). The original's "deluxe: none" statement is superseded by the tool's DELUXE
   mapping for the scan title — the premiere record remains the comparison target.
4. Original rules text, traits and the remaining four flavour lines verified verbatim-identical
   by this pass — no corrigendum on those fields. The freebuff-buffy-01 blue-not-red colour
   correction is confirmed by this rescan.

Rescan mapping note: find-card-scan.ps1 (2026-10-30) maps this scan's title to
`char_hedronn` (PREMIERE) and lists the byte-identical duplicate under `sorted\`; the premiere
pool record `char_hedronn` quoted above remains the comparison target for B5-0171 scope b53.

Rescan verdict on the original record: SUBSTANTIVELY WRONG ONLY on the flavour line "authorises
Lenny" (printed: "authorizes Lennier"), the stat-glyph discs read as 0s, and the stale pool
quote; its rules text, traits, digits and remaining flavour lines are verbatim-identical to
this pass.
