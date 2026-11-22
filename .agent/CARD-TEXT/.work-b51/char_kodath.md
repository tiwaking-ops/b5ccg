---
document:
  title: "Tier-3 reference read: char_kodath (Ko Dath.jpg.gif)"
  status: "Reading sheet (observation, no authority); produced under B5-0168"
provenance:
  author_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-12"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-12"}
  assessor_llm: none
  method: "docs/proposals/proposal-b5-card-scanning-system-v2.md sections 4 and 5 only; pool and existing CARD-TEXT records not opened"
---

# char_kodath — Tier-3 reference read

**Method line.** Native image read of the scan, no OCR, no pool, no prior record. Resolved
with `.agent/tools/find-card-scan.ps1 -CardId char_kodath -NoPool`, so no pool value was
printed. The pool JSON and every `.agent/CARD-TEXT/char_*.md` record were left unopened, and
the banned v2 sections (1-3, 6-9) were not read.

## Stage 0 — preflight

| Fact | Value |
|---|---|
| Scan file(s) | `Ko Dath.jpg.gif` **and** `sorted\char_kodath.gif` |
| Bytes | 19,993 — identical for both paths |
| Pixels | 305 x 438 |
| Magic bytes | `ff d8 ff` — JPEG |
| Which file this sheet used | `Ko Dath.jpg.gif`; the `sorted\` file is the same byte length and is treated as the same image |
| Printed title vs file name | the scan is named "Ko Dath" (no apostrophe) while the card is printed **"Ko'Dath"** — the file name is the owner's artefact, not the print |

## Stage 1 — region inventory (no digits emitted)

* Title band at the top: "Ko'Dath" (apostrophe printed).
* Artwork window, blue-lit interior (a Narn face).
* Left edge inside the artwork frame: **one** badge unit — a small dark icon circle then a
  coloured oval; the rest of the column is empty frame.
* Type line under the artwork: "Narn Character".
* Effects box: one bold title line and **no rules text** — the box is otherwise empty.
* Flavour box: a horizontal rule, then a three-sentence caption.
* Lower-left of the caption area: a small **red-pink starburst** glyph, same shape as the one
  on the Lennier scan.
* Bottom-right of the card: a coloured **orb** carrying a numeral.

## Stage 2 — occupancy map

Positions per `RB:I/anatomy-of-a-card` item 4.

| Slot | Colour expected | Printed? | Position | Justified by |
|---|---|---|---|---|
| Diplomacy | green | **occupied** | oval, x 4-40, y 72-105 | `slot-top-12x.png`, `badge-left-12x.png` |
| Intrigue | blue | **PROVEN-ABSENT** | x 0-45, y 110-200 | `slots-middle-10x.png` |
| Psi | purple | **PROVEN-ABSENT** | x 0-45, y 110-200 | `slots-middle-10x.png` |
| Leadership | orange | **occupied** | bottom-right orb, x 268-305, y 385-430 | `orb-bottomright-12x.png` |

The Diplomacy badge sits at the top of the column and is green, so colour and position agree
on the attribution; the same is true of the orange orb at the bottom right.

## Stage 3/4/5 — values, ladders, confusable pairs

| Field | Value | Deciding scales | Crops | Confusable test |
|---|---|---|---|---|
| Diplomacy (green, Top) | **DIGIT 1** | 12x (both crops) agree | `badge-left-12x.png`, `slot-top-12x.png` | 1/7: a single vertical stem with a short flag, **no horizontal top bar** → 1, not 7. A second scale (18x) is recorded (`badge-left-18x.png`) but its rectangle fell below the glyph, so the pair that decides this digit is the two 12x crops taken from different origins. |
| Leadership (orange orb, bottom right) | **DIGIT 2** | 12x and 18x agree | `orb-bottomright-12x.png`, `orb-bottomright-18x.png` | 2/3: flat base bar present, upper stroke a single curve, no lower bowl → 2, not 3. |
| Intrigue (blue, Upper Middle) | **PROVEN-ABSENT** | 10x over the column | `slots-middle-10x.png` | — |
| Psi (purple, Lower Middle) | **PROVEN-ABSENT** | 10x over the column | `slots-middle-10x.png` | — |
| Influence cost | **UNRESOLVED** | 12x / 40x | `badge-left-12x.png`, `circle-a-40x.png` | The 40x crop missed the circle (it lands on frame), and at 12x the glyph inside it is a closed round mark consistent with `0` but not decisive. Two scales do not agree on a glyph; a bare `0` is not a legal output. |
| Lower-left starburst | **UNRESOLVED** (identity) | 16x | `mark-bottomleft-16x.png` | Red-pink starburst, no numeral, no slot. Candidate: mark symbol or set/rarity symbol. |

## Stage 6 — text, verbatim

Bold title line (the card's only effects text):

```
Narn Ambassador’s Assistant.
```

Flavour caption:

```
Ko'Dath is G'Kar’s first ambassadorial aide on Babylon 5. She is ill-tempered even for a
Narn, and seems to have little interest in anything other than work. She should be careful
around airlocks...
```

Typography as printed: the title line uses a curly apostrophe (`Ambassador’s`), the caption's
first `Ko'Dath` uses a straight apostrophe while `G'Kar’s` mixes straight and curly, and the
caption ends in an ellipsis of three full stops. All reproduced as found; nothing normalised.

**Canary check.** The caption's "She should be careful around airlocks..." is a printed
foreshadow of the character's on-screen death, not a deviation. "first ambassadorial aide" is
consistent with canon. **No canary string was found on this card.**

## Resolved / unresolved

* Resolved: Diplomacy 1; Leadership 2; Intrigue absent; Psi absent; both text fields; the
  absence of any rules text.
* Unresolved: influence cost; the lower-left starburst's identity.
* Tier: **Tier 3** for the two resolved abilities and the text.
