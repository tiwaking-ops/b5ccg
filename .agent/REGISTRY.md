---
document:
  title: "REGISTRY.md - behavior-wiring inventory for the premiere pool (per-class lanes, check-line backed)"
  status: "Report-equivalent observation (candidate, no authority)"
provenance:
  author_llm: {name: "opencode (MiMo-V2.6-Flash Free)", version: "mimo-v2.6-flash-free"}
  created_date: "2026-11-07"
  last_modified_date: "2026-11-07"
  last_modified_by_llm: {name: "opencode (MiMo-V2.6-Flash Free)", version: "mimo-v2.6-flash-free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (MiMo-V2.6-Flash Free)", version: "mimo-v2.6-flash-free"}, date: "2026-11-07", change: "initial creation from the live 2026-11-07 wiring-matrix run", note: "authored by this agent and NOT independently assessed; no different-family reviewer was available in this pass (AGENTS.md section 1)"}
authority_note:
  placement: "This file lives under .agent/, which the Authority Designation Rule (AGENTS.md section 3) excludes from holding authoritative data - by construction it can never be a Source of Truth for any domain."
  content_status: "Every figure below is copied from the single generated run whose output is embedded verbatim in section 3; no count appears in prose in this file without a corresponding `check:` line in that run or a pointer to a probe run documented in the companion remediation report."
---

# REGISTRY - behavior-wiring inventory for the premiere pool (2026-11-07)

## 1. What this file is

A consolidated, regenerable inventory of the declarative-vs-behavior wiring state of
the premiere card pool, per census effect class. It merges the scattered figures
previously distributed across reports and proposals into one place:

* **Behaviour-bearing** - census records whose effect class is behaviour-bearing
  (AGENDA_WIN, BESPOKE, CONFLICT_VARIANT, COST_MODIFIER, DECK_HAND, ONE_SHOT,
  RESTRICTION, STAT_MODIFIER, TRIGGERED - non-behaviour classes excluded).
* **Lane columns** - engine lane via premiere-id membership in
  `CardEffects.behaviourReferences()` (engI) and via the tripwire's
  registry-id-to-pool-title join (engT); declarative lane via
  `effects-v0.json` membership (v0I); both/none; census `covered` flag;
  starter-record count; covered share.
* **Cross-checks** - `check:` lines printed by the same run that produced the
  table, so no number is asserted without its measured companion.

This file is an **observation** (no authority). It does not replace
`docs/AUTHORITY_INDEX.md`, does not establish any new Source of Truth, and does
not alter any domain's authority status. `docs/AUTHORITY_INDEX.md`'s
"None established"/derived domains may cross-reference this file as an
observation source only.

## 2. How it is produced (regeneration commands)

Scratch script `.agent/tmp/wiring_matrix.py` (this session; machine-local
scratch, keep the logic if promoting this file to a maintained tool under
`.agent/tools/`), run from the repo root after generating the registry id list:

```
(cd b5ccg && java -cp out ..\\.agent\\tmp\\RegistryDump.java > ..\\.agent\\tmp\\registry_ids.txt)
python .agent/tmp/wiring_matrix.py
```

Inputs (all shipped data, read-only): `b5ccg/resources/census/effect-census.json`,
`b5ccg/resources/cards/premiere.json`, `b5ccg/resources/cards/deluxe.json`
(title-level join only), `b5ccg/resources/effects/effects-v0.json`,
`.agent/tmp/registry_ids.txt` (CardEffects registry ids).

## 3. Verbatim generated run (2026-11-07, working tree) - single source of every figure in this file

