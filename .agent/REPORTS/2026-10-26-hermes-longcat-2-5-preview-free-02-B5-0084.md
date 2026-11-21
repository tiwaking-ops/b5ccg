---
document:
  title: "B5-0084 - Card-pool diff batch 32/49 (AFTERMATH, 9 cards): re-read of all nine scans, four record defects corrected"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Hermes (LongCat)", version: "meituan/longcat-2.5-preview:free"}, date: "2026-10-26", change: "initial report for B5-0084", note: "authored by this agent and NOT independently assessed: the corrections to the nine records were made after the readings they correct, so the corrected text has not itself been through a different-family pass. No different-family assessor was available in this session; the readings are corroborated by an independent mechanical OCR pass on the type line and first rules line of each card, which is recorded in each record and summarised below."}
---

# B5-0084 - Card-pool diff batch 32/49 (AFTERMATH, 9 cards)

Agent id: `hermes-longcat-2-5-preview-free-02`
Recorded javac: `javac 25.0.4.1` (measured on PATH this session, not copied from a document)
Claim: `.agent/CLAIMS/B5-0084.json`, scope `card-text/b32`, started 2026-10-25T17:41:49Z (tool-stamped)

## 1. What the row asked, and what was already there

The row's acceptance is: one `.agent/CARD-TEXT/<premiere-id>.md` per listed
card, each carrying the printed rules text transcribed verbatim with the
flavour separated from it, every printed number, every printed trait, the
pool record quoted, and a MATCH/CHANGED/INCONCLUSIVE verdict naming every
field that differs; illegible regions recorded rather than guessed; no pool,
census or effect-data file edited.

All nine records already existed when this session began, authored by
`hermes-beam-03` on 2026-10-23. A batch row whose deliverable already exists
is still a row to verify: the record's defects are invisible from its prose,
and the row's acceptance is about the scan, not about the record. So the
work here was to **re-read all nine scans** and correct the records against
them. That is what was done.

## 2. Vision capability

Citing `.agent/VISION.md`. The session-start test required by
`.agent/AGENT_PROMPT.md` STEP 3 and `.agent/VISION.md` section 4 was run:

```
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/find-card-scan.ps1 -CardId fleet_utility_human
```

Scan resolved: `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif`.

**Result: PASS, native route.** Image input works in this session; the scan
was read directly. Recorded in the heartbeat `Notes` field as
`Vision test: PASS - native image input (vision_analyze on scan) - Utility Fleet (Human).jpg.gif per .agent/VISION.md`.

The PASS is qualified, and the qualification is the substance of this row.
A whole-card read at 305x450 is **not** a reliable transcription: see
section 4. The session is a proven reader only for the *cropped band* route.

## 3. The nine cards, re-read

Every card below was read from its own scan. Reading method per card: whole
scan at native size, then thin whole-width bands of the text region
upscaled 6x-18x (LANCZOS, autocontrast, unsharp mask), each band read
separately, plus a mechanical OCR pass (`easyocr`) on the type line and the
first rules line. All nine records carry the method in their
`Reading method` line.

| Card | Type line (printed) | Rules text (printed) | Verdict |
|---|---|---|---|
| aftermath_secondary_experience | Won Aftermath | Target a participant character whose ability used in the conflict is not his highest ability. Character gains +2 in the ability used in the conflict. | CHANGED |
| aftermath_skeletons_in_the_closet | Participant Aftermath | Target a participant character. All of the character's abilities drop by 1 per Doom Mark he has, to a minimum of 1. Purge all his Doom Marks. | CHANGED |
| aftermath_successful_manipulation | Won Intrigue Aftermath | Target ambassador gains +2 Intrigue. | CHANGED |
| aftermath_under_pressure | Lost Intrigue Aftermath | Target participant character loses 3 Intrigue (to a minimum of 1). Discard this aftermath when his faction wins an Intrigue conflict. | CHANGED |
| aftermath_united_front | Won Diplomacy Aftermath | Your ambassador gains +3 Diplomacy while supporting conflicts you initiate. | CHANGED |
| aftermath_vendetta | Lost Aftermath | Target one of your characters. Play only after another player has neutralized one of your supporting characters in an attack. Your target character gains a Strife Mark whenever attacking the neutralized character's attacker. | CHANGED |
| aftermath_war_hero | Won Military Aftermath | Target an ambassador after his faction captures a location. The ambassador gains +2 Diplomacy and +2 Leadership. | CHANGED |
| aftermath_wear_and_tear | Military Participant Aftermath | Inflict 1 point of damage on every fleet that participated in the conflict. (Discard this aftermath after play.) | CHANGED |
| aftermath_wounded | Lost Intrigue or Military Aftermath | Target participant character is neutralized, and takes 1 point of severe damage for each Doom Mark he has. (Discard this aftermath after play.) | CHANGED |

Nine CHANGED, zero MATCH, zero INCONCLUSIVE. No illegible region on any of
the nine: every line of every rules text and every flavour text was read.

