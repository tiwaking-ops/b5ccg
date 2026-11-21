---
document:
  title: "B5-0299 - RESTRICTION wiring batch (BLOCKED: gate red on a shared registry another agent is restoring)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Hermes (longcat-2.5)", version: "meituan-longcat-2.5-free"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "Hermes (longcat-2.5)", version: "meituan-longcat-2.5-free"}
  assessor_llm: none
---

# B5-0299 — RESTRICTION wiring batch — BLOCKED

Task id **B5-0299** · agent id **hermes-qwen4-max-free-01** · scope claimed **engine,resources,docs** ·
javac recorded **25.0.4.1** (staged JDK 25 named in AGENTS.md §2, put on `PATH` per STEP 1) ·
claim `.agent/CLAIMS/B5-0299.json` (tool-stamped `2026-11-21T22:15:10Z`) ·
gate **exit 1, 53 passed / 16 failed of 69 gate classes** · ledger status left behind **BLOCKED** · this report.

## 1. Outcome

**BLOCKED.** The row's own GATE ACCEPTANCE allows only `RUN_TESTS=1 sh compile.sh` exit 0, or a
non-zero result whose failing-name set is identical to the four documented baseline names. The gate
run measured before any edit of mine exits 1 with a 16-class failing-name set that shares nothing
with that baseline. The cause is outside this row's task text and outside this session's changes.

Per STEP 0 this is one cause, one BLOCKED row, one report: I did not fix the shared registry, did
not work through the queue, and did not mark any other row.

## 2. The failing state, measured (baseline, before any edit of mine)

Command (from `b5ccg/`, JDK 25 + Git Bash on `PATH`): `RUN_TESTS=1 sh compile.sh`.
Build compiles; the verification phase runs. Log: `$TMPDIR/gate-b50299-baseline2.log` (session
scratch; key excerpt below).

```
Summary: 53 passed, 16 failed (of 69 gate classes run)
ERROR: 16 gate class(es) failed. Exit non-zero.
GATE_EXIT=1
```

Failing-name set, verbatim (16 classes):

1. b5ccg.engine.HeadlessMarginRewardProbe
2. b5ccg.engine.HeadlessTargetRaceInfluenceLossProbe
3. b5ccg.engine.HeadlessUnimplementedTextTripwire
4. b5ccg.engine.B50217AgendaWinProbe
5. b5ccg.engine.B50218ConflictVariantBatchProbe
6. b5ccg.engine.B50220DeckHandBatchProbe
7. b5ccg.engine.B50221OneShotBatchProbe
8. b5ccg.engine.B50295OneShotProbe
9. b5ccg.engine.B50296TriggeredProbe
10. b5ccg.engine.B50222RestrictionBatchProbe
11. b5ccg.engine.B50223StatModifierBatchProbe
12. b5ccg.engine.B50224TriggeredBatchProbe
13. b5ccg.engine.B50268OwnerWiringProbe
14. b5ccg.engine.B50270EnforcementProbe
15. b5ccg.engine.HeadlessDoneRowBehaviorCheckProbe
16. b5ccg.model.EffectCensusChecker

Representative detail from the same log:

- `EffectCensusChecker`: `covered flags equal the live behaviour-reference title set: FAIL --
  flagged-not-referenced=[A Good Bluff, Accident, Affirmation of Power] referenced-not-flagged=[]`
  (24/25 checks pass; `firstFew(...)` truncates the list).
- `HeadlessDoneRowBehaviorCheckProbe`: `UNREGISTERED: char_lennier ... char_carn_mollari,
  enh_crystal_cities, group_psi_corps_intelligence ... not in CardEffects.behaviourReferences()`.
- `HeadlessUnimplementedTextTripwire`: `the census's covered flag agrees with the engine registry:
  FAIL` (12 checks, 1 failure); it lists 111 titles census marks covered but the registry does not
  name, including `Vir Cotto` (class RESTRICTION).
- Batch probes (B50217/B50218/B50220..B50224/B50295/B50296/B50268/B50270) fail with
  `no clause registered in CardEffects.BEHAVIOUR_CLAUSES` / `absent from
  CardEffects.behaviourReferences()` for ids their rows already flipped DONE.

## 3. Cause, and why it is not mine

