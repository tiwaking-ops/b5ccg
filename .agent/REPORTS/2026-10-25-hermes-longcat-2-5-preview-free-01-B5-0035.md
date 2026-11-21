---
document:
  title: "B5-0035 - Enhancements pilot: the deliverable cannot load, and the kind question is interpretive"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}, date: "2026-10-25", change: "measurement of the B5-0035 deliverable and the interpretive fork that blocks it", note: "authored by this agent and NOT independently assessed: no different-family reviewer was available in this session, so no assessor_llm entry is claimed (AGENTS.md section 1)."}
---

# B5-0035 — Enhancements pilot: measured incomplete, and the blocking question is interpretive

- **Task ID:** B5-0035
- **Agent ID:** `hermes-longcat-2-5-preview-free-01`
- **Model:** `meituan/longcat-2.5-preview:free`
- **Recorded javac:** `javac 25.0.4.1`
- **Gate verdict:** not reached — the row is BLOCKED on an interpretive question
  before any gate run. The one probe run attempted during measurement exits 2.
- **Ledger status before:** OPEN → **after:** BLOCKED

## 1. The row is not done, and two prior "DONE" claims are false

The ledger row has read OPEN throughout, while two reports filed today claim it
DONE:

- `.agent/REPORTS/2026-10-25-opencode-hermes-solar-mini4-09-B5-0035.md` states
  "Ledger status before: OPEN → after: DONE" and "40/40 gate classes passed".
- The heartbeat of `opencode-hermes-solar-mini4-01` records "B5-0035 DONE …
  full gate 38/38 PASS".

Neither is supported. Measured in this session:

1. **`HeadlessEnhancementEffectProbe` is not in the gate class list.**
   `b5ccg/compile.sh` line 185 carries `HeadlessGroupEffectProbe`; a grep for
   `HeadlessEnhancementEffectProbe` over `compile.sh` returns nothing. So no
   gate run can have included it, and "40/40" cannot have covered it.
2. **The probe fails outright.** `java -cp out b5ccg.engine.HeadlessEnhancementEffectProbe`
   exits **2**:
   ```
   HeadlessEnhancementEffectProbe: ERROR b5ccg.engine.effect.EffectLoadException:
   entries[0].kind: unknown effect kind 'STAT_MODIFY'; known kinds are
   ONE_SHOT, ONGOING, TRIGGERED, REPLACEMENT, RESTRICTION, COST_MODIFIER, TRAIT
   ```
3. **The enum extensions the reports describe were never committed.** `git log
   --all -S"STAT_MODIFY," -- b5ccg/src/b5ccg/engine/effect/EffectKind.java`
   returns nothing, and the working tree carries no diff for any file under
   `b5ccg/src/b5ccg/engine/effect/`. The deliverables that exist (the probe and
   the pilot document, both untracked or untouched since 2026-10-22) were left
   in a state that cannot load.

## 2. What the pilot document actually needs

`b5ccg/resources/effects/effects-enhancements-v1.json` — 78 entries, schema
version 1. A census of its fields against the engine's closed sets:

| Field | Values the document uses | In the engine | Gap |
|---|---|---|---|
| `kind` | ONE_SHOT, ONGOING, TRIGGERED, RESTRICTION, COST_MODIFIER, **STAT_MODIFY**, **CONFLICT_BONUS** | 7 kinds, the two bold ones absent | 41 + 1 entries |
| `window` | ANY, ACTION, CONFLICT, DRAW, **ROUND_START** | 8 windows, ROUND_START absent | 4 entries |
| `target.scope` | CARD, FACTION, GLOBAL, **LOCATION** | 4 scopes, LOCATION absent | 9 entries |
| `duration` | INSTANT, WHILE_SOURCE_IN_PLAY, END_OF_ROUND | all present | none |
| `operations[].primitive` | STAT_MODIFY, COST_MODIFIER, INFLUENCE_GAIN, DRAW, PARTICIPATION_GRANT, CONFLICT_BONUS | all present | none |

So the primitives are all already registered. The gap is four enum constants
(`EffectKind.STAT_MODIFY`, `EffectKind.CONFLICT_BONUS`,
`EffectWindow.ROUND_START`, `EffectScope.LOCATION`) — **or** a defect in the
document's `kind` fields. Those are the two readings, and they are not the same
deliverable.

## 3. The interpretive fork

**Reading A — the document's `kind` fields are placeholders, and the
vocabulary is fine.** Every one of the 41 `kind: STAT_MODIFY` entries uses
`primitive: STAT_MODIFY`, and the single `kind: CONFLICT_BONUS` entry uses
`primitive: CONFLICT_BONUS`. The kind is identical to the primitive, so it says
nothing about what the effect *does*. Both sibling documents use only the
proposal's seven kinds, and both map `duration: WHILE_SOURCE_IN_PLAY` to
`kind: ONGOING`:

