---
document:
  title: "Printed text of char_draal read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Draal.jpg.gif  (23,591 bytes)"
  pool_record: {id: "char_draal", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "opencode-mimo-v2-6-flash-free-01", version: "mimo-v2.6-flash-free", date: "2026-10-23", basis: "LlamaParse OCR, not an image read", note: "earlier record for this card replaced by this one; this reading is a direct image read, and the earlier provenance is preserved here rather than overwritten"}
---

# Draal

## Printed text (transcribed verbatim)

Reading method: the scan path was resolved with `.agent/tools/find-card-scan.ps1`. The scan was read
as an image at native size (305x441); the ability badge was re-read from a 10x nearest-neighbour crop
of the left edge (`y=45..105`, `.agent/CARD-TEXT/.work-b34/v4_dr_edge.png`). No OCR was used.

Title: Draal
Type line: Minbari Character
Printed numbers: ability badge green "3" (Diplomacy, top of the art frame's left edge). No blue
(Intrigue), purple (Psi) or orange (Leadership) badge is printed. Influence cost bubble orange "6"
(lower right).
Printed traits: "Religious Caste." (a bold qualifier line).

Rules text:
Religious Caste.
When attacking or being attacked, Draal applies his damage before his opponent.

Flavour text:
Draal is Delenn's mentor and close friend. After living his entire life on Minbar, he comes to Babylon 5 to say goodbye. When the Great Machine malfunctions beneath Epsilon III, he finds new purpose by placing himself within its matrix.

## Illegible regions

- None. Title, type line, the trait line, all rules text, the flavour block, the green "3" badge and
  the "6" cost bubble were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of the
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_draal` — this card has one printing, so there is no deluxe
record; `.agent/tools/find-card-scan.ps1` maps it to itself):
> ```json
> {"id":"char_draal","title":"Draal","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"FIXED","faction":"MINBARI","set":"PREMIERE","imageKey":"draal","text":"Draal may not be targeted by Conflict cards. While in your Inner Circle, draw one extra card per round.","diplomacy":5,"intrigue":2,"psi":4,"leadership":3,"isAmbassador":false,"cost":6}
> ```

## Verdict

CHANGED — the rules text and all four ability ratings differ from the pool record.

Differences (printed versus pool):

1. text: printed "Religious Caste. When attacking or being attacked, Draal applies his damage
   before his opponent.", pool "Draal may not be targeted by Conflict cards. While in your Inner
   Circle, draw one extra card per round.".
2. diplomacy: printed 3 (green badge), pool 5.
3. intrigue: printed 0 — no blue (Intrigue) badge is printed, and `RB:I/anatomy-of-a-card`
   (`BABYLON5_CCG_RULEBOOK.md` line 160) makes an unlisted ability zero — pool 2.
4. psi: printed 0 — no purple (Psi) badge, same rule — pool 4.
5. leadership: printed 0 — no orange (Leadership) badge, same rule — pool 3.
6. traits: printed "Religious Caste." exists; the pool has no `traits` field at all, so it is
   unrepresented.

Checked and not a difference: title ("Draal"), type/faction ("Minbari Character" =
CHARACTER/MINBARI), cost (printed 6 = pool 6), isAmbassador (no ambassador marking printed; pool
false). Rarity is not printed on the card face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`).

## Proposed corrected record

```json
{"id":"char_draal","title":"Draal","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"FIXED","faction":"MINBARI","set":"PREMIERE","imageKey":"draal","text":"Religious Caste. When attacking or being attacked, Draal applies his damage before his opponent.","diplomacy":3,"intrigue":0,"psi":0,"leadership":0,"isAmbassador":false,"cost":6,"traits":["Religious Caste"]}
```

The proposed record is a **proposal**: the rewrite row decides what is applied, and it is a separate
claim on `resources`.