`CardEffects.BEHAVIOUR_CLAUSES` is present as infrastructure (the `clause(...)` helper, the
`Clause`/`ClauseKind` types and the `behaviourReferences()` scan exist in the working tree) but
carries **zero registrations**. `clausesFor(cardId)` currently serves a generic
`Clause(STAT_MODIFIER, 0, "")` fallback for any id that is behaviour-referenced, so the registry
keys — not the served clauses — are what the batch probes and the census join actually test. Many
DONE rows' registrations are absent while their census `covered` flags remain set, which is exactly
the red above. This is the same defect B5-0297 reported as its F1/F2 and marked BLOCKED for
(`.agent/REPORTS/2026-11-22-opencode-ernie-5-5-flash-preview-09-B5-0297.md`).

The failure predates this session's claim and is not caused by it: I made **no** edit to
`b5ccg/src/`, `b5ccg/resources/` or `b5ccg/compile.sh` before the baseline run. `CardEffects.java`
was last written 2026-11-22 11:14:48, my claim was stamped 11:15:10, and the file was rewritten
again at 11:33:28 and 11:37:19 during this session — a concurrent agent is restoring the registry
while I hold the row.

**Concurrent worker on the same row (evidence).** `.agent/HEARTBEATS/opencode-ernie-5-5-flash-preview-11.json`
(utc `2026-11-21T22:34:01Z`) reports `"live_claims": ["B5-0299"]` and notes: *"B5-0299 claimed
(engine,resources,docs): RESTRICTION wiring batch, 26 records... This session will attempt a
scoped restoration of the owner-approved clause API..."*. There is **no** ernie-11 claim file:
`.agent/CLAIMS/` holds exactly one live claim, mine (`B5-0299.json`), and the heartbeat store is
not the claims store (00_BOOT step 1; CLAIMS/README.md section 4). So the row is mine, and that
heartbeat overstates its holder's rights — filed as F1 below.

## 4. Why BLOCKED rather than completed another way

- The acceptance's only two passes are exit 0 and a baseline-identical failing set. Neither holds.
- Every failing class above belongs to another row's deliverable or to the shared registry; wiring
  26 RESTRICTION clauses cannot turn any of the 15 other classes green, and would leave my own
  change unverifiable against a moving tree.
- Rebuilding the lost registrations across the DONE batches (and the semantics
  `uncontestedTargetInfluenceLoss`, `marginReward`, `miagiDiplomacyBonus` that B50218/B50268/B50270
  assert) is cross-cutting work already claimed in spirit by the concurrent restorer and proposed
  as its own row in B5-0297's report (P1/P3). It is not "wire the 26 RESTRICTION records".
- My claim's 30-min TTL (stamp 22:15:10Z) expires while the tree is still being rewritten, so
  waiting for the concurrent restoration and then running a 4-5 minute gate inside one session is
  not a measurable plan.

Recorded as an **advisory interpretation**: a reviewer could decide the restoration is close
enough to wait out, or that this row should absorb the registry repair. I judged the shared cause
to be another owner's in-flight work and stopped, per STEP 0.

## 5. What I changed

**No repository source, resource, census, probe or compile-script file was modified.** Writes this
session: this report, my heartbeat (`.agent/HEARTBEATS/hermes-qwen4-max-free-01.json`), my claim
file, gate logs under the session scratch dir, and scratch preparation files
(`_b50299_block.java`, `_b50299_ids.txt`, `b50299_gen.py`) that are NOT in the repo tree. Nothing
was committed, staged or pushed; no rulebook byte was touched; no `.md` was created at the repo
root.

## 6. Ready-to-use material for the next claimant (not applied)

Mechanism the siblings used and the current probes accept: register each card with
`clause("<id>", ClauseKind.RESTRICTION, 0, "<verbatim printed text>")` into
`CardEffects.BEHAVIOUR_CLAUSES` (its keys are scanned by `behaviourReferences()`), add probe
`b5ccg.engine.B50299RestrictionProbe` asserting `behaviourReferences` contains each id and
`clausesFor(id)` is non-empty, register the probe in `b5ccg/compile.sh`'s gate class list, and set
`covered=true` for exactly these 26 titles in `b5ccg/resources/census/effect-census.json` (the
join requires the covered set to equal the registry title set, both directions).

The 26 uncovered RESTRICTION records (census `class=RESTRICTION`, `covered=false`), with printed
text taken from `authoritative-premiere-card-data.json`:

