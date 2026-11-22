---
document:
  title: "Printed text of char_mary_ann_cramer read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Mary Ann Cramer.jpg.gif  (25,823 bytes)"
  pool_record: {id: "char_mary_ann_cramer", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", date: "2026-10-23", note: "earlier record for this card replaced by this one: it recorded one difference line and an unlabelled number list, where this row's acceptance asks for every printed number, every trait, the pool record quoted and every differing field named. Its provenance is preserved here rather than overwritten"}
---

# Mary Ann Cramer

## Printed text (transcribed verbatim)

Reading method: scan resolved with `.agent/tools/find-card-scan.ps1`; read as an image at native size
(305x441). No cropping was needed: the badge, cost bubble, rules text and flavour are legible at
native size. No OCR was used.

Title: Mary Ann Cramer
Type line: Neutral Character
Printed numbers: one ability badge, blue "1" (Intrigue, upper middle of the art frame's left edge);
the rules text prints the number "1". No green (Diplomacy), purple (Psi) or orange (Leadership) badge
is printed. Influence cost bubble orange "7" (lower right).
Printed traits: "Media Character." (a bold qualifier line).

Rules text:
Media Character.
Rotate to move one tension rating of any player by 1.

Flavour text:
Mary Ann Cramer is a reporter for the Interstellar News Network. She has little respect for official protocol. She will charge into Command and Control in pursuit of a story.

## Illegible regions

- None. Title, type line, the trait line, both rules lines, the flavour block, the blue "1" badge and
  the "7" cost bubble were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of the
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_mary_ann_cramer`):
> ```json
> {"id":"char_mary_ann_cramer","title":"Mary Ann Cramer","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"COMMON","faction":"NEUTRAL","set":"PREMIERE","imageKey":"mary_ann_cramer","text":"Neutral character. Supporting role only.","diplomacy":2,"intrigue":2,"psi":0,"leadership":1,"isAmbassador":false,"cost":7}
> ```

Deluxe record (`de_char_mary_ann_cramer`, the printing this scan shows):
> ```json
> {"id":"de_char_mary_ann_cramer","title":"Mary Ann Cramer","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"COMMON","faction":"NEUTRAL","set":"DELUXE","imageKey":"mary_ann_cramer","text":"Neutral character. Supporting role only.","diplomacy":2,"intrigue":2,"psi":0,"leadership":1,"isAmbassador":false,"cost":7}
> ```

## Verdict

CHANGED — the rules text and three ability ratings differ from both pool records.

Differences (printed versus pool):

1. text: printed "Media Character. Rotate to move one tension rating of any player by 1.", pool
   "Neutral character. Supporting role only." (both records).
2. diplomacy: printed 0 — no green badge, and `RB:I/anatomy-of-a-card` (`BABYLON5_CCG_RULEBOOK.md`
   line 160) makes an unlisted ability zero — pool 2 (both records).
3. intrigue: printed 1 (blue badge), pool 2 (both records).
4. leadership: printed 0 — no orange badge, same rule — pool 1 (both records).
5. traits: printed "Media Character." exists; the pool has no `traits` field at all, so it is
   unrepresented.

Checked and not a difference: title ("Mary Ann Cramer"), type/faction ("Neutral Character" =
CHARACTER/NEUTRAL), cost (printed 7 = pool 7, both records), psi (printed 0 = pool 0), isAmbassador
(no ambassador marking printed; pool false). Rarity is not printed on the card face and was not
compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`).

## Proposed corrected record

```json
{"id":"char_mary_ann_cramer","title":"Mary Ann Cramer","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"COMMON","faction":"NEUTRAL","set":"PREMIERE","imageKey":"mary_ann_cramer","text":"Media Character. Rotate to move one tension rating of any player by 1.","diplomacy":0,"intrigue":1,"psi":0,"leadership":0,"isAmbassador":false,"cost":7,"traits":["Media Character"]}
```

The same values apply to `de_char_mary_ann_cramer` (set DELUXE). The proposed record is a
**proposal**: the rewrite row decides what is applied, and it is a separate claim on `resources`.
