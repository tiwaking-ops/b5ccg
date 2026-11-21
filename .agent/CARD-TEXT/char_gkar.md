---
document:
  title: "Printed text of char_gkar read from its scan"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "freebuff-buffy-01", version: "buffy-freebuff-2026-10-26-01"}
  source_image: "C:\\temp\\projects\\Babylon5CCGGameDesign\\investigations\\card-images\\G Kar.jpg.gif"
  pool_record: {id: "char_gkar", file: "b5ccg/resources/cards/premiere.json"}
  extracted_date: "2026-10-26"
  supersedes: "pre-batch record authored by hermes-beam-03 (2026-10-23); this is an independent re-transcription from the scan for B5-0088, the earlier authorship is named here rather than overwritten silently"
  assessor_llm:
    - {name: "opencode (GLM-5.3 Flash Free)", version: "glm-5-3-flash-free, task B5-0165", date: "2026-10-30", note: "verification re-scan per proposal-b5-card-scanning-system-v1; model family GLM - the author's family is unestablished, so this pass is NOT confirmed independent by the AGENTS.md section 1 family rule; independence here rests on two model-free external corroborations, not on this agent"}
---

# G'Kar

## Printed text (transcribed verbatim)

Reading method: native vision read of the full scan (305x439), then LANCZOS
upscales: left badge column at 6x/12x/18x/26x/30x, bottom-right corner at
7x-12x, rules and flavour box at 5x; crops kept in
`.agent/CARD-TEXT/.work-b36/`. No OCR, no reading carried over from another card.

Title: G'Kar
Type line: Narn Character
Printed numbers:
- cost: NO COST ORB IS PRINTED. The bottom-right corner carries the last
  flavour line ("...code of honor that may be his salvation."); a 12x crop of
  that corner shows no orange cost orb and no digit. The pool likewise carries
  no cost field for this card.
- left-edge badges, top to bottom: green 5, blue 1, orange-brown <digit UNRESOLVED>
- each badge digit is preceded by a small circled glyph (see Illegible regions)
- "+2" inside the rules text
- a star glyph is printed at the bottom left (meaning not printed on the card)

Printed traits: none on a separate trait line. The rules box prints
"Starting Narn Ambassador." and "Member of the Kha'Ri." as standing lines.

Rules text:
Starting Narn Ambassador.
Member of the Kha'Ri.
G'Kar gains +2 Intrigue while he is the target of an Intrigue conflict.

Flavour text:
G'Kar is the Narn Regime's ambassador to Babylon 5. A veteran of his planet's war of liberation, he harbors a great hatred for the Centauri and a thirst for vengeance. Despite his anger, G'Kar has his own code of honor that may be his salvation.

## Illegible regions

- Third (orange-brown) left-edge badge digit, y ~176-196 on the 305x439 scan:
  UNRESOLVED. Tried: native read, LANCZOS 6x strip, 18x colour crop, 26x glyph
  crop, 30x colour crop, grayscale autocontrast, brightness-mask render, and
  pixel-IoU against digits read cleanly from the same printing (best match 0.34,
  no reliable winner). Candidates: 2 (the pre-batch record's reading), 3 (three
  of my colour reads) and 8 (one grayscale pass). Adopted: none - recorded as
  unresolved rather than guessed, per .agent/CARD-TEXT/README.md section 2.
  The pool comparison does not turn on this digit.
- Small circled glyph in front of each badge digit: UNRESOLVED. Tried: native
  read, LANCZOS 6x-30x crops, grayscale autocontrast, brightness-mask render.
  Candidates: leading digit ("0") or a letter initial. Adopted: none; the large
  digit is recorded as the printed value.
- Cost: the absence of a cost orb is a positive finding (the 12x corner crop
  shows flavour text and frame only), not an unread region.
- Badge colour to stat name: no label printed on the card. Not adopted.
- Star glyph, bottom left: printed, but its meaning is not printed on the card.
  Recorded as a printed mark, not interpreted.

## Pool record text (current, quoted)

> Narn Ambassador. G'Kar begins the game in your Ambassador Zone.

Full pool record: `{"id":"char_gkar","title":"G'Kar","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"FIXED","faction":"NARN","set":"PREMIERE","imageKey":"gkar","text":"Narn Ambassador. G'Kar begins the game in your Ambassador Zone.","diplomacy":4,"intrigue":5,"psi":0,"leadership":3,"isAmbassador":true}`

