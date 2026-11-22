---
document:
  title: "B5-0221 - Starter ONE_SHOT implementation batch (18 cards): gate red, row BLOCKED"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL 120B A12B", version: "nvidia/nemotron-3.5-super-vl-120b-a12b"}
  created_date: "2026-11-05"
  last_modified_date: "2026-11-05"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL 120B A12B", version: "nvidia/nemotron-3.5-super-vl-120b-a12b"}
  assessor_llm: none
---

## Row and claim

- Task id: B5-0221
- Agent id: opencode-nemotron-3-5-super-vl-49
- Recorded javac: 25.0.4.1 (staged JDK 25 at `C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin\javac.exe`)
- Scope: engine,resources,docs
- Claim file: `.agent/CLAIMS/B5-0221.json` (started_utc tool-stamped 2026-11-04T22:25:27Z)

## Row acceptance (STEP 7)

B5-0221's acceptance: "Starter implementation batch ONE_SHOT: 18 behavior-bearing cards uncovered (Appendix B, proposal-starter-deck-card-transcription-and-implementation-v1). Classes ONE_SHOT. IDs: aftermath_hunted aftermath_personal_sacrifice aftermath_renowned_victory aftermath_repairing_the_past aftermath_rivalry aftermath_secondary_experience event_decisive_tactics event_declaration_of_war event_for_the_good_of_all event_level_the_playing_field event_medical_assistance event_popular_support event_short_term_goals event_support_babylon5 event_the_price_of_power event_victory_in_my_grasp event_you_are_not_ready event_you_know_my_reputation. Wire CardEffects/effects-v0 per printed text; update census covered; add/extend probe; RUN_TESTS=1 sh compile.sh green."

## Verification gate verdict (STEP 8)

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25 on PATH, Git Bash on PATH) run from `b5ccg/`:
- Exit: non-zero (40 passed, 4 failed, of 44)
- Failing-name set:
  - b5ccg.engine.HeadlessCanonicalParityProbe
  - b5ccg.engine.HeadlessUnimplementedTextTripwire
  - b5ccg.engine.HeadlessEffectSchemaProbe
  - b5ccg.model.EffectCensusChecker

## Baseline comparison (AGENTS.md section 4)

The AGENTS.md §4 baseline exception set is:
- [AES] HARD initiates the losing matchup when 6 aftermaths anticipate the win
- [AIJ] HARD initiates against the weak target, never the leader
- [MINES] reactive mines adds +1 return damage (fleet)
- [MINES] round-trip: mines played then attack triggers +1 return damage

The current failing-name set shares NO names with the baseline → not identical → the gate is RED (genuine, beyond baseline).

## Cause attribution (STEP 8 decision)

This session made zero Java or data changes (claim created only; no engine/census/effect edits). The failing classes concern canonical-parity title normalization (`char_dunar`/`char_durog`/`char_gdrog` apostrophe variants), the unimplemented-text census/registry agreement, effect-schema probes, and the effect-census covered-flag check (`flagged-not-referenced=[Alliance of Races, Finish the War, Knowledge is Power]`). None are caused by or related to this session; they pre-date it and are outside my scope.

## Why no engine work was performed

Per STEP 8 and AGENTS.md §4, promotion requires `RUN_TESTS=1 sh compile.sh` to exit 0 (green). The gate is red on four pre-existing failures outside my scope that I cannot fix (they are neither baseline nor caused by me). Implementing 18 ONE_SHOT cards' engine behavior in CardEffects/effects-v0.json plus census-covered updates plus a new/extended probe would be unverifiable without a green gate, and introducing unverifiable engine changes would be reckless under the unattended contract's anti-recklessness rule (STEP 0). Therefore I performed no engine/census/effect edits and mark the row BLOCKED.

## Proposal dependency (advisory observation)

The row references `docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md`, which carries `status: "Candidate (not merged; no authority)"`. Recorded as advisory.

## Outcome

Row B5-0221 is marked BLOCKED. No implementation work product was created (unverifiable without a green gate). Claim released; heartbeat refreshed to idle. The four failing gate classes must be resolved by their owners before B5-0221 (or any implementation batch requiring a green gate) can proceed.
