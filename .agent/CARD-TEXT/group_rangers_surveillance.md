---
document:
  title: "Printed text of group_rangers_surveillance read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free-04", version: "MiniMax M3.1 Flash"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Rangers Surveillance.jpg.gif"
  pool_record: {id: "group_rangers_surveillance", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Rangers Surveillance

## Printed text (transcribed verbatim)

Reading method: this model has no image-reading capability, so the scan was read
by looking at the image pixels through the vision model
`meta/llama-3.2-11b-vision-instruct` (NVIDIA NIM, `integrate.api.nvidia.com`)
reading the GIF scan at native 305x449, corroborated by an independent
`easyocr` pass that agreed on every quoted token. The cost digit "6" (bottom
right) was confirmed by both. No text was copied from the pool record or another
card.

Title: Rangers Surveillance

Type line: Group

Printed numbers: cost 6 (bottom-right corner); "1" in the rules text ("1 Vorlon
Mark").

Printed traits: NONE.

Printed qualifier: "Ranger Group." (printed as a bold centred line above the
rules text).
[Verified 2026-10-25 by opencode-glm-5-3-flash-free-02 against the scan: the
bold line "Ranger Group." prints above the rules text and was originally
omitted from this transcription; it is now recorded.]

Rules text:
Ranger Group. Requires 1 Vorlon Mark to sponsor. While this group is in play, you gain +10 influence for initiative determination only.

Flavour text:
Many of the Rangers perform intelligence gathering functions. They are the eyes and ears of Ranger One, reporting what they observe.

## Illegible regions

- NONE.

## Pool record text (current, quoted)

Premise (premiere.json):
> {
>   "id": "group_rangers_surveillance",
>   "title": "Rangers Surveillance",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "RARE",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "rangers_surveillance",
>   "text": "Rotate this Group any time. Look at the top 3 cards of any player's draw pile and rearrange them.",
>   "cost": 6
> }

Deluxe twin (deluxe.json: `de_group_rangers_surveillance`, cost 6):
> {
>   "id": "de_group_rangers_surveillance",
>   "title": "Rangers Surveillance",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "RARE",
>   "faction": "ANY",
>   "set": "DELUXE",
>   "imageKey": "rangers_surveillance",
>   "text": "Rotate this Group any time. Look at the top 3 cards of any player's draw pile and rearrange them. (Deluxe text change: may look at top 5 cards instead.)",
>   "cost": 6
> }

## Verdict

CHANGED - the printed rules text is a wholly different effect from the pool
paraphrase; cost and identity agree. The deluxe text-change annotation is
orphaned (it references a "top N cards" mechanic that is absent from the
printed text).

Differences (printed versus pool premiere):

1. text: printed "Ranger Group. Requires 1 Vorlon Mark to sponsor. While this group is in
   play, you gain +10 influence for initiative determination only.", pool "Rotate
   this Group any time. Look at the top 3 cards of any player's draw pile and
   rearrange them." The printed effect requires a Vorlon Mark to sponsor and
   grants +10 influence for initiative order; the pool paraphrases a free
   rotate-and-rearrange-top-3-draw effect. Not the same information.
2. Deluxe annotation orphan: the deluxe "(Deluxe text change: may look at top 5
   cards instead.)" refers to a "top 3/5 cards" mechanic that does not appear in
   the printed text at all. Recorded as an unverified claim (B5-0103 policy):
   the annotation needs re-resolving against the printed text by the rewrite row.

Checked and not a difference: cost (6) agrees; title, type "GROUP", subtype
"GROUP", faction "ANY", rarity "RARE", imageKey agree.

NOTE (high-magnitude divergence - flag for independent re-read): the printed
effect diverges sharply from both the pool's "top 3 cards" paraphrase and the
deluxe "top 5 instead" annotation, which are mutually consistent with each other.
Two independent reading passes (vision + OCR) agree on the printed text, and the
card's title ("Rangers Surveillance") and flavour (Rangers intelligence/eyes and
ears of Ranger One) both confirm this is the Rangers Surveillance scan. The
agreement between the two independent passes is recorded here; the magnitude of
the split from the pool makes this card a priority for an independent third read
during close-out.
[Third read DONE 2026-10-25 by opencode-glm-5-3-flash-free-02, native image
read of the scan: the printed text is CONFIRMED exactly as transcribed above,
including the "+10 influence for initiative determination only" clause and the
"Requires 1 Vorlon Mark to sponsor" requirement. The third read also recorded
the bold "Ranger Group." qualifier line the earlier passes missed. The flagged
request for an independent re-read is resolved.]

## Proposed corrected record (premiere)

```json
{
  "id": "group_rangers_surveillance",
  "title": "Rangers Surveillance",
  "type": "GROUP",
  "subtype": "GROUP",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "rangers_surveillance",
  "text": "Ranger Group. Requires 1 Vorlon Mark to sponsor. While this group is in play, you gain +10 influence for initiative determination only.",
  "cost": 6,
  "printedTraits": []
}
```
