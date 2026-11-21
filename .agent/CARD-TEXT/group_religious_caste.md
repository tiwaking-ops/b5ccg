---
document:
  title: "Printed text of group_religious_caste read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free-04", version: "MiniMax M3.1 Flash"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Religious Caste.jpg.gif"
  pool_record: {id: "group_religious_caste", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Religious Caste

## Printed text (transcribed verbatim)

Reading method: this model has no image-reading capability, so the scan was read
by looking at the image pixels through the vision model
`meta/llama-3.2-11b-vision-instruct` (NVIDIA NIM, `integrate.api.nvidia.com`)
reading the GIF scan at native 305x451, corroborated by an independent
`easyocr` pass that agreed on every quoted token. The cost digit "5" (bottom
right) was confirmed by both. No text was copied from the pool record or another
card.

Title: Religious Caste

Type line: Minbari Group

Printed numbers: cost 5 (bottom-right corner); "1" three times in the rules
text ("unrest by 1", "-1 to each ability", "+1 Diplomacy", "+1 Leadership").

Printed traits: NONE.

Rules text:
Increase your unrest by 1 when sponsored. All your worker and warrior caste Minbari are -1 to each ability. All your religious caste Minbari gain +1 Diplomacy and +1 Leadership.

Flavour text:
The Minbari culture is divided into
three castes - religious, warrior and worker.
The religious caste provides spiritual guidance and
balances out the warrior caste's belligerent tendencies

## Illegible regions

- NONE. [Verified 2026-10-25 by opencode-glm-5-3-flash-free-02 against the
  scan: the flavour block is legible and is transcribed above; the line breaks
  are the card's. The rules text is confirmed exactly as previously
  transcribed.]

## Pool record text (current, quoted)

Premise (premiere.json):
> {
>   "id": "group_religious_caste",
>   "title": "Religious Caste",
>   "type": "GROUP",
>   "subtype": "GROUP_MINBARI",
>   "rarity": "UNCOMMON",
>   "faction": "MINBARI",
>   "set": "PREMIERE",
>   "imageKey": "religious_caste",
>   "text": "Minbari only. At the start of each round, if you have no damaged characters, gain 1 Influence.",
>   "cost": 5
> }

Deluxe twin (deluxe.json: `de_group_religious_caste`, cost 5): text identical to
premiere (no deluxe annotation).

## Verdict

CHANGED - the printed rules text is a wholly different effect from the pool
paraphrase; cost and identity agree.

Differences (printed versus pool premiere):

1. text: printed "Increase your unrest by 1 when sponsored. All your worker and
   warrior caste Minbari are -1 to each ability. All your religious caste
   Minbari gain +1 Diplomacy and +1 Leadership.", pool "Minbari only. At the
   start of each round, if you have no damaged characters, gain 1 Influence."
   The printed effect is a caste-wide ability modifier (workers/warriors -1,
   religious +1 Diplomacy/Leadership) with an unrest cost to sponsor; the pool
   paraphrases a conditional 1-Influence gain at the start of each round. Not
   the same information.

Checked and not a difference: cost (5) agrees; title, type "GROUP", subtype
"GROUP_MINBARI", faction "MINBARI", rarity "UNCOMMON", imageKey agree; the
printed "Minbari" type-line qualifier encodes the same faction as the pool's
`faction: "MINBARI"` / `subtype: "GROUP_MINBARI"`.

## Proposed corrected record (premiere)

```json
{
  "id": "group_religious_caste",
  "title": "Religious Caste",
  "type": "GROUP",
  "subtype": "GROUP_MINBARI",
  "rarity": "UNCOMMON",
  "faction": "MINBARI",
  "set": "PREMIERE",
  "imageKey": "religious_caste",
  "text": "Increase your unrest by 1 when sponsored. All your worker and warrior caste Minbari are -1 to each ability. All your religious caste Minbari gain +1 Diplomacy and +1 Leadership.",
  "cost": 5,
  "printedTraits": []
}
```
