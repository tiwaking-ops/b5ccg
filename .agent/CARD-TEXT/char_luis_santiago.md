---
document:
  title: "Printed text of char_luis_santiago read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Luis Santiago.jpg.gif  (28,962 bytes)"
  pool_record: {id: "char_luis_santiago", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", date: "2026-10-23", note: "earlier record for this card replaced by this one: it recorded one difference line and an unlabelled number list, where this row's acceptance asks for every printed number, every trait, the pool record quoted and every differing field named. Its provenance is preserved here rather than overwritten"}
---

# Luis Santiago

## Printed text (transcribed verbatim)

Reading method: scan resolved with `.agent/tools/find-card-scan.ps1`; read as an image at native size
(305x441), then the single ability badge re-read from a 10x nearest-neighbour crop of the left edge
(`y=50..120`, `.agent/CARD-TEXT/.work-b34/v5_santiago_edge.png`) and the cost bubble from an 8x crop
(`v5_santiago_cost.png`). No OCR was used.

Title: Luis Santiago
Type line: Human Character
Printed numbers: one ability badge, green "12" (Diplomacy, top of the art frame's left edge — a
two-digit rating). No blue (Intrigue), purple (Psi) or orange (Leadership) badge is printed.
Influence cost bubble orange "11" (lower right).
Printed traits: "Earth Alliance President." (a bold qualifier line).

Rules text:
Earth Alliance President.
Luis Santiago cannot become an Inner Circle character.
Rotate Luis Santiago to move any altered Human tension or unrest to the level at which it began the turn.

Flavour text:
Luis Santiago was re-elected president in 2258. His campaign promises included cutting spending, keeping Earth out of war, resolving problems with the Mars colony, and preserving Earth cultures. He strongly supports Babylon 5's goals.

## Illegible regions

- None. Title, type line, the trait line, all rules lines, the flavour block, the two-digit "12"
  badge and the "11" cost bubble were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of the
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_luis_santiago`):
> ```json
> {"id":"char_luis_santiago","title":"Luis Santiago","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"RARE","faction":"HUMAN","set":"PREMIERE","imageKey":"luis_santiago","text":"While Luis Santiago is in your Ambassador Zone (not Inner Circle), gain 2 Influence at the start of each round.","diplomacy":5,"intrigue":3,"psi":0,"leadership":4,"isAmbassador":false,"cost":11}
> ```

Deluxe record (`de_char_luis_santiago`, the printing this scan shows):
> ```json
> {"id":"de_char_luis_santiago","title":"Luis Santiago","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"RARE","faction":"HUMAN","set":"DELUXE","imageKey":"luis_santiago","text":"While Luis Santiago is in your Ambassador Zone (not Inner Circle), gain 2 Influence at the start of each round. (Deluxe errata: if Santiago moves to Inner Circle, this effect is suspended, not lost.)","diplomacy":5,"intrigue":3,"psi":0,"leadership":4,"isAmbassador":false,"cost":11}
> ```

## Verdict

CHANGED — the rules text and three ability ratings differ from the pool records.

Differences (printed versus pool):

1. text: printed "Earth Alliance President. Luis Santiago cannot become an Inner Circle character.
   Rotate Luis Santiago to move any altered Human tension or unrest to the level at which it began
   the turn.", pool "While Luis Santiago is in your Ambassador Zone (not Inner Circle), gain 2
   Influence at the start of each round." (premiere); the deluxe record carries the same pool text
   plus a parenthetical "(Deluxe errata: if Santiago moves to Inner Circle, this effect is suspended,
   not lost.)" that is NOT printed on this card.
2. diplomacy: printed 12 (green badge), pool 5 (both records).
3. intrigue: printed 0 — no blue badge, and `RB:I/anatomy-of-a-card` (`BABYLON5_CCG_RULEBOOK.md`
   line 160) makes an unlisted ability zero — pool 3 (both records).
4. leadership: printed 0 — no orange badge, same rule — pool 4 (both records).
5. traits: printed "Earth Alliance President." exists; the pool has no `traits` field at all, so it is
   unrepresented.

Checked and not a difference: title ("Luis Santiago"), type/faction ("Human Character" =
CHARACTER/HUMAN), cost (printed 11 = pool 11, both records), psi (printed 0 = pool 0), isAmbassador
(no ambassador marking printed; pool false). Rarity is not printed on the card face and was not
compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`).

## Proposed corrected record

```json
{"id":"char_luis_santiago","title":"Luis Santiago","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"RARE","faction":"HUMAN","set":"PREMIERE","imageKey":"luis_santiago","text":"Earth Alliance President. Luis Santiago cannot become an Inner Circle character. Rotate Luis Santiago to move any altered Human tension or unrest to the level at which it began the turn.","diplomacy":12,"intrigue":0,"psi":0,"leadership":0,"isAmbassador":false,"cost":11,"traits":["Earth Alliance President"]}
```

The same values apply to `de_char_luis_santiago` (set DELUXE), whose printed text carries no
"(Deluxe ...)" parenthetical. The proposed record is a **proposal**: the rewrite row decides what is
applied, and it is a separate claim on `resources`.
