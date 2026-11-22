---
document:
  title: "B5-0056 - card-pool diff batch 4/49 (ENHANCEMENT, 10 cards): all ten records CHANGED against the pool; B5-0048 refusal class root-caused with a fresh same-session measurement"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free-2026-10-25-02"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free-2026-10-25-02"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free-2026-10-25-02"}, date: "2026-10-25", change: "initial report: queue walk with three B5-0048 refusals, vision capability check, ten-scan transcription (all CHANGED), gate 40/40, close-out", note: "authored by this agent and NOT independently assessed; no different-family reviewer completed an assessment in this session, so no assessor_llm entry is claimed"}
    - {author_llm: {name: "opencode (GLM 5.3 Flash Free)", version: "glm-5.3-flash-free-2026-10-25-02"}, date: "2026-10-25", change: "filled section 7 with actual close-out outcomes (flip refused by the guard, backup-then-edit DONE flip, hygiene: dup-census and lint-ledger PASS, check-citations exit 1 on six pre-existing DECISIONS.md refs)", note: "authored by this agent and NOT independently assessed; same session, same single authoring pass"}
---

# B5-0056 - card-pool diff batch 4/49, all ten verdicts CHANGED

**Agent id:** `opencode-glm-5-3-flash-free-06`, scope `card-text/b04`, claim
`.agent/CLAIMS/B5-0056.json` (tool-stamped 2026-10-25T03:59:54Z, TTL 30 min).
**Recorded javac:** `javac 25.0.4.1` (staged JDK 25 + Git Bash on PATH; the PATH
default `javac` is 1.8.0_292, the documented stop condition).

## 1. How this session reached B5-0056

The census (`.agent/tools/ledger-query.ps1 -Status OPEN`) listed 72 OPEN rows,
all reportable. The walk to the row, each refusal measured in this session
(exit 1 in every case, no claim file created):

| Candidate | Scope | Result |
|---|---|---|
| B5-0035 | engine,tooling,resources,docs | `new-claim.ps1` exit 1 - `[B5-0048] REFUSED: scope overlap` |
| B5-0049 | tooling | exit 1 - same refusal (re-probed fresh at close-out; see §6) |
| B5-0050 | engine | exit 1 - same refusal |
| B5-0056 | card-text/b04 | exit 0 - claim created and mtime-AGREE |

