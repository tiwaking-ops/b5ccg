---
document:
  title: "B5-0286 - Reconcile the 88-character import claim against the current whole-pool SoT"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "opencode (ERNIE 5.5 Flash Preview)", version: "ernie-5.5-flash-preview-free-2026-11-22"}
  assessor_llm: none
---

# B5-0286 — Reconcile the 88-character import claim against the current whole-pool SoT

Task id **B5-0286** · agent id **opencode-ernie-5-5-flash-preview-05** · scope claimed
**model, resources** · javac recorded **25.0.4.1** (`javac 25.0.4.1`, staged JDK 25 named in
AGENTS.md §2, put on `PATH` per STEP 1) · gate **exit 0, 66/66 gate classes passed, failing-name
set empty** · ledger status left behind **DONE** · this report.

This is a **verification row**. No data file, no Java source and no JSON was edited. The only
writes this session made outside the claimed scopes are the close-out artefacts STEP 9 mandates
(this report and its gate log under `.agent/REPORTS/`), plus the claim, heartbeat and ledger row.

## 1. Reading applied (STEP 0, MECHANICAL)

The row asks whether any *character stat* is "absent or divergent **between**
`authoritative-premiere-card-data.json` and `b5ccg/resources/cards/premiere.json`". Two candidate
readings were available and one was chosen:

* **Applied:** "character stat" = the six canonical fields registered for the *Character Stats
  (PREMIERE)* domain in `docs/AUTHORITY_INDEX.md` — `diplomacy`, `intrigue`, `psi`,
  `leadership`, `isAmbassador`, `cost`; and the comparison is SoT ↔ deployed pool, both files as
  they stand in the working tree. This is the reading that touches nothing and answers the
  sentence the acceptance clause is written against.
* **Rejected as the primary reading:** comparing the SoT against
  `verified-character-stats-tiwa.json` or `authoritative-character-data.json`. Both are
  *evidence*, not the deployed pool (`AUTHORITY_INDEX.md` line 17 and line 21 record
  `authoritative-character-data.json` as superseded evidence), and neither is named by the row.
  Both comparisons were nevertheless run, because the row's title is about the *88-character
  import claim* and that claim is only checkable against the record it was written into. They are
  reported in §3 and §4, clearly separated from the row's own question.

Kind of ambiguity: MECHANICAL (which two files the sentence names, and which field list the
registered domain defines). No interpretive call was required to answer the row.

## 2. Verdict: **zero divergence** between the SoT and the deployed pool

Every one of the 92 CHARACTER records is present on both sides and agrees on all six canonical
fields, with **presence parity** (a field present on exactly one side counts as a mismatch — this
is stricter than the shipped probe, see O2).

Commands used, and their output:

```
$ python .agent\tools\check-data-authority.py
...
Checking domain: Premiere Card Data (PREMIERE)
  [OK] All 446 authoritative pool cards match deployed on 28 fields
Checking domain: Character Stats (PREMIERE)
  [OK] All 92 authoritative characters match deployed
[PASS] Data-Authority Gate PASSED

$ powershell -NoProfile -ExecutionPolicy Bypass -File .agent\tools\test-data-alignment.ps1
[PASS] test-data-alignment.ps1 (B5-0255 probe, repointed B5-0262): 92 authoritative CHARACTER
records match all 92 deployed CHARACTER cards on canonical fields
```

Presence-parity check over the same two files (inline, recorded here so it reproduces):

```python
import json
F = ['diplomacy','intrigue','psi','leadership','isAmbassador','cost']
s = json.load(open('authoritative-premiere-card-data.json', encoding='utf-8'))
d = json.load(open('b5ccg/resources/cards/premiere.json', encoding='utf-8'))
sc = {c['id']: c for c in s['cards'] if c.get('type') == 'CHARACTER'}
dc = {c['id']: c for c in d['cards'] if c.get('type') == 'CHARACTER'}
print('ids: SoT=%d deployed=%d only-SoT=%d only-deployed=%d'
      % (len(sc), len(dc), len(set(sc)-set(dc)), len(set(dc)-set(sc))))
pres = [(c,f) for c in sorted(set(sc)&set(dc)) for f in F if (f in sc[c]) != (f in dc[c])]
vals = [(c,f) for c in sorted(set(sc)&set(dc)) for f in F
        if f in sc[c] and f in dc[c] and sc[c][f] != dc[c][f]]
print('presence mismatches=%d value mismatches=%d fields compared=%d'
      % (len(pres), len(vals), 6*len(set(sc)&set(dc))))
```

