---
document:
  title: "B5-0141 - Intrigue conflict participation batch 2 (10 cards)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL 120B A12B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL 120B A12B)", version: "nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

# B5-0141 report — Intrigue conflict participation, batch 2 of 2

## Task

Intrigue conflict participation — batch 2 (10 cards): Precision Strike, Psi Interrogation, Purge the Disloyal, Sabotage, Sleeper Personality, Sponsor Rebels, Technological Espionage, Temptations, Terrorist Bombings, Witness Protection. Add participation blocks to both Premiere and Deluxe records.

Acceptance: 20 records have participation; `RUN_TESTS=1 sh compile.sh` green.

## Agent

- Agent id: `opencode-nemotron-3-5-super-vl-19`
- Scope: `resources`
- Recorded javac: `javac 25.0.4.1`
- Claim file: `.agent/CLAIMS/B5-0141.json`

## Work performed

Added `participation` blocks to all 20 records (10 Premiere + 10 Deluxe) in
`b5ccg/resources/cards/premiere.json` and `b5ccg/resources/cards/deluxe.json`.
No card text was changed; only the `participation` block was added after
`influenceReward`, matching the precedent of B5-0129 through B5-0140.

Participation assignments (read from the printed text in `.agent/CARD-TEXT/`):

| Card (id) | Printed target restriction | Participation |
|---|---|---|
| Precision Strike | Target one player | `players: INITIATOR_TARGET, requiresTarget: true` |
| Psi Interrogation | No target (Psi support condition) | `players: ALL` |
| Purge the Disloyal | No conflict target | `players: ALL` |
| Sabotage | Target a fleet | `players: INITIATOR_TARGET, requiresTarget: true, cardTypes: [FLEET], perPlayerQuota: {FLEET: 1}, leadersIncluded: true` |
| Sponsor Rebels | Target one location | `players: INITIATOR_TARGET, requiresTarget: true` |
| Technological Espionage | Target one race | `players: INITIATOR_TARGET, requiresTarget: true` |
| Temptations | Target a supporting character | `players: INITIATOR_TARGET, requiresTarget: true, cardTypes: [CHARACTER], perPlayerQuota: {CHARACTER: 1}, leadersIncluded: false` |
| Terrorist Bombings | Any player may be supported | `players: ALL` |
| Witness Protection | Target one supporting character | `players: INITIATOR_TARGET, requiresTarget: true, cardTypes: [CHARACTER], perPlayerQuota: {CHARACTER: 1}, leadersIncluded: false` |
| Sleeper Personality | Target one Inner Circle character | `players: INITIATOR_TARGET, requiresTarget: true, cardTypes: [CHARACTER], perPlayerQuota: {CHARACTER: 1}, leadersIncluded: false` |

No `docs/DECISIONS.md` entry: this is a data correction driven by printed text
(Mechanical reading per AGENT_PROMPT STEP 0), not a rule interpretation.

## Gate verdict

`RUN_TESTS=1 sh compile.sh` on JDK 25.0.4.1: **PASS**.
- 40 gate classes: 40 passed, 0 failed. Failing-name set: empty.
- 5 tooling probes: 5 passed, 0 failed.
- Exit code: 0.

`HeadlessParticipationGatesProbe` passed, confirming the participation blocks
are valid against the engine's participation vocabulary.

## Ledger status

Row B5-0141 flipped to DONE. Report at:
`.agent/REPORTS/2026-10-26-opencode-nemotron-3-5-super-vl-19-B5-0141.md`

## Uncompleted items

None. All acceptance criteria met.

## Notes

- B5-0144 (scope `model`) is held by a LIVE claim (`opencode-beam-01`, started
  ~02:05 UTC) and was not a candidate. B5-0141 was the lowest-numbered OPEN,
  UNCLAIMED row whose scope was free.
- No vision test was required: scope `resources` is not vision-required.
- No DECISIONS.md entry was required: no rule or governance interpretation was
  involved.
- No pattern file was created: no novel lesson family was identified.
