---
document:
  title: "B5-0067 - card-pool diff batch 15/49 (EVENT, 10 cards): ten printed-text records, and a BLOCKED promotion gate"
  status: "Report (.agent/REPORTS/): an observation, no authority"
provenance:
  author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  agent_id: "opencode-pi-minimax-m3-1-flash-free-01"
  task: "B5-0067"
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}, date: "2026-10-22", change: "initial report for B5-0067 (card-pool diff batch 15/49, EVENT, 10 cards)", note: "authored by this agent and NOT independently assessed. The ten records and this report are one session's work. The transcriptions were read by OCR, not by eye (this model has no image input), so the rules texts are mechanical readings of the scans and a different-family, vision-capable re-read is still outstanding - the same outstanding check the B5-0063 report named for its own batch."}
---

# B5-0067 - card-pool diff, batch 15 of 49 (EVENT, 10 cards)

**Row:** B5-0067, scope `card-text/b15`, claim
`.agent/CLAIMS/B5-0067.json` (tool-stamped `started_utc 2026-10-22T10:36:36Z`),
agent `opencode-pi-minimax-m3-1-flash-free-01`, javac `javac 25.0.4.1` (staged JDK 25 at
`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin`).

**Delivered:** ten records under `.agent/CARD-TEXT/`, one per listed card.

| Card | Verdict | Printed trait | Printed cost | Rules text read |
|---|---|---|---|---|
| `event_for_my_people` | CHANGED | none | not printed | complete, 2 lines |
| `event_for_the_common_good` | CHANGED | none | not printed | complete, 2 lines |
| `event_for_the_good_of_all` | CHANGED | none | not printed | complete, 6 lines |
| `event_forces_collide` | CHANGED | none | not printed | complete, 6 lines |
| `event_hidden_knowledge` | CHANGED | none | not printed | complete, 6 lines |
| `event_hire_raiders` | CHANGED | none | not printed | complete, 5 lines |
| `event_hour_of_the_wolf` | CHANGED | none | not printed | complete, 5 lines |
| `event_internal_strife` | CHANGED | none | not printed | complete, 1 line |
| `event_intrigues_mature` | CHANGED | none | not printed | complete, 3 lines |
| `event_knowledge_of_shadows` | CHANGED | none | not printed | complete, 5 lines |

**MATCH 0, CHANGED 10, INCONCLUSIVE 0.**

**Row status left behind: BLOCKED** - the deliverable is complete, but the shared tree's
verification gate is red from other agents' in-flight edits (section 5). Per AGENTS.md section 4 a
row may only be flipped DONE when the gate exits 0, and per the operator prompt's STEP 0 a red
gate caused by another agent's in-flight edit is recorded as BLOCKED, not worked around. The
blocker is a fleet condition, not a defect in this row's work; a re-run after the in-flight rows
land should turn it green, and the flip can then be done against the same ten files.

## 1. What was produced

- `.agent/CARD-TEXT/event_for_my_people.md`
- `.agent/CARD-TEXT/event_for_the_common_good.md`
- `.agent/CARD-TEXT/event_for_the_good_of_all.md`
- `.agent/CARD-TEXT/event_forces_collide.md`
- `.agent/CARD-TEXT/event_hidden_knowledge.md`
- `.agent/CARD-TEXT/event_hire_raiders.md`
- `.agent/CARD-TEXT/event_hour_of_the_wolf.md`
- `.agent/CARD-TEXT/event_internal_strife.md`
- `.agent/CARD-TEXT/event_intrigues_mature.md`
- `.agent/CARD-TEXT/event_knowledge_of_shadows.md`

Each carries the shape `.agent/CARD-TEXT/README.md` section 5 prescribes: front matter with
provenance and the scan path; the printed text with the reading method; the flavour separated from
the rules; the illegible regions with the candidate renderings; both pool records quoted verbatim;
the verdict with every differing field named and printed value beside pool value; the fields that
agree; and a proposed corrected record (a proposal only - the rewrite is a separate claim on
`resources`).

**Nothing outside `.agent/CARD-TEXT/`, `.agent/REPORTS/` and my own claim/heartbeat files was
written.** `b5ccg/resources/cards/`, the census and the effect data are untouched, as the row's
acceptance requires. No `docs/DECISIONS.md` entry was appended: `docs` is a writer scope this row
does not hold (the same reasoning the B5-0055 and B5-0063 reports gave), so the findings below are
reported here instead.