The deluxe record `de_char_gkar` carries the same text plus an annotation:
"(Deluxe: redistributed as Fixed in boosters. New text: once per round, G'Kar
may spend 1 Influence to add 2 to any Narn conflict total.)" - not printed on
the scan read; recorded as an unverified claim, not printed text.

## Verdict

CHANGED - the pool paraphrase covers only the first printed line; two printed
rules lines and the printed numbers have no pool counterpart.

Differences (printed versus pool):

1. rules text: printed "Starting Narn Ambassador. / Member of the Kha'Ri. / G'Kar gains +2 Intrigue while he is the target of an Intrigue conflict.", pool "Narn Ambassador. G'Kar begins the game in your Ambassador Zone." The pool carries only the starting-ambassador statement (as a paraphrase). "Member of the Kha'Ri." and the +2 Intrigue-when-targeted ability are missing from the pool and from every pool field.
2. printed numbers vs structured stats: printed badges {green 5, blue 1, orange-brown unresolved}, pool {diplomacy 4, intrigue 5, psi 0, leadership 3}. Printed 1 has no pool counterpart (pool has 4, 5, 0, 3); the printed "+2" in the rules text is an ability modifier and no pool field holds it. Because the badge-to-stat binding is not printed, no reading of the badges reproduces the pool stats from the card.
3. deluxe annotation "(Deluxe: redistributed as Fixed in boosters. New text: once per round, G'Kar may spend 1 Influence to add 2 to any Narn conflict total.)" is an unverified claim, not printed text of the scan read.

Checked and not a difference: title ("G'Kar") agrees; type line ("Narn Character") agrees with type CHARACTER, subtype CHARACTER_NARN, faction NARN; isAmbassador true agrees with the printed "Starting Narn Ambassador."; the absence of a printed cost agrees with the pool carrying no cost field; set PREMIERE agrees with the Premiere printing read.

## Proposed corrected record

```json
{"id":"char_gkar","title":"G'Kar","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"FIXED","faction":"NARN","set":"PREMIERE","imageKey":"gkar","text":"Starting Narn Ambassador.\nMember of the Kha'Ri.\nG'Kar gains +2 Intrigue while he is the target of an Intrigue conflict.","traits":["Kha'Ri","Ambassador"],"printedBadges":[5,1,null],"printedBadgeColours":["green","blue","orange-brown"],"printedMarks":["star (bottom left, meaning not printed)"],"diplomacy":4,"intrigue":5,"psi":0,"leadership":3,"isAmbassador":true,"_notes":"text is the printed rules text of record; cost stays absent because no cost orb is printed. printedBadges[2] is null: the third badge digit is unresolved (candidates 2, 3, 8 - see Illegible regions) and was not guessed. Stats keep the pool values - badge-to-stat binding unresolved. The deluxe redistribution/new-text note stays an unverified claim."}
```

The proposed record is a proposal. The rewrite row decides what is applied, and it is a separate claim on `resources`.

# Verification re-scan (B5-0165, 2026-10-30)

Verifying agent: `opencode (GLM-5.3 Flash Free)`, agent id
`opencode-glm-5-3-flash-free-16`, run under the structured protocol of
`docs/proposals/proposal-b5-card-scanning-system-v1.md` (S1-S12). This section
is additive: every line above is the original authorship, preserved verbatim.

## Method line

