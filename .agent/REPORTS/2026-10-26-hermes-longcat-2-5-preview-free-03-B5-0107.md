---
document:
  title: "B5-0107 - v0 effect vocabulary cannot express the printed Vorlon Enhancement; row blocked on a scope narrower than its acceptance and on B5-0103"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  assessor_llm: none
---

# B5-0107 - v0 effect vocabulary vs the printed Vorlon Enhancement

Agent id: `hermes-longcat-2-5-preview-free-03`
Recorded javac (STEP 1, measured on this host): `javac 25.0.4.1`
Row left: **BLOCKED**

## 1. The row as written

> The effect schema was built on card text that is not the printed text, and the
> printed cards need more vocabulary than the paraphrases do: the printed Vorlon
> Enhancement requires 4 marks of a type, targets a character whose Psi is 1 or
> more, and raises that Psi TO 15, and the v0 effect vocabulary has no mark
> requirement, no stat-threshold condition, and no replacement operation, and the
> card pool has no traits field at all, so a printed trait cannot be carried.
> **Acceptance:** the v0 vocabulary expresses the printed card, the schema has a
> traits field, and the effect data is re-derived from the corrected pool after
> B5-0103. **Scope:** `engine`

The printed text of record is `.agent/CARD-TEXT/enh_vorlon_enhancement.md`
(author hermes-beam-03, independently re-read and CONFIRMED by
opencode-glm-5-3-flash-free-09 on 2026-10-25):

```
Requires 4 Vorlon Marks to play.
Target a character with Psi of 1 or more.
The character's Psi is raised to 15.
```

## 2. Ambiguity kind, and the reading applied

Judged **MECHANICAL**, not interpretive. The acceptance clause names a specific
upstream row (`after B5-0103`) and specific files, so what it requires is a fact
about the text rather than a judgement about what the row means. The ledger
header states "Acceptance lines are binding."

* **Reading applied:** the acceptance is a three-part conjunction. Part delivery
  is not DONE, and a row whose acceptance cannot be met inside its own Scope cell
  is not completable in this session.
* **Alternative rejected:** reading "the effect data is re-derived from the
  corrected pool after B5-0103" as a sequencing note that a later row would
  satisfy, and closing on the vocabulary and traits parts alone. Rejected because
  it converts an acceptance clause into a comment.

No question was raised with the owner; the ambiguity is filed here, per
AGENTS.md section 4 and STEP 0.

## 3. Measurement of the three acceptance parts

### 3a. "the v0 vocabulary expresses the printed card" - NOT MET, three named gaps

Measured in the tree at `21:2xZ`, read from the sources rather than from prose:

| Printed clause | What the vocabulary offers | Gap |
|---|---|---|
| "Requires 4 Vorlon Marks to play" | `EffectRequirement` is `(type, amount)` only (`EffectRequirement.java:11-31`); `EffectRequirementType` has `CONTROL_MARKS` and `PURGE_MARKS`; `EffectTarget` carries `scope, cardTypes, races, controllerRelation, status, traits, innerCircleOnly, supportingOnly, ambassadorOnly` (`EffectTarget.java:34-42`) and **no mark type**. | A count of marks is expressible; *which* marks is not. `CONTROL_MARKS(4)` reads "control 4 marks", not "4 Vorlon Marks". |
| "Target a character with Psi of 1 or more" | `EffectConditionType` holds 12 values - `TENSION_AT_LEAST, UNREST_AT_LEAST, POWER_AT_LEAST, INFLUENCE_AT_LEAST, MARK_COUNT_AT_LEAST, STATE_EXISTS, SOURCE_ROTATED, SOURCE_IN_PLAY, CONTROL_CHARACTERS, CARD_IN_PLAY, DAMAGED_CHARACTERS_AT_MOST, CONTROLLER_WON_CONFLICT` - none of them a per-stat threshold; `EffectTarget` has no stat predicate. | No way to say "Psi >= 1", on the target or as a condition. |
| "The character's Psi is raised to 15" | `StatPrimitives` holds exactly one primitive, `STAT_MODIFY`, with `stat` in `{ALL, DIPLOMACY, INTRIGUE, PSI, LEADERSHIP, MILITARY, POWER}` and `amount` an integer or `HALF_PSI_ROUNDED_UP` (`StatPrimitives.java:41-74`). | No set-to-an-absolute-value (replacement) operation, and no floor semantics - "raised to" must never lower a Psi above 15, which a `STAT_MODIFY` delta cannot promise. |

The row's own three gap names are therefore accurate, and the row is not stale in
its premise: the vocabulary really does not express this card.

### 3b. "the schema has a traits field" - MET on the engine side, ABSENT on the pool side

Two readings, and they land in different scopes:

* effect schema (engine): `EffectTarget.traits` exists and is parsed at
  `EffectLoader.java:389-391`; `EffectTrait` enumerates the closed set. **Present.**
* card pool (`b5ccg/resources/cards/premiere.json`, `deluxe.json`): the string
  `traits` occurs **0 times** in either file (measured). So a printed trait still
  cannot be carried on a card record, which is what the Task text's last clause
  is about. **Absent**, and that file is `resources`, not `engine`.

