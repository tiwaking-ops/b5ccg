---
document:
  title: "Printed text of group_psi_corps_intelligence read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free-04", version: "MiniMax M3.1 Flash"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/sorted/group_psi_corps_intelligence.gif"
  pool_record: {id: "group_psi_corps_intelligence", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Psi Corps Intelligence

## Printed text (transcribed verbatim)

Reading method: this model has no image-reading capability, so the scan was read
by looking at the image pixels through the vision model
`meta/llama-3.2-11b-vision-instruct` (NVIDIA NIM, `integrate.api.nvidia.com`)
reading the GIF scan at native 305x446, corroborated by an independent
`easyocr` pass that agreed on every quoted token. This card has no deluxe
twin (the pool record is premiere-only). No text was copied from the pool record
or another card.

Title: Psi Corps Intelligence

Type line: Human Group

Printed qualifier: "Psi Corps Group." (printed as a bold line between the type
line and the rules text).
[Verified 2026-10-25 by opencode-glm-5-3-flash-free-02 against the scan: the
bold line "Psi Corps Group." prints between "Human Group" and the rules text
and was originally omitted from this transcription; it is now recorded. The
rest of the transcription is confirmed correct and is unchanged.]

Printed numbers: cost 6 (bottom-right corner).

Printed traits: NONE.

Rules text:
Psi Corps Group. This group may be sponsored as if it were not a Psi Corps card. If your ambassador is a Psi Cop, you may sponsor this group for half cost. Rotate this group to look at the top two cards of your deck. Or, rotate this group (during the Conflict Round) to initiate an additional Psi Conflict with another target player. If successful, look at the top four cards of his deck. In either case, you may place one card you have seen at the bottom of that deck.

Flavour text:
Also known as fascists-are-us. - Sheridan

## Illegible regions

- NONE.

## Pool record text (current, quoted)

Premise (premiere.json only - no deluxe twin):
> {
>   "id": "group_psi_corps_intelligence",
>   "title": "Psi Corps Intelligence",
>   "type": "GROUP",
>   "subtype": "GROUP_HUMAN",
>   "rarity": "FIXED",
>   "faction": "HUMAN",
>   "set": "PREMIERE",
>   "imageKey": "psi_corps_intelligence",
>   "text": "Human only. Rotate this Group during any Intrigue or Psi conflict. Add 2 to your total.",
>   "cost": 6
> }

## Verdict

CHANGED - the printed rules text is a wholly different effect from the pool
paraphrase; cost and identity agree.

Differences (printed versus pool premiere):

1. text: printed "Psi Corps Group. This group may be sponsored as if it were not a Psi Corps
   card. If your ambassador is a Psi Cop, you may sponsor this group for half
   cost. Rotate this group to look at the top two cards of your deck. Or, rotate
   this group (during the Conflict Round) to initiate an additional Psi Conflict
   with another target player. If successful, look at the top four cards of his
   deck. In either case, you may place one card you have seen at the bottom of
   that deck.", pool "Human only. Rotate this Group during any Intrigue or Psi
   conflict. Add 2 to your total." The printed effect is a Psi-Cop-sponsored
   intelligence draw + extra Psi conflict initiator; the pool paraphrases a
   rotate-during-Intrigue/Psi-conflict +2 effect. Not the same information.

Checked and not a difference: cost (6) agrees; title, rarity "FIXED", faction
"HUMAN", subtype "GROUP_HUMAN" agree; the printed "Human Group" type line
encodes the same human affiliation as the pool's `faction: "HUMAN"`.

## Proposed corrected record (premiere)

```json
{
  "id": "group_psi_corps_intelligence",
  "title": "Psi Corps Intelligence",
  "type": "GROUP",
  "subtype": "GROUP_HUMAN",
  "rarity": "FIXED",
  "faction": "HUMAN",
  "set": "PREMIERE",
  "imageKey": "psi_corps_intelligence",
  "text": "Psi Corps Group. This group may be sponsored as if it were not a Psi Corps card. If your ambassador is a Psi Cop, you may sponsor this group for half cost. Rotate this group to look at the top two cards of your deck. Or, rotate this group (during the Conflict Round) to initiate an additional Psi Conflict with another target player. If successful, look at the top four cards of his deck. In either case, you may place one card you have seen at the bottom of that deck.",
  "cost": 6,
  "printedTraits": []
}
```
