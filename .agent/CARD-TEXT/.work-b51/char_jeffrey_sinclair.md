---
document:
  title: "Tier-3 reference read: char_jeffrey_sinclair (Jeffrey Sinclair.jpg.gif)"
  status: "Reading sheet (observation, no authority); produced under B5-0168"
provenance:
  author_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-12"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-12"}
  assessor_llm: none
  method: "docs/proposals/proposal-b5-card-scanning-system-v2.md sections 4 and 5 only; pool and existing CARD-TEXT records not opened"
---

# char_jeffrey_sinclair — Tier-3 reference read

**Method line.** Native image read of the scan, no OCR, no pool, no prior record.
Scan resolved with `.agent/tools/find-card-scan.ps1 -CardId char_jeffrey_sinclair -NoPool`
(the pool values were never printed). Pool JSON was not opened at any point, and no
`.agent/CARD-TEXT/char_*.md` record was read; the banned v2 sections (1-3, 6-9) were not read.
Crops were made with a bicubic crop/upscale helper and are kept beside this sheet.

## Stage 0 — preflight

| Fact | Value |
|---|---|
| Scan file | `Jeffrey Sinclair.jpg.gif` |
| Path | `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Jeffrey Sinclair.jpg.gif` |
| Bytes | 23,320 |
| Pixels | 305 x 440 |
| Magic bytes | `ff d8 ff` — **JPEG** despite the `.gif` suffix |
| Other scans of this card | none resolved |

## Stage 1 — region inventory (no digits emitted)

* Title band, black, full width at the top: "Jeffrey Sinclair".
* Artwork window, centred, dark interior.
* Left edge, inside the artwork frame: an ability column. Two badge units are printed in
  it, each a small dark **icon circle** followed by an elongated **coloured oval**; the rest
  of the column is empty card frame.
* Type line, thin black band under the artwork: "Human Character".
* Effects box: one bold line, then one rules paragraph.
* Flavour box: a horizontal rule, then a three-sentence caption.
* Lower-left of the text area: a small pale blue-white **triangular glyph**.
* No influence-cost numeral is printed in either top corner, and there is no corner orb at
  the bottom right.

## Stage 2 — occupancy map (no digits used)

Slot positions follow the rulebook's own table, `RB:I/anatomy-of-a-card` item 4: Diplomacy
green at the Top, Intrigue blue at the Upper Middle, Psi purple at the Lower Middle,
Leadership orange at the Bottom.

| Slot | Colour expected | Printed? | Position | Justified by |
|---|---|---|---|---|
| Diplomacy | green | **occupied** | oval, x 6-44, y 60-90 | `badge-top-12x.png` |
| Intrigue | blue | **PROVEN-ABSENT** | x 0-45, y 98-138 | `slot-intrigue-18x.png` |
| Psi | purple | **PROVEN-ABSENT** | x 0-45, y 132-174 | `slot-psi-18x.png` |
| Leadership | orange | **occupied** | oval, x 6-44, y 170-200 | `badge-lower-12x.png` |
| bottom-right orb | any | **PROVEN-ABSENT** | x 260-305, y 380-440 | `mark-bottomright-18x.png` |

No other badge is printed anywhere on the card. The two absences are maximum-scale
statements: nothing coloured, oval or numbered occupies those windows at 18x.

## Stage 3/4/5 — values, ladders, confusable pairs

| Field | Value | Deciding scales | Crops | Confusable test |
|---|---|---|---|---|
| Diplomacy (green, Top) | **DIGIT 4** | 12x and 18x agree | `badge-top-12x.png`, `badge-top-18x.png` | 1/7: the glyph has a closed counter and a diagonal ascending stroke, no vertical stem → not 1. No 7 arm. |
| Leadership (orange, Bottom) | **DIGIT 3** | 12x and 18x agree | `badge-lower-12x.png`, `badge-lower-18x.png` | 3/5: the top of the glyph is a curve opening left, with **no horizontal top bar** and no vertical left stroke → 3, not 5. 2/3: no flat base bar → not 2. |
| Intrigue (blue, Upper Middle) | **PROVEN-ABSENT** | 18x | `slot-intrigue-18x.png` | — |
| Psi (purple, Lower Middle) | **PROVEN-ABSENT** | 18x | `slot-psi-18x.png` | — |
| Influence cost | **UNRESOLVED** | 12x / 24x / 40x | `circle-top-40x.png`, `circle-lower-40x.png`, `icon-top-24x.png` | The small circle at the left of each badge carries a glyph, but it does not resolve: at 12x it is a closed round mark (consistent with `0`), and at 40x the JPEG quantisation destroys it. A bare `0` is not a legal output, so this stays UNRESOLVED. |
| Lower-left triangular glyph | **UNRESOLVED** (identity, not a value) | 16x, 24x | `icon-lowerleft-24x.png`, `marks-bottomleft-5x.png` | A pale blue-white triangle in the caption area. It is not in any ability slot; candidate identities (set/rarity symbol or a mark) cannot be separated without a printing legend. |

## Stage 6 — text, verbatim

Bold effects line:

```
Starting Human Ambassador.
```

Rules paragraph:

```
Rotate Jeffrey Sinclair to prevent the Minbari tension toward the Humans from increasing
for the rest of the turn.
```

Flavour caption:

```
Jeffrey Sinclair is the first commanding officer of Babylon 5. A fighter pilot during the
Earth-Minbari War, he can't recall what happened to him during the Battle of the Line. The
Minbari have a strong interest in him, and watch him closely.
```

Read at native resolution and re-read at 3x (`text-rules-3x.png`) and 4x
(`text-flavour-4x.png`); the three reads agree character for character. Straight
apostrophes are used where the print uses them ("can't"); no string was corrected toward
canon.

**Canary check.** Nothing in this text deviates from Babylon 5 canon as I know it: Sinclair
as Babylon 5's first commanding officer, his service in the Earth-Minbari War, the gap in
his memory from the Battle of the Line, and Minbari interest in him are all canon. **No
canary string was found on this card.**

## Resolved / unresolved

* Resolved: Diplomacy 4; Leadership 3; Intrigue absent; Psi absent; no bottom-right orb;
  all text fields.
* Unresolved: influence cost (the icon circle glyph does not resolve at any scale reached);
  the lower-left triangular glyph's identity.
* Tier: **Tier 3** for the two resolved abilities and the text. The unresolved fields must
  not be treated as values by any downstream row.
