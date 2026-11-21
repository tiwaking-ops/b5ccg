---
document:
  title: "Printed text of char_dan_randall read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "buffy-desktop-fast-2026-10-26"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\Dan Randall.jpg.gif  (26,381 bytes)"
  pool_record: {id: "char_dan_randall", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes:
    - {author_llm: "opencode-mimo-v2-6-flash-free-01", version: "mimo-v2.6-flash-free", date: "2026-10-23", note: "earlier record for this card replaced by this one; this reading is a direct image read, and the earlier provenance is preserved here rather than overwritten"}
---

# Dan Randall

## Printed text (transcribed verbatim)

Reading method: the scan path was resolved with `.agent/tools/find-card-scan.ps1`. The scan was
read as an image at native size (305x441), and the ability badge was re-read from a 10x
nearest-neighbour crop of the left edge (`y=40..90`, `.agent/CARD-TEXT/.work-b34/v4_dan_edge.png`)
to confirm the digit. No OCR was used.

Title: Dan Randall
Type line: Neutral Character
Printed numbers: ability badge green "1" (Diplomacy, top of the art frame's left edge); influence
cost bubble orange "7" (lower right).
Printed traits: "Media Character." (a bold qualifier line standing alone at the head of the rules
box).

Rules text:
Media Character.
Rotate Dan Randall and apply 3 influence to force another player to apply 4 influence (for no effect).

Flavour text:
Dan Randall is a reporter for the Interstellar News Network. Unlike some of his colleagues, he won't quit his job if ISN becomes a propaganda outlet for a fascist Earth government. Randall claims he'll fight to get out what truth he can.

## Illegible regions

- None. Title, type line, trait line, rules text, flavour text, the green "1" badge and the orange
  "7" cost bubble were all read.
- Uninterpreted (legible but not adopted as any value): the small coin-shaped emblem printed to the
  left of every ability badge. It is not a digit and was not read as one.

## Pool record text (current, quoted)

Premiere record (the canonical id `char_dan_randall`):
> ```json
> {"id":"char_dan_randall","title":"Dan Randall","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"COMMON","faction":"NEUTRAL","set":"PREMIERE","imageKey":"dan_randall","text":"Neutral character. Supporting role only.","diplomacy":2,"intrigue":2,"psi":0,"leadership":1,"isAmbassador":false,"cost":7}
> ```

Deluxe record (`de_char_dan_randall`, the printing this scan shows) is identical apart from
`id` (`de_char_dan_randall`) and `set` (`DELUXE`); its `text` and all four ratings are the same as
the premiere record's.

## Verdict

CHANGED — the rules text and three of the four ability ratings differ from the pool record.

Differences (printed versus pool):

1. text: printed "Media Character. Rotate Dan Randall and apply 3 influence to force another player
   to apply 4 influence (for no effect).", pool "Neutral character. Supporting role only." (both
   records).
2. diplomacy: printed 1 (green top badge), pool 2 (both records).
3. intrigue: printed 0 — no blue (Intrigue) badge is printed, and `RB:I/anatomy-of-a-card`
   (`BABYLON5_CCG_RULEBOOK.md` line 160) states a character with no listed rating in an ability has
   a rating of zero — pool 2 (both records).
4. leadership: printed 0 — no orange (Leadership) badge is printed, same rule — pool 1 (both
   records).
5. traits: printed "Media Character." exists; the pool has no `traits` field at all (0 of 446
   records), so it is unrepresented in the pool.

Checked and not a difference: title ("Dan Randall"), type/faction ("Neutral Character" =
CHARACTER/NEUTRAL), cost (printed 7 = pool 7, both records), psi (printed 0 = pool 0),
isAmbassador (no ambassador marking printed; pool false). Rarity is not printed on the card face and
was not compared.

Interpretation note (advisory): mapping a printed badge to a stat follows the rulebook's own colour
and position key (`RB:I/anatomy-of-a-card`: Diplomacy green top, Intrigue blue upper middle, Psi
purple lower middle, Leadership orange bottom). The mapping is an interpretation, not a printed
field name.

## Proposed corrected record

```json
{"id":"char_dan_randall","title":"Dan Randall","type":"CHARACTER","subtype":"CHARACTER_NEUTRAL","rarity":"COMMON","faction":"NEUTRAL","set":"PREMIERE","imageKey":"dan_randall","text":"Media Character. Rotate Dan Randall and apply 3 influence to force another player to apply 4 influence (for no effect).","diplomacy":1,"intrigue":0,"psi":0,"leadership":0,"isAmbassador":false,"cost":7,"traits":["Media Character"]}
```

The same values apply to `de_char_dan_randall` (set DELUXE). The proposed record is a **proposal**:
the rewrite row decides what is applied, and it is a separate claim on `resources`.
