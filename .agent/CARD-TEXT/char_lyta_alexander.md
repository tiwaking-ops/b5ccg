---
document:
  title: "Printed text of char_lyta_alexander read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Lyta Alexander.jpg.gif  (20,985 bytes)"
  pool_record: {id: "char_lyta_alexander", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", date: "2026-10-23", note: "earlier record for this card replaced by this one: it recorded one difference line and an unlabelled number list, where this row's acceptance asks for every printed number, every trait, the pool record quoted and every differing field named. Its provenance is preserved here rather than overwritten"}
---

# Lyta Alexander

## Printed text (transcribed verbatim)

Reading method: scan resolved with `.agent/tools/find-card-scan.ps1`; read as an image at native size
(305x441), then both ability badges re-read from a 10x nearest-neighbour crop of the left edge
(`y=50..160`, `.agent/CARD-TEXT/.work-b34/v5_lyta_edge.png`). No OCR was used.

Title: Lyta Alexander
Type line: Neutral Character
Printed numbers: two ability badges on the art frame's left edge — blue "1" (Intrigue) and purple "5"
(Psi). No green (Diplomacy) and no orange (Leadership) badge is printed. Influence cost bubble orange
"8" (lower right).
Printed traits: none. The rules box opens directly with the sentence below; no qualifier line is
printed.

Rules text:
The cost to play Lyta Alexander is reduced by the number of Vorlon Marks in your faction.

Flavour text:
Lyta Alexander was Babylon 5's first telepath. After scanning Kosh to save his life, she was interrogated by the Psi Corps. Lyta went on the run, answering a call in her mind to go to Vorlon space.

## Illegible regions

- None. Title, type line, rules text, flavour block, both badge digits and the "8" cost bubble were
  read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of each
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_lyta_alexander` — this card has one printing, so there is no
deluxe record; `.agent/tools/find-card-scan.ps1` maps it to itself):
> ```json
> {"id":"char_lyta_alexander","title":"Lyta Alexander","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"FIXED","faction":"NEUTRAL","set":"PREMIERE","imageKey":"lyta_alexander","text":"Neutral telepath. May be recruited by any faction. Adds Psi to any faction's Psi conflict.","diplomacy":2,"intrigue":2,"psi":5,"leadership":1,"isAmbassador":false,"cost":8}
> ```

## Verdict

CHANGED — the rules text and three ability ratings differ from the pool record.

Differences (printed versus pool):

1. text: printed "The cost to play Lyta Alexander is reduced by the number of Vorlon Marks in your
   faction.", pool "Neutral telepath. May be recruited by any faction. Adds Psi to any faction's Psi
   conflict.".
2. diplomacy: printed 0 — no green badge, and `RB:I/anatomy-of-a-card` (`BABYLON5_CCG_RULEBOOK.md`
   line 160) makes an unlisted ability zero — pool 2.
3. intrigue: printed 1 (blue badge), pool 2.
4. leadership: printed 0 — no orange badge, same rule — pool 1.

Checked and not a difference: title ("Lyta Alexander"), type/faction ("Neutral Character" =
CHARACTER/NEUTRAL), cost (printed 8 = pool 8), psi (printed 5 = pool 5), isAmbassador (no ambassador
marking printed; pool false). No trait is printed and the pool has no `traits` field, so there is
nothing to compare there. Rarity is not printed on the card face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`). The printed card does not explain what a "Vorlon Mark"
is; that is a rulebook question, not a transcription one, and is not decided here.

## Proposed corrected record

```json
{"id":"char_lyta_alexander","title":"Lyta Alexander","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"FIXED","faction":"NEUTRAL","set":"PREMIERE","imageKey":"lyta_alexander","text":"The cost to play Lyta Alexander is reduced by the number of Vorlon Marks in your faction.","diplomacy":0,"intrigue":1,"psi":5,"leadership":0,"isAmbassador":false,"cost":8}
```

The proposed record is a **proposal**: the rewrite row decides what is applied, and it is a separate
claim on `resources`.
