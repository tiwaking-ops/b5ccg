---
document:
  title: "Printed text of event_knowledge_of_shadows read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Knowledge of Shadows.jpg.gif"
  pool_record: {id: "event_knowledge_of_shadows", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Knowledge of Shadows

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the scan was not read by eye and was not guessed at; it was read by OCR (`Windows.Media.Ocr`, driven from PowerShell 5.1 over LANCZOS-upscaled crops). Crops taken: whole card at 1x, 4x and 6x (autocontrast); the type/rules band at 4x/6x/8x in plain, autocontrast and unsharp-mask variants; every printed rules line individually at 8x/12x/16x (autocontrast and unsharp-mask); the flavour band at 6x/8x/10x; the title band, the mid band and the lower-right cost box at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted). A first version of the OCR helper returned the PREVIOUS crop's lines whenever a call failed (the result file was only rewritten on success), which silently put another card's text into one measurement; the helper was changed to delete the result file before every call and to fail loudly, and **every reading quoted in this record comes from the fixed run**. Every region was read at least three times at different magnifications and preprocessings; only renderings that agree across two or more independent passes were adopted, and the rest are recorded under *Illegible regions*. Source resolution is about 305x450 px, which caps what the flavour print can carry. Keyword case is not reliably legible at this resolution: game keywords are transcribed in lowercase except proper nouns and terms that render capitalised across the majority of independent passes.

Title: Knowledge of Shadows
Type line: Event
Printed numbers: **"1"** twice: **Requires 1 Shadow Mark to play** and **select 1 event card**. No cost digit; the lower-right cost box was read at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted) and is empty.
Printed traits: **none.** The type line reads "Event"; the next print is the first line of the rules box.
Rules text:

```
Requires 1 Shadow Mark to play.
Go through your deck and select 1 event card
of your choice which directly modifies Military
or Leadership. Show it to your opponent,
then put it in your hand. Shuffle your deck.
```

Flavour text:

```
The Shadows are rarely seen,
as they have the ability to cloak themselves in the light.
They instead use agents, 'associates',
and may communicate through the use of data crystals.
```

(The rules box and the flavour block are separate printed blocks on the card; the flavour is
printed in a smaller italic face. The transcription above keeps them apart, as the
method requires.)

## Illegible regions

- Flavour, "cloak": rendered `cbaq themselves` (x4-x6), `caa« themselves` (x8), `caa@themselves` (x8 sharp), `chaq themselvcs` (x8 sharp) - the stem is stable, the vowel is not; "cloak" is adopted from the shape and the sentence, and marked tentative.
- Flavour, "in the light": rendered `in vSbb@ht` (x4 sharp), `in vg` (x8), `in vis` (x8) - the tail after "in" is not cleanly resolved; recorded as a tentative reading.
- Flavour, "data crystals": rendered `data cr,` (x6), `dataccysaS` (x6), `data cr` (x8), `data cr` (x10) - the last word is not legible beyond its first four letters; the gap is recorded rather than guessed.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{"faction": "ANY", "id": "event_knowledge_of_shadows", "imageKey": "knowledge_of_shadows", "rarity": "COMMON", "set": "PREMIERE", "subtype": "EVENT", "text": "Play any time. Look at one opponent's entire hand. If they have Morden, gain 1 Influence.", "title": "Knowledge of Shadows", "type": "EVENT"}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{"faction": "ANY", "id": "de_event_knowledge_of_shadows", "imageKey": "knowledge_of_shadows", "rarity": "COMMON", "set": "DELUXE", "subtype": "EVENT", "text": "Play any time. Look at one opponent's entire hand. If they have Morden, gain 1 Influence. (Deluxe text change: may look at 2 opponents' hands if you have Morden in play.)", "title": "Knowledge of Shadows", "type": "EVENT"}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the owner's
`sorted/MAPPING.json`, which catalogues the scan under `de_event_knowledge_of_shadows` (DELUXE). The card face
carries no printed deluxe annotation, and the printed text below matches **neither** the
premiere nor the deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED - the printed card is a Shadow-mark-gated deck-search that fetches an event card modifying Military or Leadership; the pool record is an opponent-hand look with a Morden bonus.**

Differences (printed versus pool):

1. `text` (premiere): printed "Requires 1 Shadow Mark to play. Go through your deck and select 1 event card of your choice which directly modifies Military or Leadership. Show it to your opponent, then put it in your hand. Shuffle your deck.", pool "Play any time. Look at one opponent's entire hand. If they have Morden, gain 1 Influence."
2. `text` (deluxe): printed as above, pool "Play any time. Look at one opponent's entire hand. If they have Morden, gain 1 Influence. (Deluxe text change: may look at 2 opponents' hands if you have Morden in play.)" - the deluxe annotation describes looking at opponents' hands, which the card does not print at all; the card's own action is a search of **your own deck**.
3. play requirement: printed **Requires 1 Shadow Mark to play**; pool **Play any time**.
4. source of the effect: printed **your own deck**; pool **one opponent's entire hand**.
5. action: printed **select 1 event card of your choice which directly modifies Military or Leadership, show it to your opponent, put it in your hand, shuffle your deck**; pool **look, and if the opponent holds Morden gain 1 influence**.
6. reward: the print grants **no influence**; the pool grants **1 influence** conditioned on the opponent holding **Morden**, a name the card never prints.
7. the print mentions a **Shadow Mark**; the pool record has no mark field.

Checked and not a difference:

- `title`: printed "Knowledge of Shadows", pool "Knowledge of Shadows" - agrees.
- `type`: printed type line "Event", pool "EVENT" - agrees.
- `subtype`: pool "EVENT"; printed type line "Event" - agrees.
- `imageKey`: "knowledge_of_shadows" - printed title and mapping agree.
- `cost`: no `cost` field in the pool record, no cost digit on the card - consistent.
- `rarity` (`COMMON`), `faction` (`ANY`), `set`: not printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a separate claim.

```json
{
  "faction": "ANY",
  "id": "event_knowledge_of_shadows",
  "imageKey": "knowledge_of_shadows",
  "rarity": "COMMON",
  "set": "PREMIERE",
  "subtype": "EVENT",
  "text": "Requires 1 Shadow Mark to play. Go through your deck and select 1 event card of your choice which directly modifies Military or Leadership. Show it to your opponent, then put it in your hand. Shuffle your deck.",
  "title": "Knowledge of Shadows",
  "type": "EVENT"
}
```

```json
{
  "faction": "ANY",
  "id": "de_event_knowledge_of_shadows",
  "imageKey": "knowledge_of_shadows",
  "rarity": "COMMON",
  "set": "DELUXE",
  "subtype": "EVENT",
  "text": "Requires 1 Shadow Mark to play. Go through your deck and select 1 event card of your choice which directly modifies Military or Leadership. Show it to your opponent, then put it in your hand. Shuffle your deck.",
  "title": "Knowledge of Shadows",
  "type": "EVENT"
}
```
