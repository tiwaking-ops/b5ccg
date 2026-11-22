---
document:
  title: "Printed text of event_hidden_knowledge read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Hidden Knowledge.jpg.gif"
  pool_record: {id: "event_hidden_knowledge", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Hidden Knowledge

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the scan was not read by eye and was not guessed at; it was read by OCR (`Windows.Media.Ocr`, driven from PowerShell 5.1 over LANCZOS-upscaled crops). Crops taken: whole card at 1x, 4x and 6x (autocontrast); the type/rules band at 4x/6x/8x in plain, autocontrast and unsharp-mask variants; every printed rules line individually at 8x/12x/16x (autocontrast and unsharp-mask); the flavour band at 6x/8x/10x; the title band, the mid band and the lower-right cost box at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted). A first version of the OCR helper returned the PREVIOUS crop's lines whenever a call failed (the result file was only rewritten on success), which silently put another card's text into one measurement; the helper was changed to delete the result file before every call and to fail loudly, and **every reading quoted in this record comes from the fixed run**. Every region was read at least three times at different magnifications and preprocessings; only renderings that agree across two or more independent passes were adopted, and the rest are recorded under *Illegible regions*. Source resolution is about 305x450 px, which caps what the flavour print can carry. Keyword case is not reliably legible at this resolution: game keywords are transcribed in lowercase except proper nouns and terms that render capitalised across the majority of independent passes.

Title: Hidden Knowledge
Type line: Event
Printed numbers: **"2"** (Requires 2 Vorlon Marks to play) and **"5"** (Apply up to 5 influence per player). No cost digit; the lower-right cost box was read at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted) and is empty.
Printed traits: **none.** The type line reads "Event"; the next print is the first line of the rules box.
Rules text:

```
Requires 2 Vorlon Marks to play.
Apply up to 5 influence per player.
You may look at a number of cards from the top of
each player's deck equal to the amount of influence
you applied for that player.
Replace the cards in any order you desire.
```

Flavour text:

```
"I am studying,"
```

(The rules box and the flavour block are separate printed blocks on the card; the flavour is
printed in a smaller italic face. The transcription above keeps them apart, as the
method requires.)

## Illegible regions

- Flavour, the single line: rendered `•l am studyirg.•` (1x), `am sudying:` (x12 auto), "I am studying,\"" (x12 sharp), `•l am sudyirg,•` (x16 auto) - the words agree across passes; the surrounding quotation marks and the final punctuation are not reliably resolved, so the line is transcribed with the quotation marks and marked as the only print on the card in that band.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{"faction": "ANY", "id": "event_hidden_knowledge", "imageKey": "hidden_knowledge", "rarity": "FIXED", "set": "PREMIERE", "subtype": "EVENT", "text": "Play any time. Look at one opponent's hand. You may discard one card from it.", "title": "Hidden Knowledge", "type": "EVENT"}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{"faction": "ANY", "id": "de_event_hidden_knowledge", "imageKey": "hidden_knowledge", "rarity": "FIXED", "set": "DELUXE", "subtype": "EVENT", "text": "Play any time. Look at one opponent's hand. You may discard one card from it.", "title": "Hidden Knowledge", "type": "EVENT"}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the owner's
`sorted/MAPPING.json`, which catalogues the scan under `de_event_hidden_knowledge` (DELUXE). The card face
carries no printed deluxe annotation, and the printed text below matches **neither** the
premiere nor the deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED - the printed card is a Vorlon-mark-gated, influence-bought deck-peek effect; the pool record is an opponent-hand look-and-discard effect.**

Differences (printed versus pool):

1. `text` (premiere): printed "Requires 2 Vorlon Marks to play. Apply up to 5 influence per player. You may look at a number of cards from the top of each player's deck equal to the amount of influence you applied for that player. Replace the cards in any order you desire.", pool "Play any time. Look at one opponent's hand. You may discard one card from it."
2. `text` (deluxe): pool text identical to the premiere text and equally contradicted by the print; the deluxe record carries no "(Deluxe text change)" annotation.
3. play requirement: printed **Requires 2 Vorlon Marks to play**; pool **Play any time**.
4. scope: printed **every player's deck** (the count is set per player, by influence applied); pool **one opponent's hand**.
5. price: printed **apply up to 5 influence per player** - the card spends influence to see; the pool record has no influence cost and no reward.
6. permitted action: printed **replace the cards in any order you desire**; pool **you may discard one card from it**.
7. the print mentions a **Vorlon Mark** requirement; the pool record has no mark field.

Checked and not a difference:

- `title`: printed "Hidden Knowledge", pool "Hidden Knowledge" - agrees.
- `type`: printed type line "Event", pool "EVENT" - agrees.
- `subtype`: pool "EVENT"; printed type line "Event" - agrees.
- `imageKey`: "hidden_knowledge" - printed title and mapping agree.
- `cost`: no `cost` field in the pool record, no cost digit on the card - consistent.
- `rarity` (`FIXED`), `faction` (`ANY`), `set`: not printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a separate claim.

```json
{
  "faction": "ANY",
  "id": "event_hidden_knowledge",
  "imageKey": "hidden_knowledge",
  "rarity": "FIXED",
  "set": "PREMIERE",
  "subtype": "EVENT",
  "text": "Requires 2 Vorlon Marks to play. Apply up to 5 influence per player. You may look at a number of cards from the top of each player's deck equal to the amount of influence you applied for that player. Replace the cards in any order you desire.",
  "title": "Hidden Knowledge",
  "type": "EVENT"
}
```

```json
{
  "faction": "ANY",
  "id": "de_event_hidden_knowledge",
  "imageKey": "hidden_knowledge",
  "rarity": "FIXED",
  "set": "DELUXE",
  "subtype": "EVENT",
  "text": "Requires 2 Vorlon Marks to play. Apply up to 5 influence per player. You may look at a number of cards from the top of each player's deck equal to the amount of influence you applied for that player. Replace the cards in any order you desire.",
  "title": "Hidden Knowledge",
  "type": "EVENT"
}
```
