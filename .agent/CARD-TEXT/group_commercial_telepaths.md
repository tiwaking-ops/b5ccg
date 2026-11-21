---
document:
  title: "Printed text of group_commercial_telepaths read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-03"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Commercial Telepaths.jpg.gif"
  pool_record: {id: "group_commercial_telepaths", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Commercial Telepaths

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the
scan was not read by eye and was not guessed at; it was read by OCR
(`Windows.Media.Ocr` driven from PowerShell 5.1 over LANCZOS-upscaled crops).
Crops taken: whole card at 6x, type line alone at 26x, and the type/rules band
and the flavour band at 14x/20x/26x, each in a plain and an autocontrast and
unsharp-mask variant; the flavour was additionally segmented into individual
print lines and re-read at 26x. Every region was read at least three times at
different magnifications and preprocessing; only renderings that agree across
independent passes were adopted, and the rest are recorded under *Illegible
regions*. Source resolution is 305x445 px, which caps what the flavour print
can carry.

Convention used below: `[ILLEGIBLE]` marks a span that no two passes agree
on; `[word?]` marks a tentative reading that is adopted but not certain.

Title: Commercial Telepaths

Type line: Group

Printed numbers: **none.** No cost, influence, or threshold digit is printed
anywhere on the card face; the rules text prints no digits either (it says
"half his Psi, rounded up"). The pool's `cost: 6` is therefore **not
verifiable from this scan** - it is neither confirmed nor refuted.

Printed traits: **Multiple.**

Rules text:

```
Rotate this group and target a character who is not targeted by Commercial Telepaths.
That character gains a bonus to his Diplomacy equal to half his Psi, rounded up, while this group remains rotated.
```

(The card prints the rules in two lines in the box under the art; the line
break is the card's, and no full stop is legible at the end of the first line.)

Flavour text:

```
The commercial division of the Psi Corps trains telepaths of lesser ability to provide services for a fee. On Babylon 5, commercial telepaths [will often?] participate in a business transaction to ensure that both sides are honest.
```

The bracketed span is an illegible region; see below. Everything else in this
line is the reading that two or more independent passes agreed on.

## Illegible regions

- Flavour, the span between "commercial telepaths" and "participate":
  **ILLEGIBLE.** Candidate renderings across passes: `tol+9ths` (6x whole card),
  `corymrcid` / `wyvnercid` (20x and 26x, which fold the whole span into one
  garbled token), `Otto-` (26x line read). The reading **"will often"** is
  adopted on the strength of the single pass that separates it
  (`convnotc* tol+9ths`), and it is marked here because one supporting pass is
  not two. Treated at 14x/20x/26x plain, autocontrast, and unsharp-mask; the
  source print is too small to settle it.
- Flavour, the span "trains telepaths **of lesser ability** to provide
  services": **ILLEGIBLE (medium confidence).** Candidate renderings:
  `ot lessee ±Tlty` (20x), `les« idity` (26x), and one 6x pass that drops the
  words entirely. "of lesser ability" is adopted because two passes produce the
  same token shapes (`lessee`/`les«` + `±Tlty`/`idity`), but the middle word
  may be "laser" rather than "lesser".
- Flavour, final word: rendered `tw•est`, `hnst`, `tw•æst`. **"honest"**
  adopted (two passes).
- Punctuation: no full stop is legible at the end of any flavour line, so none
  is asserted in the transcription above.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "group_commercial_telepaths",
  "imageKey": "commercial_telepaths",
  "rarity": "UNCOMMON",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate this Group and choose a Character not already affected by this Group. For as long as this Group stays rotated, that Character adds half its Psi (rounded up) to its Diplomacy.",
  "title": "Commercial Telepaths",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "de_group_commercial_telepaths",
  "imageKey": "commercial_telepaths",
  "rarity": "UNCOMMON",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate this Group and choose a Character. For as long as this Group stays rotated, that Character adds half its Psi (rounded up) to its Diplomacy. (Deluxe rules change: may choose any Character, including opponents'.)",
  "title": "Commercial Telepaths",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_commercial_telepaths` (DELUXE). The card face carries no printed
deluxe annotation, and the printed text below matches **neither** the premiere
nor the deluxe pool text, so the difference recorded here is **not** a
printing difference.

## Verdict

**CHANGED** - the printed rules text differs from the pool text in every
sentence, and the printed trait "Multiple." has no pool field to live in.

Differences (printed versus pool):

1. `text` (premiere): printed `"Rotate this group and target a character who
   is not targeted by Commercial Telepaths. That character gains a bonus to
   his Diplomacy equal to half his Psi, rounded up, while this group remains
   rotated."`, pool `"Rotate this Group and choose a Character not already
   affected by this Group. For as long as this Group stays rotated, that
   Character adds half its Psi (rounded up) to its Diplomacy."`
2. `text` (deluxe): printed as above, pool `"Rotate this Group and choose a
   Character. For as long as this Group stays rotated, that Character adds
   half its Psi (rounded up) to its Diplomacy. (Deluxe rules change: may choose
   any Character, including opponents'.)"` - the printed target restriction
   ("who is not targeted by Commercial Telepaths") appears in neither pool
   text.
3. target condition inside `text`: printed `"target a character who is not
   targeted by Commercial Telepaths"`, premiere pool `"choose a Character not
   already affected by this Group"` - different condition, and the printed one
   names the card rather than the Group.
4. effect inside `text`: printed `"gains a bonus to his Diplomacy equal to
   half his Psi, rounded up"`, pool `"adds half its Psi (rounded up) to its
   Diplomacy"` - the printed wording ties the bonus to the target's Psi and
   says "his"; the pool wording is a different sentence about the same
   quantity.
5. duration inside `text`: printed `"while this group remains rotated"`, pool
   `"For as long as this Group stays rotated"` - equivalent in effect, different
   in wording; recorded because the diff is field-and-wording level.
6. `traits`: printed **"Multiple."** - the pool record has **no `traits` field
   at all** (0 of 446 records in `premiere.json` carry one), so a printed
   trait that the card shows and the pool cannot express is a finding in its
   own right.
7. capitalisation inside `text`: printed `"group"`/`"character"` in lower case,
   pool `"Group"`/`"Character"` capitalised throughout.

Checked and not a difference:

- `title`: printed `"Commercial Telepaths"`, pool `"Commercial Telepaths"` -
  agrees.
- `type`: printed type line `"Group"`, pool `"GROUP"` - agrees.
- `subtype`: pool `"GROUP"`; the card prints no subtype line, so this is
  consistent with the print and not refuted by it.
- `imageKey`: `"commercial_telepaths"` - the printed title and art match the
  image key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text. The printed behaviour
  (rotate-and-target plus a lasting bonus) is carried by the pool only as
  prose.

Not comparable from the scan (neither confirmed nor refuted):

- `cost`: pool `6`; no cost digit is printed on the card face.
- `rarity` (`UNCOMMON`), `faction` (`ANY`), `set` (`PREMIERE`/`DELUXE`): not
  printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "group_commercial_telepaths",
  "imageKey": "commercial_telepaths",
  "rarity": "UNCOMMON",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate this group and target a character who is not targeted by Commercial Telepaths. That character gains a bonus to his Diplomacy equal to half his Psi, rounded up, while this group remains rotated.",
  "title": "Commercial Telepaths",
  "traits": ["Multiple."],
  "type": "GROUP"
}
```

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "de_group_commercial_telepaths",
  "imageKey": "commercial_telepaths",
  "rarity": "UNCOMMON",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate this group and target a character who is not targeted by Commercial Telepaths. That character gains a bonus to his Diplomacy equal to half his Psi, rounded up, while this group remains rotated.",
  "title": "Commercial Telepaths",
  "traits": ["Multiple."],
  "type": "GROUP"
}
```

The `traits` array is the field the pool cannot currently carry; its shape
(the trailing full stop, the array-vs-string choice) is the rewrite row's
decision, not this record's.
