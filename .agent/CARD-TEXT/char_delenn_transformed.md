---
document:
  title: "Printed text of char_delenn_transformed read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Delenn Transformed.jpg.gif  (25,569 bytes)"
  pool_record: {id: "char_delenn_transformed", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "opencode-mimo-v2-6-flash-free-01", version: "mimo-v2.6-flash-free", date: "2026-10-23", note: "earlier record for this card replaced by this one; this reading is a direct image read, and the earlier provenance is preserved here rather than overwritten"}
---

# Delenn Transformed

## Printed text (transcribed verbatim)

Reading method: the scan path was resolved with `.agent/tools/find-card-scan.ps1`. The scan was read
as an image at native size (305x441); both ability badges were re-read from a 10x
nearest-neighbour crop of the left edge (`y=60..240`, `.agent/CARD-TEXT/.work-b34/v4_dt_edge.png`),
and the lower-right cost corner from a 6x crop (`.agent/CARD-TEXT/.work-b34/v4_dt_br.png`) to
confirm whether a cost bubble is printed. No OCR was used.

Title: Delenn Transformed
Type line: Minbari Character
Printed numbers: two ability badges on the art frame's left edge — green "7" at the top (Diplomacy)
and orange "4" lower down (Leadership); the rules text itself prints the numbers "-2". No blue
(Intrigue) or purple (Psi) badge is printed. No influence cost bubble is printed: the lower-right
corner of the card is bare.
Printed traits: "Religious Caste." (a bold qualifier line).

Rules text:
Religious Caste.
You may sponsor characters from other races at -2 cost.
The Chrysalis event is required to bring Delenn Transformed into play.

Flavour text:
"My heart has not changed."
—Delenn

## Illegible regions

- None. Title, type line, trait line, all rules text, the flavour block, both badge digits and the
  empty cost corner were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of each
  ability badge, and the four small icons printed at the lower left below the rules box.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_delenn_transformed`):
> ```json
> {"id":"char_delenn_transformed","title":"Delenn Transformed","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"RARE","faction":"MINBARI","set":"PREMIERE","imageKey":"delenn_transformed","text":"Replaces Delenn in your Ambassador Zone. All your Diplomacy and Psi conflict totals gain +3. Human and Minbari characters may both join your Inner Circle.","diplomacy":8,"intrigue":3,"psi":5,"leadership":6,"isAmbassador":true,"cost":0}
> ```

Deluxe record (`de_char_delenn_transformed`) is identical apart from `id` and `set` (`DELUXE`); text
and all ratings are the same.

## Verdict

CHANGED — the rules text, all four ability ratings and the cost differ from the pool record.

Differences (printed versus pool):

1. text: printed "Religious Caste. You may sponsor characters from other races at -2 cost. The
   Chrysalis event is required to bring Delenn Transformed into play.", pool "Replaces Delenn in
   your Ambassador Zone. All your Diplomacy and Psi conflict totals gain +3. Human and Minbari
   characters may both join your Inner Circle." (both records).
2. diplomacy: printed 7 (green top badge), pool 8 (both records).
3. intrigue: printed 0 — no blue (Intrigue) badge is printed, and `RB:I/anatomy-of-a-card`
   (`BABYLON5_CCG_RULEBOOK.md` line 160) makes an unlisted ability zero — pool 3 (both records).
4. psi: printed 0 — no purple (Psi) badge, same rule — pool 5 (both records).
5. leadership: printed 4 (orange badge), pool 6 (both records).
6. cost: printed none — no orange cost bubble is printed, and `RB:I/anatomy-of-a-card`
   (`BABYLON5_CCG_RULEBOOK.md` line 1058) states that a card with no cost bubble has an undefined
   cost ("Undefined does not mean zero"); the pool carries `cost: 0`.
7. traits: printed "Religious Caste." exists; the pool has no `traits` field at all, so it is
   unrepresented.

Checked and not a difference: title ("Delenn Transformed"), type/faction ("Minbari Character" =
CHARACTER/MINBARI), isAmbassador (the pool's true is consistent with a card that replaces Delenn in
the Ambassador Zone; no separate ambassador marking is printed). Rarity is not printed on the card
face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`); mapping the bare cost corner to "undefined" follows the
same section's cost paragraph (line 1058), not an assumption that the cost is zero.

## Proposed corrected record

```json
{"id":"char_delenn_transformed","title":"Delenn Transformed","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"RARE","faction":"MINBARI","set":"PREMIERE","imageKey":"delenn_transformed","text":"Religious Caste. You may sponsor characters from other races at -2 cost. The Chrysalis event is required to bring Delenn Transformed into play.","diplomacy":7,"intrigue":0,"psi":0,"leadership":4,"isAmbassador":true,"traits":["Religious Caste"]}
```

No `cost` key is proposed: the printed card has no cost bubble, so per the rulebook the cost is
undefined rather than zero. The proposed record is a **proposal**: the rewrite row decides what is
applied, and it is a separate claim on `resources`.
