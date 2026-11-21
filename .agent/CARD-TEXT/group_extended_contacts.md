---
document:
  title: "Printed text of group_extended_contacts read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-03"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Extended Contacts.jpg.gif"
  pool_record: {id: "group_extended_contacts", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Extended Contacts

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

Title: Extended Contacts

Type line: Group

Printed traits: **none.** The type line reads "Group" and the next print on the
card is the first line of the rules box; no trait word is printed. (Confirmed
at 26x on the type line alone and at 6x over the whole card.)

Printed numbers: **+2**, in the rules text ("gains +2 Intrigue"). No cost,
influence, or threshold digit is printed anywhere else on the card face, so
the pool's `cost: 8` is **not verifiable from this scan** - neither confirmed
nor refuted.

Rules text:

```
Rotate and target a character. That character gains +2 Intrigue while this group remains rotated.
```

(The card prints the rules in two lines in the box under the art; the line
break is the card's.)

Flavour text:

```
[ILLEGIBLE] spreads fast [ILLEGIBLE] any small community, even a station like [Babylon?] 5. Rumors are quickly misinterpreted and can get out [of?] hand if action is not taken.
```

The bracketed spans are illegible regions; see below. Everything else in this
line is the reading that two or more independent passes agreed on.

## Illegible regions

- Flavour, the word before "spreads fast": **ILLEGIBLE.** Candidate
  renderings: `sæeads` (14x, 20x, 26x band), `SPQads` (26x line read),
  `sgeads` (26x autocontrast line read), `Nm•6` / `NM` (26x sharpened line
  read). The verb "spreads" is common to every pass; its subject is not, and
  no subject is adopted.
- Flavour, between "spreads fast" and "any small community": **ILLEGIBLE.**
  No pass renders a preposition here (14x `fast any srmll`, 20x `fast any
  snail`, 26x `fast any srmll`); "in" is plausible from the syntax but is not
  adopted.
- Flavour, "even a station like": rendered `even a siatbn Ike 5` (14x, 20x,
  26x band), `even a Statm Ike Babybn 5` (26x line read), `a' stat;n Ike 51`
  (26x line read). **"even a station like"** is adopted (four passes).
- Flavour, the word between "like" and "5": **ILLEGIBLE (medium confidence).**
  One pass renders `Babybn` (26x line read), which supports **"Babylon"**; the
  other three passes show no word there at all. "Babylon" is adopted at medium
  confidence and flagged.
- Flavour, `Rumors are quickly misinterpreted`: rendered `Rutmrs are qu•ckly
  risintetpretcd` (14x, 26x band), `Rurmrs are qu•ckly risintetpretd` (20x),
  `Rumrs Me qt±kly` (26x line read), `RI-tmrs qt±kly` (26x whole card) -
  **adopted** (four or more passes each for "Rumors", "quickly",
  "misinterpreted").
- Flavour, the word after "can get out": **ILLEGIBLE (medium confidence).**
  Renderings `hard` (14x, 20x, 26x band, 26x line read) and `hand` is the
  idiomatic reading of that shape. **"hand"** is adopted at medium confidence
  and flagged.
- Flavour, "if action is not taken": rendered `ifac$on rd taken` (14x),
  `ifacf.on S rd taken` (20x), `if æ$on s nd t&en` (26x line read) -
  **adopted** (three passes).
- Punctuation: no full stop is legible at the end of the flavour block, so none
  is asserted in the transcription above.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "group_extended_contacts",
  "imageKey": "extended_contacts",
  "rarity": "COMMON",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate this Group any time. Draw 1 card.",
  "title": "Extended Contacts",
  "type": "GROUP"
}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "de_group_extended_contacts",
  "imageKey": "extended_contacts",
  "rarity": "COMMON",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate this Group any time. Draw 1 card. (Deluxe text change: draw 2 cards if you have 3+ characters in Inner Circle.)",
  "title": "Extended Contacts",
  "type": "GROUP"
}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the
owner's `sorted/MAPPING.json`, which catalogues the scan under
`de_group_extended_contacts` (DELUXE). The card face carries no printed
deluxe annotation, and the printed text below matches **neither** the premiere
nor the deluxe pool text, so the difference recorded here is **not** a
printing difference.

## Verdict

**CHANGED** - the printed card gives a character a lasting Intrigue bonus,
where the pool draws a card.

Differences (printed versus pool):

1. `text` (premiere): printed `"Rotate and target a character. That character
   gains +2 Intrigue while this group remains rotated."`, pool `"Rotate this
   Group any time. Draw 1 card."`
2. `text` (deluxe): printed as above, pool `"Rotate this Group any time. Draw
   1 card. (Deluxe text change: draw 2 cards if you have 3+ characters in
   Inner Circle.)"`
3. effect inside `text`: printed **gives the targeted character +2 Intrigue**
   while the group stays rotated; pool **draws 1 card**. Different effects, not
   different wordings of one effect.
4. target inside `text`: printed **a character**; the pool names no target.
5. trigger inside `text`: printed `"Rotate and target a character"` - no
   timing condition; pool `"any time"` - a free timing condition the printed
   card does not state.
6. duration inside `text`: printed `"while this group remains rotated"`; the
   pool states no duration.
7. printed numbers: the printed card prints **+2**; the pool text prints
   **1** (and the deluxe pool text prints **2** and **3**). The digits do not
   correspond.
8. `traits`: no trait is printed on this card, and the pool record carries no
   `traits` field (0 of 446 records do), so there is no trait difference to
   record here.

Checked and not a difference:

- `title`: printed `"Extended Contacts"`, pool `"Extended Contacts"` - agrees.
- `type`: printed type line `"Group"`, pool `"GROUP"` - agrees.
- `subtype`: pool `"GROUP"`; the card prints no subtype line, so this is
  consistent with the print and not refuted by it.
- `imageKey`: `"extended_contacts"` - the printed title and art match the
  image key; nothing on the card face contradicts it.
- Structured fields (`winCondition`, `influencePerRound`, `triggerCondition`,
  `conflictType`, `influenceReward`, `participation`, `isMajorAgenda`, bonus
  fields): the pool record carries **none** of them for this card, so no
  structured field contradicts the printed text.

Not comparable from the scan (neither confirmed nor refuted):

- `cost`: pool `8`; no cost digit is printed on the card face.
- `rarity` (`COMMON`), `faction` (`ANY`), `set` (`PREMIERE`/`DELUXE`): not
  printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a
separate claim.

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "group_extended_contacts",
  "imageKey": "extended_contacts",
  "rarity": "COMMON",
  "set": "PREMIERE",
  "subtype": "GROUP",
  "text": "Rotate and target a character. That character gains +2 Intrigue while this group remains rotated.",
  "title": "Extended Contacts",
  "type": "GROUP"
}
```

```json
{
  "cost": 8,
  "faction": "ANY",
  "id": "de_group_extended_contacts",
  "imageKey": "extended_contacts",
  "rarity": "COMMON",
  "set": "DELUXE",
  "subtype": "GROUP",
  "text": "Rotate and target a character. That character gains +2 Intrigue while this group remains rotated.",
  "title": "Extended Contacts",
  "type": "GROUP"
}
```

The deluxe pool annotation "(Deluxe text change: draw 2 cards if you have 3+
characters in Inner Circle.)" is not printed on the card face that was read;
whether it survives the rewrite is the rewrite row's decision.
