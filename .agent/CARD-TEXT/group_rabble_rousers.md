---
document:
  title: "Printed text of group_rabble_rousers read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free-04", version: "MiniMax M3.1 Flash"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Rabble Rousers.jpg.gif"
  pool_record: {id: "group_rabble_rousers", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Rabble Rousers

## Printed text (transcribed verbatim)

Reading method: this model has no image-reading capability, so the scan was read
by looking at the image pixels through the vision model
`meta/llama-3.2-11b-vision-instruct` (NVIDIA NIM, `integrate.api.nvidia.com`)
reading the GIF scan at native 305x441, corroborated by an independent
`easyocr` pass that agreed on every quoted token. The cost digit is small but
was read as "6" with high confidence (1.0) by three preprocessing variants and
corroborated by the vision model. No text was copied from the pool record or
another card.

Title: Rabble Rousers

Type line: Group

Printed numbers: cost 6 (bottom-right corner); the rules text carries no other
printed digit.

Printed traits: NONE.

Rules text:
Target a race when you play this card. Rotate this group to allow a character of your race to do extra damage in an attack against a member of the target race. The extra damage is equal to your race's tension toward the target race.

Flavour text:
While the less powerful races may not be strong enough on their own to seriously damage the cause of a major power, they are useful as allies to strengthen forces.

## Illegible regions

- NONE.

## Pool record text (current, quoted)

Premise (premiere.json):
> {
>   "id": "group_rabble_rousers",
>   "title": "Rabble Rousers",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "UNCOMMON",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "rabble_rousers",
>   "text": "Rotate this Group any time. One opponent must discard 1 card.",
>   "cost": 0
> }

Deluxe twin (deluxe.json: `de_group_rabble_rousers`, cost 0): text identical to
premiere (no deluxe annotation).

## Verdict

CHANGED - both the rules text and the cost differ from the pool record; identity
agrees.

Differences (printed versus pool premiere):

1. cost: printed 6, pool 0. (The corner resource-cost digit reads "6", matching
   the cost marker on the other nine cards in this batch.)
2. text: printed "Target a race when you play this card. Rotate this group to
   allow a character of your race to do extra damage in an attack against a
   member of the target race. The extra damage is equal to your race's tension
   toward the target race.", pool "Rotate this Group any time. One opponent
   must discard 1 card." The printed effect grants extra combat damage based on
   racial tension after declaring a target race; the pool paraphrases a free
   rotate that forces an opponent to discard. Not the same information.

Checked and not a difference: title, type "GROUP", subtype "GROUP", faction
"ANY", rarity "UNCOMMON", imageKey agree.

DELUXE twin note: `de_group_rabble_rousers` exists but has no deluxe text-change
annotation; its pool text and cost (0) are taken as-is.

## Proposed corrected record (premiere)

```json
{
  "id": "group_rabble_rousers",
  "title": "Rabble Rousers",
  "type": "GROUP",
  "subtype": "GROUP",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "rabble_rousers",
  "text": "Target a race when you play this card. Rotate this group to allow a character of your race to do extra damage in an attack against a member of the target race. The extra damage is equal to your race's tension toward the target race.",
  "cost": 6,
  "printedTraits": []
}
```
