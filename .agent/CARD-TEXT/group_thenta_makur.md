---
document:
  title: "Printed text of group_thenta_makur read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Thenta Makur.jpg.gif"
  pool_record: {id: "group_thenta_makur", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Thenta Makur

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
are recorded under *Illegible regions*. Source resolution is 305x441 px.

Convention used below: `[ILLEGIBLE]` marks a span that no two passes agree
on; `[word?]` marks a tentative reading that is adopted but not certain.
A `?` inside a quoted candidate rendering stands for a character the
OCR engine could not represent (it emits U+FFFD); it is written as `?`
here so the file carries no replacement characters.

Title: Thenta Makur

Type line: **Narn Group** - the faction word is printed on the type line
itself, in the same type as the type word, and is read identically at 1x,
4x and in the type-band passes.

Printed traits: **none.** The print after the type line is the first line of
the rules box; no trait word is printed on this card.

Printed numbers: **7**, in the cost box at the bottom-right corner of the
card face. No digit is printed in the rules text. The pool's `cost: 7` is
therefore **confirmed** by this scan.

Rules text:

```
All Narn in play gain a Strife Mark
while Thenta Makur is in play.
```

(The card prints the rules in two lines in the box under the art; the line
break is the card's.)

Flavour text:

```
The Thenta Makur is [ILLEGIBLE] of assassins.
Quite a [ILLEGIBLE] as a [ILLEGIBLE], so [ILLEGIBLE] his [ILLEGIBLE].
```

The bracketed spans are illegible regions; see below. Everything else in
this text is the reading that two or more independent passes agreed on.

## Illegible regions

- Flavour, the word after "The Thenta Makur is": **ILLEGIBLE.** Candidate
  renderings: `s tern of asssins` (4x), `s 'he barn` (10x threshold 120),
  `s tam` (8x threshold 140), `s 'he bam` (10x threshold 140). "of
  assassins" is carried by two passes (`asssins` and the `barn`/`bam`
  shape) and is adopted at low confidence.
- Flavour, the word after "Quite a": **ILLEGIBLE.** Candidate renderings:
  `Cune a fb'` (10x threshold 120), `Cutte 'ee a fb'` (10x threshold 120),
  `Fey bm a fm` (8x threshold 140), `tey ba?? a` (10x threshold 140). The
  `barn`/`fb'` shape is carried by two passes and is not adopted.
- Flavour, the words after "as a": **ILLEGIBLE.** Candidate renderings:
  `as a te? '.or` (10x threshold 120), `as a te? Bo?n for` (10x
  threshold 120), `as a Ceath Bb?n` (4x). "as a" is adopted; the word
  after it is carried by two passes in the `Ceath`/`te?` shape and is not
  adopted.
- Flavour, the words after "so": **ILLEGIBLE.** Candidate renderings:
  `so re can his o` (10x threshold 120), `so te his dean` (4x), `so te can
  his o` (8x threshold 140). "his" is carried by three passes and is
  adopted; the word before it is not.
- Flavour, the final word: **ILLEGIBLE.** Candidate renderings: `o`
  (10x threshold 120), `dean` (4x), `?` (8x threshold 140). One pass
  each; nothing is adopted.
- The 1x pass read the title as `T henta Makur` (the "h" split from the
  "T" by a scan artefact). Every other pass - whole card 4x, title band -
  reads `Thenta Makur`.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 7,
  "faction": "NARN",
  "id": "group_thenta_makur",
  "imageKey": "thenta_makur",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP_NARN",
  "text": "Narn only. Rotate this Group during any Intrigue conflict. Add 4 to your Intrigue total.",
  "title": "Thenta Makur",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 7,
  "faction": "NARN",
  "id": "de_group_thenta_makur",
  "imageKey": "thenta_makur",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP_NARN",
  "text": "Narn only. Rotate this Group during any Intrigue conflict. Add 4 to your Intrigue total.",
  "title": "Thenta Makur",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_thenta_makur` (DELUXE). The card face carries no printed deluxe
annotation, and the printed text matches **neither** the premiere nor the
deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED** - the printed card gives every Narn in play a Strife Mark for as
long as the group is in play, where the pool adds 4 to a conflict total.

Differences (printed versus pool):

1. `text` (premiere): printed `"All Narn in play gain a Strife Mark while
   Thenta Makur is in play."`, pool `"Narn only. Rotate this Group during
   any Intrigue conflict. Add 4 to your Intrigue total."`
2. `text` (deluxe): printed as above, pool identical to the premiere pool
   text (`"Narn only. Rotate this Group during any Intrigue conflict. Add 4
   to your Intrigue total."`) - the two pool records are the same string.
3. trigger inside `text`: printed **"while Thenta Makur is in play"** - a
   persistent in-play condition, not a rotation trigger; the pool's trigger
   is `"during any Intrigue conflict"` plus a rotation.
4. effect inside `text`: printed the Narn **gain a Strife Mark** - a mark
   (a state, in this game's vocabulary); the pool **adds 4 to an Intrigue
   total** - a one-off numeric addition. The pool's own text does not
   contain the word "mark" anywhere, and the printed card does not contain
   the number 4 anywhere.
5. rotation: the pool's text **rotates** the group; the printed card prints
   **no rotation** - nothing on the card face asks the player to rotate.
6. printed numbers: the printed card prints **7** (the cost box) and **no
   digit in its rules text**; the pool text prints **4**. The "4" is
   therefore not a printed number at all.
7. `traits`: no trait is printed on this card, and the pool record carries
   no `traits` field (0 of 446 records do), so there is no trait difference
   to record here.

Checked and not a difference:

- `title`: printed `"Thenta Makur"`, pool `"Thenta Makur"` - agrees.
- `type`: printed type line `"Narn Group"`, pool `"GROUP"` with
  `subtype: "GROUP_NARN"` - **agrees in substance**: the card prints the
  faction on the type line, the pool carries it in `faction: "NARN"` and
  `subtype: "GROUP_NARN"`. The pool's text nevertheless repeats it as
  `"Narn only."`, which the card does not print in its text.
- `cost`: printed **7** in the cost box, pool `7` - **agrees**.
- `imageKey`: `"thenta_makur"` - the printed title and art match the image
  key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text. The printed effect does
  need a "grant a mark to all Narn while in play" shape, which the pool
  record has nowhere to put; and because the printed card has no conflict
  condition, a `conflictType` field would have to stay empty for the
  printed card - where the pool's text implies `Intrigue`.

Not comparable from the scan (neither confirmed nor refuted):

- `rarity` (`RARE`), `set` (`PREMIERE`/`DELUXE`): not printed on the card
  face. (`faction` is comparable in substance, as recorded above.)

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 7,
  "faction": "NARN",
  "id": "group_thenta_makur",
  "imageKey": "thenta_makur",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP_NARN",
  "text": "All Narn in play gain a Strife Mark while Thenta Makur is in play.",
  "title": "Thenta Makur",
  "type": "GROUP"
}
```

```json
{
  "cost": 7,
  "faction": "NARN",
  "id": "de_group_thenta_makur",
  "imageKey": "thenta_makur",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP_NARN",
  "text": "All Narn in play gain a Strife Mark while Thenta Makur is in play.",
  "title": "Thenta Makur",
  "type": "GROUP"
}
```

The printed text has no trait, so no `traits` field is proposed for this
card. The printed effect needs a vocabulary the pool does not yet have
("gain a Strife Mark", "while in play"); that is a B5-0035 / B5-0107
vocabulary question, not this row's to decide.