Output:

```
ids: SoT=92 deployed=92 only-SoT=0 only-deployed=0
presence mismatches=0 value mismatches=0 fields compared=552
```

**Answer to the row: zero divergence — 92 of 92 CHARACTER records, 552 field comparisons, no
character whose canonical stat fields diverge between the SoT and the deployed pool.** The
88-character subset was checked separately and is also clean:

```
88-id set: present in both=88/88  field mismatches=0
```

Cross-checks against the committed state, to show the working tree is not hiding anything:

* `git show HEAD:` versions of both files → 92/92 characters on each side, 0 field mismatches.
  The working tree and HEAD agree for this domain.
* `docs/DECISIONS.md` B5-0262 (2026-11-13, §7) already records this gate result
  (446 cards / 28 fields, 92/92 characters); the gate re-run today reproduces it.

No follow-up row is required by the row's own clause ("if divergence exists, a follow-up row is
proposed"), because no SoT↔deployed divergence exists. The observations in §5 are a different
question and are recorded, not fixed.

## 3. Reconciling the 88-character import claim

The claim (DECISIONS 2026-11-12 entry; `docs/proposals/proposal-rescan-88-missing-character-stats-v1.md`)
was written about **`authoritative-character-data.json`**, which was the Character Stats SoT at
the time and is **superseded evidence** since B5-0262 (2026-11-13). Measured today:

| Check | Result |
|---|---|
| The 88 ids from `scratch/88-character-records.json` exist in the current SoT | 88 / 88 |
| The same 88 ids exist in the deployed pool | 88 / 88 |
| The 88 agree with the deployed pool on all six canonical fields | 0 mismatches |
| The 4 remaining characters (`char_delenn`, `char_gkar`, `char_jeffrey_sinclair`, `char_londo_mollari`) | present on both sides, 0 mismatches |

So the *content* of the 88-character import is live and aligned; what changed is the file the
claim names. Against the superseded record itself, 26 field instances differ. Each one is listed
below with the cause recorded in the tree, so the reconciliation is auditable rather than
asserted:

| # | Card | Field | `authoritative-character-data.json` (superseded) | Current SoT | Recorded cause |
|---|---|---|---|---|---|
| 1 | char_ashan | psi | 1 | 0 | not in changelog; no psi chip on the card (§5, O4) |
| 2 | char_centauri_captain | diplomacy | 1 | 0 | not in changelog; one orange chip only (§5, O4) |
| 3 | char_centauri_captain | intrigue | 1 | 0 | as above |
| 4 | char_delenn | cost | `null` | *key absent* | presence change; B5-0262 §3 cost reconciliation (§5, O1) |
| 5 | char_delenn_transformed | isAmbassador | `false` | `true` | SoT `conflicts` = RESOLVED_BY_USER_RULE (Deluxe scan wins, D1) |
| 6 | char_delenn_transformed | cost | `null` | 0 | Deluxe-derived record; B5-0262 §3 cost reconciliation |
| 7 | char_dhaliri | cost | `null` | 8 | B5-0262 §3 "62 cost reconciliations" (null → value class) |
| 8 | char_human_agent | diplomacy | 1 | 0 | not in changelog (§5, O4) |
| 9 | char_human_aide | intrigue | 1 | 0 | not in changelog (§5, O4) |
| 10 | char_human_captain | diplomacy | 1 | 0 | not in changelog (§5, O4) |
| 11 | char_human_captain | intrigue | 1 | 0 | not in changelog (§5, O4) |
| 12 | char_jadoc | intrigue | 2 | 4 | SoT `notes` + `OPEN_CONFLICT` flag; see §5, O4 |
| 13 | char_jadoc | leadership | 4 | 0 | as above |
| 14 | char_lady_ladira | psi | 2 | 0 | not in changelog; card text owner-supplied |
| 15 | char_lady_morella | psi | 3 | 0 | SoT changelog **v1.3** (owner, "psi 3 changed to 0"); **v1.4** re-states the stat sentence |
| 16 | char_miagi_hidoshi | intrigue | 2 | 0 | not in changelog; one green chip only (§5, O4) |
| 17 | char_minbari_agent | diplomacy | 1 | 0 | not in changelog; one blue chip only (§5, O4) |
| 18 | char_minbari_agent | psi | 1 | 0 | as above |
| 19 | char_narn_agent | diplomacy | 1 | 0 | **not in changelog — see §5, O4 (open)** |
| 20 | char_narn_aide | intrigue | 2 | 0 | not in changelog; one green chip only (§5, O4) |
| 21 | char_narn_captain | diplomacy | 1 | 0 | SoT changelog **v1.1** (owner, "diplomacy 0") |
| 22 | char_narn_captain | intrigue | 1 | 0 | not in changelog; no intrigue badge on the card |
| 23 | char_neroon | cost | 4 | 8 | SoT `conflicts` cost = RESOLVED_BY_USER_RULE; named in B5-0262 §3 |
| 24 | char_ngrath | diplomacy | 2 | 0 | SoT changelog **v1.1** (owner, "diplomacy 0") |
| 25 | char_warren_keffer | diplomacy | 1 | 0 | not in changelog; one orange chip only (§5, O4) |
| 26 | char_warren_keffer | intrigue | 2 | 0 | not in changelog (§5, O4) |

