---
document:
  title: "Printed text of event_intrigues_mature read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Intrigues Mature.jpg.gif"
  pool_record: {id: "event_intrigues_mature", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Intrigues Mature

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the scan was not read by eye and was not guessed at; it was read by OCR (`Windows.Media.Ocr`, driven from PowerShell 5.1 over LANCZOS-upscaled crops). Crops taken: whole card at 1x, 4x and 6x (autocontrast); the type/rules band at 4x/6x/8x in plain, autocontrast and unsharp-mask variants; every printed rules line individually at 8x/12x/16x (autocontrast and unsharp-mask); the flavour band at 6x/8x/10x; the title band, the mid band and the lower-right cost box at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted). A first version of the OCR helper returned the PREVIOUS crop's lines whenever a call failed (the result file was only rewritten on success), which silently put another card's text into one measurement; the helper was changed to delete the result file before every call and to fail loudly, and **every reading quoted in this record comes from the fixed run**. Every region was read at least three times at different magnifications and preprocessings; only renderings that agree across two or more independent passes were adopted, and the rest are recorded under *Illegible regions*. Source resolution is about 305x450 px, which caps what the flavour print can carry. Keyword case is not reliably legible at this resolution: game keywords are transcribed in lowercase except proper nouns and terms that render capitalised across the majority of independent passes.

Title: Intrigues Mature
Type line: Event
Printed numbers: **none.** The rules box prints no digit - no cost, no threshold, no count. The lower-right cost box was read at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted) and is empty.
Printed traits: **none.** The type line reads "Event"; the next print is the first line of the rules box.
Rules text:

```
All players may use Intrigue
to support or oppose
a target Diplomacy conflict.
```

Flavour text:

```
When the Technomages pass through Babylon 5,
they create their own temporary quarters in it.
This affords them a certain degree of
protection, though they have their own unique
security precautions in place.
```

(The rules box and the flavour block are separate printed blocks on the card; the flavour is
printed in a smaller italic face. The transcription above keeps them apart, as the
method requires.)

## Illegible regions

- Flavour, "protection": rendered `tilem a cettai degree Of` (1x), `them a cettah degree of` (x4), `p til` (x12 auto), `'ds them a cettait) degree of p til` (x12 sharp) - the word after "degree of" is not cleanly resolved. "protection" is a tentative reading; the rest of the line is recorded as read.
- Flavour, "though": rendered `a?mogh` (x6), `a?hoogh` (x8 sharp) - the shape is consistent; "though" adopted.
- Flavour, "security precautions in place": rendered `securåy precautons in pbce.` (x6), `secuffy precaulons in piace.` (x10) - "security precautions in place" adopted; the renderings agree on every word.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{"faction": "ANY", "id": "event_intrigues_mature", "imageKey": "intrigues_mature", "rarity": "COMMON", "set": "PREMIERE", "subtype": "EVENT", "text": "Play any time. Draw 2 cards.", "title": "Intrigues Mature", "type": "EVENT"}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{"faction": "ANY", "id": "de_event_intrigues_mature", "imageKey": "intrigues_mature", "rarity": "COMMON", "set": "DELUXE", "subtype": "EVENT", "text": "Play any time. Draw 2 cards.", "title": "Intrigues Mature", "type": "EVENT"}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the owner's
`sorted/MAPPING.json`, which catalogues the scan under `de_event_intrigues_mature` (DELUXE). The card face
carries no printed deluxe annotation, and the printed text below matches **neither** the
premiere nor the deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED - the printed card lets all players spend Intrigue to support or oppose a target Diplomacy conflict; the pool record says draw 2 cards.**

Differences (printed versus pool):

1. `text` (premiere): printed "All players may use Intrigue to support or oppose a target Diplomacy conflict.", pool "Play any time. Draw 2 cards."
2. `text` (deluxe): pool text identical to the premiere text and equally contradicted by the print; the deluxe record carries no "(Deluxe text change)" annotation.
3. effect: printed **a window in which all players may spend Intrigue to support or oppose a target Diplomacy conflict**; pool **draw 2 cards**. Nothing in the print draws a card.
4. the print names a **conflict type** (Diplomacy) and a **support/oppose** action; the pool record has no `conflictType` field, no `participation` field and no text naming either.
5. the print states **no play timing**; the pool text opens with "Play any time".
6. the pool's "2" is not printed anywhere on the card; the card's rules text contains no digit at all.

Checked and not a difference:

- `title`: printed "Intrigues Mature", pool "Intrigues Mature" - agrees.
- `type`: printed type line "Event", pool "EVENT" - agrees.
- `subtype`: pool "EVENT"; printed type line "Event" - agrees.
- `imageKey`: "intrigues_mature" - printed title and mapping agree.
- `cost`: no `cost` field in the pool record, no cost digit on the card - consistent.
- `rarity` (`COMMON`), `faction` (`ANY`), `set`: not printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a separate claim.

```json
{
  "faction": "ANY",
  "id": "event_intrigues_mature",
  "imageKey": "intrigues_mature",
  "rarity": "COMMON",
  "set": "PREMIERE",
  "subtype": "EVENT",
  "text": "All players may use Intrigue to support or oppose a target Diplomacy conflict.",
  "title": "Intrigues Mature",
  "type": "EVENT"
}
```

```json
{
  "faction": "ANY",
  "id": "de_event_intrigues_mature",
  "imageKey": "intrigues_mature",
  "rarity": "COMMON",
  "set": "DELUXE",
  "subtype": "EVENT",
  "text": "All players may use Intrigue to support or oppose a target Diplomacy conflict.",
  "title": "Intrigues Mature",
  "type": "EVENT"
}
```
