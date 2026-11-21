---
document:
  title: "B5-0035 open question — the 42 placeholder kinds need an owner reading (A: re-kind the data / B: extend the vocabulary)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-agent-01", version: "glm-5-3-flash-free"}
  author_family: "GLM"
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "opencode-agent-01", version: "glm-5-3-flash-free"}
  assessment_status: "assessed"
  assessor_llm:
    - {name: "opencode (claude-3-opus-20240229, Claude family)", version: "claude-3-opus-20240229", passes: 1, date: "2026-10-26", note: "independent different-family review (assessor family Claude vs author family GLM), session ses_e88e9961dffeH0UEdoCDN0Lvem, covering this report and the companion proposal docs/proposals/b5-0035-kind-question-v1.md together: verdict PASS, all 13 claims verified, zero contradictions; assessment was read-only"}
---

# B5-0035 — the kind question is open and is not this agent's to close

## Summary

Row B5-0035 (WP-12 Enhancements pilot) stays **BLOCKED**. Its deliverable
`effects-enhancements-v1.json` cannot load: 42 of 78 entries carry `kind`
values (`STAT_MODIFY` x41, `CONFLICT_BONUS` x1) outside the closed seven-kind
set that A3 and `EffectKind`'s javadoc both record. The fork — re-kind the data
to `ONGOING`, or extend the vocabulary — is interpretive and rulebook-bearing.
This session wrote both readings up with exact diffs in
`docs/proposals/b5-0035-kind-question-v1.md` and stopped, per AGENTS.md
section 4 and `.agent/AGENT_PROMPT.md` STEP 0.

## What this session measured (2026-10-26)

- The A3 citation the blocking report could not place:
  `docs/proposals/claude-b5ccggamedesign-system-improvements-v1.md` line 265 —
  A3's `kind` row lists "one-shot, ongoing, triggered, replacement,
  restriction, cost modifier, trait", verbatim the seven of `EffectKind`. A3
  is the fork-point proposal, section at line 250; principle 4 (line 257) is
  "Fail closed. An unknown effect kind is a load error."
- Engine vocabulary, fresh:
  `EffectKind` = 7 kinds; `EffectWindow` = ANY, READY, SUSTAINED, CONFLICT,
  ACTION, RESOLUTION, AFTERMATH, DRAW (**8** — `DRAW` is present, so the data's
  2 DRAW-window entries are fine and the only window gap is `ROUND_START`);
  `EffectScope` = CARD, FACTION, RACE, GLOBAL (4 — `LOCATION` missing).
  Schema: kind enum line 66 (7), effectWindow line 70 (8, incl DRAW),
  scope line 140 (4). `ROUND_START` at schema line 75 is under
  `effectTrigger`, a different field — not the gap.
- Data: 78 entries; kind histogram STAT_MODIFY 41 / ONE_SHOT 16 / RESTRICTION
  14 / COST_MODIFIER 4 / TRIGGERED 2 / CONFLICT_BONUS 1; windows ANY 60 /
  ACTION 8 / ROUND_START 4 / CONFLICT 4 / DRAW 2; scopes CARD 44 / GLOBAL 15 /
  FACTION 10 / LOCATION 9. All 42 out-of-vocabulary-kind entries have
  `duration: WHILE_SOURCE_IN_PLAY`.
- Enforcement: `EffectLoader.java:323` `if (!resolved.kinds().contains(kind))`
  — verified directly, not via the blocking report's citation.
- Declarations: `StatPrimitives.STAT_MODIFY` (lines 55-58) declares
  {ONE_SHOT, ONGOING, REPLACEMENT, TRIGGERED};
  `ConflictPrimitives.CONFLICT_BONUS` (lines 46-48) declares {ONE_SHOT,
  ONGOING, TRIGGERED}. `ONGOING` is declared by both — so under Reading A the
  42-entry re-kind loads with no Java change beyond the common LOCATION /
  ROUND_START additions.
- Probe: `java -cp b5ccg/out b5ccg.engine.HeadlessEnhancementEffectProbe` →
  exit 2, same load exception the blocking report records (registry section
  passes; the document load fails). An earlier exit-1 this session was this
  agent's wrong classpath (`-cp out`), not a finding. The probe is not in
  `GATE_CLASSES` in `b5ccg/compile.sh`.
- Precedent: the B5-0052 decision (DECISIONS.md, 2026-10-22) treats `kind` and
  the operation's primitive as distinct axes ("Motivated Leaders" is a
  ONE_SHOT entry using STAT_MODIFY; the primitive's declaration was widened,
  the data's kind stayed). That supports Reading A's defensibility.
- No owner decision exists: `docs/DECISIONS.md` has zero Reading A/B hits and
  no entry ruling on the 42 kinds (the B5-0052 widening is a different
  question and does not decide this one).

## Corrections to the blocking report

- Its window claim understates the engine: `DRAW` **is** in `EffectWindow`
  (8 constants), so the window gap is `ROUND_START` only. The scope gap
  (`LOCATION`) stands.
- Its primitive-family file names (`StatPrimitives.java`,
  `ConflictPrimitives.java`) are correct; they live under
  `b5ccg/src/b5ccg/engine/effect/primitives/`.
- Its `EffectLoader.java:323` citation is accurate.

## What this session did NOT do

- No flip: B5-0035 was and remains **BLOCKED**.
- No claim, no heartbeat claim, no edit to any source, data, or schema file.
- No DECISIONS entry, no per-card semantic audit of the 42 entries.
- The two prior sessions' uncommitted enum extensions were not reproduced,
  completed, or committed.

## Handoff

Whoever resolves the fork should start from
`docs/proposals/b5-0035-kind-question-v1.md` (both readings, exact diffs, the
common LOCATION/ROUND_START/GATE_CLASSES work needed either way, and the
B5-0107 interaction), record the choice in `docs/DECISIONS.md` with a rule-ID,
then implement under a claim. The blocking report
`.agent/REPORTS/2026-10-25-hermes-longcat-2-5-preview-free-01-B5-0035.md`
remains the baseline for the row's history (two false DONE claims, probe exit
2, enum extensions never committed).
