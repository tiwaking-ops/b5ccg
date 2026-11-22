---
document:
  title: "Printed text of char_dhaliri read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Dhaliri.jpg.gif  (24,864 bytes)"
  pool_record: {id: "char_dhaliri", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "opencode-mimo-v2-6-flash-free-01", version: "mimo-v2.6-flash-free", date: "2026-10-23", note: "earlier record for this card replaced by this one; this reading is a direct image read, and the earlier provenance is preserved here rather than overwritten"}
---

# Dhaliri

## Printed text (transcribed verbatim)

Reading method: the scan path was resolved with `.agent/tools/find-card-scan.ps1`. The scan was read
as an image at native size (305x441); both ability badges were re-read from a 10x
nearest-neighbour crop of the left edge (`y=60..160`, `.agent/CARD-TEXT/.work-b34/v4_dh_edge.png`)
and the cost bubble from an 8x crop (`.agent/CARD-TEXT/.work-b34/v4_dh_cost.png`). No OCR was used.

Title: Dhaliri
Type line: Minbari Character
Printed numbers: two ability badges on the art frame's left edge — green "6" at the top (Diplomacy)
and blue "2" below it (Intrigue); the rules text prints the number "1". No purple (Psi) or orange
(Leadership) badge is printed. Influence cost bubble orange "8" (lower right).
Printed traits: "Grey Council Member.", "Religious Caste." (two bold qualifier lines).

Rules text:
Grey Council Member.
Religious Caste.
When Dhaliri is neutralized, he suffers 1 additional point of severe damage.

Flavour text:
The religious caste often leads the Council, as they advise patience and a wait and see approach to problems. This cautious approach will usually win over several members of the other castes to their point of view.

## Illegible regions

- None. Title, type line, both trait lines, all rules text, the flavour block, both badge digits and
  the "8" cost bubble were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of each
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_dhaliri`):
> ```json
> {"id":"char_dhaliri","title":"Dhaliri","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"UNCOMMON","faction":"MINBARI","set":"PREMIERE","imageKey":"dhaliri","text":"Minbari character. While in Inner Circle, opponents must spend 1 extra Influence to target your characters with Intrigue conflicts.","diplomacy":3,"intrigue":2,"psi":2,"leadership":2,"isAmbassador":false,"cost":8}
> ```

The Deluxe record (`de_char_dhaliri`) is identical apart from `id` and `set` (`DELUXE`); text and
all ratings are the same.

## Verdict

CHANGED — the rules text and three of the four ability ratings differ from the pool record.

Differences (printed versus pool):

1. text: printed "Grey Council Member. Religious Caste. When Dhaliri is neutralized, he suffers 1
   additional point of severe damage.", pool "Minbari character. While in Inner Circle, opponents
   must spend 1 extra Influence to target your characters with Intrigue conflicts." (both records).
2. diplomacy: printed 6 (green top badge), pool 3 (both records).
3. psi: printed 0 — no purple (Psi) badge is printed, and `RB:I/anatomy-of-a-card`
   (`BABYLON5_CCG_RULEBOOK.md` line 160) makes an unlisted ability zero — pool 2 (both records).
4. leadership: printed 0 — no orange (Leadership) badge, same rule — pool 2 (both records).
5. traits: printed "Grey Council Member." and "Religious Caste." exist; the pool has no `traits`
   field at all, so neither is represented.

Checked and not a difference: title ("Dhaliri"), type/faction ("Minbari Character" =
CHARACTER/MINBARI), cost (printed 8 = pool 8, both records), intrigue (printed 2 = pool 2, both
records), isAmbassador (no ambassador marking printed; pool false). Rarity is not printed on the card
face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`).

## Proposed corrected record

```json
{"id":"char_dhaliri","title":"Dhaliri","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"UNCOMMON","faction":"MINBARI","set":"PREMIERE","imageKey":"dhaliri","text":"Grey Council Member. Religious Caste. When Dhaliri is neutralized, he suffers 1 additional point of severe damage.","diplomacy":6,"intrigue":2,"psi":0,"leadership":0,"isAmbassador":false,"cost":8,"traits":["Grey Council Member","Religious Caste"]}
```

The same values apply to `de_char_dhaliri` (set DELUXE). The proposed record is a **proposal**: the
rewrite row decides what is applied, and it is a separate claim on `resources`.
