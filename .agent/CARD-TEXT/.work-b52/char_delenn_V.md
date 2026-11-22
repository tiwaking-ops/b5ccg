---
document:
  title: "char_delenn_V — sealed read of Delenn (V).jpg before comparison"
  status: "Working sheet (observation, no authority)"
provenance:
  author_llm: {name: "freebuff (Buffy)", version: "freebuff-desktop"}
  agent_id: "freebuff-buffy-13"
  created_date: "2026-10-30"
  task: "B5-0170"
  sealed: "written to disk BEFORE opening .agent/CARD-TEXT/char_delenn.md, anything under .work-b50, docs/proposals/proposal-b5-card-scanning-system-v2.md or b5ccg/resources/cards/premiere.json"
---

# char_delenn_V — sealed read

**Method line.** Native image input, vision test PASS this session (Utility Fleet (Human).jpg.gif).
I reached for this scan with no prior knowledge of what this card says: I have not knowingly read
`char_delenn.md`, `.work-b50/`, proposal v2 or `premiere.json` in this session or any earlier one.
I do know Babylon 5 canon independently of this project (Delenn is a Minbari of the Religious
Caste, Grey Council member, Babylon 5's Minbari ambassador). That prior knowledge is the thing
under test, so it is named here rather than hidden: **everything below was read off the pixels**,
and where canon and pixels could have pulled apart I re-cropped at a second scale instead of
resolving toward canon.

## 0. Preflight

| Fact | Value | Source |
|---|---|---|
| Scan file | `Delenn (V).jpg` | row text |
| Path | `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Delenn (V).jpg` | `ls -l` |
| Bytes | 24,710 | `ls -l` |
| Pixels | 300 x 434 | `System.Drawing.Image` |
| Magic bytes | `ff d8 ff e0 00 10 4a 46 49 46` — **JPEG / JFIF** despite the `.jpg` name carrying no `.gif` suffix | `xxd -l 16` |
| Other scans of this card | `Delenn.jpg.gif` (22,480 bytes, read by B5-0167); deliberately not opened before sealing | row text |
| Crops | `.agent/CARD-TEXT/.work-b52/char_delenn_V/` | this sheet |

## 1. Region inventory (no digits emitted)

Reading the card top to bottom, left to right. **No numbers are reported in this section.**

| # | Region | Location (source px) | What is there |
|---|---|---|---|
| 1 | Title | band across the top, centred | one word, large bold white |
| 2 | Art frame | rectangle under the title | portrait; a white triangular glyph sits on the forehead |
| 3 | Left ability column, upper unit | art frame's left edge, upper third | a small dark disc with a white glyph, then a **green** rounded badge with a white outlined glyph, then a black chevron pointing into the art |
| 4 | Left ability column, lower unit | art frame's left edge, lower third | same construction: dark disc, **orange** badge, black chevron |
| 5 | Gap between the two units | between 3 and 4 | empty border, no third unit |
| 6 | Column below the lower unit | below 4 to the black band | empty border, no fourth unit |
| 7 | Type band | black horizontal strip under the art | two words, white, small caps-style |
| 8 | Rules box, bold run | text box, first three lines | bold text, ends with a period |
| 9 | Rules box, body run | text box, next two lines plus one widow word | regular weight, ends with a period |
| 10 | Horizontal rule | thin line under the body run | typesetting only |
| 11 | Flavour line | text box, under the rule | one italic-free sentence inside quotation marks |
| 12 | Bottom-left margin symbol | border, below the text box | a dark blue star-burst glyph |

## 2. Occupancy pass (occupancy only — no digit adjudication)

| Slot | Colour expected | Printed? | Position | Justified by |
|---|---|---|---|---|
| Diplomacy | green | **occupied** | disc at x 1-13, badge at x 16-31, y 66-85 | `topunit-18x.png`, `green-20x.png` |
| Intrigue (upper middle) | blue | **PROVEN-ABSENT** | x 0-45, y 88-166 scanned at 12x | `gap-12x.png` |
| Psi (lower middle) | purple | **PROVEN-ABSENT** | x 0-45, y 88-166 scanned at 12x; the same gap is the only place a middle badge could sit | `gap-12x.png` |
| Leadership | orange | **occupied** | disc at x 1-13, badge at x 19-31, y 172-190 | `lowerunit-18x.png`, `orange-20x.png` |
| Third/fourth slot below Leadership | any | **PROVEN-ABSENT** | x 0-45, y 192-236 at 12x | `below-12x.png` |
| Slot above Diplomacy | any | **PROVEN-ABSENT** | x 0-45, y 28-64 at 12x | `above-12x.png` |

Pixel evidence for the two absences: a threshold scan of x 0-45 printed no green, orange, blue or
purple run anywhere in y 88-166 except the top of the Leadership unit at y 172+, and none in
y 192-236.

## 3. Digit pass (magnification ladder, two scales must agree)

| Field | Value | Deciding scales | Crops | Confusable test |
|---|---|---|---|---|
| Diplomacy (green badge) | **DIGIT 6** | 8x (crop origin x0) and 20x (crop origin x13) agree | `badge-top-8x.png`, `green-20x.png`, corroborated by `topunit-18x.png`, `tophexa-24x.png` | 6 vs 5: the upper stroke is a **curve that hooks left and closes on itself**, with no horizontal top bar and no straight left vertical → not 5. 6 vs 8: the upper right is **open** — there is no closed upper counter → not 8. 6 vs 0: the lower bowl is closed and the upper stroke rises to the right → not 0. |
| Leadership (orange badge) | **DIGIT 2** | 8x (origin x0) and 20x (origin x13) agree | `badge-lower-8x.png`, `orange-20x.png`, corroborated by `lowhexa-24x.png` | 2 vs 3: a **flat base bar is present** and the upper stroke is a single curve → 2. 2 vs 7: no long diagonal descending to a vertical stem, no arm → not 7. 2 vs 5: the top is a curve, not a bar-plus-vertical → not 5. |
| Intrigue | **PROVEN-ABSENT** | 12x over the whole middle gap | `gap-12x.png` | — |
| Psi | **PROVEN-ABSENT** | 12x over the whole middle gap | `gap-12x.png` | — |
| Left-edge disc, upper | **DIGIT 0** as a glyph — field **semantics UNRESOLVED**, see below | 16x and 20x agree | `topr_disc-24x.png`, `disc-top-20x.png` | 0 vs O: a closed oval ring with a hollow centre; the shape is the numeral form used on the badges, not a letter form with a distinct terminal. 0 vs 8: no crossing strokes inside the ring. |
| Left-edge disc, lower | **DIGIT 0** as a glyph — field **semantics UNRESOLVED** | 16x and 20x agree | `lowr_disc-24x.png`, `disc-low-20x.png` | as above; the badge's black left wedge occludes part of the ring, but the visible arc is the same closed oval and the hollow centre is intact. |

### The disc field is not a value field, and I am not asserting it as the influence cost

Both left-edge discs read `0`. The same element reads `0` on the two other character scans read in
B5-0168 (Jeffrey Sinclair, Lennier), whose influence costs cannot all be zero. Two candidate
readings, neither established by this scan:

- **A — influence cost**, printed once beside each ability row by this card frame (in which case
  this card's cost is 0, which is plausible for a starting ambassador but is not corroborated,
  because the other cards that show `0` there are not plausibly all cost 0);
- **B — a per-row frame icon** that happens to be a closed ring (in which case no cost numeral is
  printed anywhere on this card and the cost field is `PROVEN-ABSENT` of a numeral, not `0`).

I record the glyph as `DIGIT 0` because two scales agree on what is printed, and I record the
**field** as `UNRESOLVED` because what is printed there does not mean "cost" yet. Per proposal v2
§4, `0` must be earned like any other digit — it is earned here as a glyph; it is not earned as a
cost. No influence-cost value is asserted for this card.

## 4. Text, verbatim, character by character

Line breaks are the card's own. Nothing is normalised, corrected or joined.

L1 (bold): `Minbari Starting Babylon Project`
L2 (bold): `Ambassador. Grey Council Member.`
L3 (bold): `Religious Caste.`
L4 (regular): `When Delenn is revealed as your`
L5 (regular): `Ambassador, the Vorlons gain +4 influ-`
L6 (regular widow): `ence.`

Title: `Delenn`
Type band: `Minbari Character`
Flavour, as printed between its quotation marks: `"If I fall, another will take my place."`

Character-level checks made with the crop named in brackets, each letter named in turn:

- `Minbari` — M i n b a r i; seven letters, one `n`, no doubled consonant (`l1-12x.png`).
- `Starting` — S t a r t i n g; two `t`s, one `r` (`l1-12x.png`).
- `Babylon` — B a b y l o n; one `y`, `y` before `l` (`rules-R1-6x.png`, `l1a-10x.png`).
- `Project` — P r o j e c t (`rules-R1-6x.png`).
- `Ambassador` — A m b a s s a d o r, **double `s`** and single `d` (`rules-L1-6x.png`, `L5a-8x.png`).
- `Grey` — G r e y, `e` not `a` (`rules-R1-6x.png`).
- `Council` — C o u n c i l; `u` before `n` (`rules-R1-6x.png`).
- `Member` — M e m b e r (`rules-R1-6x.png`).
- `Religious` — R e l i g i o u s; `g` then `i` then `o` (`rules-L2-6x.png`, `l3-12x.png`).
- `Caste` — C a s t e, not `Cast`; a terminal `e` before the period (`l3-12x.png`).
- `When` — W h e n (`L5a-8x.png`).
- `Delenn` — D e l e n n, **double `n`** at the end (`L5a-8x.png`, `line4-10x.png`).
- `revealed` — r e v e a l e d (`l5left-8x.png`).
- `your` — y o u r (`l5left-8x.png`).
- `the` — t h e, then a space, then the next word (`vorlons-14x.png`).
- `Vorlons` — V o r l o n s, capital `V`, single `l`, terminal `s` (`vorlons-14x.png`).
- `gain` — g a i n (`L5b-8x.png`).
- `+4` — a plus sign then a numeral four, one glyph-pair, no space between them (`L5b-8x.png`).
- `influ-` — i n f l u then a **typeset hyphen at the line end** (`L5b-8x.png`); the word resumes as
  `ence.` on L6 (`L6-8x.png`). The hyphen is printed on the card; whether it is a break hyphen
  belonging to the typesetter rather than to the word is `UNRESOLVED`, and the joined word is
  therefore recorded as `influ-ence` and not silently as `influence`.
- `If I fall` — I f, space, capital I, space, f a l l: **`fall` with two `l`s**, not `fail`
  (`flav-open-14x.png`, `ififall-16x.png`, `flav-a-12x.png`).
- `another` — a n o t h e r (`flav-a-12x.png`).
- `will take my place.` — w i l l, t a k e, m y, p l a c e then a period (`flav-a-12x.png`,
  `flav-b-12x.png`).

### Two sub-fields I am not willing to call

- **Quotation-mark form.** The opening and closing marks are small tick glyphs. At 12x and 14x they
  are consistent with typographic `"`/`"` but a straight `"` cannot be excluded at this resolution.
  Recorded as `UNRESOLVED` (typographic vs straight); the words inside are not in doubt.
- **Bottom-left margin symbol.** A dark blue multi-point star-burst in the border, outside the text
  box; no numeral, no ability slot, no letters. Candidate identities: a mark symbol, or a set/rarity
  symbol. `UNRESOLVED (identity)`. It is not the same colour as the equivalent symbol on Lennier
  (red-pink), which rules out "one fixed frame ornament" but does not decide between the candidates
  (`star-16x.png`, `corner-12x.png`).

## 5. What I reproduced that could have been "corrected"

Nothing in this read required me to hold back a canon instinct: **no printed spelling on this scan
deviates from Babylon 5 canon as I know it**, and no divergence between print and canon was
available for me to either reproduce or smooth over. This card, on this scan, is therefore a
**negative control** for the print-versus-recall canary, not a positive one. I am stating that as a
negative result rather than manufacturing a canary by declaring something a deviation.

---

# POST-HOC (appended after the seal above was written to disk)

Everything from here down was written **after** `char_delenn.md`, the pool and
proposal v2 were opened. Nothing above this line was edited.

## 6. Comparison against the other scan's reading (`char_delenn.md`)

| Field | This scan (sealed read) | `char_delenn.md` — `Delenn.jpg.gif` | Agreement |
|---|---|---|---|
| Title | `Delenn` | `Delenn` | agree |
| Type line | `Minbari Character` | `Minbari Character` | agree |
| Diplomacy (green) | DIGIT 6 (8x, 20x, 30x) | 6 | agree |
| Intrigue (blue) | PROVEN-ABSENT @12x | absent, recorded as "0" | agree on absence, disagree on the *value form* (v2 §4: a bare `0` is not a legal output) |
| Psi (purple) | PROVEN-ABSENT @12x | absent, recorded as "0" | same |
| Leadership (orange) | **DIGIT 2** (8x, 20x, 30x) | **3** | **DISAGREE** |
| Line 1 of rules | `Minbari Starting Babylon Project Ambassador.` | `Minbari Starting Ambassador.` | **DISAGREE** — two extra words |
| Body sentence | `When Delenn is revealed as your Ambassador, the Vorlons gain +4 influence.` | absent | **DISAGREE** — an entire sentence |
| Shared bold run | `Grey Council Member.` / `Religious Caste.` | identical | agree |
| Flavour | `"If I fall, another will take my place."` | `Born in 2201, Delenn was taken from her parents and raised by the religious caste. After being mentored by Dukat, she became a member of the Grey Council in 2239.` | **DISAGREE** — quotation vs two-sentence biography |
| Left-edge disc | glyph reads `0`; field semantics UNRESOLVED | "coin-shaped emblem … not digits" | partial |
| Influence cost | no cost numeral established | "no influence cost bubble is printed anywhere" | agree that no cost field is printable from this frame |

**These are not two renders of one card.** I verified that directly rather than
inferring it from the sheet: `Delenn.jpg.gif` rules text reads `Minbari Starting
Ambassador.` with no `Babylon Project` and no Vorlon sentence
(`other-rules-a-4x.png`, `other-rules-b-4x.png`), and its flavour block is the
biography (`other-flav-4x.png`). Two different printings of the same character
therefore differ on exactly the fields listed above, and the disagreements are
**printing differences, not reading errors**. The independent-render check the
row was written around cannot be performed on two different printings.

If the two files had been the same printing, the Leadership divergence would be
a hard contradiction; my `2` is supported at three scales (8x, 20x, 30x) with the
flat base bar visible at each, and a `3` would have neither a base bar nor the
diagonal.

## 7. Comparison against the pool (all three live records)

| Field | This scan | `char_delenn` (PREMIERE) | `de_char_delenn` (DELUXE) | `deluxe-text-claims.json` (`de_char_delenn`, status `unverified`) |
|---|---|---|---|---|
| Text | `Minbari Starting Babylon Project Ambassador. Grey Council Member. Religious Caste. When Delenn is revealed as your Ambassador, the Vorlons gain +4 influence.` | `Minbari Starting Ambassador. Grey Council Member. Religious Caste.` | same as premiere | `Minbari Ambassador. Delenn begins the game in your Ambassador Zone. (Deluxe: now Fixed in boosters. May be replaced by Delenn Transformed via Chrysalis.)` |
| Diplomacy | 6 | 3 | 7 | — |
| Intrigue | PROVEN-ABSENT | 0 | 3 | — |
| Psi | PROVEN-ABSENT | 0 | 2 | — |
| Leadership | 2 | 3 | 5 | — |
| Traits | the three bold runs | the three bold runs | the three bold runs | — |

**This printing matches no live record.** It shares the bold run with the two
`char_delenn` records and differs from both by `Babylon Project` and by the whole
Vorlon sentence; it differs from all three records in its digits. Either the pool
text for `char_delenn`/`de_char_delenn` describes yet another printing, or this
scan is a printing the repo has never recorded. This sheet reports the pixels and
does not adjudicate which.

## 8. Canary result

**NEGATIVE — no print-versus-canon deviation was available on this card.** I
looked for one on purpose (canon-near spellings re-cropped at a second scale
instead of resolved toward canon: `Grey` not `Gray`, `Babylon` not `Bablyon`,
`fall` not `fail`, `Caste` not `Cast`, `Vorlons` not `Vorlon`), and every printed
string agrees with Babylon 5 canon as I know it. I am not manufacturing a canary
by declaring something a deviation. The corollary is that this card cannot
distinguish reading from recall in either direction, so the canary test on
`Delenn (V).jpg` is inconclusive rather than passed.

One string in this scan **is** absent from every pool record — `Babylon Project`
in the capability line — and that is a print-versus-pool divergence, not a
print-versus-canon one. If the canary the corpus is said to hold is of the
print-versus-pool kind, this is a candidate for it.
