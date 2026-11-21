---
document:
  title: "Printed text of group_imperial_telepaths read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (Big Pickle)", version: "big-pickle-2026-10-24-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Imperial Telepaths.jpg.gif"
  pool_record: {id: "group_imperial_telepaths", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-24"
  reading_method: "Windows.Media.Ocr (WinRT, en-GB), 4x HighQualityBicubic upscale, whole-scan OCR; permitted by B5-0115"
---

# Imperial Telepaths

## Printed text (transcribed verbatim)

Reading method: Windows.Media.Ocr (WinRT, en-GB), 4x upscale, whole-scan OCR; permitted by B5-0115

Title: Imperial Telepaths
Type line: Centauri Group
Printed numbers: 2, 3
Printed traits: (none)
Rules text:
Rotate to draw the top 2 cards from your deck. Then, place 3 cards from your hand at the bottom of your deck.

Flavour text:
Err'?f* Tvtun s a!says by tm Ccnb.ri t@hpothx Trey are ?$ta+j b tm mote tnck m Cer#ari way. can 10 ard te red cf

## Illegible regions

- Flavour block (y >= 372): ILLEGIBLE. OCR produces garbled text; not adopted.

## Pool record text (current, quoted)

> Centauri only. Rotate this Group during any Psi conflict. Add 3 to your Psi total. If you win, the loser must discard 1 card.

## Verdict

CHANGED - the printed card is a deck manipulation effect (draw 2, bottom 3); the pool invents a Psi conflict bonus and discard effect.

Differences (printed versus pool):

1. text: printed "Rotate to draw the top 2 cards from your deck. Then, place 3 cards from your hand at the bottom of your deck.", pool "Centauri only. Rotate this Group during any Psi conflict. Add 3 to your Psi total. If you win, the loser must discard 1 card."
2. faction: printed "Centauri" (type line), pool "CENTAURI" (agrees but pool adds "only").

Checked and not a difference: title "Imperial Telepaths" agrees; type "Group" agrees; cost 8 (from pool) not printed on card but agrees with pool record.

## Proposed corrected record

```json
{
  "id": "group_imperial_telepaths",
  "title": "Imperial Telepaths",
  "type": "GROUP",
  "subtype": "GROUP",
  "rarity": "UNCOMMON",
  "faction": "CENTAURI",
  "set": "PREMIERE",
  "imageKey": "imperial_telepaths",
  "text": "Rotate to draw the top 2 cards from your deck. Then, place 3 cards from your hand at the bottom of your deck.",
  "cost": 8
}
```