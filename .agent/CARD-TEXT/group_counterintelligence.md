---
document:
  title: "Printed text of group_counterintelligence read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-03"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\CounterIntelligence.jpg.gif"
  pool_record: {id: "group_counterintelligence", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Counterintelligence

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

Title: Counterintelligence

Type line: Group

Printed numbers: **none.** No cost, influence, or threshold digit is printed
anywhere on the card face; the rules text prints no digits either (it says
"half damage, rounded up"). The pool's `cost: 8` is therefore **not
verifiable from this scan** - it is neither confirmed nor refuted.

Printed traits: **Multiple.**

Rules text:

```
Rotate and target an Intrigue conflict
Your characters participating in that conflict take half damage, rounded up, when attacked.
```

(The card prints the rules in two lines in the box under the art; the line
break is the card's, and no full stop is legible at the end of the first line.)

Flavour text:

```
Because Psi Corps telepaths are [ILLEGIBLE] to [ILLEGIBLE], even a telepath, anyone can [ILLEGIBLE]. Scanning a person's mind can reveal sensitive and confidential information.
```

The bracketed spans are illegible regions; see below. Everything else in this
line is the reading that two or more independent passes agreed on.

## Illegible regions

- Flavour, the span between "telepaths are" and ", even a telepath":
  **ILLEGIBLE.** Candidate renderings: `ere.jgh to viti.nly myme` (14x),
  `ervogh to S'åt3.nIy myme` (20x), `erx»gh to viti.nly myase` (6x whole card),
  `ero-Qh` (26x line read), `to viti.nly myme, åvcn teköths` (26x line read).
  The verb after "are" and the word(s) after "to" never resolve to the same
  token shapes across passes, so nothing is adopted for the whole span. The
  phrase almost certainly contains a verb of the "strong enough to ..." shape,
  but that is an inference from the token lengths and is **not** asserted here.
- Flavour, the span between "anyone can" and "Scanning": **ILLEGIBLE.**
  Candidate renderings: `an unvet;rg doubt* *jent` (14x), `an unset;rg *jent`
  (20x), `an unwttk•o &obt9 *jent` (6x), `an unb*trg &obo Särnirg` (26x).
  Two readings - `doubt*`/`&obt9` -> "doubt"/"about" - and one word ending
  `*jent`/`Särnirg` recur, but no two passes agree on the same pair, so the
  span is left open.
- Flavour, the word between "reveal" and "and confidential information":
  **ILLEGIBLE (medium confidence).** Renderings `sensi*aq.o` (14x), `sensi•o`
  (20x), `sensito` (6x), `tigh}/` (26x line read). "sensitive" is adopted
  because three passes share the `sensi` stem.
- Flavour, `Scanning a person's mind`: rendered `Särnirg`/`Scarnirg`/`Samirg`
  and `a person•s mind`/`a pers)nes mind`/`a rerson•s mind`; **"Scanning a
  person's mind"** is adopted (three passes each for both words).
- Flavour, `confidential information`: rendered `corfdential iqfotrratjcct`,
  `c.or$dentäl`, `c.orfdentäl infotrratjccc`; **adopted** (two or more passes
  each).
- Punctuation: no full stop is legible at the end of the flavour block, so none
  is asserted in the transcription above.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "group_counterintelligence",
  "imageKey": "counterintelligence",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate this Group during any Intrigue conflict. Add 3 to your Intrigue total.",
  "title": "Counterintelligence",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "de_group_counterintelligence",
  "imageKey": "counterintelligence",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate this Group during any Intrigue conflict. Add 3 to your Intrigue total.",
  "title": "Counterintelligence",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_counterintelligence` (DELUXE). The card face carries no printed
deluxe annotation, and the printed text below matches **neither** the premiere
nor the deluxe pool text (the two pool texts are identical here), so the
difference recorded here is **not** a printing difference.

## Verdict

**CHANGED** - the printed card's effect is a different effect from the pool's,
and the printed trait "Multiple." has no pool field to live in.

Differences (printed versus pool):

1. `text` (premiere): printed `"Rotate and target an Intrigue conflict. Your
   characters participating in that conflict take half damage, rounded up,
   when attacked."`, pool `"Rotate this Group during any Intrigue conflict.
   Add 3 to your Intrigue total."`
2. `text` (deluxe): printed as above, pool `"Rotate this Group during any
   Intrigue conflict. Add 3 to your Intrigue total."` - identical to the
   premiere pool text, and equally different from the print.
3. effect inside `text`: printed **reduces damage taken** by the player's
   characters in the target conflict (half, rounded up); pool **adds 3 to the
   player's Intrigue total**. These are different game effects, not different
   wordings of one effect.
4. trigger inside `text`: printed `"Rotate and target an Intrigue conflict"`,
   pool `"Rotate this Group during any Intrigue conflict"` - the printed card
   makes the conflict the *target* of the rotation, the pool makes it the
   timing condition.
5. scope inside `text`: printed `"Your characters participating in that
   conflict"` - the effect is bounded to characters taking part; the pool
   statement is unbounded and applies to the conflict in general.
6. `traits`: printed **"Multiple."** - the pool record has **no `traits` field
   at all** (0 of 446 records in `premiere.json` carry one), so a printed
   trait that the card shows and the pool cannot express is a finding in its
   own right.
7. printed numbers: the pool text carries the digit **"3"**; the card prints
   **no digits**, and the quantity it prints instead is "half damage, rounded
   up".

Checked and not a difference:

- `title`: printed `"Counterintelligence"`, pool `"Counterintelligence"` -
  agrees.
- `type`: printed type line `"Group"`, pool `"GROUP"` - agrees.
- `subtype`: pool `"GROUP"`; the card prints no subtype line, so this is
  consistent with the print and not refuted by it.
- `imageKey`: `"counterintelligence"` - the printed title and art match the
  image key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text. Note that the printed text
  does describe a conflict type (Intrigue), which the pool's
  `conflictType`-shaped field - absent here - would otherwise need to carry.

Not comparable from the scan (neither confirmed nor refuted):

- `cost`: pool `8`; no cost digit is printed on the card face.
- `rarity` (`RARE`), `faction` (`ANY`), `set` (`PREMIERE`/`DELUXE`): not
  printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "group_counterintelligence",
  "imageKey": "counterintelligence",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate and target an Intrigue conflict. Your characters participating in that conflict take half damage, rounded up, when attacked.",
  "title": "Counterintelligence",
  "traits": ["Multiple."],
  "type": "GROUP"
}
```

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "de_group_counterintelligence",
  "imageKey": "counterintelligence",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate and target an Intrigue conflict. Your characters participating in that conflict take half damage, rounded up, when attacked.",
  "title": "Counterintelligence",
  "traits": ["Multiple."],
  "type": "GROUP"
}
```

The `traits` array is the field the pool cannot currently carry; its shape
(the trailing full stop, the array-vs-string choice) is the rewrite row's
decision, not this record's.
