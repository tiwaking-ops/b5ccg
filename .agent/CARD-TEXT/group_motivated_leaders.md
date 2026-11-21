---
document:
  title: "Printed text of group_motivated_leaders read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free-04", version: "MiniMax M3.1 Flash"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Motivated Leaders.jpg.gif"
  pool_record: {id: "group_motivated_leaders", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Motivated Leaders

## Printed text (transcribed verbatim)

Reading method: this model has no image-reading capability, so the scan was read
by looking at the image pixels through the vision model
`meta/llama-3.2-11b-vision-instruct` (NVIDIA NIM, `integrate.api.nvidia.com`)
reading the GIF scan at native 305x442, corroborated by an independent
`easyocr` pass that agreed on every quoted token. The small bottom-right cost
glyph was confirmed by both. No text was copied from the pool record or another
card.

Title: Motivated Leaders

Type line: Group

Printed numbers: cost 5 (bottom-right corner); "+1" in the rules text.

Printed traits: NONE.

Rules text:
While you are the target of a war conflict, all of your characters gain +1 Leadership.

Flavour text:
Leaders motivated to defend their people, to defend their cause, may be capable of fighting against near-impossible odds. Those who die in their name do so willingly because their cause is just.

## Illegible regions

- NONE.

## Pool record text (current, quoted)

Premise (premiere.json):
> {
>   "id": "group_motivated_leaders",
>   "title": "Motivated Leaders",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "RARE",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "motivated_leaders",
>   "text": "All your characters in Inner Circle gain +1 Leadership permanently. Discard after this effect triggers.",
>   "cost": 5
> }

Deluxe twin (deluxe.json: `de_group_motivated_leaders`, cost 5): the deluxe text
is identical to the premiere text (no "(Deluxe text change: ...)" annotation).

## Verdict

CHANGED - the printed rules text is a different effect from the pool paraphrase;
cost and identity agree.

Differences (printed versus pool premiere):

1. text: printed "While you are the target of a war conflict, all of your
   characters gain +1 Leadership.", pool "All your characters in Inner Circle
   gain +1 Leadership permanently. Discard after this effect triggers." The
   printed effect triggers on being the target of a war conflict and grants
   +1 Leadership while that condition holds; the pool paraphrases a static
   Inner Circle bonus with a discard-after-trigger. Not the same information
   (note: the printed reads "a war conflict" verbatim on the scan - both the
   vision model and OCR agree - which is recorded as printed rather than
   normalised to "Military conflict").

Checked and not a difference: cost (5) agrees; title, type "GROUP", subtype
"GROUP", faction "ANY", rarity "RARE" agree.

## Proposed corrected record (premiere)

```json
{
  "id": "group_motivated_leaders",
  "title": "Motivated Leaders",
  "type": "GROUP",
  "subtype": "GROUP",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "motivated_leaders",
  "text": "While you are the target of a war conflict, all of your characters gain +1 Leadership.",
  "cost": 5,
  "printedTraits": []
}
```
