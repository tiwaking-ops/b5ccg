---
document:
  title: "Printed text of group_observers read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free-04", version: "MiniMax M3.1 Flash"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Observers.jpg.gif"
  pool_record: {id: "group_observers", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Observers

## Printed text (transcribed verbatim)

Reading method: this model has no image-reading capability, so the scan was read
by looking at the image pixels through the vision model
`meta/llama-3.2-11b-vision-instruct` (NVIDIA NIM, `integrate.api.nvidia.com`)
reading the GIF scan at native 305x442, corroborated by an independent
`easyocr` pass that agreed on every quoted token. Note: the vision model's
native-scale read of the card returned no cost glyph on this card because the
cost digit is very small; it was confirmed by a second vision read of a 6x
crop, which read "5". No text was copied from the pool record or another card.

Title: Observers

Type line: Group

Printed numbers: cost 5 (bottom-right corner); "5" in the rules text ("apply 5
influence").

Printed traits: Multiple (printed as the first words of the rules text block,
not as a separate centred trait line; irrevocable trait (rulebook Glossary:
"Multiple - More than one copy of a 'Multiple' card can be in play at the same time").
[Verified 2026-10-25 by opencode-glm-5-3-flash-free-02 against the scan: the
card carries no separate centred trait line - "Multiple." opens the rules
text inline; this annotation was corrected from an earlier claim that it
printed as its own line above the rules text. The verbatim transcription
was already correct and is unchanged.]

Rules text:
Multiple. Target another willing player when you play this group. Each aftermath played on the target faction must be approved or discarded by you. Any player may apply 5 influence when playing an aftermath to negate this effect for that aftermath.

Flavour text:
A recorder is a hovering audio/visual device. It can be set to automatically follow a subject or it can be remotely controlled.

## Illegible regions

- NONE.

## Pool record text (current, quoted)

Premise (premiere.json):
> {
>   "id": "group_observers",
>   "title": "Observers",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "RARE",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "observers",
>   "text": "Rotate this Group after any conflict. Look at all players' hands simultaneously.",
>   "cost": 5
> }

Deluxe twin (deluxe.json: `de_group_observers`, cost 5):
> {
>   "id": "de_group_observers",
>   "title": "Observers",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "RARE",
>   "faction": "ANY",
>   "set": "DELUXE",
>   "imageKey": "observers",
>   "text": "Rotate this Group after any conflict. Look at all players' hands simultaneously. (Deluxe text change: may also discard 1 card from any one hand.)",
>   "cost": 5
> }

## Verdict

CHANGED - the printed rules text and trait are entirely different from the pool
paraphrase; cost and identity agree.

Differences (printed versus pool premiere):

1. text: printed "Multiple. Target another willing player when you play this
   group. Each aftermath played on the target faction must be approved or
   discarded by you. Any player may apply 5 influence when playing an aftermath
   to negate this effect for that aftermath.", pool "Rotate this Group after any
   conflict. Look at all players' hands simultaneously." The printed effect is a
   multi-player aftermath-approval/tension effect costing 5 influence to negate;
   the pool paraphrases a rotate-and-see-all-hands effect. Not the same
   information.
2. trait: the printed card carries the irrevocable trait "Multiple"; the pool
   record has no trait field.

Checked and not a difference: cost (5) agrees; title, type "GROUP", subtype
"GROUP", faction "ANY", rarity "RARE" agree.

DELUXE twin note: `de_group_observers` exists. Its annotation "(Deluxe text
change: may also discard 1 card from any one hand.)" references the pool's
"Look at all players' hands" clause, which is not the printed effect. Recorded
as an unverified claim (B5-0103 policy): re-resolve against the printed text.

## Proposed corrected record (premiere)

```json
{
  "id": "group_observers",
  "title": "Observers",
  "type": "GROUP",
  "subtype": "GROUP",
  "rarity": "RARE",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "observers",
  "text": "Multiple. Target another willing player when you play this group. Each aftermath played on the target faction must be approved or discarded by you. Any player may apply 5 influence when playing an aftermath to negate this effect for that aftermath.",
  "cost": 5,
  "printedTraits": ["Multiple"]
}
```