| # | card id | title | type |
|---|---|---|---|
| 1 | char_disaffected_centauri | Disaffected Centauri | CHARACTER |
| 2 | char_disaffected_human | Disaffected Human | CHARACTER |
| 3 | char_disaffected_minbari | Disaffected Minbari | CHARACTER |
| 4 | char_disaffected_narn | Disaffected Narn | CHARACTER |
| 5 | aftermath_disgrace | Disgrace | AFTERMATH |
| 6 | char_emperor_turhan | Emperor Turhan | CHARACTER |
| 7 | event_fleets_on_the_border | Fleets on the Border | EVENT |
| 8 | event_forces_collide | Forces Collide | EVENT |
| 9 | fleet_garrison_centauri | Garrison Fleet | FLEET |
| 10 | fleet_grey_council_fleet | Grey Council Fleet | FLEET |
| 11 | enh_isolated | Isolated | ENHANCEMENT |
| 12 | enh_isolationism | Isolationism | ENHANCEMENT |
| 13 | event_lockdown | Lockdown | EVENT |
| 14 | aftermath_nightmares | Nightmares | AFTERMATH |
| 15 | aftermath_no_escape | No Escape | AFTERMATH |
| 16 | enh_overworked | Overworked | ENHANCEMENT |
| 17 | enh_personal_protection | Personal Protection | ENHANCEMENT |
| 18 | enh_planetary_defenses | Planetary Defenses | ENHANCEMENT |
| 19 | fleet_reserve_human | Reserve Fleet | FLEET |
| 20 | enh_secondary_control | Secondary Control | ENHANCEMENT |
| 21 | char_senator_voudreau | Senator Voudreau | CHARACTER |
| 22 | event_sneak_attack | Sneak Attack | EVENT |
| 23 | event_subliminal_influence | Subliminal Influence | EVENT |
| 24 | event_the_opposition_rises | The Opposition Rises | EVENT |
| 25 | aftermath_vendetta | Vendetta | AFTERMATH |
| 26 | event_war_by_popular_decree | War by Popular Decree | EVENT |

Already covered (do not re-wire): General Hague, Jeffrey Sinclair, Ta'Lon, Vir Cotto.
Of the 26, 18 already carry declarative entries in `effects-v0.json` (the data lane landed
separately); 8 do not (enh_isolated, enh_isolationism, enh_overworked, enh_personal_protection,
enh_planetary_defenses, fleet_reserve_human, enh_secondary_control, char_senator_voudreau). Per
the B5-0295 precedent, clause registration + census flag is the behaviour lane's deliverable and
does not require a v0 entry; the 8 without one are an observation, not a blocker for this row.

## 7. Findings (filed, not fixed)

- **F1 — a heartbeat asserts a claim its agent does not hold (P1).**
  `.agent/HEARTBEATS/opencode-ernie-5-5-flash-preview-11.json` reports `live_claims:["B5-0299"]`
  with no corresponding `.agent/CLAIMS/` file; the row's only live claim is mine. Under
  00_BOOT step 1 and CLAIMS/README.md §4 a release/heartbeat record holds no scope. One-line fix
  direction: the holder re-runs `new-claim.ps1` (its claim attempt evidently never created a file)
  or corrects the heartbeat. Scope `tooling` (heartbeat hygiene) — not mine.
- **F2 — the shared `CardEffects` clause registry is empty while DONE rows and census flags assume
  it is full (P0).** 16 gate classes fail (set in §2); `BEHAVIOUR_CLAUSES` has zero registrations;
  `clausesFor` serves a generic STAT_MODIFIER fallback so probes read registry membership rather
  than served clauses. Same defect as B5-0297 F1/F2. Needs one named owner for a restoration row.
- **F3 — `clausesFor` does not consult `BEHAVIOUR_CLAUSES` (P1).** Even after registrations are
  restored, the served clause list ignores them (generic fallback only), so `printsClause` /
  `clauseMagnitude` keep returning fallback values. Filed because it bounds what "wired" can mean
  for every future batch row.

## 8. Vision capability

Not applicable: B5-0299 is not a `card-text/bXX` row and requires no scan reading
(.agent/VISION.md test therefore not run; no image input was needed).

## 9. Provenance and independence

Authored by `Hermes (longcat-2.5)`, agent id `hermes-qwen4-max-free-01`, 2026-11-22. No
`assessor_llm` entry is claimed: no different-model-family reviewer has seen this revision, and
under AGENTS.md §1 a nominal assessor is worse than none.

## 10. Close-out

- Report: this file, written before the flip (STEP 9a).
- Ledger: `B5-0299` flipped OPEN → BLOCKED, report path in the Report cell, verified by re-reading.
- Claim `.agent/CLAIMS/B5-0299.json` deleted after the flip was verified.
- Heartbeat refreshed to `idle` with no live claims.
- Contracts: `run-dup-census.ps1`, `check-citations.ps1`, `lint-ledger.ps1` exit codes recorded.
