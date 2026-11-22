---
document:
  title: "Printed text of char_delenn read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Delenn.jpg.gif  (22,480 bytes)"
  pool_record: {id: "char_delenn", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "opencode-mimo-v2-6-flash-free-01", version: "mimo-v2.6-flash-free", date: "2026-10-23", note: "earlier record for this card replaced by this one; this reading is a direct image read, and the earlier provenance is preserved here rather than overwritten"}
---

# Delenn

## Printed text (transcribed verbatim)

Reading method: the scan path was resolved with `.agent/tools/find-card-scan.ps1`. The scan was read
as an image at native size (305x441); both ability badges were re-read from a 10x
nearest-neighbour crop of the left edge (`y=70..260`, `.agent/CARD-TEXT/.work-b34/v4_del_edge.png`)
and the flavour block from a 4x crop (`.agent/CARD-TEXT/.work-b34/v4_del_flav.png`). No OCR was
used.

Title: Delenn
Type line: Minbari Character
Printed numbers: two ability badges on the art frame's left edge — green "6" at the top (Diplomacy)
and orange "3" lower down (Leadership). No blue (Intrigue) badge and no purple (Psi) badge are
printed. No influence cost bubble is printed anywhere on the card.
Printed traits: "Minbari Starting Ambassador.", "Grey Council Member.", "Religious Caste." (three
bold qualifier lines).

Rules text:
Minbari Starting Ambassador.
Grey Council Member.
Religious Caste.

Flavour text:
Born in 2201, Delenn was taken from her parents and raised by the religious caste. After being mentored by Dukat, she became a member of the Grey Council in 2239.

## Illegible regions

- None. Title, type line, all three trait lines, the flavour block, and both badge digits were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of each
  ability badge, and the two small icons printed at the lower left below the rules box. They are not
  digits and were not read as numbers.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_delenn`):
> ```json
> {"id":"char_delenn","title":"Delenn","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"FIXED","faction":"MINBARI","set":"PREMIERE","imageKey":"delenn","text":"Minbari Ambassador. Delenn begins the game in your Ambassador Zone.","diplomacy":7,"intrigue":3,"psi":2,"leadership":5,"isAmbassador":true}
> ```

Deluxe record (`de_char_delenn`, the printing this scan shows):
> ```json
> {"id":"de_char_delenn","title":"Delenn","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"FIXED","faction":"MINBARI","set":"DELUXE","imageKey":"delenn","text":"Minbari Ambassador. Delenn begins the game in your Ambassador Zone. (Deluxe: now Fixed in boosters. May be replaced by Delenn Transformed via Chrysalis.)","diplomacy":7,"intrigue":3,"psi":2,"leadership":5,"isAmbassador":true}
> ```

## Verdict

CHANGED — the rules text and all four ability ratings differ from both pool records.

Differences (printed versus pool):

1. text: printed "Minbari Starting Ambassador. Grey Council Member. Religious Caste.", pool
   "Minbari Ambassador. Delenn begins the game in your Ambassador Zone." (premiere); the deluxe
   record carries the same pool sentence plus the parenthetical "(Deluxe: now Fixed in boosters. May
   be replaced by Delenn Transformed via Chrysalis.)", which is NOT printed on this card.
2. diplomacy: printed 6 (green top badge), pool 7 (both records).
3. intrigue: printed 0 — no blue (Intrigue) badge is printed, and `RB:I/anatomy-of-a-card`
   (`BABYLON5_CCG_RULEBOOK.md` line 160) makes an unlisted ability zero — pool 3 (both records).
4. psi: printed 0 — no purple (Psi) badge, same rule — pool 2 (both records).
5. leadership: printed 3 (orange badge), pool 5 (both records).
6. traits: printed "Grey Council Member." and "Religious Caste." (and the rank line "Minbari
   Starting Ambassador.") exist; the pool has no `traits` field at all, so none is represented.

Checked and not a difference: title ("Delenn"), type/faction ("Minbari Character" =
CHARACTER/MINBARI), cost (no printed bubble; neither pool record carries a `cost` field — both
absent), isAmbassador (printed "Minbari Starting Ambassador." is consistent with pool true). Rarity
is not printed on the card face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`).

## Proposed corrected record

```json
{"id":"char_delenn","title":"Delenn","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"FIXED","faction":"MINBARI","set":"PREMIERE","imageKey":"delenn","text":"Minbari Starting Ambassador. Grey Council Member. Religious Caste.","diplomacy":6,"intrigue":0,"psi":0,"leadership":3,"isAmbassador":true,"traits":["Minbari Starting Ambassador","Grey Council Member","Religious Caste"]}
```

The same values apply to `de_char_delenn` (set DELUXE), whose printed text carries no
"(Deluxe: ...)" parenthetical. The proposed record is a **proposal**: the rewrite row decides what is
applied, and it is a separate claim on `resources`.
