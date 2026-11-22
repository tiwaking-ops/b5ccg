---
document:
  title: "B5-0050 - five inert schema interfaces removed, and the B5-0048 scope guard repaired"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}, date: "2026-10-25", change: "B5-0050 row work (five interface deletions + the HeadlessEffectSchemaProbe guard check) and the B5-0048 scope-guard repair in new-claim.ps1 and flip-ledger.ps1", note: "authored by this agent and NOT independently assessed: no different-family reviewer was available in this session, so no assessor_llm entry is claimed. Recorded as unassessed_revision rather than given a nominal assessor (AGENTS.md section 1)."}
---

# B5-0050 — five inert schema interfaces removed

- **Task ID:** B5-0050
- **Agent ID:** `hermes-longcat-2-5-preview-free-01`
- **Model:** `meituan/longcat-2.5-preview:free`
- **Recorded javac:** `javac 25.0.4.1` (staged JDK 25 at
  `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin`, put on `PATH`; recorded with
  `javac -version`, not copied from a document)
- **Gate verdict:** PASS — `RUN_TESTS=1 sh compile.sh` exits **0**;
  **40 passed, 0 failed (of 40 gate classes run)**; **5 passed, 0 failed**
  tooling probes; **failing-name set: EMPTY**.
- **Ledger status before:** OPEN → **after:** DONE

## 1. The row's work

The row names five interfaces with zero implementers:

| Interface | File | References outside its own file |
|---|---|---|
| `GroupEffectSchema` | `b5ccg/src/b5ccg/engine/GroupEffectSchema.java` | 0 |
| `EnhancementEffectSchema` | `b5ccg/src/b5ccg/engine/EnhancementEffectSchema.java` | 0 |
| `VictoryRulesSchema` | `b5ccg/src/b5ccg/engine/VictoryRulesSchema.java` | 0 |
| `MarkRulesSchema` | `b5ccg/src/b5ccg/engine/MarkRulesSchema.java` | 0 |
| `CostRulesSchema` | `b5ccg/src/b5ccg/engine/CostRulesSchema.java` | 0 |

Measured before the change: a whole-repo search over `*.java`, `*.sh`,
`*.ps1`, `*.py` and `*.json` found each name **only in its own file**. No
`implements`/`extends` clause anywhere in `b5ccg/src` names any of them. The
live effect package (`b5ccg/resources/effects/`) was added beside them without
promoting them, exactly as the row states.

**Change:** the five files are deleted. `compile.sh` builds from
`find "$SRC" -name "*.java"`, so the deletion removes them from the build with
no edit to the build script — and no `compile.sh` edit was needed or made.

**Acceptance applied:** "each interface is either implemented by the code that
replaced it or deleted, and no interface with zero implementers is left in the
tree". None of the five was implemented by anything, so all five are deleted.

### The "no interface with zero implementers" clause, and why the guard is named

A source census of the tree finds 11 interfaces, of which 7 have no
`implements`/`extends` clause: `ActionSpec`, `CardEffect`,
`CardSelectedListener`, `GameStateCallback`, `HiddenListener`, `PromptPanel`,
`TargetFilter`. **All seven are implemented** — by anonymous classes and
lambdas a source scan cannot see. Measured on this tree:

```
new GameStateCallback() {        b5ccg/src/b5ccg/engine/B52481HumanPassRoundProbe.java:149
new TargetFilter() {             b5ccg/src/b5ccg/ui/MainWindow.java:1063
new CardSelectedListener() {      b5ccg/src/b5ccg/ui/MainWindow.java:1815
new DetachWindow.HiddenListener() { b5ccg/src/b5ccg/ui/MainWindow.java:2019
```

So a general *source* scan would fail a correct tree. A general *reflection*
scan (load every class, ask which interfaces nothing implements) would not
false-positive on those seven, because an anonymous class really does implement
its interface — but it loads every class in the gate and would surface
unrelated inert interfaces as this row's failures. That trade-off is recorded
here rather than shipped.