Grouped, the 26 instances are: **4** under an explicit owner ruling logged in the SoT changelog
(v1.1 / v1.3) or its `conflicts` block (rows 5, 15, 21, 24); **4** in the B5-0262 §3 cost
reconciliation class (rows 4, 6, 7, 23); **15** carried by the SoT build but not individually
logged (rows 1–3, 8–11, 14, 16–20, 22, 25–26); **2** flagged open by the SoT itself (rows 12–13).

The 15 unlogged rows are not arbitrary drift: every one of them *lowers* a value the earlier
import had set to 1 or 2, which is the shape of SoT decision **D3** ("stat chip colour denotes
stat; unlisted ratings are 0") and **S-A** ("generic characters have one printed chip each"). I
did not confirm that against the cards myself — see §5, O4 for the bounded check I was able to
run and for the cases it does **not** settle.

## 4. Gate

`RUN_TESTS=1 sh compile.sh` under the staged JDK 25, run from `b5ccg/` with the JDK 25 and Git
Bash on `PATH` (STEP 1, STEP 8):

```
Running 66 gate classes (run-all-and-collect; a failure no longer hides later classes).
Summary: 66 passed, 0 failed (of 66 gate classes run)
Total gate time: 396402ms
✓ Verification passed (all 66 gate classes).
Tooling probes: 15 passed, 0 failed
=== Data-Authority Gate (AGENTS.md §4) ===
  [OK] All 446 authoritative pool cards match deployed on 28 fields
  [OK] All 92 authoritative characters match deployed
[PASS] Data-Authority Gate PASSED
=== Authority Designation self-test (B5-0235) ===
[PASS] designation check has a proven red state (4 rejected, 2 accepted)
GATE_EXIT=0
```

**Failing-name set: empty.** No baseline comparison was needed (the four documented baseline names
— AES losing matchup, AIJ weak target, MINES fleet reactive return damage, MINES round-trip — are
absent from this run because the failing set is empty). Full log:
`.agent/REPORTS/gate-b5-0286.log`.

Post-close contracts: `run-dup-census.ps1` exit 0 (0 duplicate task IDs), `check-citations.ps1`
exit 0 (212 RB: refs, 0 unresolved), `lint-ledger.ps1` exit 0 (261 rows in table).

This row adds no behaviour, so no new probe was required (AGENTS.md §4 requires a probe only for a
task that adds behaviour). The two shipped checks that cover this domain are named in §2.

## 5. Observations outside this row (recorded, not fixed, not adjudicated)

These are findings, not tasks. I did not edit anything to produce them, and nothing here is a
decision I took.

**O1 — `char_delenn` is the only CHARACTER record with no `cost` key, on both sides.**
Measured: `characters with no cost key: SoT=['char_delenn'] deployed=['char_delenn']`. The other
91 carry the key (3 of them as `null`: `char_jeffrey_sinclair`, `char_gkar`, `char_londo_mollari`).
This is *not* an SoT↔deployed divergence (both sides lack it), and it has no behavioural effect
today: `CostRules.costOf` (`b5ccg/src/b5ccg/engine/CostRules.java` lines 71–77) maps both an
absent key and a `null` value to `CardCost.UNDEFINED`, and the "priced type, cost unassigned"
condition is already a recorded **FINDING** class, not a violation (B5-2018, `B52574CardCostAuditProbe`).
Recorded for completeness because it is the only field in this domain whose *presence* differs from
the other 91 records.

**O2 — the Character Stats (PREMIERE) check is weaker than the pool check.**
`.agent/tools/check-data-authority.py` `compare_characters()` (lines 116–145) reads both sides with
`.get()` and compares values, so it conflates `null` with an absent key and checks only the SoT→
deployed direction. `.agent/tools/test-data-alignment.ps1` lines 77–79 has the same conflation (both
sides stringify to `'NULL'`). The whole-pool check (`compare_pool()`, lines 78–113) *does* enforce
presence parity over all 28 canonical fields, and `cost` is one of them, so the six character fields
are in fact covered today — this is a redundancy gap, not a live hole. One-line fix available: make
`compare_characters()` presence-parity-aware and bidirectional, and add a fixture that differs only
by absent-vs-null to the probe's red state. **Tooling scope — proposed follow-up row P2 below.**

**O3 — the SoT's own per-record provenance is intact and was not touched.**
`AUTHORITY_INDEX.md` line 16 records `source`, `sourceRefs`, `traits`, `conflicts`, `flags`,
`notes` as SoT-only. Measured: 92/92 CHARACTER records carry `source`, 85/92 carry `sourceRefs`,
and the deployed pool carries `source_of_truth` on 92/92 characters while carrying no `source` /
`sourceRefs` at all. The reduced-schema projection is holding. (Recorded because the row forbids
rewriting that provenance, and the report should show it was left alone.)

**O4 — SoT character stats vs the advisory scan transcriptions: bounded cross-check, 4 open cases.**
This is the *other* question from §3's 15 unlogged rows, and I could only bound it, not settle it.
I read no image this session (this is not a vision-required row and I ran no vision test, STEP 3);
what follows is a **text-only** comparison of the SoT against the existing `.agent/CARD-TEXT/char_*.md`
transcriptions, which are themselves marked *advisory, not authority* and whose colour→slot binding
some records explicitly decline to adopt.

Cases where the SoT **agrees** with the printed digits and chip colours (and the superseded import
did not):

| Card | Printed evidence in the advisory record | SoT | Superseded record |
|---|---|---|---|
| char_ashan | green chip 1, blue chip 1, cost 4, **no psi chip** | dip 1, int 1, psi 0, cost 4 | psi 1 |
| char_centauri_captain | **one** orange chip 2, cost 3 | lead 2, cost 3 | dip 1, int 1 |
| char_human_agent | **one** dark-blue badge 2 | int 2 | dip 1 |
| char_human_aide | **one** green badge 3 | dip 3 | int 1 |
| char_human_captain | **one** orange badge 2 | lead 2 | dip 1, int 1 |
| char_miagi_hidoshi | **one** green badge 6 | dip 6 | int 2 |
| char_minbari_agent | **one** blue badge 2 | int 2 | dip 1, psi 1 |
| char_narn_aide | **one** green badge 2, others PROVEN-ABSENT | dip 2 | int 2 |
| char_warren_keffer | **one** orange badge 2, others PROVEN-ABSENT | lead 2 | dip 1, int 2 |

Cases where the SoT does **not** agree with the transcription, i.e. the printed green
(Diplomacy-slot) digit is held by the SoT in a different field:

| Card | Printed evidence | SoT | Owner ruling recorded? |
|---|---|---|---|
| char_narn_captain | green (Diplomacy) badge 3; intrigue/leadership/psi PROVEN-ABSENT; cost 4 | dip 0, lead 3 | **Yes** — changelog v1.1: "char_narn_captain: diplomacy 0, leadership 3" |
| char_ngrath | green (Diplomacy) badge 5; others PROVEN-ABSENT; cost 1 | dip 0, int 5 | **Yes** — changelog v1.1: "char_ngrath: diplomacy 0, intrigue 5" |
| char_narn_agent | green (Diplomacy) badge 2; others PROVEN-ABSENT; cost 3 | dip 0, int 2 | **No** — record source is "user-supplied (ccgtrader card text typed by user)" |
| char_jadoc | v1 read the orange chip as *intrigue* 4 (colour inference, self-flagged); the v2 rescan corrected it to **Leadership** 4, blue PROVEN-ABSENT | dip 2, **int 4**, lead 0 | No — SoT `notes` + `OPEN_CONFLICT`, `POSSIBLE_EXTRA_STATS` |

Reading of this table, stated as an observation and not as a decision: the SoT and the advisory
transcriptions agree on 9 of the 12 cards checked; they disagree on 4, and **2 of those 4 carry an
explicit owner ruling that matches the SoT rather than the transcription**. An owner ruling
outranks an advisory scan record, so those two are not defects — they are a recorded
disagreement between the owner and a transcription, which is exactly what the SoT changelog is for.
`char_narn_agent` is the one case with the same shape (printed green digit held in `intrigue`) and
**no** recorded ruling behind it. `char_jadoc` is the one case where the disagreement is *internal
to the record set*: the SoT follows the original (v1) colour inference, and the v2 rescan of the
same scan corrected that inference.

I did **not** decide any of these. Settling them requires reading the cards (a vision-capable pass)
or an owner ruling, and would be an INTERPRETIVE call. **Proposed follow-up row P1 below.**

## 6. Proposed follow-up rows (written here, not created — STEP 0)

The backlog belongs to the planner. These are proposals only; no row was appended.

* **P1 — vision-required audit of the 4 open SoT character-stat cases.** Scope
  `model,resources,docs` (vision-required). Settle `char_narn_agent`, `char_ngrath`,
  `char_narn_captain` and `char_jadoc` against their scans with a vision-capable agent, and either
  confirm the SoT or record an owner decision that overturns it. Acceptance: one
  table naming card, field, printed chip colour+digit, SoT value, verdict; zero SoT edits without an
  owner ruling; gate green.
* **P2 — presence-parity strictness in the Character Stats check.** Scope `tooling`. Make
  `compare_characters()` presence-parity-aware and bidirectional; add an absent-vs-null fixture to
  the probe's red state (see O2).
* **P3 — decide the `char_delenn` cost representation.** Scope `model,resources,docs`. Either add an
  explicit `null` cost to the SoT (and let the deployed projection carry it) or record why a
  missing key is correct, citing `RB:VI/cards-with-no-printed-cost` and the `CardCost.UNDEFINED`
  distinction (see O1). Small, but it is a schema-consistency decision, not an editorial one.

## 7. Predecessor report found in the same directory (observation)

`.agent/REPORTS/2026-11-22-opencode-report-B5-0286.md` (agent id `opencode-tiwa-01`) is an earlier
session's output for this same row. It is left untouched. Two things about it are worth recording:

1. Its front matter does not follow the STEP 9a shape (it uses `task_id:` / `agent_id:` /
   `gate_verdict:` keys instead of `document:` + `provenance:`), so a tool that reads the standard
   shape reads no provenance from it.
2. Its blocking claim no longer holds. It reported the gate red on tooling probe `test-param-guard`
   with "ids out of order: B5-0058 then B5-0052 (table index 49)". Today `lint-ledger.ps1` exits 0
   over 261 rows and `test-param-guard` passes inside the gate (15/15 tooling probes). It also
   reported "No JDK 9+ available on this system", which is not true of this host: the staged
   JDK 25 at `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin` is present and is what the gate ran on.

It did not claim the row (no claim file exists for it in `.agent/CLAIMS/`), so the row stayed OPEN
and claimable, which is what happened.

## 8. Provenance and independence

Authored by `opencode (ERNIE 5.5 Flash Preview)` (family **Baidu/ERNIE**), agent id
`opencode-ernie-5-5-flash-preview-05`, 2026-11-22. **No assessor_llm entry is claimed**: this
revision has not been through a different-model-family review, and under AGENTS.md §1 a nominal
assessor is worse than none. It is therefore an author-written, not-independently-assessed
revision. The readings applied in §1 are MECHANICAL readings of documents that decide them
(`AUTHORITY_INDEX.md` for the field list, the row text for the two files); the observations in §5
are recorded with their evidence and explicitly left unadjudicated, so a later reviewer can
confirm or overturn each one.

No `.md` was created at the repo root. No rulebook byte was touched. Nothing was committed,
stashed or staged.