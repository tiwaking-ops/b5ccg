---
document:
  title: "Printed text of char_michael_garibaldi read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Michael Garibaldi.jpg.gif  (24,024 bytes)"
  pool_record: {id: "char_michael_garibaldi", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "hermes-beam-03", version: "reflection-beam-1.0-501b-a23b-free", date: "2026-10-23", note: "earlier record for this card replaced by this one: it recorded one difference line and an unlabelled number list, where this row's acceptance asks for every printed number, every trait, the pool record quoted and every differing field named. Its provenance is preserved here rather than overwritten"}
---

# Michael Garibaldi

## Printed text (transcribed verbatim)

Reading method: scan resolved with `.agent/tools/find-card-scan.ps1`; read as an image at native size
(305x440), then the single ability badge re-read from a 10x nearest-neighbour crop of the left edge
(`y=60..150`, `.agent/CARD-TEXT/.work-b34/v5_gari_edge.png`). The badge's colour was checked by
pixel sample as well as by eye: the badge body reads R70 G74 B103 (blue dominant), i.e. blue, not
green. No OCR was used.

Title: Michael Garibaldi
Type line: Human Character
Printed numbers: one ability badge, blue "3" (Intrigue, upper middle of the art frame's left edge). No
green (Diplomacy), purple (Psi) or orange (Leadership) badge is printed. Influence cost bubble orange
"8" (lower right).
Printed traits: none. The rules box opens directly with the sentence below; no qualifier line is
printed.

Rules text:
Michael Garibaldi's Intrigue is doubled while he is opposing an Intrigue conflict or while he is attacked.
Michael Garibaldi may use his Intrigue as Diplomacy.

Flavour text:
Michael Garibaldi is Babylon 5's Security Chief. He was appointed by Jeffrey Sinclair, whom he'd met on Mars. Sinclair hired him for the job over the protests of EarthGov. He has excellent investigative instincts that sometimes lead him into danger.

## Illegible regions

- None. Title, type line, both rules lines, the flavour block, the blue "3" badge and the "8" cost
  bubble were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of the
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_michael_garibaldi` — this card has one printing, so there is
no deluxe record; `.agent/tools/find-card-scan.ps1` maps it to itself):
> ```json
> {"id":"char_michael_garibaldi","title":"Michael Garibaldi","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"michael_garibaldi","text":"While Michael Garibaldi is in your Inner Circle, once per round you may look at the top card of one opponent's draw pile.","diplomacy":2,"intrigue":5,"psi":0,"leadership":3,"isAmbassador":false,"cost":8}
> ```

## Verdict

CHANGED — the rules text and three ability ratings differ from the pool record.

Differences (printed versus pool):

1. text: printed "Michael Garibaldi's Intrigue is doubled while he is opposing an Intrigue conflict or
   while he is attacked. Michael Garibaldi may use his Intrigue as Diplomacy.", pool "While Michael
   Garibaldi is in your Inner Circle, once per round you may look at the top card of one opponent's
   draw pile.".
2. diplomacy: printed 0 — no green badge, and `RB:I/anatomy-of-a-card` (`BABYLON5_CCG_RULEBOOK.md`
   line 160) makes an unlisted ability zero — pool 2. Note that the printed text lets him *use* his
   Intrigue as Diplomacy; that is an effect in the text, not a printed Diplomacy rating.
3. intrigue: printed 3 (blue badge), pool 5.
4. leadership: printed 0 — no orange badge, same rule — pool 3.

Checked and not a difference: title ("Michael Garibaldi"), type/faction ("Human Character" =
CHARACTER/HUMAN), cost (printed 8 = pool 8), psi (printed 0 = pool 0), isAmbassador (no ambassador
marking printed; pool false). No trait is printed and the pool has no `traits` field, so there is
nothing to compare there. Rarity is not printed on the card face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`). The badge-colour call was checked numerically because at
this scan size a dark blue badge is easy to mistake for green.

## Proposed corrected record

```json
{"id":"char_michael_garibaldi","title":"Michael Garibaldi","type":"CHARACTER","subtype":"CHARACTER_HUMAN","rarity":"FIXED","faction":"HUMAN","set":"PREMIERE","imageKey":"michael_garibaldi","text":"Michael Garibaldi's Intrigue is doubled while he is opposing an Intrigue conflict or while he is attacked. Michael Garibaldi may use his Intrigue as Diplomacy.","diplomacy":0,"intrigue":3,"psi":0,"leadership":0,"isAmbassador":false,"cost":8}
```

The proposed record is a **proposal**: the rewrite row decides what is applied, and it is a separate
claim on `resources`.
