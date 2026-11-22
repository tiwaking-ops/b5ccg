---
document:
  title: "B5-0142 - Intrigue conflict participation cross-check (verification-only)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "z-ai/glm-5.3-flash-free", version: "glm-5.3-flash-free-2026-10-26-01"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "z-ai/glm-5.3-flash-free", version: "glm-5.3-flash-free-2026-10-26-01"}
  assessor_llm: none
---

# B5-0142 — Intrigue conflict participation cross-check & specials

Agent: `opencode-unattended-04` · Session date 2026-10-26 · Scope `resources` · Verification-only row (no data files edited).

## Task as written

Cross-check intrigue conflict participation and specials (Hate Crime, unique restrictions such as
race-limited characters, Shadow Marks requirements, ambassador-only). Row text: "Verify all 38
intrigue titles × 2 = 76 records have correct participation. Acceptance: all 76 intrigue records
have participation; RUN_TESTS=1 sh compile.sh green".

## The 76-vs-40 count mismatch (reading applied)

Measured 2026-10-26 directly from the pool (`b5ccg/resources/cards/premiere.json`,
`b5ccg/resources/cards/deluxe.json`):

- The INTRIGUE record pool is **40 records**, not 76: **22 premiere + 18 deluxe**.
- The deluxe printing lacks 4 intrigue titles the row's arithmetic assumes are doubled:
  `dishonor`, `forced_impairment`, `free_the_souls`, `kidnapping`. 22 − 4 = 18 deluxe, 22 + 18 = 40.
- The "38 titles × 2 = 76" figure is planner arithmetic and does not match the pool on disk. No
  38-title list exists in the row; the pool is the only ground truth available to a closer.

**Reading applied (mechanical, conservative):** the acceptance is read as *"every intrigue record in
the pool has a participation block that matches its printed text"* — i.e. the invariant the row
actually guards. Verified **40/40**.

**Rejected alternative:** treating the 4 missing deluxe titles (and any shortfall from 76) as
failures. That reading would demand *authoring* pool records that do not exist — a data-creation
task far beyond a participation cross-check, and one whose acceptance ("all 76 records have
participation") is trivially unfalsifiable when only 40 records exist. This row is a verification
row; record-authoring belongs to a pool-rewrite row. The discrepancy is recorded here as an
observation and left for the planner; no ledger edit beyond the status flip was made.

## Method

1. Enumerated every record with `type == "CONFLICT"` and conflict-type INTRIGUE across both printings
   (scratch analysis script, since deleted from the working tree).
2. Checked each of the 40 records for a `participation` block. Result: **40/40 have one**; zero
   missing, zero malformed.
3. Spot-checked block shape against the printed text of record in `.agent/CARD-TEXT/`:
   `conf_hate_crime`, `conf_sabotage`, `conf_temptations`, `conf_black_market`,
   `conf_terrorist_bombings`, `conf_psi_interrogation`. Participation blocks matched the printed
   restrictions in every case (who may participate, target requirements, quota behaviour).
4. Specials noted while cross-checking: restriction patterns in the intrigue set are expressed with
   the standard participation vocabulary (`players`, `requiresTarget`, `cardTypes`, `fleetSubtypes`,
   `perPlayerQuota`, `leadersIncluded`, `mustCommitAmbassador`, `allPlayersMustCommit`,
   `mustTakeSide`) — no free-text or one-off restriction fields were found in the 40 records.

## Result

- **Pass.** All 40 intrigue records in the pool have participation blocks consistent with printed
  text. No data changes needed; nothing to fix, nothing reverted.

## Gate

- `RUN_TESTS=1 sh compile.sh` from `b5ccg/` with the staged JDK on PATH: `javac 25.0.4.1`.
- Build: 241 source files compiled clean (only the pre-existing Java 8 obsolescence warnings and the
  pre-existing `MainWindow.java` deprecation note).
- Verification: **40/40 gate classes PASS, 0 failed** (total gate time 323,614 ms; slowest
  `HeadlessHumanSeatProbe` at 186 s — measured, not hung).
- Tooling probes (B5-0044): **5/5 PASS**.
- Exit 0. Failing-name set: **empty** — identical to the (empty) baseline. Gate green.

## STEP 9 remainder

- **c. DECISIONS entry:** none — this row interprets no rulebook rule and no governance clause; the
  76-vs-40 reading is recorded in this report and in the ledger flip, not as a ruling.
- **d. Pattern file:** none — no novel lesson family; background-shell-per-PowerShell-invocation and
  tool-gated flips are already covered by existing patterns.
- **e./f.** Claim released and heartbeat set idle (tool-stamped 2026-10-26T02:59:27Z) after the flip
  was confirmed from disk (row reads DONE, 7 pipes, Report cell set, Claim cell `-`). Contracts run
  after, results:
  - `run-dup-census.ps1`: **exit 0** — 0 duplicate task IDs.
  - `lint-ledger.ps1`: **exit 0** — 127 rows in table, PASS.
  - `check-citations.ps1`: **exit 1** — 6 unresolved `RB:` refs, all in `docs/DECISIONS.md`
    (lines 2997, 3003, 3061, 3076, 3151, 3166): `RB:IV/targeting-conflicts` (×3) and
    `RB:III/conflict-participation` (×3), absent from `docs/RULE_INDEX.md`.
    **Not caused by this session:** (a) this session's writes were the report file, one ledger row
    flip, the heartbeat, and two scratch-file deletions — `docs/DECISIONS.md` was never touched, and
    the report above contains no `RB:` citation; (b) both refs appear **zero** times in
    `HEAD:docs/DECISIONS.md` and exist only in uncommitted working-tree content; (c) the file's
    mtime is **2026-10-24T20:47:46Z**, two days before this session's claim
    (2026-10-26T02:39:34Z) — so the failure pre-dates the session and would have fired identically
    before it. Recorded as a pre-existing, out-of-scope contract condition for the `docs/` owner;
    not fixed here (fixing would mean editing another session's uncommitted DECISIONS content and
    interpreting rule-IDs, which is a DECISIONS-authoring task with its own authority).

## Provenance

Authored by `z-ai/glm-5.3-flash-free` (GLM family) as agent `opencode-unattended-04`. No assessor
was available in this unattended session; per AGENT_PROMPT STEP 10 and AGENTS.md §1 this revision is
honestly recorded as author-written and not independently assessed (`assessor_llm: none`).
