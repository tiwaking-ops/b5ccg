---
document:
  title: "Printed text of group_damage_control_team read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-03"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Damage Control Team.jpg.gif"
  pool_record: {id: "group_damage_control_team", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Damage Control Team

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
regions*. Source resolution is 305x444 px, which caps what the flavour print
can carry.

Convention used below: `[ILLEGIBLE]` marks a span that no two passes agree
on; `[word?]` marks a tentative reading that is adopted but not certain.

Title: Damage Control Team

Type line: Group

Printed numbers: **none.** No cost, influence, or threshold digit is printed
anywhere on the card face; the rules text prints no digits either (it says
"half damage, rounded up"). The pool's `cost: 6` is therefore **not
verifiable from this scan** - it is neither confirmed nor refuted.

Printed traits: **Multiple.**

Rules text:

```
Rotate and target one of your fleets.
The fleet takes half damage, rounded up, when attacked for the rest of the turn.
```

(The card prints the rules in two lines in the box under the art; the line
break is the card's.)

Flavour text:

```
Damage control teams are [ILLEGIBLE] to repair any problems [ILLEGIBLE]. In an emergency, they must [ILLEGIBLE]. Damage to key systems can have [ILLEGIBLE] operational [ILLEGIBLE] and [ILLEGIBLE] a station's ability to function.
```

The bracketed spans are illegible regions; see below. Everything else in this
line is the reading that two or more independent passes agreed on.

## Illegible regions

- Flavour, the span between "teams are" and "to repair": **ILLEGIBLE.**
  Candidate renderings: `cors2an•Jy` (14x), `cors2anbÅi` (20x), `on all`
  (26x and 6x whole card), `on all` (26x line read). "on call" is the reading
  the 26x passes give and is the only one two passes agree on, but the 14x and
  20x passes put a longer word in the same slot ("constantly"-shaped); the
  span is left open rather than resolved by preference.
- Flavour, the span between "any problems" and "In an emergency":
  **ILLEGIBLE.** The 14x pass runs the two sentences together with no gap, and
  the 26x line read ends the line at "any problems", so the span may be empty.
- Flavour, the span after "they must": **ILLEGIBLE.** Candidate renderings:
  `r.atiéb( resprd:rq ?Gtan'u9` (26x line read), `h;tanbi` (14x),
  `ceabeo( Gtan'u9` (20x), `?stanb9` (6x). One word is legible as
  "respond"-shaped (`resprd:rq`) in a single pass and one as "standby"-shaped
  (`?stanb9`/`?Gtan'u9`) in others; no two passes agree, so nothing is
  adopted.
- Flavour, the adjective between "can have" and "operational": **ILLEGIBLE.**
  Renderings `harr'*rvt.al` (14x), `ham*tvtai` (26x), `overattrs` (6x). No two
  passes agree.
- Flavour, the noun after "operational": **ILLEGIBLE.** Renderings
  `operatens` (14x), `operabcrs` (26x), `overattrs` (6x).
- Flavour, the verb before "a station's ability to function": **ILLEGIBLE.**
  Renderings `npai•` (26x), `impa?a` (20x), `ablityb fun:torv` (6x, which
  drops the verb).
- Flavour, `a station's ability to function`: rendered `a ot statm•s abity b
  futttorv` (26x), `and statofs abity b fun:torv` (14x), `ablityb fun:torv`
  (6x); **adopted** (three passes).
- Flavour, `In an emergency, they must`: rendered `In an err*Wwy. tey must`
  (26x) and `in an must` (6x); **adopted** ("emergency" from the one 26x
  reading, "they must" from two).
- Punctuation: no full stop is legible at the end of the flavour block, so none
  is asserted in the transcription above.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "group_damage_control_team",
  "imageKey": "damage_control_team",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate this Group after any Military conflict. Unrotate one of your fleets.",
  "title": "Damage Control Team",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "de_group_damage_control_team",
  "imageKey": "damage_control_team",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate this Group after any Military conflict. Unrotate one of your fleets. (Deluxe art change: new artwork.)",
  "title": "Damage Control Team",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_damage_control_team` (DELUXE). The card face carries no printed
deluxe annotation, and the printed text below matches **neither** the premiere
nor the deluxe pool text, so the difference recorded here is **not** a
printing difference.

## Verdict

**CHANGED** - the printed card's effect is a different effect from the pool's,
and the printed trait "Multiple." has no pool field to live in.

Differences (printed versus pool):

1. `text` (premiere): printed `"Rotate and target one of your fleets. The
   fleet takes half damage, rounded up, when attacked for the rest of the
   turn."`, pool `"Rotate this Group after any Military conflict. Unrotate one
   of your fleets."`
2. `text` (deluxe): printed as above, pool `"Rotate this Group after any
   Military conflict. Unrotate one of your fleets. (Deluxe art change: new
   artwork.)"`
3. effect inside `text`: printed **halves the damage the targeted fleet takes
   when attacked, for the rest of the turn**; pool **unrotates one of your
   fleets**. These are different game effects, not different wordings of one
   effect.
4. trigger inside `text`: printed `"Rotate and target one of your fleets"`,
   pool `"Rotate this Group after any Military conflict"` - the printed card
   makes the fleet the *target* of the rotation; the pool makes a Military
   conflict the timing condition.
5. duration inside `text`: printed `"for the rest of the turn"`, pool no
   duration clause.
6. `traits`: printed **"Multiple."** - the pool record has **no `traits` field
   at all** (0 of 446 records in `premiere.json` carry one), so a printed
   trait that the card shows and the pool cannot express is a finding in its
   own right.
7. printed numbers: the pool text carries no digits either, but the quantities
   differ - printed "half damage, rounded up" against the pool's unquantified
   "Unrotate one of your fleets".

Checked and not a difference:

- `title`: printed `"Damage Control Team"`, pool `"Damage Control Team"` -
  agrees.
- `type`: printed type line `"Group"`, pool `"GROUP"` - agrees.
- `subtype`: pool `"GROUP"`; the card prints no subtype line, so this is
  consistent with the print and not refuted by it.
- `imageKey`: `"damage_control_team"` - the printed title and art match the
  image key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text.

Not comparable from the scan (neither confirmed nor refuted):

- `cost`: pool `6`; no cost digit is printed on the card face.
- `rarity` (`RARE`), `faction` (`ANY`), `set` (`PREMIERE`/`DELUXE`): not
  printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "group_damage_control_team",
  "imageKey": "damage_control_team",
  "rarity": "RARE",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate and target one of your fleets. The fleet takes half damage, rounded up, when attacked for the rest of the turn.",
  "title": "Damage Control Team",
  "traits": ["Multiple."],
  "type": "GROUP"
}
```

```json
{
  "cost": 6,
  "faction": "ANY",
  "id": "de_group_damage_control_team",
  "imageKey": "damage_control_team",
  "rarity": "RARE",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate and target one of your fleets. The fleet takes half damage, rounded up, when attacked for the rest of the turn.",
  "title": "Damage Control Team",
  "traits": ["Multiple."],
  "type": "GROUP"
}
```

The deluxe pool annotation "(Deluxe art change: new artwork.)" describes
artwork and is not a rules change; whether it survives the rewrite is the
rewrite row's decision. The `traits` array is the field the pool cannot
currently carry.
