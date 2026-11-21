---
document:
  title: "Printed text of group_military_cadre read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free-04", version: "MiniMax M3.1 Flash"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Military Cadre.jpg.gif"
  pool_record: {id: "group_military_cadre", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Military Cadre

## Printed text (transcribed verbatim)

Reading method: this model has no image-reading capability, so the scan was read
by looking at the image pixels through the vision model `meta/llama-3.2-11b-vision-instruct`
(NVIDIA NIM, `integrate.api.nvidia.com`) reading the GIF scan at native 305x435.
The result was corroborated by an independent `easyocr` pass, which agreed on
every token quoted below. The bottom-right cost glyph (read reliably by both) is
the small printed cost marker. No text was copied from the pool record or another
card; the title, type line and rules were each read from this scan only.

Title: Military Cadre

Type line: Group

Printed numbers: cost 8 (small digit in the bottom-right corner).

Printed traits: NONE (no Multiple/Limited/Unique or other printed trait word).

Rules text:
Rotate and target a character. That character gains +2 Leadership while this group remains rotated.

Flavour text:
Captain John Sheridan is well-respected by the EarthForce pilots he commands. He has a track record of tactical brilliance, taking an inferior position and turning it into an attack opportunity.

## Illegible regions

- NONE. The rules box and cost digit were legible; the flavour text was readable
  (small italic, but resolved by the vision model and confirmed by OCR).

## Pool record text (current, quoted)

Premise (premiere.json):
> {
>   "id": "group_military_cadre",
>   "title": "Military Cadre",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "COMMON",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "military_cadre",
>   "text": "Rotate this Group during any Military conflict. Add 2 to your Military total.",
>   "cost": 8
> }

Deluxe twin (deluxe.json: `de_group_military_cadre`, cost 8):
> {
>   "id": "de_group_military_cadre",
>   "title": "Military Cadre",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "COMMON",
>   "faction": "ANY",
>   "set": "DELUXE",
>   "imageKey": "military_cadre",
>   "text": "Rotate this Group during any Military conflict. Add 2 to your Military total. (Deluxe text change: bonus increased to +3.)",
>   "cost": 8
> }

## Verdict

CHANGED - the printed rules text is an entirely different effect from the pool
paraphrase; the cost and identity fields agree.

Differences (printed versus pool premiere):

1. text: printed "Rotate and target a character. That character gains +2
   Leadership while this group remains rotated.", pool "Rotate this Group during
   any Military conflict. Add 2 to your Military total." The printed effect
   targets a character for a +2 Leadership boost that lasts while the group stays
   rotated; the pool paraphrases a "rotate during a Military conflict for +2 to
   your Military total" effect. These are not the same information.
2. trait: the printed card has no trait; the pool has no trait field either, so
   no difference on traits - recorded here only for completeness.

Checked and not a difference: cost (8) agrees; title "Military Cadre" agrees;
type "GROUP" agrees; subtype "GROUP" agrees; faction "ANY" agrees; rarity
"COMMON" agrees.

DELUXE twin note: `de_group_military_cadre` exists. Its deluxe text-change
annotation "(Deluxe text change: bonus increased to +3.)" was authored against
the pool's "+2 to your Military total" clause; with the printed base now
"That character gains +2 Leadership", the +3 annotation has no matching base
clause. Recorded as an unverified claim (B5-0103 policy): the deluxe text-change
needs re-resolving against the printed text by the rewrite row.

## Proposed corrected record (premiere)

```json
{
  "id": "group_military_cadre",
  "title": "Military Cadre",
  "type": "GROUP",
  "subtype": "GROUP",
  "rarity": "COMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "military_cadre",
  "text": "Rotate and target a character. That character gains +2 Leadership while this group remains rotated.",
  "cost": 8,
  "printedTraits": []
}
```