## 2. The reading method

This session's model has **no image-vision capability** (the read tool returns "Current model does
not support images"), so the scans were not read by eye and were not guessed at. They were read by
`Windows.Media.Ocr` (the OS OCR engine, driven from PowerShell 5.1 over LANCZOS-upscaled crops),
following the band-crop pipeline the B5-0053, B5-0055 and B5-0063 reports describe:

1. Each scan is resolved by **title** through the owner's `MAPPING.json` (via
   `.agent/tools/find-card-scan.ps1`) - no path was constructed. All ten titles resolve to a single
   file each, and **all ten are the DELUXE printings** (`de_event_*` ids, set DELUXE), the same
   id-stem divergence the README records for the AFTERMATH cards.
2. A first OCR pass at 1x yields the line boxes, which locate the title line, the type line, the
   rules box and the flavour band. Each band is then cropped and upscaled with LANCZOS in plain,
   autocontrast and unsharp-mask variants: the type/rules band at 4x/6x/8x, the flavour band at
   6x/8x/10x, and every printed rules line individually at 8x/12x/16x.
3. The title band, the mid band and the lower-right cost box were then swept separately
   (4x/8x/12x autocontrast and unsharp-mask, then 8x/12x/16x autocontrast, unsharp-mask and
   inverted) to answer two questions the pool schema raises: **is a cost digit printed?** and
   **is a trait word printed?** The answers are no on all ten cards.
4. A reading is **adopted only where two or more independent passes agree**; everything else is
   recorded as an illegible region with its candidate renderings.

Every one of the ten **rules texts** was read identically by at least seven independent passes
(whole card at 4x and 6x, rules band at 4x/6x/8x in three variants, and every rules line
individually at 8x/12x/16x in two variants). The flavour, printed at roughly four pixels of cap
height in a 305 px wide source, is genuinely marginal and is reported that way.

**A measurement defect was found and fixed mid-row, and the fix is recorded in the records
themselves.** The first version of the OCR helper read the engine's result file without checking
that the call had written it; when a call failed, the helper silently returned the **previous
crop's lines**. That put another card's text into one measurement - the corner crop of
`For the Common Good` returned "the Hour of the Wolf" flavour text, and a stray "1" appeared in
that card's title band. The helper was changed to delete the result file before every call and to
raise on a missing result, and **every reading quoted in the ten records comes from the fixed
re-run**; the re-run does not reproduce either artefact. The lesson is filed as a pattern file
(section 7).

