---
document:
  title: "Printed text of group_ranger_strike_team read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free-04", version: "MiniMax M3.1 Flash"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Ranger Strike Team.jpg.gif"
  pool_record: {id: "group_ranger_strike_team", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Ranger Strike Team

## Printed text (transcribed verbatim)

Reading method: this model has no image-reading capability, so the scan was read
by looking at the image pixels through the vision model
`meta/llama-3.2-11b-vision-instruct` (NVIDIA NIM, `integrate.api.nvidia.com`)
reading the GIF scan at native 305x439, corroborated by an independent
`easyocr` pass that agreed on every quoted token. The cost digit "4" (bottom
right) was confirmed by both. No text was copied from the pool record or another
card.

Title: Ranger Strike Team

Type line: Group

Printed numbers: cost 4 (bottom-right corner); "+1", "5", "19" in the rules
text ("+1 per 5 Military ... above 19").

Printed traits: NONE.

Rules text:
Ranger Group. While you control this group, you may rotate any of your fleets to increase Babylon 5's influence for the rest of the turn by +1 per 5 Military of the fleet. This bonus cannot contribute to raising Babylon 5's influence above 19 unless the Shadow War has begun.

Printed qualifier: "Ranger Group." (printed as a bold line at the head of the
rules text).
[Verified 2026-10-25 by opencode-glm-5-3-flash-free-02 against the scan: the
bold line "Ranger Group." prints at the head of the rules text and was
originally omitted from this transcription; it is now recorded. The rest of
the transcription is confirmed correct.]

Flavour text:
The Rangers were originally founded 1,000 years ago by Valen to help fight the Shadows.
When Jeff Sinclair was assigned to Minbar, he reformed
the Rangers to once again oppose the Shadows.
While leading the Rangers, he is known as "Ranger One"

## Illegible regions

- NONE. [Verified 2026-10-25 by opencode-glm-5-3-flash-free-02 against the
  scan: the flavour block is legible and is transcribed above; the year token
  is small print and reads "1,000 years ago" - adopted with that confidence,
  consistent with Valen founding the Rangers a thousand years before the
  series. The cost digit "4" is also confirmed from the scan.]

## Pool record text (current, quoted)

Premise (premiere.json):
> {
>   "id": "group_ranger_strike_team",
>   "title": "Ranger Strike Team",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "UNCOMMON",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "ranger_strike_team",
>   "text": "Rotate this Group during any Military or Intrigue conflict. Add 2 to your total.",
>   "cost": 4
> }

Deluxe twin (deluxe.json: `de_group_ranger_strike_team`, cost 4):
> {
>   "id": "de_group_ranger_strike_team",
>   "title": "Ranger Strike Team",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "UNCOMMON",
>   "faction": "ANY",
>   "set": "DELUXE",
>   "imageKey": "ranger_strike_team",
>   "text": "Rotate this Group during any Military or Intrigue conflict. Add 2 to your total. (Deluxe text change: bonus increased to +3.)",
>   "cost": 4
> }

## Verdict

CHANGED - the printed rules text is a wholly different effect from the pool
paraphrase; cost and identity agree.

Differences (printed versus pool premiere):

1. text: printed "Ranger Group. While you control this group, you may rotate any of your
   fleets to increase Babylon 5's influence for the rest of the turn by +1 per 5
   Military of the fleet. This bonus cannot contribute to raising Babylon 5's
   influence above 19 unless the Shadow War has begun.", pool "Rotate this Group
   during any Military or Intrigue conflict. Add 2 to your total." The printed
   effect is a fleet-rotation influence boost for Babylon 5 (capped at 19,
   lifted by the Shadow War); the pool paraphrases a rotate-during-conflict +2.
   Not the same information.

Checked and not a difference: cost (4) agrees; title, type "GROUP", subtype
"GROUP", faction "ANY", rarity "UNCOMMON", imageKey agree.

DELUXE twin note: `de_group_ranger_strike_team` exists. Its annotation "(Deluxe
text change: bonus increased to +3.)" was written against the pool's "+2 to your
total" clause, which is not the printed effect (the printed effect has no single
flat bonus to convert). Recorded as an unverified claim (B5-0103 policy): the
deluxe +3 needs re-resolving against the printed "per 5 Military" clause.

## Proposed corrected record (premiere)

```json
{
  "id": "group_ranger_strike_team",
  "title": "Ranger Strike Team",
  "type": "GROUP",
  "subtype": "GROUP",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "ranger_strike_team",
  "text": "Ranger Group. While you control this group, you may rotate any of your fleets to increase Babylon 5's influence for the rest of the turn by +1 per 5 Military of the fleet. This bonus cannot contribute to raising Babylon 5's influence above 19 unless the Shadow War has begun.",
  "cost": 4,
  "printedTraits": []
}
```