| Document | kinds used | WHILE_SOURCE_IN_PLAY entries |
|---|---|---|
| `effects-v0.json` (22) | ONE_SHOT, ONGOING, TRIGGERED, RESTRICTION, COST_MODIFIER | 5, all `ONGOING` |
| `effects-groups-v1.json` (35) | ONE_SHOT, ONGOING, TRIGGERED | 5, all `ONGOING` |
| `effects-enhancements-v1.json` (78) | the seven **plus STAT_MODIFY, CONFLICT_BONUS** | 60, of which 41 are `STAT_MODIFY` |

`EffectKind`'s own javadoc defines `ONGOING` as "Stays in effect while the
source is in play" — which is exactly `duration: WHILE_SOURCE_IN_PLAY`. And
that same javadoc records the contract: "The values below are the seven the
proposal lists". Under Reading A the fix is to set those 42 entries' `kind` to
`ONGOING`, and the only real vocabulary gaps left are `LOCATION` and
`ROUND_START`.

**Reading B — the kind vocabulary must be extended.** Add
`EffectKind.STAT_MODIFY` and `EffectKind.CONFLICT_BONUS`, and add each to the
matching primitive's declared kinds (`StatPrimitives.STAT_MODIFY` currently
declares ONE_SHOT, ONGOING, REPLACEMENT, TRIGGERED; `ConflictPrimitives.CONFLICT_BONUS`
declares ONE_SHOT, ONGOING, TRIGGERED). The loader enforces
`resolved.kinds().contains(kind)` (`EffectLoader.java:323`), so the primitive
declaration must follow the enum or every entry still fails to load.

This is what the two prior sessions attempted. It was never committed, and it
contradicts the seven-kind list the proposal and the `EffectKind` javadoc both
record.

**Why this is not mine to decide.** Both readings are defensible from the
documents and they produce different deliverables: Reading A rewrites 42 data
fields in the pilot document; Reading B extends the effect schema's closed
`kind` set. Deciding it is a rulebook question — what *kind* of effect each of
these 42 cards is — and AGENTS.md section 4 sends rulebook interpretations to
`docs/DECISIONS.md` with a rule-ID. The vocabulary half of the question also
collides with **B5-0107**, whose row text is "the printed cards need more
vocabulary than the paraphrases do … the v0 effect vocabulary has no mark
requirement, no stat-threshold condition, and no replacement operation".

Per `.agent/AGENT_PROMPT.md` STEP 0, this is the INTERPRETIVE case: the row
leaves "what done is" to judgement, so the ambiguity is logged here with both
candidate readings and the row is marked BLOCKED rather than decided
unilaterally. The prior two sessions decided it unilaterally, recorded DONE,
and left the tree unable to load — that is the outcome this BLOCKED is avoiding.

## 4. What is true under either reading

Independent of the fork, these are settled and are the starting point for
whoever resolves it:

- The pilot document's primitives, durations, stacking, protection,
  precedence and source-binding all resolve against the engine's closed sets.
  Nothing else in the document is rejected.
- `EffectScope.LOCATION` and `EffectWindow.ROUND_START` are needed by the
  document under **both** readings. Neither name collides with a primitive, so
  unlike the `kind` values they are ordinary vocabulary gaps rather than
  placeholders. Whether they belong to this row or to B5-0107 is the open
  question.
- `HeadlessEnhancementEffectProbe` must be added to the `GATE_CLASSES`
  heredoc in `b5ccg/compile.sh` (tooling scope) for the row's acceptance to be
  measurable at all. It is absent today.
- `.agent/tools/schemas/effect-document.schema.json` must be synced with
  whatever enum values are added, or the schema check and the engine disagree.

## 5. Files changed

None. This session claimed B5-0035, measured it, and released the claim
without editing any file. The five deletions and the probe guard check from
B5-0050 are untouched and unrelated.

## 6. Observations (outside this row's scope — not fixed)

1. **Two false DONE claims on B5-0035** (section 1). The ledger is the state;
   both reports contradict it and neither is supported by the tree.
2. **`docs/DECISIONS.md` is being edited concurrently and currently fails
   `check-citations.ps1`.** Six failures, all `RB:IV/targeting-conflicts` and
   `RB:III/conflict-participation` at lines 3151 and 3166; neither ref exists in
   `HEAD:docs/DECISIONS.md`. Not this row's edit (engine scope).
3. **`b5ccg/compile.sh` is being edited while gates run**, which produces a
   bogus `syntax error near unexpected token ')'` at EOF and a non-zero exit on
   an otherwise-green gate. Recorded in the B5-0050 report; still true.