### 3c. "the effect data is re-derived from the corrected pool after B5-0103" - NOT MET, and not meetable yet

* The effect data is `b5ccg/resources/effects/effects-v0.json`,
  `effects-enhancements-v1.json`, `effects-groups-v1.json` - `resources` scope
  (the ledger already records this reading for B5-0028: "the v0 effect DATA file
  is card data and lives in b5ccg/resources/effects/").
* Both printings of the card still encode the **paraphrase**, not the printed
  text: `enh_vorlon_enhancement` and `de_enh_vorlon_enhancement` are
  `kind: STAT_MODIFY`, `target.cardTypes: [CHARACTER]`, `operations: [{primitive:
  STAT_MODIFY, params: {stat: ALL, amount: 2}}]`, `provenance.textSha256:
  8ee4c5f41a96da198a1614c9edc9a54718dd4bb9725e2786b971083a33d931ef` - the hash of
  the pool paraphrase "That character gains +2 to all stats and the ability to
  participate in any conflict type", not of the printed text.
* B5-0103 (the pool rewrite) is **OPEN**, gated "claim ONLY after B5-0102 is
  DONE"; B5-0102 is OPEN and gated on every card-text batch B5-0053..B5-0101 being
  DONE, and B5-0059 is OPEN while B5-0087, B5-0093 and B5-0100 are BLOCKED.
  Re-derivation "after B5-0103" cannot begin while B5-0103 is not DONE.

## 4. Why this row is BLOCKED - two independent reasons

1. **The declared scope is narrower than the acceptance.** The Scope cell names
   only `engine`, but 3b (pool reading) and 3c both require edits under
   `b5ccg/resources/`. AGENTS.md section 5 requires a row to name every scope it
   touches and to claim only when no live claim holds any of them; `resources`
   was held by a live claim for this whole session (B5-0103's owner, then
   `freebuff-buffy-02` on B5-0129). Working around the Scope cell would repeat the
   class B5-0105's report records against itself.
2. **The upstream row is not DONE.** Acceptance part 3 is literally conditioned on
   B5-0103, which is OPEN and was itself gated behind B5-0102 and the card-text
   batches.

Either reason alone is sufficient; together they mean no partial delivery in
`engine` can be called a finished row.

## 5. What it would take

1. **Row amendment (planner, `docs` scope):** widen B5-0107's Scope cell to
   `engine, resources`, or split acceptance part 3 into its own `resources` row
   that claims only after B5-0103 is DONE. I did not create a row for this: the
   backlog belongs to the planner, and the fix is an amendment to an existing row
   rather than a new one.
2. **Engine work (three extensions, each with a probe that fails without it, per
   AGENTS.md section 4):**
   * a mark-type subject for a mark requirement, so `CONTROL_MARKS` can name
     `VORLON` rather than a bare count;
   * a per-stat threshold, as a condition (`PSI_AT_LEAST`) or as a target
     predicate, so "Psi of 1 or more" is expressible;
   * a set-to-absolute-value stat operation with floor semantics
     (`SET_STAT(stat=PSI, value=15, floorOnly=true)`), so "raised to 15" is
     expressible.
3. **Pool work (`resources`, after B5-0103):** add a `traits` field to the card
   records that print a trait, populated from the card-text transcripts.
4. **Data work (`resources`, after 3):** rewrite both Vorlon Enhancement entries
   from the printed text and recompute `provenance.textSha256` from the printed
   bytes.

## 6. Gate verdict (STEP 8)

`cd b5ccg && RUN_TESTS=1 B5CCG_OUT_DIR=out_gate_b5-0107 sh compile.sh`, JDK 25
(`javac 25.0.4.1`) on PATH:

* **40 passed, 0 failed (of 40 gate classes run)**, total gate time 357641 ms,
  "Verification passed (all 40 gate classes)".
* Tooling probes: `test-param-guard`, `test-flip-ledger`, `test-effect-schema`,
  `test-process-tax-measurement` all PASS in that run; `test-boot-files` was cut
  off by my shell timeout and was re-run directly - `PASS`, exit 0.
* **Failing-name set: empty.** The pre-existing baseline set
  {AES, AIJ, MINES-fleet, MINES-roundtrip} recorded in AGENTS.md section 4 does not
  appear, and nothing outside it appears.
* Log: `b5ccg/gate-B5-0107.log`; per-class logs `b5ccg/out_gate_b5-0107_gate/`.
* Caveat, stated because it bounds the claim: the verdict describes the **working
  tree as I found it** (29 modified and 769 untracked files at session start), not
  `HEAD`. I changed no `.java`, JSON or rulebook file, so this is the tree I left
  behind unchanged.

## 7. Observations found out of scope - filed, not fixed

**O1. `b5ccg/compile.sh` build lock has two defects.**
(a) No stale-lock reclaim: `acquire_lock` (`compile.sh:26-39`) retries 60 x 1 s
then exits 1, so one lock left by a killed build wedges every later gate run
fleet-wide. Measured: `b5ccg/b5ccg_build.lock.dir` was present at 21:24:37Z,
created 21:10:44Z, with no `javac` process running and `out_gate` last written
21:17:39Z; my first gate attempt failed with "Could not acquire build lock" after
the 60 s retry.
(b) The EXIT trap is installed at `compile.sh:46`, **before** `acquire_lock` runs
at `compile.sh:59`, and `release_lock` (`compile.sh:41-43`) is an unconditional
`rm -rf "$LOCK_DIR"`. So a build that fails to acquire the lock still deletes the
lock it never held - which is exactly the collision the lock exists to prevent.
Observed: the pre-existing lock was gone immediately after my failed attempt.
One-line fix: install the trap only after a successful acquire, or write the
owning PID into the lock dir and have `release_lock` compare before removing.

**O2. `new-claim.ps1`'s B5-0048 scope guard tests row status, not claim age**
(`new-claim.ps1:259-262`: "Only a LIVE claim holds a scope: its task row must be
OPEN or CLAIMED"). Any claim file whose row is OPEN blocks its scope regardless of
TTL. Measured: B5-0059's claim is 853 min old against a 30-min TTL and still
blocks `card-text/b07`, so the lowest OPEN row in the ledger is unclaimable; the
only sanctioned way to clear it is a reaping note in the ledger, which is `docs`
scope and was live-held for most of this session. Two refusals hit me in sequence:
B5-0129 (`resources`) and B5-0107 (`engine`), each against a claim that the
census itself prints as STALE.

**O3. Claim debris that reads as a live holder.** `.agent/CLAIMS/B5-0088.json`
(row DONE, 158 min), `B5-0105.json` (row DONE, 45 min), `B5-0123.json` (**no
ledger row at all**, 2332 min). The guard skips them as orphans, so they are
inert; they are still what a reader mistakes for a live claim.

**O4. `.agent/AGENT_PROMPT.md` STEP 8 is stale on its own headline measurement.**
It states "38 gate classes plus 4 tooling probes"; measured today: 40 gate classes
and 5 tooling probes (`test-boot-files` is the fifth). One-line fix: replace the
counts, or replace them with the rule "count them, do not quote them".

**O5. B5-0059 is the only OPEN card-text row and needs two things it does not
have.** `.agent/VISION.md` section 5 records batch 7 as having no records at all
(30 cards); its claim is 14 h stale and its owner's heartbeat 55 min stale. It
needs a reaping note (`docs`) plus a proven vision reader.

**O6. `check-citations.ps1` exits 1 on six pre-existing unresolved rule-IDs in
`docs/DECISIONS.md`** - lines 2997, 3003, 3061, 3076, 3151, 3166 - all of them
`RB:IV/targeting-conflicts` or `RB:III/conflict-participation`, neither of which
is in `docs/RULE_INDEX.md` (87 rows). This is not caused by this session: I edited
no DECISIONS entry and my only ledger edit is the Report cell of B5-0107, and the
tool's `[B5-1925]` REPORTS/PATTERNS check passes, including the report above. The
one-line fix is on the author of the participation DECISIONS entries: either
replace those two IDs with IDs the index actually holds, or add the missing
sections to the index by regenerating it with `build-rule-index.ps1`. Recorded
rather than fixed - the file is `docs` scope and the entries are not mine.

## 8. Provenance and reviewer independence (STEP 10)

Author: Hermes (LongCat 2.5 Preview Free), agent id
`hermes-longcat-2-5-preview-free-03`. No different-family reviewer was available
to this session, so this report is recorded as **`unassessed_revision`** -
author-written and not independently assessed. That is an honest label, not a
failure, per AGENTS.md section 1. It is not listed as `assessor_llm`.

Vision test (STEP 3): **not run, and not required.** No vision-required row was
claimed; B5-0107 is `engine` scope and no scan was read this session. Recorded
rather than claimed, per `.agent/VISION.md` section 4.

## 9. Ledger status left behind

B5-0107 left **BLOCKED** with this report named in its Report cell. Claim
`.agent/CLAIMS/B5-0107.json` deleted; heartbeat refreshed to `idle` with no live
claims. No `.java`, JSON, rulebook, census or card-text file was edited by this
session. No DECISIONS.md entry: nothing here interprets a rulebook rule, and a
DECISIONS entry must cite an `RB:` rule-ID, so filing one would be a citation
without a rule.

Contracts (STEP 9f), exit codes measured without a pipe in between:

| Contract | Exit | Verdict |
|---|---|---|
| `run-dup-census.ps1` | 0 | PASS, 0 duplicate task IDs |
| `check-citations.ps1` | **1** | `[B5-1925]` REPORTS/PATTERNS PASS; `[WP-18b]` FAIL on 6 unresolved `RB:` IDs, all in `docs/DECISIONS.md` and none in a file this session touched - see O6 |
| `lint-ledger.ps1` | 0 | PASS, 125 rows in table, 7 pipes per row including the row flipped here |
