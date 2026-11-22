---
document:
  title: "Printed text of group_military_telepaths read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode-minimax-m3-1-flash-free-04", version: "MiniMax M3.1 Flash"}
  source_image: "C:/temp/projects/Babylon5CCGGameDesign/investigations/card-images/Military Telepaths.jpg.gif"
  pool_record: {id: "group_military_telepaths", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-22"
---

# Military Telepaths

## Printed text (transcribed verbatim)

Reading method: this model has no image-reading capability, so the scan was read
by looking at the image pixels through the vision model
`meta/llama-3.2-11b-vision-instruct` (NVIDIA NIM, `integrate.api.nvidia.com`)
reading the GIF scan at native 305x445, corroborated by an independent
`easyocr` pass that agreed on every quoted token. The small bottom-right cost
glyph was confirmed by both. No text was copied from the pool record or another
card.

Title: Military Telepaths

Type line: Group

Printed numbers: cost 6 (small digit in the bottom-right corner).

Printed traits: Multiple (the word "Multiple" is printed on its own line above
the rules text; the rulebook glossary lists Multiple, Limited and Unique as
irrevocable trait terms - rulebook Glossary: "Multiple - More than one copy of a 'Multiple' card can be in play at the same time").

Rules text:
Rotate this group and target a character who is not targeted by Military Telepaths. That character gains a bonus to his Military equal to half his Psi, rounded up, while this group remains rotated.

Flavour text:
The Psi Corps has its own elite squadron of pilots, known as the Black Omega. They handle highly covert military intelligence and special operations assignments.

## Illegible regions

- NONE.

## Pool record text (current, quoted)

Premise (premiere.json):
> {
>   "id": "group_military_telepaths",
>   "title": "Military Telepaths",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "UNCOMMON",
>   "faction": "ANY",
>   "set": "PREMIERE",
>   "imageKey": "military_telepaths",
>   "text": "Rotate this Group during any Psi conflict. Add 3 to your Psi total.",
>   "cost": 6
> }

Deluxe twin (deluxe.json: `de_group_military_telepaths`, cost 6):
> {
>   "id": "de_group_military_telepaths",
>   "title": "Military Telepaths",
>   "type": "GROUP",
>   "subtype": "GROUP",
>   "rarity": "UNCOMMON",
>   "faction": "ANY",
>   "set": "DELUXE",
>   "imageKey": "military_telepaths",
>   "text": "Rotate this Group during any Psi conflict. Add 3 to your Psi total. (Deluxe text change: also adds +1 to Intrigue conflicts.)",
>   "cost": 6
> }

## Verdict

CHANGED - the printed rules text is a wholly different effect from the pool
paraphrase; cost and identity agree; a printed "Multiple" trait is present in
the scan but has no field in the pool record.

Differences (printed versus pool premiere):

1. text: printed "Rotate this group and target a character who is not targeted
   by Military Telepaths. That character gains a bonus to his Military equal
   to half his Psi, rounded up, while this group remains rotated.", pool "Rotate
   this Group during any Psi conflict. Add 3 to your Psi total." The printed
   effect targets a single character for a Military boost of half their Psi
   (rounded up) while the group is rotated; the pool paraphrases a blanket
   +3 to a Psi conflict total. Not the same information.
2. trait: the printed card carries the irrevertible trait "Multiple"; the pool
   record has no trait/limited/unique field, so "Multiple" is not represented.

Checked and not a difference: cost (6) agrees; title, type "GROUP", subtype
"GROUP", faction "ANY", rarity "UNCOMMON" agree.

DELUXE twin note: `de_group_military_telepaths` exists. Its deluxe annotation
"(Deluxe text change: also adds +1 to Intrigue conflicts.)" was written against
the pool's "+3 to your Psi total" clause, which is not the printed effect. The
annotation is recorded as an unverified claim (B5-0103 policy): it needs
re-resolving against the printed text by the rewrite row.

## Proposed corrected record (premiere)

```json
{
  "id": "group_military_telepaths",
  "title": "Military Telepaths",
  "type": "GROUP",
  "subtype": "GROUP",
  "rarity": "UNCOMMON",
  "faction": "ANY",
  "set": "PREMIERE",
  "imageKey": "military_telepaths",
  "text": "Rotate this group and target a character who is not targeted by Military Telepaths. That character gains a bonus to his Military equal to half his Psi, rounded up, while this group remains rotated.",
  "cost": 6,
  "printedTraits": ["Multiple"]
}
```
