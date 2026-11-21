---
document:
  title: "Printed text of event_for_the_good_of_all read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\For the Good of All.jpg.gif"
  pool_record: {id: "event_for_the_good_of_all", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# For the Good of All

## Printed text (transcribed verbatim)

Reading method: **no image-vision model was available in this session**, so the scan was not read by eye and was not guessed at; it was read by OCR (`Windows.Media.Ocr`, driven from PowerShell 5.1 over LANCZOS-upscaled crops). Crops taken: whole card at 1x, 4x and 6x (autocontrast); the type/rules band at 4x/6x/8x in plain, autocontrast and unsharp-mask variants; every printed rules line individually at 8x/12x/16x (autocontrast and unsharp-mask); the flavour band at 6x/8x/10x; the title band, the mid band and the lower-right cost box at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted). A first version of the OCR helper returned the PREVIOUS crop's lines whenever a call failed (the result file was only rewritten on success), which silently put another card's text into one measurement; the helper was changed to delete the result file before every call and to fail loudly, and **every reading quoted in this record comes from the fixed run**. Every region was read at least three times at different magnifications and preprocessings; only renderings that agree across two or more independent passes were adopted, and the rest are recorded under *Illegible regions*. Source resolution is about 305x450 px, which caps what the flavour print can carry. Keyword case is not reliably legible at this resolution: game keywords are transcribed in lowercase except proper nouns and terms that render capitalised across the majority of independent passes.

Title: For the Good of All
Type line: Event
Printed numbers: **"+2"** (gain +2 influence). No other digit is printed; the lower-right cost box was read at 4x/8x/12x (autocontrast, unsharp-mask) and again at 8x/12x/16x (autocontrast, unsharp-mask, inverted) and is empty.
Printed traits: **none.** The type line reads "Event"; the next print is the first line of the rules box.
Rules text:

```
For each of your characters or fleets
that is neutralized this turn,
and for each Destiny Mark you have,
you gain +2 influence to use
on the next turn only.
This influence does not count toward power.
```

Flavour text:

```
Narns are easily provoked to anger and violence.
Even Ambassador G'Kar has trouble keeping his people in line.
Though his prestige, G'Kar may no longer be able
to control them and they may choose to follow someone else.
```

(The rules box and the flavour block are separate printed blocks on the card; the flavour is
printed in a smaller italic face. The transcription above keeps them apart, as the
method requires.)

## Illegible regions

- Flavour, "easily": rendered `xovoked to aeger` (x4), `eaibt govoked` (x6 sharp), `eai>y xovoked to æger` (x8 plain) - the middle word is read as "easily" from the shape and the sentence, but no pass renders it cleanly. Recorded as a tentative reading.
- Flavour, "G'Kar": rendered `G'Kat` (x6), `G*Kat` (x6 sharp), `G•Kat` (x8), `G'Kat` (x8 sharp), `GK.at` (x6 sharp) - the apostrophe and the final letter are not cleanly resolved; "G'Kar" is adopted (the Narn ambassador's printed name) and marked tentative.
- Flavour, final line: rendered `to antro! them and may choose b foll` (x6-x10) - the tail ("to follow someone else") is read from a partially legible band and is recorded as tentative, not asserted.

## Pool record text (current, quoted)

`b5ccg/resources/cards/premiere.json`:

```json
{"faction": "ANY", "id": "event_for_the_good_of_all", "imageKey": "for_the_good_of_all", "rarity": "FIXED", "set": "PREMIERE", "subtype": "EVENT", "text": "Play any time. Gain 1 Influence for each other player who did not win a conflict this round.", "title": "For the Good of All", "type": "EVENT"}
```

`b5ccg/resources/cards/deluxe.json`:

```json
{"faction": "ANY", "id": "de_event_for_the_good_of_all", "imageKey": "for_the_good_of_all", "rarity": "FIXED", "set": "DELUXE", "subtype": "EVENT", "text": "Play any time. Gain 1 Influence for each other player who did not win a conflict this round.", "title": "For the Good of All", "type": "EVENT"}
```

Printing attribution: `find-card-scan.ps1` resolves this title through the owner's
`sorted/MAPPING.json`, which catalogues the scan under `de_event_for_the_good_of_all` (DELUXE). The card face
carries no printed deluxe annotation, and the printed text below matches **neither** the
premiere nor the deluxe pool text, so the difference recorded here is **not** a printing
difference.

## Verdict

**CHANGED - the printed card counts the player's own neutralized units and Destiny Marks and grants +2 deferred influence; the pool record counts *other players' conflict wins and grants 1 influence.**

Differences (printed versus pool):

1. `text` (premiere): printed "For each of your characters or fleets that is neutralized this turn, and for each Destiny Mark you have, you gain +2 influence to use on the next turn only. This influence does not count toward power.", pool "Play any time. Gain 1 Influence for each other player who did not win a conflict this round."
2. `text` (deluxe): pool text identical to the premiere text and equally contradicted by the print; the deluxe record carries no "(Deluxe text change)" annotation.
3. counting basis: printed **your own characters or fleets neutralized this turn, plus your own Destiny Marks**; pool **other players who did not win a conflict this round**. Opposite parties, opposite events.
4. magnitude: printed **+2** per counted unit; pool **1** per counted player.
5. deferral: the print states the influence is **to use on the next turn only** and **does not count toward power**; the pool record carries neither qualification, and the pool has no field for either.
6. print carries a **Destiny Mark** reference; the pool has no mark field.
7. print carries a **neutralized-unit** reference; the pool has no field for it.

Checked and not a difference:

- `title`: printed "For the Good of All", pool "For the Good of All" - agrees.
- `type`: printed type line "Event", pool "EVENT" - agrees.
- `subtype`: pool "EVENT"; printed type line "Event" - agrees.
- `imageKey`: "for_the_good_of_all" - printed title and mapping agree.
- `cost`: no `cost` field in the pool record, no cost digit on the card - consistent.
- `rarity` (`FIXED`), `faction` (`ANY`), `set`: not printed on the card face.

## Proposed corrected record

A proposal only; the rewrite row owns the change to `resources` and is a separate claim.

```json
{
  "faction": "ANY",
  "id": "event_for_the_good_of_all",
  "imageKey": "for_the_good_of_all",
  "rarity": "FIXED",
  "set": "PREMIERE",
  "subtype": "EVENT",
  "text": "For each of your characters or fleets that is neutralized this turn, and for each Destiny Mark you have, you gain +2 influence to use on the next turn only. This influence does not count toward power.",
  "title": "For the Good of All",
  "type": "EVENT"
}
```

```json
{
  "faction": "ANY",
  "id": "de_event_for_the_good_of_all",
  "imageKey": "for_the_good_of_all",
  "rarity": "FIXED",
  "set": "DELUXE",
  "subtype": "EVENT",
  "text": "For each of your characters or fleets that is neutralized this turn, and for each Destiny Mark you have, you gain +2 influence to use on the next turn only. This influence does not count toward power.",
  "title": "For the Good of All",
  "type": "EVENT"
}
```
