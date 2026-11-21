---
document:
  title: "B5-0249 - AI never passes in chooseAction below 10 influence while a legal non-PASS action exists; every AI seat auto-buys extra draws with spare applied influence"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free", family: "DeepSeek", agent_id: "opencode-deepseek-v4-flash-free-01"}
  created_date: "2026-11-07"
  last_modified_date: "2026-11-07"
  last_modified_by_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free"}
  assessor_llm: none
  agent_id: "opencode-deepseek-v4-flash-free-01"
  claim: ".agent/CLAIMS/B5-0249-opencode-deepseek-v4-flash-free-01.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free"}, date: "2026-11-07", change: "the never-pass floor and DRAW-phase auto-buy in AIPlayer.java + GameController.java, the offer/execution livelock fix (offer gates on rules.canPlayCard / rules.canSponsorGroup), the new HeadlessAINeverPassProbe and HeadlessAIDrawBuyProbe, the HeadlessDrawCadenceTest rewrite to the new cadence, the DECISIONS entry, and this report", note: "authored by this agent; no different-model-family reviewer ran over this revision in this session, so no assessor entry is claimed (AGENTS.md section 1). Recorded as unassessed. A different-family (non-DeepSeek) assessment of this revision is outstanding and should be obtained before the behaviour is relied on beyond playtest."}
---

# Outcome: DONE

Task B5-0249, scope `ai, engine`. Agent id `opencode-deepseek-v4-flash-free-01`.
`javac -version` recorded at boot: `javac 25.0.4.1` (the staged JDK 25 from
AGENTS.md section 2 placed first on `PATH`; the default `PATH` javac on this
host is 1.8.0_292, which cannot build the project). Claim taken with both
parameters explicit: `-Scope ai,engine -Javac 25.0.4.1`.

## The defect

Playtest: G'Kar at Influence 4 (EASY seat) PASSed **both** round-1 actions
instead of building influence or sponsoring, with a legal non-PASS action
available. Independently, AI seats at 3 influence in the DRAW phase never
bought extra draws with spare applied influence — the buy window in the
rulebook went unused by every difficulty.

`AIPlayer.chooseAction` (`:219-221` region) had no floor: at low influence an
AI seat could pick PASS whenever PASS scored best, and `easyChoose`'s 20% pass
bias (`rng` roll) could reintroduce a pass even when a legal non-PASS action
existed. `GameController.runDrawPhase` only offered the free card; the
rulebook's "buy extra @3 influence each" window (step 4) was never exercised by
the AI.

## The fix (ai + engine)

`b5ccg/src/b5ccg/ai/AIPlayer.java`:

- a floor in `chooseAction` (after the promotion/build prunes, before the
  difficulty switch): when `influence < 10` **and** a legal non-PASS action
  exists, PASS is stripped from the legal list, so `chooseAction` cannot return
  PASS. `buildLegalActions` still offers PASS (the B5-0248 probe contract and
  the difficulty contract hold);
- `easyChoose`'s 20% pass bias is gated on PASS still being in the offered
  list, so the bias cannot reintroduce a pass the floor forbids;
- `mediumChoose` keeps a sentinel so the removal is compile-safe;
- `chooseDeclaration` is deliberately **not** floored: decline-to-declare PASS
  in the declaration step remains a legal answer (declaration and action are
  separate behaviour axes, recorded in DECISIONS).

`b5ccg/src/b5ccg/engine/GameController.java`:

- `runDrawPhase` now auto-buys extra draws for all non-human active players
  after the human window, before `checkVictory`: loop players calling
  `rules.autoBuyCards` + `notifyUI` while spare applied influence allows
  (3 per card, pool decremented), at every difficulty including EASY.

## The livelock the floor exposed (fixed by offer/execution gate agreement)

With the never-pass floor in place, an unaffordable generic PLAY_CARD offer
became unsound: the floor forbids PASS, the AI picks the offered play, and the
play no-ops at execution forever — `HeadlessSmokeTest` measured it (Delta/NARN,
influence 4, offered Narn Homeworld it could not pay for, round 1 never
completed). The offer builder now gates:

- the generic PLAY_CARD else-branch on `rules.canPlayCard` (the
  affordability/loyalty gate the human dispatcher and probes consult), and
- the Group branch on `rules.canSponsorGroup` (the B5-1999 race restriction).

Offered actions therefore always execute; the offer set and the execution
refusal gates agree (`applyGenericCardPlay` `:1338-1372` refusal paths intact).

## The new probes

`b5ccg/src/b5ccg/ai/HeadlessAINeverPassProbe.java` (new, registered in
`b5ccg/compile.sh` GATE_CLASSES at `:183`): **16 checks**, NP-S1..NP-S4 —

- fixtures influence 4, no IC characters, a hand ConflictCard vs a stronger
  rival, null phase (INITIATE_CONFLICT offered; MEDIUM/HARD score -5 vs PASS 0,
  EASY rolls the 20% bias);
- the four scenarios assert: PASS is absent from the legal list at influence 4
  when a non-PASS action exists (build list, per difficulty), `chooseAction`
  never returns PASS (MEDIUM/HARD deterministically, EASY over samples), PASS
  returns to the legal list at influence ≥ 10, and PASS stays legal in
  `chooseDeclaration` (the not-floored axis).

`b5ccg/src/b5ccg/ai/HeadlessAIDrawBuyProbe.java` (new, registered in
`b5ccg/compile.sh` GATE_CLASSES at `:184`): **10 checks** — in a driven DRAW
phase, every AI seat (EASY, MEDIUM, HARD) buys extra draws with spare applied
influence (pool ≥ 3, 3 per card), spending until the pool is below the buy
threshold, without touching the human seat's draws, and the draw count matches
the rules engine's expectation.

