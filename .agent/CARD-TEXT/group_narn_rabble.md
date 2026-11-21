---
document:
  title: "Printed text of group_narn_rabble read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free-04", version: "MiniMax M3.1 Flash"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Narn Rabble.jpg.gif"
  pool_record: {id: "group_narn_rabble", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Narn Rabble

## Printed text (transcribed verbatim)

Reading method: this model has no image-reading capability, so the scan was read
by looking at the image pixels through the vision model
`meta/llama-3.2-11b-vision-instruct` (NVIDIA NIM, `integrate.api.nvidia.com`)
reading the GIF scan at native 305x443. The small bottom-right cost glyph was
confirmed by an independent `easyocr` pass (the digit was faint; a 12x crop
re-read agreed on "7"). No text was copied from the pool record or another card.

Title: Narn Rabble

Type line: Narn Group.

Printed numbers: cost 7 (bottom-right corner); "4 or less" in the rules text.

Printed traits: NONE (no Multiple/Limited/Unique). The "Narn" qualifier on the type line is the faction marker, modelled by the pool's faction/subtype.

Rules text:
Rotate and target a character whose highest ability is 4 or less. That character rotates for no effect.

Flavour text:
The Narn are a people prone to violence and quick to anger, quite possibly as a result of their years of suffering under the Centauri. Given the slightest provocation, they may lose their self-control.

## Illegible regions

- NONE.

## Pool record text (current, quoted)

Premise (premiere.json):
> {
>   "id": "group_narn_rabble",
>   "title": "Narn Rabble",
>   "type": "GROUP",
>   "subtype": "GROUP_NARN",
>   "rarity": "UNCOMMON",
>   "faction": "NARN",
>   "set": "PREMIERE",
>   "imageKey": "narn_rabble",
>   "text": "Narn only. Rotate this Group during any Diplomacy or Military conflict. Add 2 to your total.",
>   "cost": 7
> }

Deluxe twin (deluxe.json: `de_group_narn_rabble`, cost 7): text identical to
premiere (no deluxe annotation).

## Verdict

CHANGED - the printed rules text is a different effect from the pool paraphrase;
cost and identity agree; the printed type line carries the "Narn" faction
qualifier (encoded in the pool as `faction`/`subtype`).

Differences (printed versus pool premiere):

1. text: printed "Rotate and target a character whose highest ability is 4 or
   less. That character rotates for no effect.", pool "Narn only. Rotate this
   Group during any Diplomacy or Military conflict. Add 2 to your total." The
   printed effect targets a low-ability character and rotates them for no
   effect; the pool paraphrases a Narn-only rotate-during-conflict for +2. Not
   the same information. The "Narn only" restriction on the printed card is
   carried by the "Narn" type-line qualifier; the pool states it in the rules
   text and as `faction: "NARN"`.

Checked and not a difference: cost (7) agrees; title, rarity "UNCOMMON", type
"GROUP" agree; the printed "Narn" qualifier and pool `faction: "NARN"` /
`subtype: "GROUP_NARN"` encode the same faction (encoding difference only).

## Proposed corrected record (premiere)

```json
{
  "id": "group_narn_rabble",
  "title": "Narn Rabble",
  "type": "GROUP",
  "subtype": "GROUP_NARN",
  "rarity": "UNCOMMON",
  "faction": "NARN",
  "set": "PREMIERE",
  "imageKey": "narn_rabble",
  "text": "Narn only. Rotate and target a character whose highest ability is 4 or less. That character rotates for no effect.",
  "cost": 7,
  "printedTraits": []
}
```
