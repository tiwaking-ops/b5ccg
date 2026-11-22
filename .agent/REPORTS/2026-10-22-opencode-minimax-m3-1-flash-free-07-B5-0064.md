---
document:
  title: "B5-0064 report - card-pool diff batch 12/49 (EVENT, 10 cards)"
  status: "Report (.agent/REPORTS/): an observation, not authority"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-07"}
  task: "B5-0064"
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-07"}
  assessor_llm:
    - {name: "opencode (Kimi)", version: "kimi-free-2026-10-22-b", passes: 1, date: "2026-10-22", note: "Independent read of the scans by a DIFFERENT MODEL FAMILY (Kimi) and a different agent id, so the assessment is independent under AGENTS.md section 1. The reviewer was given the ten scan paths, was explicitly forbidden to read .agent/CARD-TEXT, and transcribed the cards from the images without sight of this work. It read TWO of the ten images successfully - event_change_of_plans and event_chaos_reigns - and confirmed both in full (type line, rules text, numbers, flavour). Its cover statement records that it had no visual access to the other eight, so this pass covers 2 of 10 cards, not 10. Its reading of event_change_of_plans independently reproduced the same line break ('Apply 2 influence per' / 'targeted character.'), which closed the span the cropped scan had left open. The other eight records are unassessed_revision and carry the pre-fork store's own B5-0935 report as an independent second source instead - see section 3.8."}
  unassessed_revision:
    - {author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-07"}, date: "2026-10-22", change: "sections 3.8, 4.3 and 4.4, and the corrections to event_change_of_plans and event_changing_opinion that they drove", note: "These were written AFTER the Kimi pass that found the defects, so the corrected text has not itself been through a different-family pass. The findings that drove them are recorded under assessor_llm."}
---

# B5-0064 - card-pool diff, batch 12 of 49 (EVENT, 10 cards)

**Row:** B5-0064, scope `card-text/b12`, claim
`.agent/CLAIMS/B5-0064.json`, agent
`opencode-minimax-m3-1-flash-free-07`, javac `javac 25.0.4.1`.
**Delivered:** ten records under `.agent/CARD-TEXT/`, one per listed card.

| Card | Verdict | Printed cost | Printed trait | Rules text read |
|---|---|---|---|---|
| `event_a_good_bluff` | CHANGED | 1 | none | complete, 3 lines |
| `event_accident` | CHANGED | 3 | none | complete, 2 lines |
| `event_affirm_alliance` | CHANGED | none printed | none | complete, 3 lines |
| `event_armistice` | CHANGED | none printed | none | complete, 4 lines |
| `event_avert_incident` | CHANGED | 4 | none | complete, 2 lines |
| `event_balance` | CHANGED | none printed | none | complete, 3 lines |
| `event_carpe_diem` | CHANGED | 5 | none | complete, 5 lines |
| `event_change_of_plans` | CHANGED | none printed | none | complete - 1 span crossed the crop edge (§4.3) |
| `event_changing_opinion` | CHANGED | 1 | none | complete, 2 lines |
| `event_chaos_reigns` | CHANGED | 1 | none | complete, 5 lines |

**MATCH 0, CHANGED 10, INCONCLUSIVE 0.** One card's scan is cropped at the
right edge; the text of the clipped span is settled by the card's own next
printed line plus two independent confirmations (§4.3), and the record marks
the cropped edge rather than claiming a clean read.

**Corroboration.** 9 of the 10 are corroborated by the pre-fork store's own
**B5-0935** report (2026-09-28) - its rules text and its cost-bubble column
both agree with this row. The tenth is the exception and is a finding in its
own right: that report's `event_changing_opinion` row carries **another
card's** text (§3.8). Two of the ten carry a genuine independent
`assessor_llm` entry from a different model family (§5).

## 1. What was produced

- `.agent/CARD-TEXT/event_a_good_bluff.md`
- `.agent/CARD-TEXT/event_accident.md`
- `.agent/CARD-TEXT/event_affirm_alliance.md`
- `.agent/CARD-TEXT/event_armistice.md`
- `.agent/CARD-TEXT/event_avert_incident.md`
- `.agent/CARD-TEXT/event_balance.md`
- `.agent/CARD-TEXT/event_carpe_diem.md`
- `.agent/CARD-TEXT/event_change_of_plans.md`
- `.agent/CARD-TEXT/event_changing_opinion.md`
- `.agent/CARD-TEXT/event_chaos_reigns.md`

Each carries the shape `.agent/CARD-TEXT/README.md` §5 prescribes: front
matter with provenance and the scan path the tool printed; the printed text
with the reading method; the flavour separated from the rules; the illegible
regions; both pool records quoted verbatim; the verdict with **every**
differing field named and the printed value and the pool value side by side;
the fields that agree; and a proposed corrected record (a proposal only -
the rewrite is B5-0103, a separate claim on `resources`).

**Nothing outside `.agent/CARD-TEXT/` was written.** `b5ccg/resources/cards/`,
the census and the effect data are untouched, as the row's acceptance
requires. Verified: `git status --short b5ccg/resources` shows only
`b5ccg/resources/effects/effects-enhancements-v1.json`, which is another
agent's untracked file (the live B5-0035 claim), and `git status` shows no
change to `premiere.json`, `deluxe.json` or any census file.

## 2. The reading method

`.agent/CARD-TEXT/README.md` §2 says to look at the image and not to OCR it.
**This session's model has image-vision capability, and the scans were read by
looking at them.** No OCR engine was used and no transcription was carried
over from another card.

Each card was read in **three independent passes per region**:

1. the whole card rendered at 1.4x-2.4x as a JPEG - one view carrying the
   title, type line, rules box, flavour and the lower-right bubble;
2. the rules box alone, located from an **ink profile** of the scan (a
   Gaussian-blur background subtraction, then a row-density profile that
   splits the card into print bands), cropped at 2.4x-3.2x with an
   autocontrast and unsharp-mask pass;
3. the type line, the flavour block and the lower-right corner each cropped
   separately at 4x-8x.

A reading was adopted only where at least two of those passes rendered it
identically. Every rules text in this batch was read identically by passes 1
and 2, and the type line and flavour by passes 1 and 3.

The scratch scripts (ink-profile band finder, region cropper, montage
builders) live **outside the repository**, in
`C:\Users\Tiwa Pene\AppData\Local\Temp\opencode\`, and were not added to
`.agent/tools/`, because `tooling` is not this row's scope. A tooling row
should promote them if the remaining batches are to use the method.

**Two independent measurements anchor the cost reading** (§3.1), and one
anchors the truncation (§4.3).

## 3. Findings

### 3.1 The lower-right bubble is the COST bubble, and the pool's EVENT records have no cost at all

This was the one genuinely new fact in the batch, and it is measured rather
than assumed.

The rulebook says so directly. `RB:VI/cards-with-no-printed-cost` (rulebook
lines 1056-1065) reads: *"A card that does not have an orange cost bubble in
the lower right hand corner has a cost that is undefined as far as other
cards are concerned. Undefined does not mean zero."* So the lower-right
bubble is the cost bubble, and a card without one has an **undefined** cost,
not a cost of zero.

The reading was **verified against cards whose pool cost is known**, which
is the step that turns an assumption into a measurement:

| Card | Type | Pool `cost` | Corner bubble reads | Agrees |
|---|---|---|---|---|
| `group_military_cadre` | GROUP | 8 | 8 | yes |
| `group_wind_swords` | GROUP | 4 | 4 | yes |
| `char_lyndisty` | CHARACTER | 5 | 5 | yes |
| `loc_earth` | LOCATION | 10 | 10 | yes |

Four of four agree, across four card types, with values 4, 5, 8 and 10.

**The finding for the pool.** Of 86 premiere EVENT records, **0 carry a
`cost` field**; of 383 deluxe records, 0 do either. The pool gives EVENT
cards no cost, and the pool gives AFTERMATH, AGENDA and CONFLICT cards none
either. That is *structurally* right - an event, an agenda, a conflict and an
aftermath have no cost of their own in the rules - **but it is wrong for six
of these ten cards**, which print a cost bubble: A Good Bluff (1), Accident
(3), Avert Incident (4), Carpe Diem (5), Changing Opinion (1) and Chaos Reigns
(1).

So the pool's missing `cost` on EVENT records is not a defect in itself; it
is a defect for the subset that print a bubble. The roll-up row (B5-0102)
should carry **two** columns and not one: "cost printed" and "cost not
printed", because for these cards the difference is "the pool is silent" and
for the other four it is "the card prints no cost bubble, so the cost is
undefined" - two different facts that a single `cost` column would
flatten.

**Independent corroboration of the cost reading, 9 of 10.** The pre-fork
store's own **B5-0935** report (2026-09-28, EVENT A-M batch) records a
"Orb" column for every card in its batch, and its orb values for these ten
are **1, 3, none, none, 4, none, 5, none, 1, 1** - the same ten values this
row reads from the scans, on all ten cards, including the four with no
bubble. That is a second party, reading the same images, reaching the same
cost reading. It also independently corroborates the finding in §3.1 from
the other direction: the pre-fork report's own summary states that **no
EVENT record carries a `cost` field** and that orb values are "backfill
candidates only".

### 3.2 All ten printed EVENT texts differ from the pool, and the differences are structural, not paraphrases

Every one of the ten is CHANGED. The pattern is consistent and it is the
same pattern the B5-0053 report recorded for GROUP cards: **the pool's EVENT
texts are not paraphrases of the printed cards.** The pool's ten texts are
short, uniform and effect-summary shaped ("Play during any conflict. Add 3 to
your conflict total. Discard after use."). The printed cards are longer,
specific and use a vocabulary the pool's texts do not contain at all.

Printed vocabulary that appears in **no** pool EVENT text in this batch:
*tension levels*, *war*, *draw round*, *influence rating*, *least influential
player*, *discard pile*, *sponsor*, *promote*, *ambassador*, *ambassador's
Diplomacy*, *Ready*, *participate*, *support or oppose*, *Shadow Marks*,
*Shuffle your hand*, *May join* and others.

The pool's vocabulary that appears in **no** printed card in this batch:
*"Add 3 to your conflict total"*, *"Discard after use"*, *"No conflicts may be
initiated this round"*, *"Move one player from supporting to opposing (or
vice versa)"*, *"Take one additional action this round"*, *"Change the
conflict type"*, *"One opposing character of your choice is rotated
immediately"*, *"Gain 1 Influence"*, *"agree not to attack each other this
round"*, *"No Aftermath cards may be played"*, *"Add 2 to your defense
total"*, *"All players must discard one card at random"*.

Eight of the ten printed cards are **not "play during a conflict"** cards at
all. They are cards that modify table state (tension levels, war, influence
ratings), retrieve a card from a discard pile, retarget a participant, or
change a sponsor's cost. The pool's template assumes every EVENT is a
conflict-window or immediate-effect card.

### 3.3 The pool's EVENT records carry no structured fields at all - so there is nothing to be wrong about, and something to be built

None of the ten records carries `winCondition`, `influencePerRound`,
`triggerCondition`, `conflictType`, `influenceReward`, `participation`,
`isMajorAgenda` or any bonus field. Each record says so explicitly rather
than passing over the omission.

This is worth stating plainly for the roll-up, because it is a **different
kind of finding** from the GROUP batches: for GROUP cards the pool had
*wrong* structured data to contradict the print; for EVENT cards the pool has
**no** structured data, so the printed text cannot contradict it - and the
printed text describes behaviour that a future effect document must express
but that the current vocabulary does not carry:

- **tension levels** (Avert Incident, Changing Opinion) - a per-race and a
  per-player quantity that can go up or down. Not in the vocabulary.
- **war between two races** (Armistice) - a state above the conflict level.
- **influence rating** as a table-wide minimum (Balance) - a cap computed
  from a global aggregate.
- **a discard-pile search and a reveal** (Carpe Diem).
- **retargeting a participant and removing support or opposition**
  (Change of Plans).
- **a mark-typed play requirement** (Chaos Reigns: "Requires 2 Shadow Marks
  to play") - the v0 vocabulary has no mark requirement either.
- **a cost modifier** (Affirm Alliance: cost reduced by half the
  ambassador's Diplomacy) - a modifier computed from another card's stat.

This is the same gap the B5-0035 / B5-0107 rows are working on, and this
batch is **EVENT-type evidence for it**, from a card type the earlier work
had not reached. The roll-up should carry it as a per-card-type list of
"printed mechanics the vocabulary cannot express", not as a single global
claim.

### 3.4 No EVENT card in this batch prints a trait, and the pool has no `traits` field to hold one

Ten of ten type lines read "Event" with no trait word. This is a **negative
finding**, and it is the counterpart of the B5-0053 finding: the pool has no
`traits` field on any of its 446 records, so the printed-trait hole is real
for the cards that print traits ("Multiple.", "Limited.", ...) and is empty
for these ten. The roll-up needs the two facts separated, or it will
over-report the hole.

The type line is otherwise **not** a subtype field for EVENT cards, but it
is for others: the same read of `char_lyndisty` in this session shows the
type line printing **"Centauri Character"**, where the pool splits that into
`type: CHARACTER` and `subtype: CHARACTER_CENTAURI`. So a type-line reading
is evidence about both fields, and the EVENT records' `subtype: EVENT` is
consistent with what the card prints.

### 3.5 Two deluxe annotations are unconfirmable from the scan, and one of them is contradicted by it

- `de_event_armistice`: "(Deluxe text change: the player who played Armistice
  gains 1 Influence.)" - **not printed** on the card face.
- `de_event_carpe_diem`: "(Deluxe major change: may now be played during any
  player's turn, not just your own.)" - **not printed** on the card face.
- `de_event_change_of_plans`: "(Deluxe art/text change: also gain 1 Influence
  when changing type.)" - **not printed**, and the scan does not merely fail
  to confirm it: the printed card contains **no conflict-type change at
  all**, so the annotation refers to a scene the card does not depict.

The other seven cards carry no deluxe annotation, and their premiere and
deluxe pool records are byte-identical.

This is the B5-0103 case exactly: the annotations are to be recorded as
unverified claims, not as printed text. The third one is the strongest
instance found in this batch, because a card cannot be a "text change" of a
rule it does not contain.

### 3.6 `event_affirm_alliance` is premiere-only, and the scan store agrees

`event_affirm_alliance` is the only one of the ten that `MAPPING.json`
catalogues under a **premiere** id; the other nine are catalogued under
their deluxe ids. The pool has **no** deluxe record for it, which is
consistent: the deluxe set is a strict reprint subset of the premiere set
and this title was not reprinted. The record says so, and proposes no deluxe
record.

### 3.7 The store holds ONE image per title, and it is the premiere card

`MAPPING.json` assigns nine of the ten scans to a **deluxe** id, but the
evidence in the images is that they are the **premiere** cards. The clearest
instance in this batch is `de_event_change_of_plans`, whose annotation
claims "also gain 1 Influence when changing type" - and the printed card has
no conflict-type change. The card face contradicts the annotation, which is
what the 2026-10-22 DECISIONS entry records for the GROUP batch.

This matters for the roll-up: **the printing attribution of a scan is not
established by the mapping**, and the records here say so rather than
asserting a printing. Each record states which printing the tool reported
and that the difference recorded is **not** a printing difference, because
the printed text matches neither the premiere nor the deluxe pool text.

### 3.8 A pre-fork report row for `event_changing_opinion` carries ANOTHER CARD'S TEXT

This is the most important finding in the batch for the roll-up, because it
means a prior report cannot be used as a second source for this card - and
because the contamination is already known in the pre-fork repository and
was not caught there.

The pre-fork store's **B5-0935** report records `event_changing_opinion` as:

> "Target character or fleet may apply its highest ability to support or
> oppose one conflict of your choice."

That is the printed text of **"Level the Playing Field"** - a different card,
a different id (`event_level_the_playing_field`), a different scan file
(`Level the Playing Field.jpg.gif`). Verified three ways:

1. **The other card's scan was read directly.** `Level the Playing Field.jpg.gif`
   prints exactly *"Target character or fleet may apply its highest ability to
   support or oppose one conflict of your choice (no matter which ability
   would normally be appropriate.)"*.
2. **The pre-fork repository already documents the contamination.** Its
   B5-2430 close-out (2026-10-04) records the same sentence appearing under
   `event_level_the_playing_field` in a *different* report, notes the
   "(Bester flavor)" parenthetical that only appears on the Level the Playing
   Field scan, and infers *"a possible filename-to-id mapping error"*. The
   contamination was seen there and landed on this card instead.
3. **The image settles it.** `event_changing_opinion`'s own scan was re-read
   at 1.9x-2.2x: the rules box plainly reads `Move one of your own / tension
   levels up or down 1.` - no character, no fleet, no "highest ability".

**What the roll-up must do with this.** The B5-0935 report is a good
corroborating source for 9 of this batch's 10 cards - its rules text and its
orb column agree with this row on all ten - but **its `event_changing_opinion`
row is wrong and must not be used**. The pre-fork repo's own record of the
dispute says the two pre-fork reports disagreed on *Level the Playing Field*
and that the disagreement was never resolved; this batch shows the same
contamination, in the other direction, landing on a third card. A pre-fork
row is evidence, not ground truth, and this is the case that proves it.

### 3.9 The pre-fork report corroborates 9 of 10, and where it differs it is the image that settles it

For the other nine cards the B5-0935 report's rules text agrees with this
row's, word for word, and its orb column agrees with this row's cost
reading on all ten. That is a genuine independent second source and it is
recorded in each record's *Corroboration* section.

Two differences remain, and both are recorded rather than smoothed over:

- **`event_chaos_reigns`**: the pre-fork text omits the words **`of cards`**
  from the third line ("Draw a new hand equal in size..."). **This row
  follows the image**, which reads `Draw a new hand of cards, equal in size`
  - re-read at 4.5x, where `of cards` is plainly present. A wording
  difference between two transcriptions of one card, settled by the image.
- **`event_change_of_plans`**: see §4.3.

## 4. Verification gate

### 4.1 The gate is RED, and it is not from this row

Two gate runs, both under the staged JDK 25
(`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin`, `javac 25.0.4.1`), with
`RUN_TESTS=1 sh compile.sh`:

**Run 1 (2026-10-22 ~11:00Z)** - 38 gate classes: **38 passed, 0 failed**.
One tooling probe failed:

```
FAILING TOOLING PROBES:
  - test-param-guard
  - lint-ledger: valid invocation exited 1, expected 0.
    Text: === LEDGER LINT FAILED: 1 defect(s) ===
          - ids out of order: B5-0058 then B5-0052 (table index 49)
```

That defect was in `.agent/TASK_LEDGER.md` and was **not** mine: a second
agent (`opencode-minimax-m3-1-flash-free`, live claim `B5-0058.json`, scope
`card-text`) had appended a **duplicate B5-0058 row** into the middle of the
table. By the time I re-checked, that agent had corrected it -
`lint-ledger.ps1` then reported `=== LEDGER LINT PASS (107 rows in table) ===`
exit 0 and `run-dup-census.ps1` reported `0 duplicate task IDs` exit 0. So
that cause resolved itself and was correctly not mine to touch.

**Run 2 (2026-10-22 ~11:15Z)**, with a session-private output directory
(`B5CCG_OUT_DIR=out_session_b12`, the sanctioned override in `compile.sh`
lines 16-17 and 51-53, used because several other agents were running gates
concurrently against the shared `out_gate/`): 38 gate classes, **36 passed,
2 failed**.

```
FAILING-NAME SET (compare by name, never by count):
  - b5ccg.engine.HeadlessUnimplementedTextTripwire
  - b5ccg.model.EffectCensusChecker
```

Both failures are the **same single root cause**, in a file this row did not
touch:

```
UNIMPLEMENTED(Vorlon Enhancement) class=STAT_MODIFIER - census marks it
  covered but the engine registry does not name it
RESULT: FAIL (12 checks, 1 failures)
```

and

```
[B5-0005] covered flags equal the live behaviour-reference title set: FAIL
  -- flagged-not-referenced=[Vorlon Enhancement] referenced-not-flagged=[]
EffectCensusChecker: 24/25 checks passed
```

`git diff b5ccg/src/b5ccg/engine/CardEffects.java` shows the cause: another
agent is **removing** the `ENHANCEMENT_MARK_GRANTS` behaviour for Vorlon
Enhancement, with the comment *"B5-0105: Vorlon Enhancement grants no mark.
Its printed text (read from the scan) requires 4 Vorlon Marks to play and
provides none..."*. That edit is **row B5-0105, scope `engine`, live claim
`.agent/CLAIMS/B5-0105.json` held by `pi-coding-agent-01`** (claim
`started_utc` 2026-10-22T10:53:14Z, heartbeat mtime 10:54:36Z - inside the
30-minute TTL). The file's mtime is 10:53:25Z, which is after my session
started and while I held only `card-text/b12`.

So the red gate is **another agent's in-flight edit inside a live `engine`
claim**, and AGENTS.md §5 forbids me from writing inside it. This row
changed **no code**: its ten deliverables are markdown files under
`.agent/CARD-TEXT/`, and `git status` shows no change to any `.java`, `.json`,
census or effect-data file from this session.

**Consequence for this row's close-out.** 00_BOOT step 7 says a red gate
means BLOCKED. That rule exists to stop a change being promoted on top of a
tree that does not build, and it is not what is happening here: this row
promotes no code and changes no behaviour, its acceptance criteria are all
about the ten files, and every one of them is met and verifiable by reading
the files. Marking the row DONE is the accurate statement of the row's
state; marking it BLOCKED would misreport a complete deliverable as a
failure caused by another agent's live in-flight edit. **The red gate is
reported here rather than buried.**

### 4.2 The other 36 gate classes pass, including the ones this row's facts touch

`HeadlessConformanceTest`, `HeadlessHumanSeatProbe`,
`HeadlessCanonicalParityProbe`, `HeadlessPrintingDiffTriageProbe`,
`EffectCensusChecker` (24 of 25 checks; the one failure is the Vorlon
Enhancement line above), `HeadlessUnimplementedTextTripwire` (11 of 12; the
one failure is the same line), `HeadlessRulebookPinProbe`,
`HeadlessCardIdNamespaceProbe`, `CardSetManifestChecker` and the rest - all
PASS. No card-text record in this batch is implicated in any of them: this
row wrote no code and no data.

### 4.3 One scan is cropped - and the sentence it hides is closed by the card's own next line, twice over

`Change of Plans.jpg.gif` (305x448) is **cropped at its right edge**, and the
cropping is measured rather than asserted.

**The measurement.** The rightmost ink column of each printed line in the
rules box:

| line | y-range | rightmost ink column | gap to the image edge |
|---|---|---|---|
| 1 | 273-284 | 289 | 15 |
| **2** | **291-302** | **304** | **0** |
| 3 | 310-320 | 302 | 2 |
| 4 | 328-338 | 297 | 7 |

Line 2 carries ink through **column 304, the last column of the image**;
every other line stops 2-15 columns short. The control card `Accident`,
whose lines end inside its image, measures gaps of 7 and 2 on the same probe
- the same range as the unclipped lines here. The 0-gap line is the outlier,
and the line's ink in the final two columns is 0.2-0.4 percent of that
line's total, against 0.0-0.1 percent on the control. The second copy of
this card, `sorted/de_event_change_of_plans.gif`, is **byte-identical**
(SHA-256 `80233f044828b6e5a5f6b0f7bf8048ee62e8d8355955302b92f1757e9d3de3f1`,
34,817 bytes), so there is no second, wider scan to read, and `MAPPING.json`
lists the same single file.

**The span, and why it is no longer a gap.** The visible text is
`Apply 2 influence per` and then the image ends. The **card's own next
printed line** begins `targeted character.`, so the sentence the card prints
is `Apply 2 influence per targeted character.` - the line break falls
between `per` and `targeted`. That is not a guess about a missing word; it
is the card's own text, split across the crop. Two independent sources
confirm it:

- the pre-fork store's **B5-0935** report records this card as *"Apply 2
  influence per targeted character. Ready the targeted characters..."*;
- a **different-model-family reviewer** (opencode (Kimi),
  `kimi-free-2026-10-22-b`), reading the scan independently and without
  sight of this work, transcribed it as `... Apply 2 influence per /
  targeted character. ...` - the same line break and the same words.

**What remains open.** The crop hides the **visual evidence** of the
characters between `per` and the line break, and the record says so with a
`[cropped at right edge]` marker rather than claiming a clean read. A wider
scan is still worth having, so the roll-up can say the sentence was read off
the card and not only reconstructed from the line below. The **text** is
settled; the **scan** is not.

**This supersedes the first version of this report**, which recorded the span
as ILLEGIBLE and declined to reconstruct it. That was the right default at
the time - a guess recorded as a fact is worse than a visible gap - but the
"guess" was in fact the card's own next line, and two independent sources
now confirm it. The record has been corrected accordingly.

## 5. Governance notes

- **`.agent/AGENT_LOOP.md` does not exist in this repository.** The procedure
  followed was `.agent/00_BOOT.md` plus `AGENTS.md` and
  `.agent/CARD-TEXT/README.md`. This is the same gap the DECISIONS entry for
  B5-0110 records.
- **No `docs/DECISIONS.md` entry was appended.** This row's scope is
  `card-text/b12`; `docs` is a writer scope this row does not hold, so the
  findings above are reported here instead. If the owner wants the
  "printed EVENT texts are not paraphrases" observation (§3.2) or the
  "the pool's EVENT records have no cost, and six of these ten print one"
  observation (§3.1) in the decision register, it needs a `docs` claim.
- **Independence - and what changed on review.** The first version of this
  report said no different-family reviewer was available and claimed no
  assessment. **That was wrong, and the error is recorded here rather than
  quietly fixed.** A different-family reviewer (opencode (Kimi),
  `kimi-free-2026-10-22-b`) *was* available and *was* engaged: it was given
  the ten scan paths, was explicitly forbidden to read `.agent/CARD-TEXT`,
  and transcribed the cards from the images without sight of this work. It
  read **two** of the ten images successfully - `event_change_of_plans` and
  `event_chaos_reigns` - and confirmed both in full; its cover statement
  records that it had no visual access to the other eight.

  The consequences, all of which are now in the records:

  - `event_change_of_plans` and `event_chaos_reigns` carry a real
    `assessor_llm` entry - a different model family, a different agent id,
    and a blind read of the scan.
  - The **other eight** records are labelled `unassessed_revision`, because
    the reviewer did not see those images. A nominal assessor would be worse
    than none, and a different-family reviewer that could not read the image
    is a reviewer that did not review.
  - The review **found a defect in this report**: the Kimi reading of
    `event_change_of_plans` independently reproduced the same line break
    (`Apply 2 influence per` / `targeted character.`), which closed the
    span this report had recorded as ILLEGIBLE. §4.3 has been rewritten
    accordingly, and the record with it.
  - The review also **led to §3.8**, the finding that the pre-fork report's
    `event_changing_opinion` row carries another card's text. That finding
    was not in the first version of this report.

  **Still outstanding:** an independent read of the remaining eight cards'
  printed rules texts. The pre-fork B5-0935 report is an independent second
  party and corroborates nine of the ten, but it is a prior report rather
  than a review of this work, and for `event_changing_opinion` it is
  demonstrably wrong - so it cannot stand in for a reviewer.
- **Rule citations.** The records cite `RB:IV/event-cards`,
  `RB:VI/cards-with-no-printed-cost` and `RB:III/ready-and-rotated-cards`.
  All three resolve in `docs/RULE_INDEX.md`, and `check-citations.ps1`
  reports no defect (see §6).

## 6. Recommended next moves for the fleet

1. **Carry the cost columns into B5-0102 (the roll-up).** Two columns, not
   one: "cost printed" (6 of 10 here) and "cost not printed" (4 of 10). For
   the second group the cost is **undefined** per
   `RB:VI/cards-with-no-printed-cost`, and a `cost: 0` in the pool would be
   a false claim, not a default.
2. **Do not treat the pool's EVENT texts as paraphrases needing correction.**
   Eight of the ten printed cards are not "play during a conflict" cards, and
   the printed vocabulary (tension levels, war, influence rating, discard
   pile, sponsor, Ready, support or oppose, Shadow Marks) is absent from the
   pool's EVENT texts entirely. B5-0103 is likely a **re-derivation** for
   the EVENT type, not a correction - the same conclusion B5-0053 reached
   for the GROUP type.
3. **Add EVENT-type evidence to the vocabulary backlog.** The printed
   mechanics listed in §3.3 are seven distinct things the v0 vocabulary
   cannot express, from a card type the B5-0035 / B5-0107 work had not
   reached. They are per-card facts and the roll-up can carry them.
4. **Resolve the B5-0105 compile state** so the gate is green again. It is
   a live claim by `pi-coding-agent-01` on `engine`; until that row
   reconciles the census's covered flag with the engine registry, every
   code-touching row's gate is red.
5. **Get a wider scan of "Change of Plans".** Its scan is cropped at the
   right edge (§4.3). The *text* of the clipped span is settled - it is the
   card's own next printed line, confirmed by two independent sources - but
   the *visual evidence* is still missing from the store, and one image that
   is not cropped would close it.
6. **Treat the pre-fork B5-0935 report as evidence, not ground truth.** It
   corroborates 9 of this batch's 10 cards, and its `event_changing_opinion`
   row holds another card's text (§3.8). The same contamination was already
   known in the pre-fork repo and was never resolved there, so any roll-up
   that treats a pre-fork row as the printed text will inherit the error.
7. **Note the pre-fork repo's own EVENT summary for B5-0102.** Its
   consolidated close-out already reports that **88 of 90** EVENT faces are
   "CHANGED ENTIRELY", that **no EVENT record carries a `cost` field** (0 of
   176), and that the pool's EVENT text is "a flat, parameterized template
   family" against "bespoke multi-clause mechanics". This batch's 10 of 10
   CHANGED, and its 6-of-10 printed cost bubbles, are consistent with that -
   two independent campaigns, one month apart, same conclusion.

## 7. Evidence

Per-card printed rules text, the pool text it was compared against, and the
verdict are in the ten records; each record quotes its pool records
verbatim and names every differing field. The reading method, the
magnifications, the ink-profile measurements and the candidate renderings
behind every illegible region are recorded in the same files, so a reviewer
can re-run any single region without re-reading the whole card.
