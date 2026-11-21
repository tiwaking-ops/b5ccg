---
document:
  title: "Printed text of char_drigo read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Drigo.jpg.gif  (18,786 bytes)"
  pool_record: {id: "char_drigo", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "opencode-mimo-v2-6-flash-free-01", version: "mimo-v2.6-flash-free", date: "2026-10-23", basis: "LlamaParse OCR, not an image read", note: "earlier record for this card replaced by this one; this reading is a direct image read, and the earlier provenance is preserved here rather than overwritten"}
---

# Drigo

## Printed text (transcribed verbatim)

Reading method: the scan path was resolved with `.agent/tools/find-card-scan.ps1`. The scan was read
as an image at native size (305x441); both ability badges were re-read from a 10x nearest-neighbour
crop of the left edge (`y=40..120`, `.agent/CARD-TEXT/.work-b34/v4_dg_edge.png`) and the flavour
block from a 4x crop (`.agent/CARD-TEXT/.work-b34/v4_dr_flav.png`). No OCR was used.

Title: Drigo
Type line: Centauri Character
Printed numbers: two ability badges on the art frame's left edge — green "2" at the top (Diplomacy)
and blue "4" below it (Intrigue); the rules text prints "-2". No purple (Psi) or orange (Leadership)
badge is printed. Influence cost bubble orange "8" (lower right).
Printed traits: none. The card prints no trait or qualifier line; its rules box opens directly with
the sentence transcribed below.

Rules text:
You may play character enhancements on Drigo at -2 influence cost.

Flavour text:
Drigo is the bureaucrat overseeing the Centauri occupation of Narn. He is loyal to House Refa and has no apparent sympathy for Londo Mollari.

## Illegible regions

- None. Title, type line, all rules text, the flavour block, both badge digits and the "8" cost
  bubble were read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem left of each
  ability badge.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_drigo` — this card has one printing, so there is no deluxe
record; `.agent/tools/find-card-scan.ps1` maps it to itself):
> ```json
> {"id":"char_drigo","title":"Drigo","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"FIXED","faction":"CENTAURI","set":"PREMIERE","imageKey":"drigo","text":"Centauri character.","diplomacy":2,"intrigue":3,"psi":0,"leadership":1,"isAmbassador":false,"cost":8}
> ```

## Verdict

CHANGED — the rules text and two ability ratings differ from the pool record.

Differences (printed versus pool):

1. text: printed "You may play character enhancements on Drigo at -2 influence cost.", pool
   "Centauri character.".
2. intrigue: printed 4 (blue badge), pool 3.
3. leadership: printed 0 — no orange (Leadership) badge is printed, and `RB:I/anatomy-of-a-card`
   (`BABYLON5_CCG_RULEBOOK.md` line 160) makes an unlisted ability zero — pool 1.
4. traits: nothing printed and nothing pooled: the card prints no trait line and the pool has no
   `traits` field at all, so there is no difference to record here.

Checked and not a difference: title ("Drigo"), type/faction ("Centauri Character" =
CHARACTER_CENTAURI), cost (printed 8 = pool 8), diplomacy (printed 2 = pool 2), psi (printed 0 =
pool 0), isAmbassador (no ambassador marking printed; pool false). Rarity is not printed on the card
face and was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`).

## Proposed corrected record

```json
{"id":"char_drigo","title":"Drigo","type":"CHARACTER","subtype":"CHARACTER_CENTAURI","rarity":"FIXED","faction":"CENTAURI","set":"PREMIERE","imageKey":"drigo","text":"You may play character enhancements on Drigo at -2 influence cost.","diplomacy":2,"intrigue":4,"psi":0,"leadership":0,"isAmbassador":false,"cost":8}
```

No `traits` key is proposed: the card prints none. The proposed record is a **proposal**: the rewrite
row decides what is applied, and it is a separate claim on `resources`.