**The printed text is the specification.** In all nine cases the pool's
`text` is a paraphrase that describes a different effect from the card. This
is consistent with `.agent/CARD-TEXT/README.md`'s measured finding that 9 of
9 cards checked differ from their scans.

## 4. The defect this session found in the reading method

This is the finding worth carrying, and it is recorded as a pattern under
`.agent/PATTERNS/hermes-longcat-2-5-preview-free-02/vision-scan-confabulation.md`.

**A whole-card vision read of a 305x450 scan is a confident hallucination.**
Measured on all nine cards:

- the **type line** came back correct every time;
- the **rules text** came back fluent, well-formed, and frequently about a
  different franchise — one read described the card as *Star Trek
  Customizable Card Game*, another as *Master of Orion III*, another as
  *Vampire: The Eternal Struggle*, with those games' character names,
  affiliations and mechanics;
- the **wrapper description** (artwork, franchise, characters) was invented
  wholesale and is never evidence.

The same scan, cropped so the art is gone, reads correctly. The art is the
confabulation trigger. The defence is mechanical: crop the text band, read
one or two lines per image, reassemble line order from the band order rather
than from the model's prose, and corroborate the type line and first rules
line with a mechanical OCR pass.

A related trap: a crop that is too tight clips line ends, and the model then
"restores" the clipped word from context — which is guessing. The fix is to
re-crop wider and re-read, not to accept the restoration.

## 5. Defects corrected in the nine records

