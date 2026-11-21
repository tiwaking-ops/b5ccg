---
document:
  title: "Printed text of char_marcus_cole read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Marcus Cole.jpg.gif  (28,892 bytes)"
  pool_record: {id: "char_marcus_cole", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", date: "2026-10-23", note: "earlier record for this card replaced by this one: it recorded one difference line and an unlabelled number list, where this row's acceptance asks for every printed number, every trait, the pool record quoted and every differing field named. Its readings agree with this one where they overlap; its provenance is preserved here rather than overwritten"}
---

# Marcus Cole

## Printed text (transcribed verbatim)

Reading method: scan resolved with `.agent/tools/find-card-scan.ps1`; read as an image at native size
(305x441), then both ability badges re-read from a 10x nearest-neighbour crop of the left edge
(`y=50..180`, `.agent/CARD-TEXT/.work-b34/v5_marcus_edge.png`). No OCR was used.

Title: Marcus Cole
Type line: Neutral Character
Printed numbers: two ability badges on the art frame's left edge — blue "5" (Intrigue) and orange "2"
(Leadership); the rules text prints the numbers "7" and "2". No green (Diplomacy) and no purple (Psi)
badge is printed. Influence cost bubble orange "11" (lower right).
Printed traits: "Ranger." (a bold qualifier line under the type line).

Rules text:
Ranger.
The Human and Minbari players may sponsor Marcus Cole as if he had a 7 cost.
While you control Marcus Cole, the cost for you to sponsor any Ranger group is reduced by 2.

Flavour text:
Marcus Cole ran the Arisia Mining Company until a Shadow attack destroyed the colony and killed his brother William. Markus joined the Rangers to honor his pledge to William to continue the fight.

## Illegible regions

- None. Title, type line, the "Ranger." trait line, all rules lines, the flavour block, both badge
  digits and the "11" cost bubble were read.
- Printed spelling note, not an illegible region: the flavour text prints "Markus" in its second
  sentence where the card title prints "Marcus". Both spellings are legible and are transcribed as
  printed.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of each
  ability badge, and the small dark icon at the lower left below the rules box.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_marcus_cole`):
> ```json
> {"id":"char_marcus_cole","title":"Marcus Cole","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"RARE","faction":"NEUTRAL","set":"PREMIERE","imageKey":"marcus_cole","text":"Ranger. May be recruited by any faction. While in Inner Circle, your Military conflicts gain +2 and your Intrigue conflicts gain +1.","diplomacy":3,"intrigue":4,"psi":0,"leadership":4,"isAmbassador":false,"cost":11}
> ```

Deluxe record (`de_char_marcus_cole`, the printing this scan shows):
> ```json
> {"id":"de_char_marcus_cole","title":"Marcus Cole","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"RARE","faction":"NEUTRAL","set":"DELUXE","imageKey":"marcus_cole","text":"Ranger. May be recruited by any faction. While in Inner Circle, your Military conflicts gain +2 and your Intrigue conflicts gain +1. (Deluxe text change: Leadership stat increased from 4 to 5.)","diplomacy":3,"intrigue":4,"psi":0,"leadership":5,"isAmbassador":false,"cost":11}
> ```

## Verdict

CHANGED — the rules text and three ability ratings differ from the pool records.

Differences (printed versus pool):

1. text: printed "Ranger. The Human and Minbari players may sponsor Marcus Cole as if he had a 7
   cost. While you control Marcus Cole, the cost for you to sponsor any Ranger group is reduced by
   2.", pool "Ranger. May be recruited by any faction. While in Inner Circle, your Military conflicts
   gain +2 and your Intrigue conflicts gain +1." (premiere); the deluxe record carries the same pool
   text plus a parenthetical "(Deluxe text change: Leadership stat increased from 4 to 5.)" that is
   NOT printed on this card.
2. diplomacy: printed 0 — no green badge, and `RB:I/anatomy-of-a-card` (`BABYLON5_CCG_RULEBOOK.md`
   line 160) makes an unlisted ability zero — pool 3 (both records).
3. intrigue: printed 5 (blue badge), pool 4 (both records).
4. leadership: printed 2 (orange badge), pool 4 (premiere), 5 (deluxe).
5. traits: printed "Ranger." exists as a qualifier; the pool has no `traits` field at all, so it is
   unrepresented. (The pool's `text` also begins with the word "Ranger", but that is prose in a
   different field, not a trait.)

Checked and not a difference: title ("Marcus Cole"), type/faction ("Neutral Character" =
CHARACTER/NEUTRAL), cost (printed 11 = pool 11, both records), psi (printed 0 = pool 0), isAmbassador
(no ambassador marking printed; pool false). Rarity is not printed on the card face and was not
compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`).

## Proposed corrected record

```json
{"id":"char_marcus_cole","title":"Marcus Cole","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"RARE","faction":"NEUTRAL","set":"PREMIERE","imageKey":"marcus_cole","text":"Ranger. The Human and Minbari players may sponsor Marcus Cole as if he had a 7 cost. While you control Marcus Cole, the cost for you to sponsor any Ranger group is reduced by 2.","diplomacy":0,"intrigue":5,"psi":0,"leadership":2,"isAmbassador":false,"cost":11,"traits":["Ranger"]}
```

The same values apply to `de_char_marcus_cole` (set DELUXE), whose printed text carries no
"(Deluxe ...)" parenthetical. The proposed record is a **proposal**: the rewrite row decides what is
applied, and it is a separate claim on `resources`.
