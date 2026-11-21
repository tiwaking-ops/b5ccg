---
document:
  title: "Printed text of char_miagi_hidoshi read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Miagi Hidoshi.jpg.gif  (24,372 bytes)"
  pool_record: {id: "char_miagi_hidoshi", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", date: "2026-10-23", note: "earlier record for this card replaced by this one: it recorded one difference line and an unlabelled number list, where this row's acceptance asks for every printed number, every trait, the pool record quoted and every differing field named. Its readings agree with this one where they overlap; its provenance is preserved here rather than overwritten"}
---

# Miagi Hidoshi

## Printed text (transcribed verbatim)

Reading method: scan resolved with `.agent/tools/find-card-scan.ps1`; read as an image at native size
(305x441). No cropping was needed: the badge, cost bubble, rules text and flavour are legible at
native size. No OCR was used.

Title: Miagi Hidoshi
Type line: Human Character
Printed numbers: one ability badge, green "6" (Diplomacy, top of the art frame's left edge); the
rules text prints "2", "+1" and "10". No blue (Intrigue), purple (Psi) or orange (Leadership) badge is
printed. Influence cost bubble orange "8" (lower right).
Printed traits: "Earth Alliance Senator." (a bold qualifier line).

Rules text:
Earth Alliance Senator.
For every 2 influence you apply, Miagi Hidoshi gains +1 Diplomacy for the rest of the turn, up to a maximum ability of 10 Diplomacy.

Flavour text:
Senator Hidoshi is a liaison between Babylon 5 and EarthGov. His grandfather worked in space docks, so he has a natural sympathy for Babylon 5's Docker's Guild, but must represent the official policy of the Earth Alliance Senate.

## Illegible regions

- None. Title, type line, the trait line, all rules text, the flavour block, the green "6" badge and
  the "8" cost bubble were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of the
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_miagi_hidoshi` — this card has one printing, so there is no
deluxe record; `.agent/tools/find-card-scan.ps1` maps it to itself):
> ```json
> {"id":"char_miagi_hidoshi","title":"Miagi Hidoshi","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"miagi_hidoshi","text":"Human character. Supporting role only.","diplomacy":2,"intrigue":2,"psi":0,"leadership":2,"isAmbassador":false,"cost":8}
> ```

## Verdict

CHANGED — the rules text and three ability ratings differ from the pool record.

Differences (printed versus pool):

1. text: printed "Earth Alliance Senator. For every 2 influence you apply, Miagi Hidoshi gains +1
   Diplomacy for the rest of the turn, up to a maximum ability of 10 Diplomacy.", pool "Human
   character. Supporting role only.".
2. diplomacy: printed 6 (green badge), pool 2.
3. intrigue: printed 0 — no blue badge, and `RB:I/anatomy-of-a-card` (`BABYLON5_CCG_RULEBOOK.md`
   line 160) makes an unlisted ability zero — pool 2.
4. leadership: printed 0 — no orange badge, same rule — pool 2.
5. traits: printed "Earth Alliance Senator." exists; the pool has no `traits` field at all, so it is
   unrepresented.

Checked and not a difference: title ("Miagi Hidoshi"), type/faction ("Human Character" =
CHARACTER/HUMAN), cost (printed 8 = pool 8), psi (printed 0 = pool 0), isAmbassador (no ambassador
marking printed; pool false). Rarity is not printed on the card face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`). The printed "up to a maximum ability of 10 Diplomacy" is
transcribed as printed; whether it caps a modified or a base value is a rulebook question and is not
decided here.

## Proposed corrected record

```json
{"id":"char_miagi_hidoshi","title":"Miagi Hidoshi","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"miagi_hidoshi","text":"Earth Alliance Senator. For every 2 influence you apply, Miagi Hidoshi gains +1 Diplomacy for the rest of the turn, up to a maximum ability of 10 Diplomacy.","diplomacy":6,"intrigue":0,"psi":0,"leadership":0,"isAmbassador":false,"cost":8,"traits":["Earth Alliance Senator"]}
```

The proposed record is a **proposal**: the rewrite row decides what is applied, and it is a separate
claim on `resources`.