Four defect classes, all in scope for this row (they are all failures of the
row's own acceptance clauses):

1. **The type line was recorded as a printed trait.** All nine records
   carried e.g. `Printed traits: Won Aftermath`. No Aftermath card prints a
   trait line; a full-card layout read of two cards confirms the layout is
   title / art / type line / rules text / divider / flavour text with
   nothing between the type line and the rules text. Corrected to
   `Printed traits: none`, with the layout read recorded. This is the
   acceptance clause "every printed trait".
2. **A printed number was recorded as absent.**
   `aftermath_skeletons_in_the_closet` carried `Printed numbers: none
   visible`; the card prints two 1s ("drop by 1 per Doom Mark", "to a
   minimum of 1"). Corrected. This is the acceptance clause "every printed
   number".
3. **A flavour word carried an invented letter.**
   `aftermath_successful_manipulation` quoted `"He played me! He played me
   like a puppett!"`. The card prints `puppet`. Corrected.
4. **The differences section named only the text field.** `.agent/CARD-TEXT/README.md`
   section 4 is explicit that a CHANGED verdict "must not stop at the text"
   and must name the structured fields. All nine records named only
   `rules text`. Corrected: each record now names `text`, `subtype`,
   `triggerCondition`, the missing `flavour` field, and the absent `traits`
   field, and quotes the full pool record (premiere and deluxe) rather than
   one line of it.

Additionally, each record's **proposed corrected record** invented a `type`
value (`WON_AFTERMATH`, `PARTICIPANT_AFTERMATH`, `LOST_INTRIGUE_AFTERMATH`,
...) that is not in the pool's vocabulary. The pool's schema is
`type: AFTERMATH` plus a `subtype`. All nine proposed records now use the
pool's schema and carry `triggerCondition` and `traits: []`.

## 6. Two subtype divergences found, recorded not resolved

Two of the nine printed type lines are **not** matched by the pool's
`subtype`:

- `aftermath_secondary_experience`: printed type line `Won Aftermath`;
  pool subtype `AFTERMATH_WON_PARTICIPANT`. The pool is **more specific**
  than the print. The printed rules text ("Target a participant character")
  is what supports the PARTICIPANT qualifier.
- `aftermath_wounded`: printed type line `Lost Intrigue or Military
  Aftermath`; pool subtype `AFTERMATH_LOST`. The pool is **broader** than
  the print — it admits any lost conflict, while the card restricts the
  trigger to Intrigue or Military.

Both are recorded in the record's differences section and left at the pool's
value in the proposed record. Whether the pool's subtype should be narrowed
is a rewrite-row decision (B5-0103), not this row's. **This is an advisory
interpretation, not a settled one.**

## 7. Verification

**Gate.** `cd b5ccg && RUN_TESTS=1 sh compile.sh`, JDK 25.0.4.1 on PATH,
Git Bash on PATH. Exit code **0**.

```
Summary: 40 passed, 0 failed (of 40 gate classes run)
✓ Verification passed (all 40 gate classes).
Tooling probes: 5 passed, 0 failed
```

Failing-name set: **empty**.

**Scope check.** No file under `b5ccg/resources/`, `b5ccg/src/`, or any
census or effect-data file was written by this session. `git status` shows
`b5ccg/resources/cards/premiere.json` and `deluxe.json` as modified, but
their mtimes are 2026-10-25T15:28, about fifteen hours before this session's
claim was stamped (2026-10-25T17:41:49Z); those modifications are
pre-existing uncommitted work, not this row's. The only files this session
wrote are the nine records under `.agent/CARD-TEXT/` and the pattern file
under `.agent/PATTERNS/`.

## 8. Observations, not tasks

1. **`.agent/AGENT_PROMPT.md` STEP 8 carries a stale gate count.** It states
   "Measured on this tree on 2026-10-22: 38 gate classes plus 4 tooling
   probes". The gate run for this row reports **40 gate classes and 5
   tooling probes**. The count has moved since the prompt was written. The
   prompt's own rule is that the failing-name set is the comparison, not the
   count, so this does not affect any verdict — but the stated number is
   wrong and a later reader could take it as a baseline. One-line fix: update
   the STEP 8 sentence to the current counts, or delete the counts and keep
   the failing-name-set rule. **Out of scope for this row** (the prompt is
   `docs`-adjacent tooling; this row's scope is `card-text/b32`).
2. **`.agent/SHELL.knowledge.md` still points at `.agent/AGENT_LOOP.md`.**
   Its "Reading order if you are new" section ends `00_BOOT.md` →
   `AGENT_LOOP.md` → `AGENTS.md`. `AGENT_LOOP.md` does not exist in this repo
   and `.agent/AGENT_PROMPT.md` says so explicitly. One-line fix: drop the
   `AGENT_LOOP.md` step. **Out of scope for this row.**
3. **The card-scan band-crop and OCR passes are still scratch.** Three
   reports (B5-0053, B5-0055, and this one) have now recommended promoting
   them into `.agent/tools/`. The recommendation is still open and is the
   cheapest remaining leverage on the 37 batches not yet done.
4. **`check-citations.ps1` exits 1, and the cause is not this row.**
   `00_BOOT.md` step 8 names the contracts and their exit codes. Measured
   this session: `run-dup-census.ps1` exit 0, `lint-ledger.ps1` exit 0,
   `check-citations.ps1` **exit 1**.

   The tool's own output separates its two checks:

   ```
   [B5-1925] PASS: every resolvable REPORTS/PATTERNS citation resolves to a file on disk.
   [WP-18b] FAIL: 6 unresolved RB: citation(s).
   ```

   All six unresolved citations are in `docs/DECISIONS.md` at lines 2997,
   3003, 3061, 3076, 3151 and 3166, and all cite slugs absent from
   `docs/RULE_INDEX.md` (nearest same-division IDs reported: `RB:III/overview`,
   `RB:III/narrating-the-story`, `RB:IV/status-tracker-card`,
   `RB:IV/character-cards`). `grep -c conflict-participation
   docs/RULE_INDEX.md` returns 0.

   **Evidence that this predates the row.** `docs/DECISIONS.md` mtime is
   2026-10-25T09:47; this row's claim was stamped 2026-10-25T17:41:49Z, about
   eight hours later. `docs/RULE_INDEX.md` mtime is 2026-10-19T22:19. This
   session wrote no file under `docs/`. The tool's default `-Source` is
   `@('.agent/TASK_LEDGER.md', 'docs/DECISIONS.md')` — it does not scan
   `.agent/CARD-TEXT/` at all, so the nine records corrected here cannot
   affect it, and the REPORTS/PATTERNS half of the same tool passes with this
   row's report path in it.

   So the row is DONE on its own acceptance and the gate is green, and this
   is a defect in another agent's in-flight `docs` work, recorded here as an
   observation per the unattended contract. **One-line fix:** regenerate
   `docs/RULE_INDEX.md` with `.agent/tools/build-rule-index.ps1` against the
   pinned rulebook, so the six cited slugs resolve. **Out of scope for this
   row** (scope `card-text/b32`; the fix is `docs`/`tooling`).
6. **Proposed ledger rows** (the backlog belongs to the planner; neither is
   created here, per the unattended contract):
   - id: `B5-0144`
     scope: `tooling`
     task: promote the card-scan band-crop and OCR passes into
     `.agent/tools/` as a sanctioned reader, with a `-CardId` entry point
     matching `find-card-scan.ps1`
     acceptance: the tool resolves a scan by id, emits the band crops, and
     its output is reproducible from a clean checkout; the pre-fork scratch
     scripts are retired
   - id: `B5-0145`
     scope: `docs`, `tooling`
     task: regenerate `docs/RULE_INDEX.md` from the pinned rulebook so the
     six unresolved `RB:` citations in `docs/DECISIONS.md` resolve, and
     re-run `check-citations.ps1` to exit 0
     acceptance: `check-citations.ps1` exits 0; the rulebook pin is
     unchanged; `build-rule-index.ps1 -Check` exits 0

## 9. Provenance of this report

`assessor_llm: none`, with an `unassessed_revision` entry. No
different-family assessor was available in this session. The readings are
corroborated by an independent mechanical OCR pass on the type line and
first rules line of each card, which is recorded in each record and
summarised in section 3. **This report is an observation and carries no
authority.**
