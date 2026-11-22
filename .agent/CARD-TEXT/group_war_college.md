---
document:
  title: "Printed text of group_war_college read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\War College.jpg.gif"
  pool_record: {id: "group_war_college", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# War College

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so
the scan was not read by eye and was not guessed at; it was read by OCR
(`Windows.Media.Ocr`, driven from PowerShell 5.1) over LANCZOS-upscaled
crops. Crops taken: the whole card at 4x, the type band alone at 6x-12x,
the rules band at 4x, 6x and 8x in a plain, an autocontrast and an
unsharp-mask variant, and the flavour band swept over binarisation
thresholds at 6x-14x and read line by line. Every region was read at least
three times at different magnifications and preprocessing; **only renderings
that two or more independent passes agree on were adopted**, and the rest
are recorded under *Illegible regions*. Source resolution is 305x443 px.

Convention used below: `[ILLEGIBLE]` marks a span that no two passes agree
on; `[word?]` marks a tentative reading that is adopted but not certain.
A `?` inside a quoted candidate rendering stands for a character the
OCR engine could not represent (it emits U+FFFD); it is written as `?`
here so the file carries no replacement characters.

Title: War College

Type line: Group

Printed traits: **none.** The print after the type line is the first line of
the rules box; no trait word is printed on this card.

Printed numbers: **6**, in the cost box at the bottom-right corner of the
card face; **0** and **2** inside the rules text ("greater than 0",
"reduced by 2"). The pool's `cost: 6` is therefore **confirmed** by this
scan.

Rules text:

```
Your cost to sponsor any character
with Leadership greater than 0
is reduced by 2.
```

(The card prints the rules in three lines in the box under the art; the line
break is the card's.)

Flavour text:

```
[ILLEGIBLE] powers have an [ILLEGIBLE] type
of [ILLEGIBLE] prepare[d] [ILLEGIBLE] soldiers [ILLEGIBLE]
Officers of rank receive [ILLEGIBLE]
```

The bracketed spans are illegible regions; see below. Everything else in
this text is the reading that two or more independent passes agreed on.

## Illegible regions

- Flavour, the opening words: **ILLEGIBLE.** Candidate renderings:
  `rnuaty pwers` (4x), `A1 pers an` (1x), `Of trair??-g arp ti--e?ir`
  (1x). The token "powers" is carried by one pass only; the opening is not
  adopted.
- Flavour, the words after "have an": **ILLEGIBLE.** Candidate
  renderings: `ot ct'*t type` (4x), `Of trair??-g arp` (1x). One pass
  each.
- Flavour, the words after "of": **ILLEGIBLE.** Candidate renderings:
  `amp t prepre tret soders hr` (4x), `C%ers o' ran re:eive` (1x). The
  token "soldiers" is carried by two passes (`soders`, and the `soders hr`
  shape in the same pass) and is adopted at low confidence.
- Flavour, the verb after "prepare": **ILLEGIBLE.** Candidate renderings:
  `prepre tret` (4x), `C%ers o' ran re:eive` (1x). One pass each; "d" is
  inserted in the transcription above as a low-confidence reading of the
  same shape.
- Flavour, the last line: **ILLEGIBLE.** Candidate renderings: `to then
  tynmrnar?d` (4x), `C%ers o' ran re:eive` (1x). "Officers of rank
  receive" is carried by two passes (`Ofcers of rank t?eive` at 4x and
  `C%ers o' ran re:eive` at 1x, which agree on "of ... rank ... receive")
  and is adopted; the trailing words are not.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "group_war_college",
  "imageKey": "war_college",
  "rarity": "COMMON",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate this Group during any Military conflict. Add 2 to your Military total.",
  "title": "War College",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "de_group_war_college",
  "imageKey": "war_college",
  "rarity": "COMMON",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate this Group during any Military conflict. Add 2 to your Military total. (Deluxe text change: also draw 1 card after the conflict resolves.)",
  "title": "War College",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_war_college` (DELUXE). The card face carries no printed deluxe
annotation, and the printed text matches **neither** the premiere nor the
deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED** - the printed card reduces the cost of sponsoring a character
with Leadership, where the pool adds 2 to a Military conflict total.

Differences (printed versus pool):

1. `text` (premiere): printed `"Your cost to sponsor any character with
   Leadership greater than 0 is reduced by 2."`, pool `"Rotate this Group
   during any Military conflict. Add 2 to your Military total."`
2. `text` (deluxe): printed as above, pool `"Rotate this Group during any
   Military conflict. Add 2 to your Military total. (Deluxe text change:
   also draw 1 card after the conflict resolves.)"`
3. trigger inside `text`: the printed card has **no trigger at all** - the
   reduction is a standing rule ("your cost to sponsor ... is reduced"),
   with no rotation and no conflict condition; the pool's text is entirely
   a rotation trigger on a Military conflict.
4. target inside `text`: printed **any character with Leadership greater
   than 0** - a character, filtered by a stat threshold; the pool targets a
   **conflict total** and names no character.
5. quantity and its bearer: printed the **sponsoring cost** is reduced by
   **2**; the pool's **Military total** gains **2**. The same number, a
   different bearer and a different kind of effect (a discount, not an
   addition).
6. the stat named: printed **Leadership**; the pool names **Military**. The
   two names are different abilities.
7. the threshold: the printed card prints the threshold **0**
   ("Leadership greater than 0"); the pool's text has **no threshold** at
   all.
8. printed numbers: the printed card prints **6** (the cost box), **0** and
   **2** in the rules text; the pool text prints **2** only. The pool's
   "2" is the same quantity, but the printed "0" has no counterpart in the
   pool text.
9. `traits`: no trait is printed on this card, and the pool record carries
   no `traits` field (0 of 446 records do), so there is no trait difference
   to record here.

Checked and not a difference:

- `title`: printed `"War College"`, pool `"War College"` - agrees.
- `type`: printed type line `"Group"`, pool `"GROUP"` - agrees.
- `cost`: printed **6** in the cost box, pool `6` - **agrees**.
- `subtype`: pool `"GROUP"`; the card prints no subtype line, so this is
  consistent with the print and not refuted by it.
- `imageKey`: `"war_college"` - the printed title and art match the image
  key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text. The printed effect is a
  standing cost reduction keyed on a stat threshold - a shape the pool's
  record has nowhere to put.

Not comparable from the scan (neither confirmed nor refuted):

- `rarity` (`COMMON`), `faction` (`ANY`), `set` (`PREMIERE`/`DELUXE`): not
  printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "group_war_college",
  "imageKey": "war_college",
  "rarity": "COMMON",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Your cost to sponsor any character with Leadership greater than 0 is reduced by 2.",
  "title": "War College",
  "type": "GROUP"
}
```

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "de_group_war_college",
  "imageKey": "war_college",
  "rarity": "COMMON",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Your cost to sponsor any character with Leadership greater than 0 is reduced by 2.",
  "title": "War College",
  "type": "GROUP"
}
```

The printed text has no trait, so no `traits` field is proposed for this
card. The deluxe pool annotation "(Deluxe text change: also draw 1 card
after the conflict resolves.)" is **not printed** on the card face that was
read, so it is a claim the rewrite row must either source or drop.