## HeadlessDrawCadenceTest rewrite (discriminating, per B5-0248 precedent)

The conformance draw-cadence checks pinned the **old** cadence (one free card,
no buys), so the first green run failed them — a direct contract collision, not
collateral damage. `HeadlessDrawCadenceTest` was **rewritten** as a
discriminating probe pinning the new cadence:

- T1: one driven phase, pool 4 → 1 free card + 1 auto-buy = **+2**, pool 1;
- T2: 8 driven phases, 3 per buy, never restored between phases = **+9**
  (3 buys over the run, pool 3 → 0).

It fails on the old code (which buys nothing) and passes on the new, so the
red-then-green evidence stays honest.

## Red-then-green (B5-0017: compare by failing-name set, never by count)

**Red** (`b5ccg/out_gate_1541/` per-class logs, gate exit 1): 46 of 48 gate
classes passed; the failing-name set is exactly
`{HeadlessDrawCadenceTest, HeadlessSmokeTest}`. DrawCadence failed because it
pinned the old one-card cadence (rewritten as above); Smoke failed because of
the offer/execution livelock (fixed by the offer gates above). No other class
failed — no collateral damage. The new probes' red state was verified
in-session before the fix (the failing checks are documented in each probe's
javadoc); no persisted log exists for that pre-fix run.

**Green** (`b5ccg/out_gate_447/` per-class logs): `GATE_EXIT=0`. **48 of 48**
gate classes PASS, including `HeadlessAINeverPassProbe` (16/16 checks) and
`HeadlessAIDrawBuyProbe` (10/10 checks); 13 of 13 tooling probes PASS; the
Data-Authority Gate PASSED with the B5-0235 designation self-test in its
proven red state (4 rejected, 2 accepted). The failing-name set went from
`{HeadlessDrawCadenceTest, HeadlessSmokeTest}` to `{}`.

The `UNKNOWN FIELD: title/type on card de_char_john_sheridan` stderr noise from
`DeckLoader.java` is pre-existing and unchanged across the runs (this task does
not touch DeckLoader).

## Files touched

| File | Change |
| --- | --- |
| `b5ccg/src/b5ccg/ai/AIPlayer.java` | never-pass floor in `chooseAction` (`:219-221` region: `influence < 10 && hasNonPass` → strip PASS); `easyChoose` pass bias gated on PASS presence; `mediumChoose` sentinel; offer gates: generic else → `rules.canPlayCard`, Group branch → `rules.canSponsorGroup` |
| `b5ccg/src/b5ccg/engine/GameController.java` | `runDrawPhase` AI auto-buy loop (`:1545-1551`) for all non-human active players, before `checkVictory` |
| `b5ccg/src/b5ccg/ai/HeadlessAINeverPassProbe.java` | new gate probe, 16 checks NP-S1..NP-S4 |
| `b5ccg/src/b5ccg/ai/HeadlessAIDrawBuyProbe.java` | new gate probe, 10 checks |
| `b5ccg/src/b5ccg/engine/HeadlessDrawCadenceTest.java` | rewritten as a discriminating probe pinning the new cadence (T1 +2 / pool 1; T2 +9 over 8 phases) |
| `b5ccg/compile.sh` | `HeadlessAINeverPassProbe` (`:183`) and `HeadlessAIDrawBuyProbe` (`:184`) registered in GATE_CLASSES |
| `.agent/TASK_LEDGER.md` | row B5-0249 OPEN → DONE (`flip-ledger.ps1`) |
| `.agent/CLAIMS/B5-0249.json` → `B5-0249-opencode-deepseek-v4-flash-free-01.RELEASED.json` | released |
| `.agent/HEARTBEATS/opencode-deepseek-v4-flash-free-01.json` | refreshed |
| `docs/DECISIONS.md` | new interpretation entry (B5-0249) |

The rulebook body was **not** touched (AGENTS.md section 2 pin). `RulesEngine`
is read by the fix (gates/auto-buy) but not changed by this task; the
`UNKNOWN FIELD` DeckLoader noise is untouched.

## Verification

Required fast checks, all exit 0:

| Check | Result |
| --- | --- |
| `RUN_TESTS=1 sh compile.sh` | exit 0; 48/48 gate classes, 13/13 tooling probes, Data-Authority Gate PASS (evidence: `b5ccg/out_gate_447/` per-class logs; `HeadlessAINeverPassProbe.log` PASS 16 checks, `HeadlessAIDrawBuyProbe.log` PASS 10 checks, `HeadlessDrawCadenceTest.log` and `HeadlessSmokeTest.log` PASS) |
| Red state | exit 1; failing-name set = `{HeadlessDrawCadenceTest, HeadlessSmokeTest}` only (evidence: `b5ccg/out_gate_1541/`) — the two checks pinning old behaviour / the livelock, both fixed |
| `check-citations.ps1` | every cited RB: ID resolves in `docs/RULE_INDEX.md` (`RB:III/action-round`, `RB:III/draw-round`, `RB:III/conflict-round`); `new-decisions-entry.ps1` verified the append (0 unresolved, baseline 0) |
| `test-report-required.ps1` | R1 same-day report present; R2 same-day RESCUE backup present; R4 no OPEN row on a released claim |
| `lint-ledger.ps1` | LEDGER LINT PASS |

## Independence note

This task was authored by the DeepSeek family and is recorded as
`unassessed_revision` (no `assessor_llm` claimed). Per AGENTS.md section 1,
reviewer independence is by model family: a different-family (non-DeepSeek)
assessor should review the AIPlayer/GameController changes, the probe
contracts, and the DECISIONS entry before this behaviour is relied on beyond
playtest. The playtest gap that produced this task (G'Kar EASY passing both
round-1 actions at influence 4) is pinned by `HeadlessAINeverPassProbe`.