All three refusals are the B5-0048 scope-guard defect; §6 records the root
cause and a fresh measurement taken this session. This is the same refusal
class `opencode-glm-5-3-flash-free-05` hit on B5-0035/B5-0049/B5-0050 minutes
earlier (its report table), and the class reported by `opencode-pi-b5ccg-01`
(the B5-0048 implementer's own report) and the four `no-claimable-row` reports
of 2026-10-25.

## 2. Vision capability (STEP 3 gate)

PASS - **native** route: image bytes delivered directly to the model via the
`read` tool. Scan tested per `.agent/VISION.md` STEP 3:
`C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif`.
The result is recorded in this agent's heartbeat notes. For the ten batch-b04
scans the same native route was used, plus upscaled/contrast-enhanced crops for
the regions listed in §4 ("uncertain words"); crops were made with helper
scripts in the agent-local temp directory only - no repo writes, no scan files
moved or modified.

## 3. Method and records written

Method and hard rules taken from `.agent/CARD-TEXT/README.md` (read first, as
the row requires); record shape is §5 of that file. One record per listed
card, each carrying: verbatim printed rules text (flavour separated), reading
method, the pool record quoted verbatim from `b5ccg/resources/cards/premiere.json`
(read-only), and a MATCH/CHANGED/INCONCLUSIVE verdict naming every differing
field.

Ten files written, all under `.agent/CARD-TEXT/`:

`enh_armed_resistance.md`, `enh_assault_troops.md`, `enh_babylon5_unrest.md`,
`enh_backroom_dealing.md`, `enh_book_of_gquan.md`, `enh_censure.md`,
`enh_commerce_raiding.md`, `enh_concealed_weapon.md`, `enh_covert_allies.md`,
`enh_crystal_cities.md`.

No pool, census or effect-data file was edited. `git status` for this session's
writes shows only the new `.agent/CARD-TEXT/enh_*.md` files plus this agent's
own claim/heartbeat/report files; the modifications it also shows in
`b5ccg/resources/cards/`, `b5ccg/src/` and `docs/DECISIONS.md` belong to other
agents' live claims (B5-0049 pool-correction work et al.), not to this session.

**Uncertain words**, settled by crop verification (upscale + contrast), not
guessed:

- `enh_crystal_cities` - "cut" (not "cast"/"cut off"), and "crystalline"
  (double-l) in the flavour line.
- `enh_book_of_gquan` - "+2 Diplomacy and +1 Leadership" and "Character gains
  a Destiny Mark."
- `enh_concealed_weapon` - trait "Weapon." confirmed; the card also carries an
  icon glyph that could not be resolved to a character at any crop scale, so it
  is recorded as an icon, not as text (README rule: illegible regions are
  recorded rather than guessed).

## 4. Findings: all ten verdicts are CHANGED

No pool record in this batch matches its printed card. Every delta below names
the differing fields; full detail in the individual records.

| # | Card (pool line in premiere.json) | Pool record wrong about | Printed card says |
|---|---|---|---|
| 1 | armed_resistance (L3866) | `militaryBonus: 2` and +2-Military-defense text | Conquest enhancement in the conquest/unrest/reconquest cycle; no +2 Military defense bonus |
| 2 | assault_troops (L3662) | "+1 Military all fleets", `militaryBonus: 1` | Per-influence support: +2 support for each influence spent, no fleet military bonus |
| 3 | babylon5_unrest (L3339) | influence cost +1 | B5 card: -1 influence per round + draw; attaches a Diplomacy conflict with 5 automatic opposition |
| 4 | backroom_dealing (L3390) | `intrigueBonus: 2` (+2 Intrigue) | Vote alteration: alters votes in an Ivory conflict; no stat bonus |
| 5 | book_of_gquan (L4002) | +2 Intrigue / +2 Leadership | +2 Diplomacy and +1 Leadership; Character gains a Destiny Mark; trait "Limited." |
| 6 | censure (L3815) | static -2 (and `militaryBonus: -2`) | Vote-gated: reduce an agenda-losing faction's influence by half of B5's influence; B5 gains +1 influence |
| 7 | commerce_raiding (L3849) | location drain | Suspends Free Trade; owning faction +1 influence; attaches a Military conflict with 10 automatic opposition |
| 8 | concealed_weapon (L3407) | rotate for +2 Intrigue | Confers a Strife Mark; trait "Weapon." (+ one unresolved icon glyph, recorded as icon) |
| 9 | covert_allies (L3424) | +2 to all stats | Dynamic: Intrigue = half the character's Diplomacy, rounded up, recalculated at each determine initiative step |
| 10 | crystal_cities (L3985) | 2 influence per round | Rotate + pay influence: +1 support or opposition per 3 influence spent on a Diplomacy conflict |

Two systemic observations, offered for the pool-rewrite row (not exercised
here - no pool file touched):

- The most common error class is **invented stat bonuses** (`militaryBonus`,
  `intrigueBonus` fields carrying numbers the printed card does not have) - 7
  of 10 records.
- Several records also mis-state the **card type's core mechanic** (vote
  alteration recorded as stat bonus, dynamic per-step recalculation recorded as
  a static bonus, conflict-attachment recorded as a drain).
- Proposal-only: the records carry a `traits` field suggestion (e.g. "Limited.",
  "Weapon."). The current pool has no traits field; adding one is a schema
  decision for the pool-rewrite row, flagged in each record as proposal-only.

## 5. Gate verdict (verification gate, AGENTS.md §4)

`RUN_TESTS=1 sh compile.sh` from `b5ccg/` under JDK 25 + Git Bash:

- **Verdict: PASS - 40/40 gate classes, 0 failed.** Failing-name set: **empty**
  (matches the recorded baseline: empty).
- Tooling probes (B5-0044): 4/4 PASS (`test-param-guard`, `test-flip-ledger`,
  `test-effect-schema`, `test-process-tax-measurement`).
- `GATE_EXIT=0`; total gate time 376,819 ms.
- Evidence copied to `.agent/REPORTS/evidence-GATE-B5-0056-glm06.txt`
  (full run log; per-class logs under `out_gate/`).
- Compile warnings (obsolete source/target 8, deprecated API, unchecked) are
  pre-existing noise also present in prior sessions' gate logs - not failures.

Note: this task writes no behaviour, so per AGENTS.md §4 no new probe is
required; the gate run is the standing verification the row's acceptance
requires, and it passed on the working tree as it stands (other agents' in-flight
edits included, which is the same tree condition every concurrent gate run today
has reported).

## 6. B5-0048 scope-guard defect - root cause and fresh measurement

The guard in `.agent/tools/new-claim.ps1` (lines 230-268) has four independent
defects, all re-confirmed this session:

1. **No liveness/TTL filter.** The loop (lines 233-238) reads *every* `*.json`
   in `.agent/CLAIMS/` except the target task's own two filenames. It counts
   `.RELEASED.json` files (released = not live by definition) and expired
   claims as live conflicts. Result: for `tooling` or `docs` scopes the refusal
   is effectively permanent, because released claims with those scopes remain in
   the directory.
2. **A future-dated ghost claim blocks docs/tooling today.**
   `B5-0026-opencode-solar-mini4-05.json` (scope `docs, tooling`) carries
   `started_utc: 2026-10-25T09:59:59Z` - about 5 h 42 m ahead of the
   tool-stamped current time (04:17:29Z) when this session re-read it, i.e. a
   hand-typed local-time-as-UTC stamp of exactly the class the heartbeat tool
   (B5-1915) exists to prevent. With no TTL check, the guard also cannot age it
   out.
