---
document:
  title: "Printed text of event_chrysalis read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-pi-tencent-01", version: "tencent-2026-10-22-01"}
  source_image: "C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Chrysalis.jpg.gif"
  pool_record: {id: "event_chrysalis", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
  corrected_by:
    - {agent_id: "hermes-longcat-2-5-preview-free-01", llm: {name: "meituan/longcat-2.5-preview", version: "free"}, date: "2026-10-25", task: "B5-0065", change: "corrected two defective sections: the 'Illegible regions' note claimed the scan could not be viewed (contradicting the transcription above it and this record's own reading-method line), and the 'Proposed corrected record' carried the pool's paraphrase instead of the printed text. The transcription itself was NOT changed: it was re-read independently on 2026-10-25 and reproduced verbatim.", note: "The original author_llm is preserved; this correction is appended, not substituted."}
---
# Chrysalis

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan at original resolution; no cropping or upscaling needed; rules text and flavour text both fully legible.

CORRECTION 2026-10-25 - re-read independently to confirm the transcription before
B5-0065 was closed. Route used: cropped horizontal bands (the title/type band, then
the text box at [10,240]-[300,440] of the 305x446 image). On that session a
full-card read of a scan is NOT usable - it returns a confident but fabricated
description naming a different game and publisher - so only the band route was
used, and its output was checked against the pool title and the card's own point
value. The band read reproduced the rules text, the flavour text and the printed
numbers below verbatim, so the transcription in this record is confirmed.

Title: Chrysalis
Type line: Minbari Event
Printed numbers: 2 (requires 2 Vorlon Marks); 2 (your unrest increases by 2)
Printed traits: none visible on the card (the type line "Minbari Event" is the type line, not a trait line)
Rules text:
Requires 2 Vorlon Marks and the Triluminary.
Rotate Delenn. Replace Delenn with
Delenn Transformed from your hand,
and transfer her aftermaths and enhancements.
Your unrest increases by 2.
Neutralize Delenn Transformed.

Flavour text:
"Now I will keep the promise. Good-bye.
You will not see me again as I am now."
—Delenn to Kosh, after he reveals
his true appearance to her.

## Illegible regions

- none.

CORRECTION 2026-10-25: this section previously read

  "- Text: ILLEGIBLE - the physical scan image could not be viewed by this agent
   (no image-input capability). The printed rules text, numbers and traits
   therefore could not be read or verified."

That note was false. It contradicted the transcription directly above it and this
record's own reading-method line, which both claim a full native read. The scan is
legible by the band route, and the text was re-read independently on 2026-10-25 and
reproduced verbatim. The false note is recorded here rather than silently deleted,
so a reader can see what was corrected and why.

## Pool record text (current, quoted)

> Minbari only. Play during your Action Phase. Replace Delenn with Delenn Transformed in your Ambassador Zone if she is currently in play. Draw 2 cards.

## Verdict

CHANGED - printed rules text differs significantly from pool text.

Differences (printed versus pool):

1. text: printed "Requires 2 Vorlon Marks and the Triluminary. Rotate Delenn. Replace Delenn with Delenn Transformed from your hand, and transfer her aftermaths and enhancements. Your unrest increases by 2. Neutralize Delenn Transformed.", pool "Minbari only. Play during your Action Phase. Replace Delenn with Delenn Transformed in your Ambassador Zone if she is currently in play. Draw 2 cards."

Checked and not a difference: title agrees.

## Proposed corrected record

CORRECTION 2026-10-25: this block previously carried the POOL's paraphrase as its
"text" value, so it proposed no correction at all - the rewrite row it feeds would
have written the pool text back over itself. It now carries the PRINTED text, which
is what the README requires ("the pool record with the printed values").

```json
{
  "id": "event_chrysalis",
  "set": "premiere",
  "title": "Chrysalis",
  "type": "EVENT",
  "rarity": "UNCOMMON",
  "faction": "MINBARI",
  "cost": null,
  "text": "Requires 2 Vorlon Marks and the Triluminary. Rotate Delenn. Replace Delenn with Delenn Transformed from your hand, and transfer her aftermaths and enhancements. Your unrest increases by 2. Neutralize Delenn Transformed.",
  "traits": [],
  "extra": []
}
```