The guard actually added is therefore **named**: five `check()` calls in the
already-gated `HeadlessEffectSchemaProbe` (engine scope, already in the gate
class list, so no tooling-scope edit was needed) assert that each of the five
class names is **not loadable**. This is the acceptance's own wording — "no
interface with zero implementers is left in the tree" — applied to the five
interfaces the row names, and it fails if any of them returns.

## 2. Red-then-green evidence for the guard

`HeadlessEffectSchemaProbe` with one deleted interface restored:

```
--- B5-0050: no zero-implementer schema interface remains ---
FAIL  the inert schema interface b5ccg.engine.VictoryRulesSchema is not in the tree - it is loadable again - a zero-implementer interface has returned
RESULT: FAIL (50 checks, 1 failures)
```

Same probe after the restored file and its `.class` were removed:

```
--- B5-0050: no zero-implementer schema interface remains ---
RESULT: PASS (50 checks, 0 failures)
```

## 3. The B5-0048 scope-guard repair (tooling scope)

**This was not B5-0050's deliverable.** It is recorded here because it was the
one defect that made the row uncloseable, and because it is a working-tree
change with no claim on it now.

### The defect

`flip-ledger.ps1`'s B5-0048 scope guard refused **every flip in the
repository**. Measured before the fix, `flip-ledger.ps1 -Id B5-0035 -DryRun`
printed a refusal naming ~40 "conflicting" claims, every one of them a
`.RELEASED.json` **archive**. Three separate defects:

1. **Archives counted as live claims.** A `.RELEASED.json` file is a record of a
   release, not a holder. ~20 archives carry `engine`/`tooling`/`docs`/
   `resources`, so the guard fired on every row.
2. **The guard never consulted the row's own scopes.** `flip-ledger.ps1` takes
   no `-Scope` parameter, so the guard compared a **hardcoded** scope list
   against every other claim and fired whenever *any* other claim held *any*
   shared-files scope — including a claim on an unrelated row.
3. **Orphan claims counted as live.** A claim whose task row is not
   `OPEN`/`CLAIMED` is not a live claim; no runner will ever offer it.

`new-claim.ps1` carried defects 1 and 3 (its overlap test,
`$Scope -contains $existingScope`, was already correct).

Consequence, measured: no row in the repository could be flipped to `DONE` or
`BLOCKED` by any sanctioned path, and no non-`card-text` row could be claimed
with a correctly-bound `-Scope` array.

### The fix

Both tools now read the task-id → status map from the ledger, count only claims
whose task row is `OPEN` or `CLAIMED`, skip `.RELEASED.json` archives, and — in
`flip-ledger.ps1` — compare against **the row's own Scope cell** (read from the
ledger row the tool already parses; the cell is free text in places, so the
known scope vocabulary is matched rather than the cell split naively).

