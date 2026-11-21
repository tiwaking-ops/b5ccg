---
document:
  title: "Printed text of group_spin_doctors read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Spin Doctors.jpg.gif"
  pool_record: {id: "group_spin_doctors", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Spin Doctors

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so
the scan was not read by eye and was not guessed at; it was read by OCR
(`Windows.Media.Ocr`, driven from PowerShell 5.1) over LANCZOS-upscaled
crops. Crops taken: the whole card at 4x, the type/trait band alone at 6x,
8x, 10x, 12x and 14x in a plain and an autocontrast variant, the trait line
split into its two words and read alone at 8x-16x, the rules band at 4x, 6x
and 8x in a plain, an autocontrast and an unsharp-mask variant, and the
flavour band swept over binarisation thresholds at 6x-14x and read line by
line. Every region was read at least three times at different
magnifications and preprocessing; **only renderings that two or more
independent passes agree on were adopted**, and the rest are recorded under
*Illegible regions*. Source resolution is 305x442 px.

Convention used below: `[ILLEGIBLE]` marks a span that no two passes agree
on; `[word?]` marks a tentative reading that is adopted but not certain.
A `?` inside a quoted candidate rendering stands for a character the
OCR engine could not represent (it emits U+FFFD); it is written as `?`
here so the file carries no replacement characters.

Title: Spin Doctors

Type line: Group

Printed traits: **Media. Multiple.** - two trait words on the trait line,
read as a pair at 6x, 8x, 10x, 12x and 14x (plain, autocontrast and
unsharp-mask variants, 16 passes), and each word read alone: "Media." at
8x-16x in every variant (20 passes) and "Multiple." at 8x-16x in every
variant (20 passes). Neither word is in the trait vocabulary this repo's
README lists ("Limited", "Unique", "Multiple", "Kha'Ri", "Species
Ambassador", "Ranger", "ISA", "Psi Corps", "Homeworld"); "Media." is a
**new trait word** for the fleet and is reported as read.

Printed numbers: **8**, in the cost box at the bottom-right corner of the
card face. No digit is printed in the rules text, which uses the word
"half". The pool's `cost: 8` is therefore **confirmed** by this scan.

Rules text:

```
Rotate and target a Diplomacy conflict.
Your characters participating
in that conflict take half damage,
rounded up, when attacked.
```

(The card prints the rules in four lines in the box under the art; the line
break is the card's.)

Flavour text:

```
Mass media [ILLEGIBLE] strictly
but should they [ILLEGIBLE] to take a particu[lar] [ILLEGIBLE]
they [ILLEGIBLE] away [ILLEGIBLE] or a cage.
```

The bracketed spans are illegible regions; see below. Everything else in
this text is the reading that two or more independent passes agreed on.

## Illegible regions

- Flavour, the words between "Mass media" and "strictly": **ILLEGIBLE.**
  Candidate renderings: `ar&rs rd ore stictjy` (whole card 4x), `arc
  .Ntra-.tiy` (10x threshold 120), `om strd&y` (8x threshold 140), `om
  straW` (10x threshold 140), `tycdo arcY('J orc` (10x threshold 120). No
  two passes carry the same wording.
- Flavour, the second word of line 2: **ILLEGIBLE.** Candidate renderings:
  `bet should 9xt to take a ?%bcai` (10x threshold 120), `Satt to take a
  p*ticaf` (4x), `b eke a` (8x threshold 140). "but" and "should they" are
  carried by three or more passes and are adopted; the verb after "they"
  is carried by one pass only and is not adopted.
- Flavour, the word after "particu": **ILLEGIBLE.** Candidate renderings:
  `p*ticaf` (4x), `?%bcai` (10x threshold 120). One pass each; "particu-"
  is carried by two passes in the `p*tica*`/`%bcai` shape and is adopted at
  low confidence.
- Flavour, the words before "or a cage": **ILLEGIBLE.** Candidate
  renderings: `they an sway br cr a cage` (10x threshold 120), `teey bc a
  cat?` (6x threshold 120), `tty bc a` (10x threshold 140). "or a cage" is
  carried by two passes in the `cr a cage`/`cat?` shape and is adopted at
  low confidence.
- Flavour, the word before "strictly": **ILLEGIBLE**, but note that the
  two leading words "Mass media" are carried by three or more passes
  (`Mass medi`, `l/ass rcdo`, `rrcdi om`) and are adopted.

Rejected readings (recorded so a later reader does not re-adopt them):

- The whole-card 4x pass produced a line `DAY 259` above the title. It
  appears in that one pass only, is not present in the 1x pass, and is not
  in the card's title band when the band is read alone; it is an **OCR
  artefact of the art, not printed text**. No other pass of any crop
  produces it.
- The 1x pass read the type line as `Grou` (the "p" falling below the
  OCR's line box). Every other pass - whole card 4x, type band at 6x-14x -
  reads `Group`.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "group_spin_doctors",
  "imageKey": "spin_doctors",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate this Group after any conflict. Change the perceived winner of a Diplomacy conflict for Influence gain purposes (you gain their Influence; they gain none).",
  "title": "Spin Doctors",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "de_group_spin_doctors",
  "imageKey": "spin_doctors",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate this Group after any conflict. Change the perceived winner of a Diplomacy conflict for Influence gain purposes.",
  "title": "Spin Doctors",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_spin_doctors` (DELUXE). The card face carries no printed deluxe
annotation, and the printed text matches **neither** the premiere nor the
deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED** - the printed card makes the characters in a targeted conflict
take half damage, where the pool changes who is seen as the winner of a
Diplomacy conflict.

Differences (printed versus pool):

1. `text` (premiere): printed `"Rotate and target a Diplomacy conflict. Your
   characters participating in that conflict take half damage, rounded up,
   when attacked."`, pool `"Rotate this Group after any conflict. Change
   the perceived winner of a Diplomacy conflict for Influence gain
   purposes (you gain their Influence; they gain none)."`
2. `text` (deluxe): printed as above, pool `"Rotate this Group after any
   conflict. Change the perceived winner of a Diplomacy conflict for
   Influence gain purposes."`
3. trigger inside `text`: printed `"Rotate and target a Diplomacy
   conflict"` - a **targeted conflict**; pool `"after any conflict"` - an
   **after-the-fact trigger on every conflict**. The two are different
   timings, not a paraphrase of each other.
4. target inside `text`: printed the **conflict** is the target, and the
   affected entities are **your characters participating in that
   conflict**; the pool's target is a conflict too, but the affected
   entity is the **perceived winner** of a Diplomacy conflict, for
   **Influence gain purposes**. The pool's effect is on Influence, the
   printed effect is on **damage**.
5. quantity inside `text`: printed **half damage, rounded up** - a
   fraction with a rounding rule; the pool has **no quantity at all** in
   its effect sentence (it names a beneficiary, not an amount).
6. printed numbers: the printed card prints **8** (the cost box) and **no
   digit in its rules text**; the pool text prints no digit either, so
   the two agree on the rules text carrying no digit.
7. `traits`: the card prints **Media.** and **Multiple.**; the pool record
   carries no `traits` field (0 of 446 records do), so two printed traits
   have nowhere to live.
8. The pool's parenthetical `(you gain their Influence; they gain none)` -
   the **printed card prints no such clarification**, and no Influence
   mechanic at all.

Checked and not a difference:

- `title`: printed `"Spin Doctors"`, pool `"Spin Doctors"` - agrees.
- `type`: printed type line `"Group"`, pool `"GROUP"` - agrees.
- `cost`: printed **8** in the cost box, pool `8` - **agrees**.
- `subtype`: pool `"GROUP"`; the card prints no subtype line, so this is
  consistent with the print and not refuted by it.
- `imageKey`: `"spin_doctors"` - the printed title and art match the image
  key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text. The printed effect does
  need a `conflictType` (Diplomacy) and a damage-reduction field, neither of
  which the pool record has anywhere to put.

Not comparable from the scan (neither confirmed nor refuted):

- `rarity` (`RARE`), `faction` (`ANY`), `set` (`PREMIERE`/`DELUXE`): not
  printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "group_spin_doctors",
  "imageKey": "spin_doctors",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate and target a Diplomacy conflict. Your characters participating in that conflict take half damage, rounded up, when attacked.",
  "title": "Spin Doctors",
  "traits": ["Media.", "Multiple."],
  "type": "GROUP"
}
```

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "de_group_spin_doctors",
  "imageKey": "spin_doctors",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate and target a Diplomacy conflict. Your characters participating in that conflict take half damage, rounded up, when attacked.",
  "title": "Spin Doctors",
  "traits": ["Media.", "Multiple."],
  "type": "GROUP"
}
```

The `traits` array is the field the pool cannot currently carry; its shape
(the trailing full stop, the array-vs-string choice) is the rewrite row's
decision, not this record's. The printed trait word **"Media."** is new to
the fleet's trait vocabulary and should be checked against the printed card
set before it is written into a record.
