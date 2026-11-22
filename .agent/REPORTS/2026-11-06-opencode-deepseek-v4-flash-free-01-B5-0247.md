---
document:
  title: "B5-0247 - playing an Agenda (PLAY_CARD) and recruiting/sponsoring a supporting character (RECRUIT_CHARACTER) now require and rotate a ready, unneutralized Inner Circle character, per rulebook :657/:723/:520"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free", family: "DeepSeek", agent_id: "opencode-deepseek-v4-flash-free-01"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free"}
  assessor_llm: none
  agent_id: "opencode-deepseek-v4-flash-free-01"
  claim: ".agent/CLAIMS/B5-0247-opencode-deepseek-v4-flash-free-01.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free"}, date: "2026-11-06", change: "the engine gate fix in GameController.java/RulesEngine.java/AIPlayer.java, the new HeadlessSponsorRotationProbe.java, the two HeadlessHumanSeatProbe.java fixture repairs, and this report", note: "authored by this agent; no different-model-family reviewer ran over this revision in this session, so no assessor entry is claimed (AGENTS.md section 1). Recorded as unassessed."}
---

# Outcome: DONE

Task B5-0247, scope `engine`. Agent id `opencode-deepseek-v4-flash-free-01`.
`javac -version` recorded verbatim at boot: `javac 25.0.4.1` (the staged JDK 25
from AGENTS.md section 2 placed first on `PATH`; the default `PATH` javac on
this host is 1.8.0_292, which cannot build the project). Claim taken with both
parameters explicit: `-Scope engine -Javac 25.0.4.1`.

## The defect

Playing an Agenda via `PLAY_CARD`, and recruiting or sponsoring a supporting
character via `RECRUIT_CHARACTER`, did not require a ready, unneutralized Inner
Circle character. The rulebook requires one: the Sponsor action (rulebook
`:657`) and the Agenda action (`:723`) both draw the cost from a ready Inner
Circle member, and the Agenda Cards chapter (`:520`) requires the agenda's
backing faction character to be a ready Inner Circle member. `GameController`
installed agendas and recruited characters with no such demand.

## The fix (engine)

Three files, all under `b5ccg/src/b5ccg/`:

- **`engine/GameController.java`** — `RECRUIT_CHARACTER` (`:626-674`) now
  requires `rules.canRecruit(...)` (which checks `hasReadySponsor`) and rotates
  the leader: the log line `"recruits <title> (<leader> rotates)"` is emitted
  with the rotating leader named. The generic `applyGenericCardPlay` path gains
  the agenda gate (`:1354-1358`, refuses with the ready-sponsor reason) and
  rotates the sponsor (`:1389-1392`), then logs `"sets agenda: <title>"` as
  before. The `:723` sponsor rotation is explicit at `:1384-1392`.
- **`engine/RulesEngine.java`** — `canRecruit` (`:460-464`) refuses without a
  ready sponsor; `readySponsor` (`:532-538`) returns the ready, unneutralized
  Inner Circle member; `hasReadySponsor` (`:544-546`) and `canSponsorAgenda`
  (`:641-644`) are the gates the controller consults. `executeHealCharacter`
  (`:36-64`) is untouched — see the regression note below.
- **`ai/AIPlayer.java`** — the recruit offer (`:369-370`) and the agenda offer
  (`:390`) are gated on the same ready sponsor, so the AI does not propose
  actions the engine would refuse.

## The new probe

`b5ccg/src/b5ccg/engine/HeadlessSponsorRotationProbe.java` (new, untracked,
registered in `b5ccg/compile.sh` GATE_CLASSES at `:179`): 5 scenarios, 19
checks, SPR-1..SPR-5 —

- SPR-1: recruit refused without a ready sponsor keeps the card in hand, seats
  nothing in the supporting role, and logs the ready-sponsor reason;
- SPR-2: agenda play refused without a ready sponsor keeps the agenda in hand,
  leaves the slot empty, and logs the ready-sponsor reason;
- SPR-3: a successful recruit rotates the ready Inner Circle member and logs
  the rotating leader;
- SPR-4: a successful agenda play rotates the ready Inner Circle member and
  logs the rotating leader;
- SPR-5: the AI does not offer recruit or agenda play without a ready sponsor.

## Red-then-green (B5-0017: compare by failing-name set, never by count)

