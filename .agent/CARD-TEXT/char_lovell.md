---
document:
  title: "Printed text of char_lovell read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Lovell.jpg.gif  (30,061 bytes)"
  pool_record: {id: "char_lovell", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", date: "2026-10-23", note: "earlier record for this card replaced by this one: it recorded one difference line and an unlabelled number list, where this row's acceptance asks for every printed number, every trait, the pool record quoted and every differing field named. Its provenance is preserved here rather than overwritten"}
---

# Lovell

## Printed text (transcribed verbatim)

Reading method: scan resolved with `.agent/tools/find-card-scan.ps1`; read as an image at native size
(305x441), then the single ability badge re-read from a 10x nearest-neighbour crop of the left edge
(`y=60..150`, `.agent/CARD-TEXT/.work-b34/v5_lovell_edge.png`). No OCR was used.

Title: Lovell
Type line: Minbari Character
Printed numbers: one ability badge, blue "2" (Intrigue, upper middle of the art frame's left edge).
No green (Diplomacy), purple (Psi) or orange (Leadership) badge is printed. Influence cost bubble
orange "5" (lower right).
Printed traits: "Religious Caste." (a bold qualifier line).

Rules text:
Religious Caste.
Rotate Lovell to attack a Human character using Lovell's Intrigue.
Discard Lovell when he makes this attack.

Flavour text:
Lovell is a member of the Third Fane of Chudomo. Lovell hates Sheridan for his actions during the war. Lovell may attempt to frame Sheridan, and would be willing to sacrifice his own life to bring down the "Starkiller".

## Illegible regions

- None. Title, type line, the trait line, all three rules lines, the flavour block, the blue "2"
  badge and the "5" cost bubble were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of the
  ability badge, and the small dark icon at the lower left below the rules box.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_lovell`):
> ```json
> {"id":"char_lovell","title":"Lovell","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"COMMON","faction":"MINBARI","set":"PREMIERE","imageKey":"lovell","text":"Minbari character. Once per round, Lovell may add 1 to your Diplomacy conflict total.","diplomacy":3,"intrigue":1,"psi":1,"leadership":1,"isAmbassador":false,"cost":5}
> ```

Deluxe record (`de_char_lovell`, the printing this scan shows):
> ```json
> {"id":"de_char_lovell","title":"Lovell","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"COMMON","faction":"MINBARI","set":"DELUXE","imageKey":"lovell","text":"Minbari character. Once per round, Lovell may add 1 to your Diplomacy conflict total. (Deluxe major change: Lovell now also adds 1 to your Psi total.)","diplomacy":3,"intrigue":1,"psi":2,"leadership":1,"isAmbassador":false,"cost":5}
> ```

## Verdict

CHANGED — the rules text and all four ability ratings differ from the pool records.

Differences (printed versus pool):

1. text: printed "Religious Caste. Rotate Lovell to attack a Human character using Lovell's Intrigue.
   Discard Lovell when he makes this attack.", pool "Minbari character. Once per round, Lovell may add
   1 to your Diplomacy conflict total." (premiere); the deluxe record carries the same pool text plus
   a parenthetical "(Deluxe major change: Lovell now also adds 1 to your Psi total.)" that is NOT
   printed on this card.
2. diplomacy: printed 0 — no green badge, and `RB:I/anatomy-of-a-card` (`BABYLON5_CCG_RULEBOOK.md`
   line 160) makes an unlisted ability zero — pool 3 (both records).
3. intrigue: printed 2 (blue badge), pool 1 (both records).
4. psi: printed 0 — no purple badge, same rule — pool 1 (premiere), 2 (deluxe).
5. leadership: printed 0 — no orange badge, same rule — pool 1 (both records).
6. traits: printed "Religious Caste." exists; the pool has no `traits` field at all, so it is
   unrepresented.

Checked and not a difference: title ("Lovell"), type/faction ("Minbari Character" =
CHARACTER/MINBARI), cost (printed 5 = pool 5, both records), isAmbassador (no ambassador marking
printed; pool false). Rarity is not printed on the card face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`); the "discard when he attacks" wording is transcription,
not interpretation.

## Proposed corrected record

```json
{"id":"char_lovell","title":"Lovell","type":"CHARACTER","subtype":"CHARACTER_MINBARI","rarity":"COMMON","faction":"MINBARI","set":"PREMIERE","imageKey":"lovell","text":"Religious Caste. Rotate Lovell to attack a Human character using Lovell's Intrigue. Discard Lovell when he makes this attack.","diplomacy":0,"intrigue":2,"psi":0,"leadership":0,"isAmbassador":false,"cost":5,"traits":["Religious Caste"]}
```

The same values apply to `de_char_lovell` (set DELUXE), whose printed text carries no "(Deluxe ...)"
parenthetical. The proposed record is a **proposal**: the rewrite row decides what is applied, and it
is a separate claim on `resources`.
