---
document:
  title: "B5-0248 - the AI never discards the agenda it sponsors; it keeps the agenda and changes agendas only via REPLACE_AGENDA (human Discard Agenda intact)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free", family: "DeepSeek", agent_id: "opencode-deepseek-v4-flash-free-01"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free"}
  assessor_llm: none
  agent_id: "opencode-deepseek-v4-flash-free-01"
  claim: ".agent/CLAIMS/B5-0248-opencode-deepseek-v4-flash-free-01.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode (DeepSeek V4 Flash Free)", version: "deepseek-v4-flash-free"}, date: "2026-11-06", change: "the AI-only DISCARD_AGENDA ban in AIPlayer.java, the new HeadlessAIDiscardAgendaProbe.java, the two HeadlessConformanceTest.java AGL-AI section-B checks rewritten to the new contract, the DECISIONS entry, and this report", note: "authored by this agent; no different-model-family reviewer ran over this revision in this session, so no assessor entry is claimed (AGENTS.md section 1). Recorded as unassessed."}
---

# Outcome: DONE

Task B5-0248, scope `ai`. Agent id `opencode-deepseek-v4-flash-free-01`.
`javac -version` recorded at boot: `javac 25.0.4.1` (the staged JDK 25 from
AGENTS.md section 2 placed first on `PATH`; the default `PATH` javac on this
host is 1.8.0_292, which cannot build the project). Claim taken with both
parameters explicit: `-Scope ai -Javac 25.0.4.1`.

## The defect

Playtest: the AI sponsored an agenda ("Knowledge is Power") and then discarded
it in the same round. `AIPlayer.buildLegalActions` offered DISCARD_AGENDA
whenever `rules.canDiscardAgenda(p)` held (any non-Major agenda in play), and
`scoreAction` priced it at 1 (MEDIUM, `:1135-1139`) / 0.5 (HARD, `:1430-1432`),
so on a turn where nothing else scored that low the AI threw away the agenda it
had just put in play. The human Discard Agenda action is a separate,
engine-side surface (rulebook `:719`/`:723`) and is untouched; the rulebook
body is never edited (AGENTS.md section 2 pin).

## The fix (ai only)

One file, `b5ccg/src/b5ccg/ai/AIPlayer.java`:

- the DISCARD_AGENDA offer block (was `:540-544`) is replaced by a
  deliberate-absence comment — the AI keeps the agenda it sponsors and changes
  agendas only via REPLACE_AGENDA (swap in a legal hand agenda at the cost of
  one Inner Circle rotation), which remains offered;
- the MEDIUM `case DISCARD_AGENDA:` (`:1135-1139`, score 1) and the HARD
  `case DISCARD_AGENDA:` (`:1430-1432`, score 0.5) are removed — both switches
  keep a `default:` fallback, so the removal is compile-safe;
- REVEAL_AGENDA and REPLACE_AGENDA offers and scoring are untouched.

The only remaining `DISCARD_AGENDA` mention in AIPlayer.java is the
deliberate-absence comment at `:541`. `RulesEngine.canDiscardAgenda`
(`:648-652`), `GameController`'s engine-side DISCARD_AGENDA processing, and the
human UI's Discard button (`MainWindowAgendaLifecycleControlTest` still passes)
are all untouched — the human path is intact by design.

## The new probe

`b5ccg/src/b5ccg/ai/HeadlessAIDiscardAgendaProbe.java` (new, untracked,
registered in `b5ccg/compile.sh` GATE_CLASSES at `:182`): 17 checks,
DA-S1..DA-S3 —

- DA-S1: at EASY, MEDIUM and HARD, an AI seat with a non-Major agenda in play
  (seated through the real sponsor path) is offered **no** DISCARD_AGENDA and
  still offered PASS (the difficulty contract, B5-0351); `chooseAction` never
  returns DISCARD_AGENDA — MEDIUM/HARD deterministically (single sample each),
  EASY over 8 samples;
- DA-S2: REPLACE_AGENDA survives as the AI's agenda-change path — with a legal
  hand replacement and a ready, unrotated ambassador the AI offers and picks
  REPLACE_AGENDA, and DISCARD_AGENDA is still absent;
- DA-S3: the engine still permits a **human** player to discard a non-Major
  agenda and still refuses a Major — the human surface is pinned intact.

## Red-then-green (B5-0017: compare by failing-name set, never by count)

**Red** (`b5ccg/out_gate_600/` per-class logs, gate exit 1): 45 of 46 gate
classes passed; the failing-name set is exactly the new probe —
`b5ccg.ai.HeadlessAIDiscardAgendaProbe` — with **9 of 17 checks** in the
failing-name set: the three DA-S1 "offers no DISCARD_AGENDA" checks, the three
DA-S1 `chooseAction` checks (MEDIUM, HARD, EASY), and the three DA-S2 "offers
no DISCARD_AGENDA" checks. No other class failed — no collateral damage, and
`HeadlessConformanceTest` (which still pinned the old behavior at that point)
PASSed in the same run.