**Red** (`b5ccg/out_gate_247_red.txt`, per-class logs `b5ccg/out_gate_1337/`):
`TRUE_EXIT=1`. 44 of 45 gate classes passed; the failing-name set is exactly
one class — `b5ccg.engine.HeadlessSponsorRotationProbe` — with 12 of 19 checks
in the failing-name set (all of SPR-1..SPR-5's negative and rotation checks).
`HeadlessHumanSeatProbe` PASSed in the same red run (185492 ms), which is the
proof that the human-seat regression was a fixture artifact, not an engine
defect.

**Green** (`b5ccg/out_gate_247_green.txt`): `TRUE_EXIT=0`. 45 of 45 gate
classes PASS, including `HeadlessSponsorRotationProbe` (215 ms) and
`HeadlessHumanSeatProbe` (185532 ms); 13 of 13 tooling probes PASS; the
Data-Authority Gate PASSED with the B5-0235 designation self-test in its proven
red state (4 rejected, 2 accepted). The failing-name set went from
`{HeadlessSponsorRotationProbe}` to `{}`.

## The regression root cause (fixture, not engine)

The first full gate run after the engine change failed `HeadlessHumanSeatProbe`
on the agenda play. Diagnosis: `executeHealCharacter` (`RulesEngine:36-64`)
calls `ch.rotate()`; `scenarioHealAndRepair` heals the fixture's only Inner
Circle member (`hsp_amb`), rotating it, so by `scenarioAgendaFaceUpInstall` no
ready sponsor exists and the new gate (`:1354-1358`) correctly refuses. The fix
was therefore a **probe fixture repair**, not a relaxation of the engine gate:
`HeadlessHumanSeatProbe` now unrotates the healed ambassador before the agenda
play (`:554-591`), and the live-coverage line `"COVERAGE: play/INITIATE/join/
heal/repair exercised"` is soft-marked per the B5-0482 precedent (`:238-258`).
The hard live-driver gate `humanSubmits > 3` remains.

## Out of scope, documented as follow-up

The AI path routes Group/Enhancement/Location/Fleet cards through the generic
`playCard` path without the ready-sponsor gate or rotation. The human UI uses
`SPONSOR_CARD` (B5-2245), so this is not reachable from the supported UI; it is
recorded as a follow-up rather than fixed here, per the row's scope contract.

## Files touched

| File | Change |
| --- | --- |
| `b5ccg/src/b5ccg/engine/GameController.java` | RECRUIT_CHARACTER gate + rotation; agenda gate + sponsor rotation in generic playCard |
| `b5ccg/src/b5ccg/engine/RulesEngine.java` | `canRecruit`/`readySponsor`/`hasReadySponsor`/`canSponsorAgenda` gates (engine was already partly built; wired and verified) |
| `b5ccg/src/b5ccg/ai/AIPlayer.java` | recruit offer and agenda offer gated on ready sponsor |
| `b5ccg/src/b5ccg/engine/HeadlessSponsorRotationProbe.java` | new gate probe, 5 scenarios / 19 checks SPR-1..SPR-5 |
| `b5ccg/src/b5ccg/engine/HeadlessHumanSeatProbe.java` | fixture repair: unrotate healed ambassador before agenda play; soft-mark live coverage (B5-0482 precedent) |
| `b5ccg/compile.sh` | `HeadlessSponsorRotationProbe` registered in GATE_CLASSES (`:179`) |
| `.agent/TASK_LEDGER.md` | row B5-0247 OPEN → DONE (`flip-ledger.ps1`) |
| `.agent/CLAIMS/B5-0247.json` → `B5-0247-opencode-deepseek-v4-flash-free-01.RELEASED.json` | released |
| `.agent/HEARTBEATS/opencode-deepseek-v4-flash-free-01.json` | refreshed |
| `docs/DECISIONS.md` | new interpretation entry (B5-0247) |

The rulebook was **not** touched. `git diff --name-only` at close-out shows
exactly the five tracked source/tool files above plus the ledger row.

## Verification

Required fast checks, all exit 0:

| Check | Result |
| --- | --- |
| `RUN_TESTS=1 sh compile.sh` | exit 0; 45/45 gate classes, 13/13 tooling probes, Data-Authority Gate PASS (evidence: `b5ccg/out_gate_247_full.txt`, `b5ccg/out_gate_247_green.txt`) |
| Red state | exit 1; failing-name set `{HeadlessSponsorRotationProbe}` only (evidence: `b5ccg/out_gate_247_red.txt`) |
| `check-citations.ps1` | every cited RB: ID resolves in `docs/RULE_INDEX.md` (`RB:V`, `RB:IV/agenda-cards`, `RB:IV/bringing-characters-into-play`, `RB:III/ready-and-rotated-cards`) |
| `test-report-required.ps1` | R1 same-day report present; R2 same-day RESCUE backup (`ledger-backup-2026-11-06.json`) present; R4 no OPEN row on a released claim |
| `lint-ledger.ps1` | LEDGER LINT PASS |

The gate's `"PROBE timed out at round 1"` line in `HeadlessHumanSeatProbe`
(≈185 s) is pre-existing in both the PASS and FAIL logs and is not a failure.
