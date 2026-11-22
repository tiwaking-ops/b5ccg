---
document:
  title: "Printed text of char_gsten read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (nemotron-3.5-super-vl)", version: "nemotron-3.5-super-vl-10"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\G Sten.jpg.gif"
  pool_record: {id: "char_gsten", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15", passes: 1, date: "2026-10-30", note: "v2-protocol rescan of the same scan, blind to this record and to the pool (find-card-scan.ps1 -NoPool). Found the orange chip mis-slotted as 'intrigue, red' in the original printed-numbers line (colour is orange; orange = Leadership slot by the corroborated colour convention) and a stale pool quote; digits and text transcription verified. Documented in the appended rescan section. Original transcription preserved verbatim."}
---

# G'Sten

## Printed text (transcribed verbatim)

Reading method: read full card at native resolution; title, type line, traits, rules text, flavour text, cost and left-stat chips all legible.

Title: G'Sten
Type line: Narn Character
Printed numbers: cost 12 (bottom-right diamond); left-stat chips read as 8 (diplomacy, green) and 5 (intrigue, red) — digits legible; Psi and leadership chips not visibly printed on this card.
Printed traits: Narn Warleader; Member of the Kha'Ri
Rules text:
While ready, you may cause a Narn fleet that is attacked to suffer only half damage.
If this effect is applied, rotate G'Sten.

Flavour text:
G'Sten is a Narn military leader and the uncle of Ambassador G'Kar.
Like G'Kar, he lived under the Centauri occupation of Narn.
He fights to ensure that it does not happen again.

## Illegible regions

None. All regions legible.

## Pool record text (current, quoted)

> premiere: id char_gsten, type CHARACTER, subtype CHARACTER_NARN, faction NARN, set PREMIERE, cost 12, diplomacy 2, intrigue 3, psi 0, leadership 6, isAmbassador false, text "While G'Sten is in your Inner Circle, all your Military conflicts gain +2 and your fleets are immune to Enhancement cards played by opponents."
> deluxe (de_char_gsten): same fields as premiere, cost 12, same text.

## Verdict

CHANGED - title/cost/type agree, but rules text, traits and stats all differ from the pool record.

Differences (printed versus pool):

1. rules text: printed "While ready, you may cause a Narn fleet that is attacked to suffer only half damage. If this effect is applied, rotate G'Sten." vs pool "While G'Sten is in your Inner Circle, all your Military conflicts gain +2 and your fleets are immune to Enhancement cards played by opponents." — completely different effect.
2. traits: printed "Narn Warleader", "Member of the Kha'Ri" vs pool has NO traits field at all (0 of 446 records carry traits) — a field the pool cannot currently carry.
3. stats: printed left-stat chips read as diplomacy 8, intrigue 5 vs pool diplomacy 2, intrigue 3, psi 0, leadership 6 — the pool's four stat fields do not match the two chips printed (and the card prints no Psi/leadership chips at all).

Checked and not a difference:

- title: "G'Sten" agrees (premiere and deluxe both "G'Sten").
- type line: scan "Narn Character" vs pool type CHARACTER / subtype CHARACTER_NARN — agrees.
- cost: 12 both — agrees.
- faction: scan Narn vs pool faction NARN — agrees.

## Proposed corrected record

```json
{
  "id": "char_gsten",
  "title": "G'Sten",
  "type": "CHARACTER",
  "subtype": "CHARACTER_NARN",
  "rarity": "RARE",
  "faction": "NARN",
  "set": "PREMIERE",
  "imageKey": "gsten",
  "text": "While ready, you may cause a Narn fleet that is attacked to suffer only half damage. If this effect is applied, rotate G'Sten.",
  "diplomacy": 8,
  "intrigue": 5,
  "psi": 0,
  "leadership": 0,
  "isAmbassador": false,
  "cost": 12,
  "traits": ["Narn Warleader", "Member of the Kha'Ri"]
}
```

The deluxe record (de_char_gsten) carries the same printed text; its title/title-line/cost agree and the same three fields (rules text, traits, stats) are changed versus the pool.

## Verification pass (freebuff-buffy-01, 2026-10-26)

Re-read of the full scan natively plus a 10x crop of the cost corner
(`.agent/CARD-TEXT/.work-b36/`), independent of the transcription above.
Corrections applied to this record, recorded rather than hidden:

- Printed traits: the card prints **"Narn Warleader."**, not "Narn Warlord";
  corrected in the transcription, the differences list and the proposed record.
- Cost 12 re-confirmed from the cost-corner crop (orb reads 12).
- Badges re-confirmed as two capsules: green 08 and red 05 (digits legible).

Advisory (pending different-family assessment, AGENTS.md section 1): author_llm
above remains the original transcriber; these edits were made by
freebuff-buffy-01 after an independent read of the same scan. The stat names
parenthesised in "Printed numbers" (diplomacy/intrigue) are an inference from
capsule colour - no stat label is printed on the card, and the small circled
glyph inside each capsule is unresolved at this scan's resolution.

## Rescan per the v2 protocol (opencode-glm-5-3-flash-free-15, 2026-10-30)

Occupancy-first rescan of the same scan, blind to this record, to the pool and to the proposed
record above (-NoPool resolver mode; digits transcribed before find-card-scan.ps1 was run in
default mode, then re-verified from the crops after the pool lookup — same values both passes).
Method: native full-card read; crops under `.agent/CARD-TEXT/.work-b53/crops/` —
`char_gsten-full2x.png` (whole card, 2x bicubic), `char_gsten-left6x.png` (left strip x0-90
y30-260, 6x bicubic), `char_gsten-left12x.png` (same region, 12x bicubic),
`char_gsten-left12nn.png` (same region, 12x nearest-neighbour, independent render; file read
but payload exceeded the inline limit, so the 6x render carried the confirmation),
`char_gsten-corner8x.png` (cost orb). Source 29,841 bytes, 305x445, JPEG bytes despite the
`.jpg.gif` name; no duplicate listed by find-card-scan.ps1 for this title.

Badge-count line: TWO printed chips on the left edge, plus the cost orb.

Occupancy map: two capsule chips on the left edge — green at top height, orange at lower
height; no blue between them, no purple anywhere on the strip; right edge carries the cost orb
only.

| Field | Value (three-value contract) | Deciding evidence |
|---|---|---|
| green chip (Diplomacy slot) | DIGIT 8 | native, full2x, left12x and left6x all read 8; confusables 8/3/0 tested — the double-bowl glyph with pinch matches 8 |
| green chip's disc glyph | UNRESOLVED as a letterform | the round disc left of the chip is not a digit; letterform is a blob at 12x; colour family green = Diplomacy by the corroborated colour convention |
| orange chip (Leadership slot) | DIGIT 5 | native, full2x, left12x and left6x all read 5; confusables 5/3/8 tested — the flat top bar with the open lower bowl matches 5; colour family orange = Leadership by the corroborated colour convention (NOT Intrigue: the Intrigue capsule is blue on the corroborated convention) |
| orange chip's disc glyph | UNRESOLVED as a letterform | round disc left of the chip; letterform is a blob at 12x |
| blue chip (Intrigue) | PROVEN-ABSENT | no blue capsule in the left strip at 12x (maximum scale tried) |
| psi chip (purple) | PROVEN-ABSENT | no purple capsule in the left strip at 12x |
| cost orb | DIGIT 12 | native, full2x and corner8x agree; the orb reads 12 plainly at 8x |

Verbatim rules text (the bold qualifier lines, then the rotate text):
"Narn Warleader."
"Member of the Kha'Ri."
"While ready, you may cause a Narn fleet that is attacked to suffer only half damage. If this
effect is applied, rotate G'Sten."

Verbatim flavour text (below the divider):
"G'Sten is a Narn military leader and the uncle of Ambassador G'Kar. Like G'Kar, he lived
under the Centauri occupation of Narn. He fights to ensure that it does not happen again."

Pool quarantine diff (current pool, read AFTER transcription):

1. green chip (diplomacy slot): printed DIGIT 8 vs pool diplomacy=2 — differs.
2. intrigue: PROVEN-ABSENT vs pool intrigue=3 — differs.
3. psi: PROVEN-ABSENT vs pool psi=0 — agrees.
4. orange chip (leadership slot): printed DIGIT 5 vs pool leadership=6 — differs.
5. cost: printed 12 vs pool cost=12 — agrees, independently established by native, full2x and
   corner8x.
6. traits: printed bold lines "Narn Warleader." and "Member of the Kha'Ri." agree with the
   current pool's structured traits ("Narn Warleader Member of the Kha'Ri") in content; the
   pool carries them as a structured field, not as text.
7. text: printed rules text agrees with the current pool text VERBATIM; the flavour block and
   the printed stat distribution are not represented in the pool record.

Corrigenda against the original record above (original transcription preserved verbatim; this is
an independent pass):

1. Original "Printed numbers" line labels the lower chip "5 (intrigue, red)". The rescan reads
   that chip's colour as orange, and on the corroborated colour convention orange is the
   Leadership slot (Intrigue is blue). The original record itself flagged its stat names as a
   colour inference; this pass resolves the slot as Leadership. The digit 5 agrees.
2. Original's quoted pool text ("While G'Sten is in your Inner Circle, all your Military
   conflicts gain +2 and your fleets are immune to Enhancement cards played by opponents.")
   was the pool state on 2026-10-26; the pool record has since been populated and its text now
   matches the printed rules text verbatim (values quoted in the diff above).
3. Original rules text (both sentences, one line), bold traits and flavour block verified
   verbatim-identical by this pass — no corrigendum on those fields. The freebuff-buffy-01
   verification pass's "Narn Warleader." correction is confirmed by this rescan.
4. Original "Printed numbers" digits 8 and 5 and cost 12 agree with the rescan; the original
   did not misread the stat-glyph discs as 0s. The cost orb is an orb, not a "diamond" as the
   original describes it — descriptive, not substantive.

Rescan mapping note: find-card-scan.ps1 (2026-10-30) maps this scan's title to
`de_char_gsten` (DELUXE) as well; the premiere pool record `char_gsten` quoted above remains
the comparison target for B5-0171 scope b53.

Rescan verdict on the original record: SUBSTANTIVELY WRONG ONLY on the slot naming of the
orange chip (intrigue/red; correctly Leadership/orange) and on the stale pool quote; its digits,
rules text, traits and flavour transcription are verbatim-identical to this pass, and the
freebuff-buffy-01 verification pass holds.