**Green** (`b5ccg/out_gate_1531/` per-class logs): `TRUE_EXIT=0`. 46 of 46 gate
classes PASS, including the probe (17/17 checks, 245 ms) and the conformance
suite (891/891); 13 of 13 tooling probes PASS; the Data-Authority Gate PASSED
with the B5-0235 designation self-test in its proven red state (4 rejected, 2
accepted). The failing-name set went from the 9 DA-S1/DA-S2 checks to `{}`.

## The conformance-suite collision (B5-0377 section B, resolved here)

The first green run failed `HeadlessConformanceTest` on two checks that
**pinned the behavior this task removes**: "MEDIUM discards a minor when no
replacement exists" and "HARD discards a minor when no replacement exists"
(AGL-AI section B, `:1400-1425`). That is a direct contract collision, not
collateral damage and not flakiness — the checks passed in red because the old
code discarded, and failed in green because the new code keeps the agenda.

The `UNKNOWN FIELD: title/type on card de_char_john_sheridan` lines in the
conformance log were investigated first and ruled out: the stderr noise count is
identical across the red and green logs (13,014 lines each run), it is emitted
by `DeckLoader.java:677`, and it predates this task
(`HeadlessEffectSchemaProbe.java:421` documents the noise as pre-existing).

Fix: the two checks (and the section javadoc) were **rewritten to pin the new
contract** — "MEDIUM/HARD keeps a minor when no replacement exists" —
asserting `chooseAction` returns something other than DISCARD_AGENDA and the
agenda stays seated. The rewrite is discriminating: it fails on the old code
(which returned DISCARD_AGENDA) and passes on the new, so the red-then-green
evidence for the whole change remains honest. This is part of the B5-0248
change: a task that changes behavior updates the probes that pin the old
behavior.

## Out of scope, noted not fixed

The removed scoring cases cited "B5-0364". That reference has no DECISIONS or
ledger row — it is a pre-existing, unbacked citation carried by the removed
code, and this task does not create or legitimize it. Recording it here so the
reader knows it is not B5-0248's doing.

## Files touched

| File | Change |
| --- | --- |
| `b5ccg/src/b5ccg/ai/AIPlayer.java` | DISCARD_AGENDA offer removed (deliberate-absence comment, `:540-544`); MEDIUM `case DISCARD_AGENDA:` and HARD `case DISCARD_AGENDA:` removed |
| `b5ccg/src/b5ccg/ai/HeadlessAIDiscardAgendaProbe.java` | new gate probe, 17 checks DA-S1..DA-S3 |
| `b5ccg/src/b5ccg/engine/HeadlessConformanceTest.java` | AGL-AI section B rewritten: "discards a minor when no replacement exists" → "keeps a minor when no replacement exists" (2 checks + javadoc) |
| `b5ccg/compile.sh` | `HeadlessAIDiscardAgendaProbe` registered in GATE_CLASSES (`:182`) |
| `.agent/TASK_LEDGER.md` | row B5-0248 OPEN → DONE (`flip-ledger.ps1`) |
| `.agent/CLAIMS/B5-0248.json` → `B5-0248-opencode-deepseek-v4-flash-free-01.RELEASED.json` | released |
| `.agent/HEARTBEATS/opencode-deepseek-v4-flash-free-01.json` | refreshed |
| `docs/DECISIONS.md` | new interpretation entry (B5-0248) |

The rulebook was **not** touched, and `b5ccg/src/b5ccg/engine/RulesEngine.java`
and `GameController.java` are untouched by this task (the human Discard Agenda
surface stays). `git diff --name-only` at close-out shows the tracked source
files above plus the ledger row.

## Verification

Required fast checks, all exit 0:

| Check | Result |
| --- | --- |
| `RUN_TESTS=1 sh compile.sh` | exit 0; 46/46 gate classes, 13/13 tooling probes, Data-Authority Gate PASS (evidence: `b5ccg/out_gate_1531/` per-class logs; `HeadlessAIDiscardAgendaProbe.log` PASS 17 checks, `HeadlessConformanceTest.log` PASS 891 checks) |
| Red state | exit 1; failing-name set = 9 DA-S1/DA-S2 DISCARD_AGENDA-absence checks in `b5ccg.ai.HeadlessAIDiscardAgendaProbe` only (evidence: `b5ccg/out_gate_600/`) |
| Conformance collision | first green run failed 2 checks pinning the removed behavior; rewritten to the new contract, 891/891 green; the `UNKNOWN FIELD` noise is identical (13,014 lines) red and green and pre-existing |
| `check-citations.ps1` | every cited RB: ID resolves in `docs/RULE_INDEX.md` (`RB:V`, `RB:IV/agenda-cards`); `new-decisions-entry.ps1` verified the append (0 unresolved, baseline 0) |
| `test-report-required.ps1` | R1 same-day report present; R2 same-day RESCUE backup present; R4 no OPEN row on a released claim |
| `lint-ledger.ps1` | LEDGER LINT PASS |