Full card rendered at 2x (S1-S2); badge digits double-rendered per S4:
bicubic 10x and 20x crops of each badge, nearest-neighbour 16x and 24x
contrast renders, plus the original 6x left-strip render; lower-right corner
at 8x (S6 cost-orb check); rules/flavour box at 3.2x (S8 verbatim check).
Small JPEG crops to stay under the image-display size guard. All crops kept
in `C:\Users\Tiwa Pene\AppData\Local\Temp\opencode\gkar\` (machine-local,
not in the repo). The pool values appeared before the read was complete
(find-card-scan prints them), so the pool-blind rule S5 was followed
procedurally: the transcription below was completed from pixels before the
pool comparison in the Differences section.

## Badge count statement

This card prints exactly 3 ability badges, all on the left edge: green (top),
blue (upper-middle), orange (bottom). NO purple (Psi, lower-middle) badge is
printed; Psi is 0 by the rulebook absence rule, never as printed ink.

## Badge digits (double-render results)

- Green (top = Diplomacy, per RB:I/anatomy-of-a-card item 4): digit 5. Three
  renders agree (2x full, 6x strip, 10x + 20x bicubic crops, 16x NN contrast).
- Blue (upper-middle = Intrigue): digit 1. Three renders agree; the glyph is a
  thin vertical stroke, distinct from any other digit.
- Orange (bottom = Leadership): digit 3 - RESOLVED. The original record left
  this unresolved (candidates 2, 3, 8). Three independent renders read 3
  (strip-6x impression, 20x bicubic, 10x bicubic re-centred recheck), meeting
  the S4 threshold of at least two agreeing renders. No render in this pass
  supported 2 or 8.
- Small circled prefix glyph beside each digit: still UNRESOLVED (blurred dark
  lozenge, not legible at any scale tried). Unchanged from the original
  record; per S4 the colour/position binding is the authority.

## Cost orb (S6)

NO COST ORB IS PRINTED. The 8x recheck of the lower-right corner shows frame
and the final flavour line only. Confirms the original record's positive
finding.

## Rules and flavour text (S8)

The 3.2x box crop confirms the transcribed rules text and flavour VERBATIM,
word for word, including "Starting Narn Ambassador.", "Member of the
Kha'Ri.", the +2 Intrigue-while-targeted line, and all five flavour lines.
Text readability note: the flavour block's outermost lines run to the frame
edge but are fully legible.

## Cross-check against non-LLM sources (model-free corroboration)

Two sources that involve no LLM and no pixel reading agree with the scanned
digits independently of both the original author and this verifying agent:

1. The official rules compendium (b5quest.pbworks.com/f/rulings.pdf) and the
   Psi Corps rules PDF (obj.vassalengine.org/images/6/60/B5r13.pdf) use G'Kar
   in a worked Diplomacy example: "Dave has G'Kar with a Diplomacy of 5 and a
   Strife Mark" - the rules text cites his Diplomacy as 5.
2. A recorded introductory game (public commentary transcript) describes
   G'Kar as having "Intrigue only of value one" and "leadership of three".

Together with the renders: printed stats are Diplomacy 5, Intrigue 1,
Leadership 3, Psi 0 (absence rule).

## Pool record disagreement (new finding, added to the Differences list)

The pool structured stats {"diplomacy":4,"intrigue":5,"psi":0,"leadership":3}
DISAGREE with the printed card on two fields: printed Diplomacy is 5 (pool 4)
and printed Intrigue is 1 (pool 5). The printed-5/pool-5 pairing looks like a
slot-binding transposition (the top badge's value attributed to Intrigue, H2
signature in the scanning proposal) with the printed 4 in the pool's
diplomacy field unexplained by the scan. Psi 0 and Leadership 3 agree. Per
the proposal's human-corpus rule, the printed card outranks the pool. Note
that my read agreeing with the original record's green 5 / blue 1 is NOT
independent verification (family rule): the two model-free corroborations,
plus the pixel evidence, are the load-bearing checks.

## Verification verdict

Confirmed with two corrections: (1) the third badge digit resolves to 3
(previously UNRESOLVED), completing printedBadges to [5, 1, 3]; (2) the pool's
diplomacy and intrigue fields contradict the print and should be proposed for
correction to 5 and 1 respectively - the original record's "stats keep the
pool values" assumption is superseded on this point. The corrected proposal:

```json
{"id":"char_gkar","title":"G'Kar","type":"CHARACTER","subtype":"CHARACTER_NARN","rarity":"FIXED","faction":"NARN","set":"PREMIERE","imageKey":"gkar","text":"Starting Narn Ambassador.\nMember of the Kha'Ri.\nG'Kar gains +2 Intrigue while he is the target of an Intrigue conflict.","traits":["Kha'Ri","Ambassador"],"printedBadges":[5,1,3],"printedBadgeColours":["green","blue","orange-brown"],"printedMarks":["star (bottom left, meaning not printed)"],"diplomacy":5,"intrigue":1,"psi":0,"leadership":3,"isAmbassador":true,"_notes":"badge digits triple-render confirmed; third badge previously unresolved, now read 3 (B5-0165). diplomacy/intrigue corrected to the printed 5/1 per RB:I/anatomy-of-a-card binding plus two model-free corroborations; pool 4/5 contradicts the print. printedBadges[0]=5 is Diplomacy (green, top), printedBadges[1]=1 is Intrigue (blue, upper-middle), printedBadges[2]=3 is Leadership (orange, bottom); no purple badge, psi 0 by the absence rule. Cost stays absent (no cost orb printed). Deluxe redistribution/new-text note stays an unverified claim."}
```

This remains a proposal. The rewrite row decides what is applied, and it is a
separate claim on `resources`.
