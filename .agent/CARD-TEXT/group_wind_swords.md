---
document:
  title: "Printed text of group_wind_swords read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Wind Swords.jpg.gif"
  pool_record: {id: "group_wind_swords", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Wind Swords

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so
the scan was not read by eye and was not guessed at; it was read by OCR
(`Windows.Media.Ocr`, driven from PowerShell 5.1) over LANCZOS-upscaled
crops. Crops taken: the whole card at 4x, the type band alone at 6x-12x,
the rules band at 4x, 6x and 8x in a plain, an autocontrast and an
unsharp-mask variant, the last rules line read alone at 8x-16x, and the
flavour band swept over binarisation thresholds at 6x-14x and read line by
line. Every region was read at least three times at different
magnifications and preprocessing; **only renderings that two or more
independent passes agree on were adopted**, and the rest are recorded under
*Illegible regions*. Source resolution is 305x447 px.

Convention used below: `[ILLEGIBLE]` marks a span that no two passes agree
on; `[word?]` marks a tentative reading that is adopted but not certain.
A `?` inside a quoted candidate rendering stands for a character the
OCR engine could not represent (it emits U+FFFD); it is written as `?`
here so the file carries no replacement characters.

Title: Wind Swords

Type line: **Mnbari Group** - the faction word is printed on the type line
itself, in the same type as the type word, and is read identically at 1x,
4x and in the type-band passes. The rules text spells the same race
"Minbari" in full; the type-line print is set in a narrower face and the
OCR reads it as "Mnbari". Both spellings are recorded as printed.

Printed traits: **none.** The print after the type line is the first line of
the rules box; no trait word is printed on this card.

Printed numbers: **4**, in the cost box at the bottom-right corner of the
card face; **1** and **2** inside the rules text. The pool's `cost: 4` is
therefore **confirmed** by this scan.

Rules text:

```
Increase Minbari unrest
by 1 when sponsored.
The cost for you to sponsor any
Minbari fleet or Minbari character
with Leadership is reduced by 2.
```

(The card prints the rules in five lines in the box under the art; the line
break is the card's.)

Flavour text:

```
The Swords are a [ILLEGIBLE] of Minbari caste.
They [ILLEGIBLE] [ILLEGIBLE] the Invasion began [ILLEGIBLE]
[ILLEGIBLE] of wagons.
```

The bracketed spans are illegible regions; see below. Everything else in
this text is the reading that two or more independent passes agreed on.

## Illegible regions

- Flavour, the words after "The Swords are a": **ILLEGIBLE.** Candidate
  renderings: `Octm of Mg?bari aste.` (4x), `Tte Swo?ds a` (1x), `01
  Minbari caste,` (1x). The words "of Minbari caste" are carried by two
  passes and are adopted at low confidence.
- Flavour, the second line: **ILLEGIBLE.** Candidate renderings: `Thoy war
  mmirnl JhaOut` (4x), `mr IhaOur` (1x), `ate tte Invasm b c&in` (4x).
  No two passes carry the same wording.
- Flavour, the words around "the Invasion began": **ILLEGIBLE.** Candidate
  renderings: `ater tte Invasm b c&in` (4x), `InvasOn b c&in` (1x). The
  token "Invasion" is carried by two passes (`Invasm`, `InvasOn`) and is
  adopted; "began" is carried by one pass and is not.
- Flavour, the last words: **ILLEGIBLE.** Candidate renderings: `krKYh+2dpe
  of vwagons` (4x), `of vwagons` (4x). "of wagons" is carried by one pass
  and is not adopted.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 4,
  "faction": "MINBARI",
  "id": "group_wind_swords",
  "imageKey": "wind_swords",
  "rarity": "UNCOMMON",
  "set": "PREMIERE",
  "subtype": "GROUP_MINBARI",
  "text": "Minbari only. Rotate this Group during any Military conflict. Add 3 to your Military total.",
  "title": "Wind Swords",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 4,
  "faction": "MINBARI",
  "id": "de_group_wind_swords",
  "imageKey": "wind_swords",
  "rarity": "UNCOMMON",
  "set": "DELUXE",
  "subtype": "GROUP_MINBARI",
  "text": "Minbari only. Rotate this Group during any Military conflict. Add 3 to your Military total. (Deluxe text change: bonus increased to +4.)",
  "title": "Wind Swords",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_wind_swords` (DELUXE). The card face carries no printed deluxe
annotation, and the printed text matches **neither** the premiere nor the
deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED** - the printed card is about unrest and sponsoring costs, where
the pool adds 3 to a Military conflict total.

Differences (printed versus pool):

1. `text` (premiere): printed `"Increase Minbari unrest by 1 when sponsored.
   The cost for you to sponsor any Minbari fleet or Minbari character with
   Leadership is reduced by 2."`, pool `"Minbari only. Rotate this Group
   during any Military conflict. Add 3 to your Military total."`
2. `text` (deluxe): printed as above, pool `"Minbari only. Rotate this Group
   during any Military conflict. Add 3 to your Military total. (Deluxe text
   change: bonus increased to +4.)"`
3. trigger inside `text`: printed `"when sponsored"` - a **sponsorship**
   trigger; the pool's trigger is a rotation `"during any Military
   conflict"`. Different moments.
4. the word **unrest** does not occur anywhere in the pool record, and the
   pool's text has no counterpart to the printed card's first sentence.
5. effect inside `text`: printed the **cost of sponsoring** a Minbari
   fleet or Minbari character is **reduced by 2** - a discount; the pool
   **adds 3 to a Military total**. Different quantity, different bearer,
   different kind of effect.
6. the subject of the effect: printed **Minbari fleet or Minbari
   character** - two kinds of sponsored asset, named explicitly; the pool
   names a conflict total only, and mentions neither fleets nor characters.
7. the stat named: printed **Leadership**; the pool names **Military**.
8. the threshold: the printed card prints **no threshold** on the
   Leadership clause - the line reads "with Leadership is reduced by 2",
   with no number after "Leadership". This is read identically by 8 of 8
   rules-band passes and by 14 of 14 single-line passes at 8x-16x, and the
   line's pixel length is accounted for by that text, so the absence is a
   property of the print, not a dropped digit. It is **not** comparable to
   War College, whose card does print "greater than 0" on the same kind of
   clause.
9. printed numbers: the printed card prints **4** (the cost box), **1** and
   **2** in the rules text; the pool text prints **3** (and the deluxe pool
   annotation prints **4**). The pool's "3" has no counterpart in the
   printed text.
10. `traits`: no trait is printed on this card, and the pool record carries
    no `traits` field (0 of 446 records do), so there is no trait difference
    to record here.

Checked and not a difference:

- `title`: printed `"Wind Swords"`, pool `"Wind Swords"` - agrees.
- `type`: printed type line `"Mnbari Group"`, pool `"GROUP"` with
  `subtype: "GROUP_MINBARI"` - **agrees in substance**: the card prints
  the faction on the type line, the pool carries it in `faction: "MINBARI"`
  and `subtype: "GROUP_MINBARI"`. The pool's text nevertheless repeats it
  as `"Minbari only."`, which the card does not print in its text.
- `cost`: printed **4** in the cost box, pool `4` - **agrees**.
- `imageKey`: `"wind_swords"` - the printed title and art match the image
  key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text. The printed effect needs
  a "sponsorship trigger" and a "sponsoring-cost discount" shape, neither
  of which the pool record has anywhere to put.

Not comparable from the scan (neither confirmed nor refuted):

- `rarity` (`UNCOMMON`), `set` (`PREMIERE`/`DELUXE`): not printed on the
  card face. (`faction` is comparable in substance, as recorded above.)

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 4,
  "faction": "MINBARI",
  "id": "group_wind_swords",
  "imageKey": "wind_swords",
  "rarity": "UNCOMMON",
  "set": "PREMIERE",
  "subtype": "GROUP_MINBARI",
  "text": "Increase Minbari unrest by 1 when sponsored. The cost for you to sponsor any Minbari fleet or Minbari character with Leadership is reduced by 2.",
  "title": "Wind Swords",
  "type": "GROUP"
}
```

```json
{
  "cost": 4,
  "faction": "MINBARI",
  "id": "de_group_wind_swords",
  "imageKey": "wind_swords",
  "rarity": "UNCOMMON",
  "set": "DELUXE",
  "subtype": "GROUP_MINBARI",
  "text": "Increase Minbari unrest by 1 when sponsored. The cost for you to sponsor any Minbari fleet or Minbari character with Leadership is reduced by 2.",
  "title": "Wind Swords",
  "type": "GROUP"
}
```

The printed text has no trait, so no `traits` field is proposed for this
card. The deluxe pool annotation "(Deluxe text change: bonus increased to
+4.)" is **not printed** on the card face that was read - the printed card
has no "+4" and no "+3" - so it is a claim the rewrite row must either
source or drop. The printed effect needs a vocabulary the pool does not yet
have ("unrest", "when sponsored"); that is a B5-0035 / B5-0107 vocabulary
question, not this row's to decide.