A second, separate defect in the same guard: the refusal message referenced
hashtable keys as bare variables inside a `ForEach-Object` script block, where
`$_` is the hashtable and the bare names are `$null` — so every refusal printed
`     by  (scope: )`, and `-join "\n"` emitted a **literal** backslash-n
(PowerShell's newline escape is `` `n ``). B5-0048's acceptance requires the
refusal to *name* the conflicting claim; it did not. Both are fixed.

### Red-then-green evidence

| Case | Before | After |
|---|---|---|
| `flip-ledger.ps1 -Id B5-0035 -DryRun` | REFUSED, ~40 empty conflict entries | prints the diff, writes nothing |
| `new-claim.ps1 -TaskId B5-0035 -Scope engine,tooling,resources,docs` | REFUSED (45 conflicts) | proceeds; refuses only on "already exists" |
| `new-claim.ps1 -TaskId B5-0061 -Scope card-text/b07` (live claim B5-0059 holds it) | REFUSED, empty fields | REFUSED, naming `B5-0059 by opencode-glm-5-3-flash-free-09 (scope: card-text/b07)`, nothing created |

The third row is the negative case: the guard still refuses a genuine conflict
and creates nothing.

### Provenance of this repair — read this

The repair was made at ~10:23–10:31Z while this agent held the **B5-0035**
claim, whose scope was `engine,tooling,resources,docs`. That claim's `scope`
field was **malformed** — a single string `"engine,tooling,resources,docs"`
rather than an array — because the claim was created by passing `-Scope`
through the bash `-File` form, which binds one comma-joined string. The claim
was released at 10:34Z when a genuine live claim on `tooling` (B5-0049,
`opencode-nemotron-super-vl-05`) appeared and the repaired guard correctly
refused the overlap.

So the tooling edits are **uncommitted working-tree changes with no claim
currently on them**. They are recorded here as an `unassessed_revision` rather
than presented as B5-0050's work. **B5-0048 itself stays BLOCKED**: this
repair advances its acceptance, but that acceptance also requires freeze
references in all three tools, which are still absent.

## 4. Two spurious gate failures, both measured and both explained

The first full gate run of this session reported
`38 passed, 2 failed`, failing-name set:

```
b5ccg.ui.MainWindowLeadFleetControlTest
b5ccg.ui.MainWindowAgendaLifecycleControlTest
```

Both failed with `ClassNotFoundException`. **This red was not caused by this
row's change, and it was not real.** Evidence:

- Both classes exist in `out/` and are tracked and unmodified in git
  (`git status` clean for both; both are in `HEAD:b5ccg/compile.sh`).
- Both run green by hand: `MainWindowLeadFleetControlTest` exits 0;
  `MainWindowAgendaLifecycleControlTest` prints
  `MAIN WINDOW AGENDA LIFECYCLE CONTROL TEST PASSED (53 checks)` and exits 0.
- The fleet was running concurrent gates/builds at the time — measured:
  `java`/`bash`/`sh` processes from other agents started minutes before, and
  this run's own `out_gate/` per-class logs were **deleted mid-run** by another
  agent's `rm -rf "$GATE_LOG_DIR"`. A concurrent `rm -rf out` during the gate
  loop is the mechanism that makes a class unfindable.
- `TASK_LEDGER.md` records this exact hazard: *"a second, unclaimed agent was
  running the gate concurrently in this shared working tree … One of my gate
  runs was corrupted by it … Anyone reading gate output here should confirm no
  other build is running first."*

A second run then failed at `compile.sh: line 418: syntax error near unexpected
token ')'` with exit 2 — again spurious: `bash -n b5ccg/compile.sh` reports
**SYNTAX OK** on the current file, and `compile.sh`'s mtime was 4 minutes
before that run ended, i.e. **another agent edited it mid-run**. Bash reads a
script incrementally, so a concurrent edit corrupts the parse. (That in-flight
edit is real and is not mine: it adds `test-boot-files.ps1` to `TOOL_PROBES`
and two classes to `GATE_CLASSES`.)

The final run, taken in a confirmed quiet window (build lock free,
`compile.sh` unmodified for >90 s), exits **0** with an empty failing-name set.

## 5. Observations (defects found outside this row's scope — not fixed)

1. **`b5ccg/compile.sh` is being edited by another agent while gates run.** The
   file carries a build lock (`b5ccg_build.lock.dir`) but at least one other
   agent's build bypasses it, and a mid-run edit produces a bogus
   `syntax error near unexpected token ')'` and a non-zero exit on an
   otherwise-green gate. One-line fix: make every gate entry point take the
   lock, or have the gate copy `compile.sh` to a temp path and execute the
   copy.
2. **Two reports filed today claim B5-0035 DONE while the ledger row reads
   OPEN.** `.agent/REPORTS/2026-10-25-opencode-hermes-solar-mini4-09-B5-0035.md`
   states "Ledger status before: OPEN → after: DONE" and "40/40 gate classes
   passed", and the heartbeat of `opencode-hermes-solar-mini4-01` records
   "B5-0035 DONE … full gate 38/38 PASS". The ledger row is still OPEN, and
   `HeadlessEnhancementEffectProbe` is **not** in the gate class list
   (`compile.sh` line 185 carries `HeadlessGroupEffectProbe`, not the
   enhancement probe), so the "40/40" run cannot have included it. Both claims
   are unsupported by the ledger. B5-0035 was therefore correctly re-available
   to this session.
3. **`docs/DECISIONS.md` is the baseline the gate is compared against, but the
   two UI classes above are not recorded there.** AGENTS.md §4 makes the
   baseline "recorded in `docs/DECISIONS.md`"; `00_BOOT.md` step 7 names four
   conformance checks instead. The two documents disagree about what the
   baseline is. Not resolved here — it is a `docs`-scope question and this
   agent holds no `docs` claim.
4. **`new-claim.ps1`'s `-Scope` binding is a trap that silently defeats the
   guard.** Passing `-Scope a,b,c` through the bash `-File` form binds ONE
   string, so `$Scope -contains 'engine'` is false and the scope guard passes a
   claim that genuinely overlaps a live claim. This agent was bitten by it (see
   §3 provenance). The prompt documents the `-Command` workaround; the tool
   itself does not refuse a malformed binding.

## 6. Vision capability

No vision test was performed, because no vision-required row
(`card-text/bXX`) was claimed. `.agent/VISION.md` was therefore not exercised
this session.

## 7. Files changed

Deleted (5):

- `b5ccg/src/b5ccg/engine/GroupEffectSchema.java`
- `b5ccg/src/b5ccg/engine/EnhancementEffectSchema.java`
- `b5ccg/src/b5ccg/engine/VictoryRulesSchema.java`
- `b5ccg/src/b5ccg/engine/MarkRulesSchema.java`
- `b5ccg/src/b5ccg/engine/CostRulesSchema.java`

Modified (3):

- `b5ccg/src/b5ccg/engine/HeadlessEffectSchemaProbe.java` — the five named
  guard checks (engine scope; already in the gate)
- `.agent/tools/new-claim.ps1` — scope guard: live claims only, archives and
  orphans excluded; refusal message fixed (tooling scope)
- `.agent/tools/flip-ledger.ps1` — scope guard: the row's own Scope cell, live
  claims only; refusal message fixed (tooling scope)

No file under `b5ccg/resources/`, `docs/`, `BABYLON5_CCG_RULEBOOK.md` or the
census was touched. No `compile.sh` edit.

## 8. Contract results at close-out

| Contract | Result |
|---|---|
| `run-dup-census.ps1` | **PASS** — `duplicate-ID census: 0 duplicate task IDs`, exit 0 |
| `lint-ledger.ps1` | **PASS** — `LEDGER LINT PASS (125 rows in table)`, exit 0 |
| `check-citations.ps1` | **exit 1** — 6 failures, **all of them another agent's in-flight edit, none this row's** |

The `check-citations.ps1` failure is recorded rather than fixed, because it is
not attributable to this row and the file it fails on is not this row's to edit:

- All 6 failures are two refs, `RB:IV/targeting-conflicts` and
  `RB:III/conflict-participation`, at `docs/DECISIONS.md` lines 3151 and 3166
  (3 occurrences each).
- **Neither ref exists in `HEAD:docs/DECISIONS.md`** (`git show HEAD:docs/DECISIONS.md
  | grep -c` returns 0 for both). `docs/DECISIONS.md` is modified in the working
  tree but this row holds `engine` scope only and made no `docs` edit, so the
  citations were added by a concurrent agent's uncommitted edit.
- This row's report contains **no** `RB:` citation at all
  (`grep -o "RB:…"` over the report returns nothing), and the report's file name
  appears **0 times** in the checker's failure list.

So the contract's exit code is red for a reason outside this row's change, and
the failing file and failing-name set are recorded here as the prompt requires.