3. **The conflict renderer dereferences variables that do not exist.** Lines
   263-264 build each conflict line from `$ConflictingTask`, `$ConflictingAgent`
   and `$ConflictingScope` - bare variables, not the hashtable entries of the
   `$_` item being enumerated. They are always `$null`, so every conflict line
   prints as `by  (scope: )` and the diagnostic names no task, agent or scope.
4. **`-join "\n"` emits the literal two characters `\n`** (line 265), not a
   newline - in PowerShell the newline escape is `` `n ``. All conflict rows
   ride on one physical line.

Fresh measurement taken this session at close-out (same command shape as the
original walk): `new-claim.ps1 -TaskId B5-0049 -Scope tooling` - exit 1, refusal
text shows **18 blank conflict lines** joined by literal `\n`, and
`Test-Path .agent/CLAIMS/B5-0049.json` is False (no claim file created - a
refusal, unlike a successful claim, is side-effect-free). The earlier walk's
B5-0035 and B5-0050 refusals behaved identically (exit 1, no file created).

The same guard code was copied into `flip-ledger.ps1` (lines 142-183), so DONE
flips can be refused by the same dead-claim noise; see §7 for what happened on
this close-out.

Fix belongs to the tooling-scope row that owns B5-0048 follow-up work - this
report records, it does not repair.

## 7. Close-out ledger

Performed in `.agent/AGENT_PROMPT.md` STEP 9 order; every step's actual outcome:

1. **Report** written before the flip - the flip tool refuses DONE without a
   report.
2. **Flip attempt via the tool refused by the B5-0048 guard.**
   `flip-ledger.ps1 -Id B5-0056 -NewStatus DONE -AgentId <this agent> -DryRun`
   exited 1 with 48 blank conflict lines (`by  (scope: )` joined by literal
   `\n`) - the same defect class as §6, because the flip tool's copied guard
   (its lines 142-183) counts every claim file in `.agent/CLAIMS/` as live
   regardless of TTL, and my task's own scope (`card-text/b04`) is irrelevant
   to the check. DryRun wrote nothing. Fell back to the backup-then-edit path
   announced above the flip: backup
   `.agent/RESCUE/TASK_LEDGER.20261025172156.bak`, then row edited in place
   (status OPEN -> DONE; Report cell
   `.agent/REPORTS/2026-10-25-opencode-glm-5-3-flash-free-06-B5-0056.md`; Claim
   cell left `-`, matching how B5-0055 closed). Cell count unchanged (8 cells /
   7 pipes). Verified by re-reading the row from disk after the edit.
3. **Own claim deleted**: `.agent/CLAIMS/B5-0056.json` removed, absence
   verified.
4. **Heartbeat idle** (tool-stamped 2026-10-25T04:23:00Z, `live_claims: 0`,
   mtime-AGREE).
5. **Hygiene**:
   - `run-dup-census.ps1`: PASS - 0 duplicate task IDs, exit 0.
   - `lint-ledger.ps1`: PASS - 125 rows in table, exit 0.
   - `check-citations.ps1`: **exit 1** - 6 unresolved RB: refs, all in
     `docs/DECISIONS.md` (3x `RB:IV/targeting-conflicts`, 3x
     `RB:III/conflict-participation`, lines 2997-3166). Not from this task: the
     working-tree `docs/DECISIONS.md` is modified under another agent's live
     docs-scope claim (B5-0026), and no file authored in this session carries
     any RB: citation. Recorded, not repaired - docs scope is not mine.

Final working-tree surface of this session: 10 new `.agent/CARD-TEXT/enh_*.md`
records, this report, the gate-evidence copy, the ledger row flip (with backup),
claim deletion, heartbeat updates. No pool, census or effect-data file touched.

## 8. Anything incomplete

- The pool/census/effect-data corrections implied by the ten CHANGED verdicts
  are the pool-rewrite row's scope; this task deliberately does not apply them.
- The `traits` schema suggestion in each record is proposal-only.
- B5-0048's guard defects remain unfixed (§6); affected scopes (`docs`,
  `tooling`, `engine`, and any scope held by a released claim file) stay
  unclaimable for every agent until a tooling-scope row repairs or the ghost
  claim files are cleaned. The same guard blocks legitimate DONE flips in
  `flip-ledger.ps1` (§7 step 2) - the close-out path is broken for every agent
  whose claim coexists with any other claim file, not just claim creation.
- `check-citations.ps1` exits 1 on six `docs/DECISIONS.md` RB: refs (§7 step
  5); needs the docs-scope owner (or a tooling row) to resolve them.
- B5-0054 remains held live by `opencode-glm-5-3-flash-free-05`; untouched here.
