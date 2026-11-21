---
document:
  title: "Printed text of char_lyndisty read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Lyndisty.jpg.gif  (26,340 bytes)"
  pool_record: {id: "char_lyndisty", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", date: "2026-10-23", note: "earlier record for this card replaced by this one: it recorded one difference line and an unlabelled number list, where this row's acceptance asks for every printed number, every trait, the pool record quoted and every differing field named. Its provenance is preserved here rather than overwritten"}
---

# Lyndisty

## Printed text (transcribed verbatim)

Reading method: scan resolved with `.agent/tools/find-card-scan.ps1`; read as an image at native size
(305x441), then the single ability badge re-read from a 10x nearest-neighbour crop of the left edge
(`y=50..130`, `.agent/CARD-TEXT/.work-b34/v5_lyndisty_edge.png`). No OCR was used.

Title: Lyndisty
Type line: Centauri Character
Printed numbers: one ability badge, blue "2" (Intrigue, upper middle of the art frame's left edge);
the rules text prints the number "3". No green (Diplomacy), purple (Psi) or orange (Leadership) badge
is printed. Influence cost bubble orange "5" (lower right).
Printed traits: none. The rules box opens directly with the sentence below; no qualifier line is
printed.

Rules text:
Rotate Lyndisty to increase the damage on any Narn character who has been damaged but not neutralized this turn by 3.

Flavour text:
Lyndisty is betrothed to Vir through an arranged marriage. She lived on Narn during the occupation. Because she was raised to think of Narns as animals, she has no problem slaughtering them — an attitude that horrifies Vir.

## Illegible regions

- None. Title, type line, rules text, flavour block, the blue "2" badge and the "5" cost bubble were
  read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of the
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_lyndisty`):
> ```json
> {"id":"char_lyndisty","title":"Lyndisty","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"COMMON","faction":"CENTAURI","set":"PREMIERE","imageKey":"lyndisty","text":"Centauri character. May join any conflict as a supporter.","diplomacy":2,"intrigue":3,"psi":0,"leadership":1,"isAmbassador":false,"cost":5}
> ```

Deluxe record (`de_char_lyndisty`, the printing this scan shows):
> ```json
> {"id":"de_char_lyndisty","title":"Lyndisty","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"COMMON","faction":"CENTAURI","set":"DELUXE","imageKey":"lyndisty","text":"Centauri character. May join any conflict as a supporter.","diplomacy":2,"intrigue":3,"psi":0,"leadership":1,"isAmbassador":false,"cost":5}
> ```

## Verdict

CHANGED — the rules text and three ability ratings differ from both pool records.

Differences (printed versus pool):

1. text: printed "Rotate Lyndisty to increase the damage on any Narn character who has been damaged
   but not neutralized this turn by 3.", pool "Centauri character. May join any conflict as a
   supporter." (both records).
2. diplomacy: printed 0 — no green badge, and `RB:I/anatomy-of-a-card` (`BABYLON5_CCG_RULEBOOK.md`
   line 160) makes an unlisted ability zero — pool 2 (both records).
3. intrigue: printed 2 (blue badge), pool 3 (both records).
4. leadership: printed 0 — no orange badge, same rule — pool 1 (both records).

Checked and not a difference: title ("Lyndisty"), type/faction ("Centauri Character" =
CHARACTER/CENTAURI), cost (printed 5 = pool 5, both records), psi (printed 0 = pool 0), isAmbassador
(no ambassador marking printed; pool false). No trait is printed and the pool has no `traits` field,
so there is nothing to compare there. Rarity is not printed on the card face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`).

## Proposed corrected record

```json
{"id":"char_lyndisty","title":"Lyndisty","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"COMMON","faction":"CENTAURI","set":"PREMIERE","imageKey":"lyndisty","text":"Rotate Lyndisty to increase the damage on any Narn character who has been damaged but not neutralized this turn by 3.","diplomacy":0,"intrigue":2,"psi":0,"leadership":0,"isAmbassador":false,"cost":5}
```

The same values apply to `de_char_lyndisty` (set DELUXE). The proposed record is a **proposal**: the
rewrite row decides what is applied, and it is a separate claim on `resources`.