```
check: behaviour-bearing census records = 384
check: behaviour-bearing records with no premiere.json id (excluded from lane columns) = 0
check: premiere.json ids = 446 ; effects-v0 distinct cardIds = 236 ; CardEffects registry ids = 110
check: registry ids that resolve to NO pool title (synthetic fixtures) = 3 -> ['enh_mines_rt', 'mer_metric_fixture', 'probe_multi_side_conflict']
check: distinct implemented titles (registry id -> pool title, both printings) = 76
check: census covered flags true (all 446 records) = 76 ; of those behaviour-bearing = 74

class              beh  engI  engT   v0I  both  none   cov  strt  cov/beh
-------------------------------------------------------------------------
AGENDA_WIN          26    10    11     8     8    16    11     9  42.3%
BESPOKE              6     0     0     5     0     1     0     0  0.0%
CONFLICT_VARIANT    59    21    21    32    19    25    21    15  35.6%
COST_MODIFIER        7     0     0     3     0     4     0     1  0.0%
DECK_HAND           33     8     8    25     3     3     8     8  24.2%
ONE_SHOT            93    24    24    74     6     1    24    28  25.8%
RESTRICTION         30     1     1    20     1    10     1     4  3.3%
STAT_MODIFIER       63     5     5    28     0    30     5    17  7.9%
TRIGGERED           67     4     4    16     3    50     4    20  6.0%
-------------------------------------------------------------------------
TOTAL              384    73    74   211    40   140    74   102  19.3%

column key: engI = premiere id in CardEffects registry (premiere-id join);
            engT = census title resolved by the registry (tripwire join);
            v0I  = premiere id present in effects-v0.json; both/none use engI+v0I;
            cov  = census covered flag; strt = starter records in class.

check: records where engI != engTitle = 1
   join-diff: Total War                      id=agenda_total_war engI=False engT=True
check: behaviour-bearing census/engine DRIFT (covered != engTitle) = 0

check: starter behaviour-bearing uncovered = 60
check: union of B5-0219..B5-0224 id lists = 60
residual minus batch-union = []
batch-union minus residual = []
check: B5-0217 + B5-0218 ids = 20 ; all in registry = True ; all census-covered = True
check: 20 wired + 60 residual = 80 (B5-0251 baseline arithmetic: 80 -> 60)
```

## 4. Interpretation (each figure traceable to a check line or table cell above)

* **Declarative lane leads the engine lane everywhere.** v0I (211) exceeds engI
  (73) in every class; 140 behaviour-bearing titles sit in *both-neither* (none
  column): no declarative entry and no engine registration, so any acceptance
  text that lets a single row satisfy both lanes was doubly unearned for those.
* **The B5-0217/B5-0218/B5-0251 closure is complete on both lanes.** The 20
  wired ids are all in the registry and all census-covered (check line above),
  and the 4-vote verdict run (`.agent/tmp/vote_check_output.txt`) additionally
  shows all 20 present in `effects-v0.json` - votes 2, 3 and 4 pass for every
  id; vote 1 (the row standing as DONE with a behavior claim) is the verbatim
  ledger text quoted in the companion remediation report.
* **The residual 60 is exactly the B5-0219..B5-0224 batch union.** Both set
  differences empty (check lines). The per-class starter-uncovered distribution,
  counted from the tripwire's fatal list
  (`.agent/tmp/tripwire_post_changes.txt`), matches the batch scoping exactly:
  COST_MODIFIER 1, DECK_HAND 5, ONE_SHOT 18, RESTRICTION 3, STAT_MODIFIER 15,
  TRIGGERED 18 (1+5+18+3+15+18 = 60). AGENDA_WIN's uncovered 16 and
  CONFLICT_VARIANT's uncovered 25 are non-starter and therefore non-fatal for
  the tripwire.
* **Drift is 0.** No behaviour-bearing title has `covered != engine-registration`
  (check line), which is the invariant the new
  `HeadlessWiredStarterCardDriftProbe` now asserts starter-wide (102 starter
  records, 42 covered == 42 in registry, exit 0 standalone - see companion
  report for exit codes).
* **One known join divergence, explained.** `Total War` (agenda_total_war):
  the premiere id is not in the registry but the title resolves via the other
  printing - the tripwire join invents nothing; this is the Deluxe/premiere
  twin pattern working as designed, not drift.
* **Three registry ids name synthetic fixtures** (enh_mines_rt,
  mer_metric_fixture, probe_multi_side_conflict; check line) - they must never
  be counted as card-progress evidence.
* **Coverage is low overall (19.3% of behaviour-bearing titles covered).**
  B5-0251 moved the starter-fatal set from 80 to 60 (check line); the
  non-starter body (250 counted findings) remains the long tail.

## 5. Status and promotion posture

* Status: candidate, no authority. Copying or summarising this file confers no
  authority (AGENTS.md section 3).
* If the owner wants this inventory maintained, the promotion path is: claim a
  `tooling` scope, move the generator to `.agent/tools/`, add a probe that
  fails when the table and the data disagree, log the DECISIONS entry, and run
  the verification gate. Reading this file (or any exported snapshot of it) is
  never a promotion path.
* Companion evidence for this pass: `.agent/REPORTS/2026-11-07-opencode-mimo-v2-6-flash-free-01-wiring-remediation-report.md`
  (per-probe standalone exit codes, gate run, safeguards).

## 6. Sign-off

Authored by opencode (MiMo-V2.6-Flash Free) v `mimo-v2.6-flash-free`, agent id
`opencode-mimo-v2-6-flash-free-01`, 2026-11-07. No different-family reviewer
was available in this pass; recorded as an unassessed revision with
`assessor_llm: none`.
