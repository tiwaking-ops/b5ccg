---
document:
  title: "Tier-3 reference read: char_lennier (Lennier.jpg.gif)"
  status: "Reading sheet (observation, no authority); produced under B5-0168"
provenance:
  author_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-12"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-12"}
  assessor_llm: none
  method: "docs/proposals/proposal-b5-card-scanning-system-v2.md sections 4 and 5 only; pool and existing CARD-TEXT records not opened"
---

# char_lennier — Tier-3 reference read

**Method line.** Native image read of the scan, no OCR, no pool, no prior record.
Resolved with `.agent/tools/find-card-scan.ps1 -CardId char_lennier -NoPool`, so no pool
value was printed. The pool JSON and every `.agent/CARD-TEXT/char_*.md` record were left
unopened, and the banned v2 sections (1-3, 6-9) were not read.

## Stage 0 — preflight

| Fact | Value |
|---|---|
| Scan file(s) | `Lennier.jpg.gif` **and** `sorted\char_lennier.gif` |
| Bytes | 24,675 — identical for both paths |
| Pixels | 305 x 438 |
| Magic bytes | `ff d8 ff` — JPEG |
| Which file this sheet used | `Lennier.jpg.gif`; the `sorted\` file is the same byte length and is treated as the same image, not as a second printing |

## Stage 1 — region inventory (no digits emitted)

* Title band at the top: "Lennier".
* Artwork window, warm interior (a Minbari in a pale robe).
* Left edge inside the artwork frame: **one** badge unit only — a small dark icon circle
  followed by a coloured oval; the rest of the column is empty frame.
* Type line under the artwork: "Minbari Character".
* Effects box: a bold title line, then two rules paragraphs.
* Flavour box: a horizontal rule, then a four-sentence caption.
* Lower-left of the caption area: a small **red-pink starburst** glyph.
* Bottom-right of the card, below the text: a coloured **orb** carrying a numeral.

## Stage 2 — occupancy map

Positions per `RB:I/anatomy-of-a-card` item 4 (green Top, blue Upper Middle, purple Lower
Middle, orange Bottom).

| Slot | Colour expected | Printed? | Position | Justified by |
|---|---|---|---|---|
| Diplomacy | green | **PROVEN-ABSENT** | x 0-45, y 52-90 | `slot-top-12x.png` |
| Intrigue | blue | **occupied** | oval, x 5-40, y 88-118 | `badge-left-12x.png` |
| Psi | purple | **PROVEN-ABSENT** | x 0-45, y 130-240 | `slots-middle-10x.png` |
| Leadership | orange | **occupied** | bottom-right orb, x 268-305, y 385-430 | `orb-bottomright-12x.png` |

The leadership position is the bottom-right orb rather than a column slot, which is the
same place Lennier's card prints it and is the only orange badge on the card.

## Stage 3/4/5 — values, ladders, confusable pairs

| Field | Value | Deciding scales | Crops | Confusable test |
|---|---|---|---|---|
| Intrigue (blue, Upper Middle) | **DIGIT 3** | 12x and 18x agree | `badge-left-12x.png`, `badge-left-18x.png` | 3/5: no horizontal top bar, the upper stroke is a curve → 3. 2/3: no flat base bar → not 2. 5/6: no closed lower bowl → not 6. |
| Leadership (orange orb, bottom right) | **DIGIT 4** | 12x and 18x agree | `orb-bottomright-12x.png`, `orb-bottomright-18x.png` | 1/7: closed counter plus descending vertical, no 7 arm. |
| Diplomacy (green, Top) | **PROVEN-ABSENT** | 12x | `slot-top-12x.png` | — |
| Psi (purple, Lower Middle) | **PROVEN-ABSENT** | 10x over the full column below the Intrigue badge | `slots-middle-10x.png` | — |
| Influence cost | **UNRESOLVED** | 12x / 24x / 40x | `circle-a-40x.png`, `icon-left-24x.png` | The icon circle left of the badge holds a glyph consistent with `0` at 12x; at 40x the glyph is destroyed by JPEG quantisation. Two scales therefore do not agree on a glyph, and a bare `0` is not a legal output. |
| Lower-left starburst | **UNRESOLVED** (identity) | 16x | `mark-bottomleft-16x.png` | A red-pink six-point starburst in the caption area; not an ability badge (no slot, no numeral). Candidate: a mark symbol or a set/rarity symbol — not separable without a printing legend. |

## Stage 6 — text, verbatim

Bold title line:

```
Minbari Ambassador’s Assistant. Religious Caste.
```

Rules, first paragraph:

```
Lennier’s Intrigue may only be used to oppose Intrigue conflicts.
```

Rules, second paragraph:

```
While Lennier is ready, Lennier may take all damage inflicted in an attack on Delenn in her
place. He then rotates.
```

Flavour caption:

```
Lennier is a member of a religious sect known as the Third Fane of Chudomo. Babylon 5 is
his first assignment off-world. He is Delenn’s aide, becoming her loyal companion and
confidant. He has a pure spiritual love for her.
```

The print uses curly apostrophes (`Ambassador’s`, `Lennier’s`, `Delenn’s`); they are
reproduced here as printed, not normalised. Read natively and re-read at 3x
(`text-rules-3x.png`) and 4x (`text-flavour-4x.png`); the reads agree.

**Canary check.** "Third Fane of Chudomo" is canon phrasing for Delenn's religious house,
and the habillement/assignment details do not contradict canon. **No canary string was
found on this card.**

## Resolved / unresolved

* Resolved: Intrigue 3; Leadership 4; Diplomacy absent; Psi absent; all text fields.
* Unresolved: influence cost (icon-circle glyph unresolvable at any scale reached); the
  lower-left starburst's identity.
* Tier: **Tier 3** for both resolved abilities and the text; the unresolved fields carry no
  value for downstream use.