**Reproducibility.** The scripts live outside the repository, in
`C:\Users\Tiwa Pene\AppData\Local\Temp\opencode\cardtext-b15\` (`driver.py`, `band.py`, `edge.py`,
`ocrjson.ps1`, `gen_records.py`). They are scratch and were **not** added to `.agent/tools/`,
because `tooling` is not this row's scope. The recommendation of the B5-0053, B5-0055 and B5-0063
reports still stands: a tooling row should promote the pipeline, and the promoted version should
carry the fail-loud result-file handling, or the same class of silent misreading will recur.

## 3. Findings

**3.1 All ten EVENT cards are CHANGED, and the pool's EVENT text is not a paraphrase of the
printed cards.** Every pool EVENT record in this batch follows the template "Play any time. ..."
or "Play during a Military conflict. ...". **Not one** of the ten printed cards says that. The
printed cards instead carry effects the pool's template has never held:

| Printed effect family | Cards in this batch | What the pool says instead |
|---|---|---|
| Rotate and neutralize the ambassador + Destiny Mark | For My People | inner-circle move for free |
| Rotate the ambassador, lose influence, Babylon 5 gains influence | For the Common Good | all players gain 1 influence |
| Count your own neutralized units and Destiny Marks, deferred influence | For the Good of All | count other players' conflict losses |
| Mark-gated destruction of an enhancement | Forces Collide | fleets must join a military conflict |
| Mark-gated, influence-bought peek at every deck | Hidden Knowledge | look at one opponent's hand |
| Intrigue spent as damage, Doom Mark | Hire Raiders | add 2 to your Military total |
| Ready a rotated character, keep his action | Hour of the Wolf | conflicts cost 1 more influence |
| Raise a target player's unrest | Internal Strife | an opponent rotates a character |
| A window to spend Intrigue on a Diplomacy conflict | Intrigues Mature | draw 2 cards |
| Mark-gated search of your own deck for a military event | Knowledge of Shadows | look at an opponent's hand, Morden bonus |

This is the same **vocabulary gap, not paraphrase gap** the B5-0028 commit and the B5-0053,
B5-0055 and B5-0063 reports record for GROUP, ENH and AGENDA cards: for EVENT cards the pool
layer was not derived from these cards at all.

**3.2 Three of the ten print a mark requirement the pool has no field for.** *Forces Collide*
prints "Requires 3 Shadow Marks to play."; *Hidden Knowledge* prints "Requires 2 Vorlon Marks to
play."; *Knowledge of Shadows* prints "Requires 1 Shadow Mark to play." The pool EVENT records
carry no mark field and no mark text. The mark names themselves are not exotic to the engine -
`b5ccg/engine/effect/primitives/MarkPrimitives.java` already lists `SHADOW`, `VORLON`, `DOOM`,
`STRIFE`, `CONSPIRACY`, `DESTINY` - so the gap is in the **card data**, not in the effect
vocabulary. *For My People* and *Hire Raiders* also grant marks the pool never mentions
(Destiny Mark and Doom Mark respectively).

**3.3 Two cards print play restrictions the pool contradicts, and one card prints a restriction
the pool invents.** *Forces Collide* and *Hidden Knowledge* print a mark requirement where the
pool prints a conflict-timing restriction ("Play during a Military conflict"); *Forces Collide*'s
pool text ("All fleets in play must immediately participate in this conflict. No Aftermath cards
may be played afterward.") shares no content with the printed card. *Hire Raiders* prints **no**
timing restriction, yet the pool opens with "Play during a Military conflict", and the pool's
"Discard this card" is not printed on the card at all.

**3.4 Two cards print numbers the pool text does not carry, and the pool carries numbers the
cards do not print.** *For the Common Good* prints "lose 1 influence" and "gains 2 influence" -
the pool's "1" is the print's *cost*, not its reward. *Hire Raiders* prints only "1"; the pool's
"2" appears nowhere on the card. *Intrigues Mature* prints no digit at all, while its pool text
says "Draw 2 cards". *Hour of the Wolf* prints no digit in its rules box at all.

**3.5 A printed "3" sits in the bottom-right corner of *Hour of the Wolf*, outside the rules box
and outside the cost position.** It was found by the whole-card 1x pass in two independent runs at
the same bounding box and once by a band read; a dedicated corner re-read did not reproduce it, so
its function on the card face is not established. It is recorded as a printed number and is **not**
interpreted as a cost. If a card number is printed on these cards, the roll-up row will need a
column for it.

**3.6 The cost and trait questions are answered for all ten: no card prints a cost digit, and no
card prints a trait word.** The lower-right cost box was swept on all ten at 4x/8x/12x and
8x/12x/16x in three preprocessing variants each and is empty on all ten; the pool EVENT records
carry no `cost` field either, so the two are consistent. Cost presence is therefore a
**per-card-template fact**, as the B5-0055 report already found for GROUP cards and the B5-0063
report for AGENDA cards - the roll-up row must carry it per card, not per type.

**3.7 The pool's structured behaviour fields cannot be contradicted here, because for EVENT cards
it has almost none - and that is itself the finding.** None of the ten records carries
`influencePerRound`, `triggerCondition`, `conflictType`, `influenceReward`, `participation`,
`winCondition` or any bonus field, so the only structured data the print can contradict is absent
rather than wrong. The printed effects need, at minimum: a **mark requirement** field (3 cards), a
**neutralize** effect, an **unrest** track, a **ready** effect, an **Intrigue** spend, a
**deferred influence** qualifier ("to use on the next turn only", "does not count toward power"),
and a **deck-search** effect. *Internal Strife*'s printed "unrest" is not a new track either -
`AIPlayer.unrestPressure` and the Civil War axis already exist in the engine.

**3.8 The two deluxe annotations in this batch are contradicted by the print.** *For My People*'s
deluxe annotation claims "also draw 1 card when this effect triggers" - the card prints no draw.
*Knowledge of Shadows*'s annotation claims "may look at 2 opponents' hands if you have Morden in
play" - the card prints no opponent hand at all; its action is a search of **your own** deck. The
other eight deluxe records carry **no** annotation, so they assert nothing about a printing
difference while their text is equally the pool paraphrase.

## 4. The records are complete against the row's acceptance

- One `.agent/CARD-TEXT/<premiere-id>.md` per listed card: **10 of 10**.
- Each carries the printed rules text transcribed verbatim, with the flavour separated from it:
  **yes**, and each names the reading method and the illegible regions.
- Every printed number is listed per card, including the cards that print none, and the one card
  with a corner digit: **yes**.
- Printed traits: **none on all ten**, and that is stated per card with the sweep that supports it.
- The pool record is quoted in each, and the verdict names every field that differs, printed value
  beside pool value: **yes**.
- Illegible regions are recorded rather than guessed: **yes** - every flavour block carries its
  candidate renderings, and the tentative readings are marked as tentative.
- No pool, census or effect-data file edited: **confirmed** - `git status` shows no change under
  `b5ccg/resources/cards/`, `b5ccg/resources/census/` or `b5ccg/resources/effects/`.

## 5. Verification gate - RED, and the cause is not this row

The gate was run three times in this session, each with the staged JDK 25 (`javac 25.0.4.1`) and
`RUN_TESTS=1 sh compile.sh`, each into a **session-private** output directory
(`B5CCG_OUT_DIR=out_b5-0067-me*`) so that no concurrent agent's `out/` was touched.

| Run | Verdict | Failing-name set | Cause |
|---|---|---|---|
| 1 (11:47Z) | 36 passed, 2 failed | `b5ccg.engine.HeadlessUnimplementedTextTripwire`, `b5ccg.model.EffectCensusChecker` | one census/engine drift: `flagged-not-referenced=[Vorlon Enhancement]` - B5-0105's in-flight removal of the Vorlon Enhancement mark grant in `b5ccg/src/b5ccg/engine/CardEffects.java` (working-tree diff, claim held by `pi-coding-agent-01`) had not yet reached the census |
| 2 (12:0xZ) | 37 passed, 1 failed | `b5ccg.engine.HeadlessGroupEffectProbe` | `the schema and the engine agree on effectKind / effectWindow / target.cardTypes` - the JSON Schema at `.agent/tools/schemas/effect-document.schema.json` (modified 10:17Z) lists `CONFLICT_BONUS`, `STAT_MODIFY`, `ROUND_START`, `MINBARI`, `NARN` that the engine's `EffectKind`/`EffectWindow` enums did not carry; both enums were being edited at 12:01Z, during this run |
| 3 (12:2xZ) | 36 passed, 2 failed | `b5ccg.engine.HeadlessUnimplementedTextTripwire`, `b5ccg.model.EffectCensusChecker` | the run-1 Vorlon Enhancement drift again - the in-flight engine edit was still in the tree |

**Failing file (all three runs):** `b5ccg/src/b5ccg/engine/CardEffects.java` (run 1 and 3, with
`b5ccg/src/b5ccg/engine/effect/EffectKind.java` and `EffectWindow.java` in run 2) - all
`engine`-scope files, none of them written by this row. **Failing-name set (final run):**
`{b5ccg.engine.HeadlessUnimplementedTextTripwire, b5ccg.model.EffectCensusChecker}`. The
baseline recorded in AGENTS.md section 4 is the four historical names (AES, AIJ, MINES-fleet,
MINES-roundtrip), which were repaired by B5-0017, so the effective baseline is empty and both of
these names are outside it: **red**.

**This row changed no code.** It wrote ten markdown files under `.agent/CARD-TEXT/` and nothing
else; no file under `b5ccg/src/`, `b5ccg/resources/` or `docs/` was touched by it. The red is
transient fleet noise from at least two agents editing the effect vocabulary at the same time, and
the failing set changed between consecutive runs - which is itself the evidence that the cause is
in-flight and not in this row.

**Action taken, per the operator prompt's STEP 0:** the row is marked **BLOCKED** (not DONE),
because AGENTS.md section 4 allows a DONE flip only on a green gate and because the red is caused
by another agent's in-flight edit. Nothing outside this row's scope was touched, and the failing
file and the failing-name set are this report. **The ten records are delivered and complete**;
re-running the gate once the in-flight engine rows land should turn it green, and the flip to
DONE can then be made against exactly these files with no further work.

## 6. Governance notes

- **Independence.** These records and this report are authored by one session and carry **no**
  independent assessment. Under AGENTS.md section 1 an assessor must be a different model family
  *and* a different agent id; no such reviewer was available in this session, so no nominal
  assessor is claimed here - the correct label is an unassessed revision.
- **The outstanding cross-family re-read, asked for explicitly.** The highest-value check is a
  vision-capable reviewer reading the ten printed rules texts off the ten scans and confirming the
  transcriptions word for word - in particular *For My People*'s "Your ambassador gains a Destiny
  Mark", *Forces Collide*'s "plus 1 per Vorlon Mark required to play the card", *Hidden
  Knowledge*'s "Apply up to 5 influence per player", *Hire Raiders*'s "do 1 point of damage to a
  target fleet", and *Hour of the Wolf*'s "The effect of his action is not canceled". The rules
  texts are the deliverable; the flavour is not depended on by anything downstream, and every
  flavour reading is recorded as tentative where it is not unanimous.
- **No DECISIONS entry.** `docs` is not this row's scope (section 1 above). The rule readings the
  records imply - that the printed card is the specification, that a mark requirement is a card
  data field the v0 vocabulary must carry, and that "cost printed" is per-card - are already
  covered by the DECISIONS entries behind B5-0028 and B5-0107; nothing here interprets a rulebook
  passage, so no new rule-ID citation is claimed.
- **Encoding.** No U+FFFD was written into any record: the OCR's unrenderable characters are
  quoted as `?` or as the raw candidate renderings in the *Illegible regions* sections, following
  the convention of the earlier batches.
- **Resolution by title, not by constructed path.** All ten scans resolved through `MAPPING.json` to
  the DELUXE ids (`de_event_*`); a path built from the premiere id would have missed the files, as
  the README's AFTERMATH divergence warns. The records are keyed to the premiere pool ids and
  attribute the scans to the deluxe printings, per the worked-example pattern.

## 7. Pattern file

Filed: `.agent/PATTERNS/opencode-pi-minimax-m3-1-flash-free-01/stale-result-file-silent-misreading.md`
- a measurement helper that reads a shared result file must verify that the call wrote it, or it
will return the previous measurement and the misreading is invisible.

## 8. Recommended next moves for the fleet

1. **Re-use this method for the remaining EVENT batches** (B5-0069..B5-0101) and for the rest of
   the deck. The band-crop plus multi-pass OCR method read EVENT rules text as reliably as it read
   ENH, GROUP and AGENDA rules text.
2. **Promote the OCR scripts to `.agent/tools/` under a `tooling` claim** - now with the
   fail-loud result-file handling, and with the pipeline reading the card list from a data file
   rather than a hard-coded dict.
3. **Give the v0 effect vocabulary a mark-requirement field and a deferred-influence qualifier**
   before the rewrite row (B5-0103) writes the printed text into the pool: three cards in this
   batch alone print "Requires N <Faction> Marks to play", and two print influence that is "to use
   on the next turn only" and "does not count toward power".
4. **Treat the pool's EVENT layer as a re-derivation, not a correction.** Ten of ten cards in this
   batch say something the pool's EVENT template does not say.
5. **Have the owner look at the two deluxe annotations** in this batch (finding 3.8): both are
   contradicted by the deluxe scans.
6. **Re-run the gate and flip B5-0067 to DONE** when the in-flight effect-vocabulary rows land;
   the deliverable is already in place and no further transcription work is needed.

## 9. Evidence

Per-card printed rules text, the printed-digit census, the pool text each was compared against,
and the verdict are in the ten records; each record quotes its pool records verbatim and names
every differing field. The reading method, the magnifications and the candidate renderings behind
every illegible region are recorded in the same files, so a reviewer can re-run any single region
without re-reading the whole card. The gate logs of the three runs are in
`b5ccg/out_b5-0067-me_gate/`, `b5ccg/out_b5-0067-me2_gate/` and `b5ccg/out_b5-0067-me3_gate/`
(session-private output directories; the shared `out/` was not used, so no other agent's gate was
disturbed).
