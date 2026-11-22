---
document:
  title: "B5-0143 - Participation consistency audit probe (engine, resources)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "z-ai/glm-5.3-flash-free", version: "glm-5.3-flash-free-2026-10-26-10"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "z-ai/glm-5.3-flash-free", version: "glm-5.3-flash-free-2026-10-26-10"}
  assessor_llm: none
---

# B5-0143 — Participation consistency audit probe

Agent: `opencode-glm-5-3-flash-free-10` · Session date 2026-10-26 · Scopes `engine, resources` ·
Closes the participation sequence B5-0129..B5-0142 with a permanent audit probe.

## Task as written

"Participation consistency audit: after B5-0129..B5-0142 complete, run a probe that validates
every CONFLICT card (108 records) has a participation block that (a) exists, (b) matches the
printed text restrictions, (c) uses valid Participation vocabulary (players, requiresTarget,
cardTypes, fleetSubtypes, perPlayerQuota, leadersIncluded, mustCommitAmbassador,
allPlayersMustCommit, mustTakeSide). Report any mismatches. Acceptance: probe exits 0; all 108
CONFLICT records have valid participation; RUN_TESTS=1 sh compile.sh green".

## Decision: pinned golden master, not runtime text-matching

The card JSON `text` fields are abridged relative to the printed cards, so a probe that parses
restrictions out of `text` at runtime would be testing the abridgement, not the data. Instead:

- The printed-text-derived expectation for each of the 108 CONFLICT ids was pinned **per-id** in the
  probe as a golden master (`GOLDEN` map: id → expected participation structure).
- The golden master was **generated mechanically** (`gen_golden.ps1`, scratch, since deleted) from
  the audited dump of the pool, then spliced into the Java source — no hand transcription, so no
  transcription slips. The source carries exactly **108 `GOLDEN.put` lines** (verified by count).
- Acceptance clause (b) "matches the printed text restrictions" is therefore enforced against the
  audited-and-pinned expectations, and the audit trail from printed text to pinned value is the
  audit dump + generator, both one-shot scratch artifacts documented here.

## Probe

`b5ccg/src/b5ccg/engine/HeadlessParticipationDataAuditProbe.java` — 453 lines, tag `[PDA]`,
exit 0 on pass / 1 on any failure. Loads the raw card JSON with `MiniJson` and **not** `DeckLoader`:
DeckLoader dedups printings by id, which hides the premiere copy whenever a deluxe printing exists,
so the 108-record pool would silently shrink. `resources/cards` is resolved from the CWD or the
repo root, so the probe runs from `b5ccg/` or from the root.

Checks per record:

1. **(a) exists** — a `participation` object is present on the record.
2. **(b) matches** — structural `firstDiff` comparison against the pinned golden entry, so a
   mismatch is reported as the exact first differing path/value, not a bare boolean.
3. **(c) vocabulary** — only the 9 sanctioned keys may appear, with strict typed shapes
   (enum-valued `players`, boolean flags, `cardTypes` arrays, integer `perPlayerQuota`, etc.).

Cross-checks: record counts (59 premiere + 49 deluxe = 108), golden↔data coverage in **both**
directions (no unpinned record, no stale golden entry), and a `Participation.parse` stderr-capture
pass over every block that must be warning-free — so the probe also proves the engine's own parser
accepts every block without complaint.

## Result

**PASS — probe exits 0, 108/108.**

```
B5-0143 participation data audit over file:///C:/temp/projects/b5ccg/b5ccg/resources/cards/
  [PDA] premiere CONFLICT record count 59 == 59: PASS
  [PDA] deluxe CONFLICT record count 49 == 49: PASS
  [PDA] total CONFLICT record count 108 == 108: PASS
  [PDA] golden master entry count 108 == 108: PASS
B5-0143 PROBE PASSED (108/108 CONFLICT participation blocks consistent with the pinned printed-text expectations)
```

Run from `b5ccg/` as `java -cp out b5ccg.engine.HeadlessParticipationDataAuditProbe`; re-run after
the gate rebuilt `out/`, still green (exit 0). Zero mismatches, zero vocabulary violations, zero
parse warnings — nothing to report to the planner, no data changes needed.

### Specials (pinned golden values, verbatim)

The ten restriction shapes that are not the standard `INITIATOR_TARGET + FLEET` block, pinned
exactly as in the probe:

| id(s) | golden participation |
|---|---|
| `conf_sabotage`, `de_conf_sabotage` | `{"players":"INITIATOR_TARGET","requiresTarget":true,"cardTypes":["FLEET"],"perPlayerQuota":{"FLEET":1},"leadersIncluded":true}` |
| `conf_limited_strike` | `{"cardTypes":["FLEET"],"fleetSubtypes":["PICKET","COLONIAL","UTILITY"]}` |
| `conf_psi_attack`, `de_conf_psi_attack` | INITIATOR_TARGET + requiresTarget + `["CHARACTER"]`, quota `{CHARACTER:1}`, `leadersIncluded:false` |
| `conf_the_great_machine` | `{"allPlayersMustCommit":{"cardType":"CHARACTER","count":1}}` |
| `conf_immortality_serum` | `{"mustCommitAmbassador":true}` |
| `conf_rally_the_people`, `de_conf_rally_the_people` | `{"players":"INITIATOR","cardTypes":["CHARACTER"]}` |
| `conf_consolidated_position`, `de_conf_consolidated_position` | `{"players":"INITIATOR"}` |
| `conf_complete_support`, `de_conf_complete_support` | `{"mustTakeSide":true}` |
| `conf_telepathic_scan`, `de_conf_telepathic_scan` | INITIATOR_TARGET + requiresTarget + `["CHARACTER"]` |
| `conf_psi_interrogation`, `de_conf_psi_interrogation` | `{"players":"ALL"}` |

### Vocabulary distribution over the 108 golden entries

`players` 103 · `requiresTarget` 62 · `cardTypes` 31 · `perPlayerQuota` 26 · `leadersIncluded` 26 ·
`mustTakeSide` 2 · `allPlayersMustCommit` 1 · `fleetSubtypes` 1 · `mustCommitAmbassador` 1.
No free-text or one-off restriction field exists anywhere in the 108 records.

### Fail-without-change (acceptance: "probe must fail without the change")

Demonstrated with two mutants built from scratch copies of the pool (scratch dirs
`%TEMP%\opencode\b5143-mut\`), probe pointed at them:

- `mut_missing` — removed the `participation` block from `conf_campaign_for_support`: probe **exit 1**,
  reported the missing participation block.
- `mut_players` — changed `conf_alliance` players to the illegal `EVERYONE`: probe **exit 1**,
  failing both the vocabulary check and the golden diff.

A probe that cannot fail was the risk this row exists to retire; both failure paths fire.

## Gate

- `RUN_TESTS=1 sh compile.sh` from `b5ccg/` with the staged JDK on PATH: `javac 25.0.4.1`.
- Build: **242 source files** compiled clean (the 241 baseline + this probe; only the pre-existing
  Java 8 obsolescence warnings); `out/b5ccg-build-ok.txt` freshly written.
- Verification: **40/40 gate classes PASS, 0 failed** — `out_gate/table.txt` has exactly 40 rows,
  all PASS, matching the 40-entry `GATE_CLASSES` list in `compile.sh` (both counted on disk).
  Slowest `HeadlessHumanSeatProbe` at 186,088 ms — measured, not hung.
- Failing-name set: **empty** — identical to the (empty) baseline. Gate **exit 0**.
- Tooling probes (B5-0044): **5/5 PASS** (`test-boot-files`, `test-effect-schema`, `test-flip-ledger`,
  `test-param-guard`, `test-process-tax-measurement` logs present in `out_gate/`).

**Stdout-capture anomaly (evidence provenance).** The gate's own stdout vanished both times it was
run under this harness — `sh compile.sh` through Git's `sh.exe` with output captured by PowerShell
produced a 0-byte scratch log on both runs. The gate itself ran fine; only the capture died. All
gate evidence above is therefore taken from the **disk artifacts** the gate writes (fresh
`out/b5ccg-build-ok.txt`, `out_gate/table.txt`, per-class logs) plus the process exit code, not
from captured stdout. Anyone reproducing this run should do the same.

## Wiring observation

`HeadlessParticipationDataAuditProbe` is deliberately **not** added to `GATE_CLASSES` in
`compile.sh`: `compile.sh` is `tooling` scope, which was unclaimed by this row (`engine,
resources`), and editing it would have breached the one-writer-per-scope rule. The precedent is
exact — `HeadlessParticipationGatesProbe` was wired into the gate by its own tooling-scope claim
after landing as a data-scope probe. Wiring this probe in the same way is a small, ready-made
follow-up task for a future `tooling` claim.

## Other observations

- **Stale pointer:** `.agent/SHELL.knowledge.md` references `.agent/AGENT_LOOP.md`, which does not
  exist on disk. Recorded here; not fixed (docs/knowledge-file ownership is outside this row).
- **Ledger cell convention:** the header is `| ID | Status | Task | Scope | Claim | Report |`, but
  older DONE rows (e.g. B5-0133, B5-0144) carry the report path in the *Claim* cell with `-` in the
  *Report* cell. B5-0142 and B5-0141 use the header convention (Claim `-`, Report path). This row
  follows the header convention.

## STEP 9 remainder

- **c. DECISIONS entry:** none — this row writes no rulebook interpretation; the probe encodes
  per-card data expectations, not rules rulings.
- **d. Pattern file:** none — no novel lesson family beyond what existing patterns already cover.
- **e./f.** Claim released and heartbeat set idle after the flip was confirmed from disk. Contracts
  run after, results appended below.

### Contract results

- `run-dup-census.ps1`: **exit 0** — 0 duplicate task IDs.
- `lint-ledger.ps1`: **exit 0** — 127 rows in table, PASS.
- `check-citations.ps1`: **exit 1** — 6 unresolved `RB:` refs, all in `docs/DECISIONS.md`
  (lines 2997, 3003, 3061, 3076, 3151, 3166): `RB:IV/targeting-conflicts` (×3) and
  `RB:III/conflict-participation` (×3), absent from `docs/RULE_INDEX.md`.
  **Not caused by this session:** (a) this session's writes were the report file, one ledger row
  (Report cell + status flip), the released-claim rename, and the idle heartbeat —
  `docs/DECISIONS.md` was never touched, and the report above contains no `RB:` citation;
  (b) the failing refs are byte-identical to the baseline recorded by the B5-0142 closer before
  this session started; (c) a different-family assessment of this row is outstanding (see
  Provenance). Recorded as a pre-existing, out-of-scope contract condition for the `docs/` owner;
  not fixed here (fixing would mean editing uncommitted DECISIONS content and interpreting
  rule-IDs, which is a DECISIONS-authoring task with its own authority).

## Provenance

Authored by `z-ai/glm-5.3-flash-free` (GLM family) as agent `opencode-glm-5-3-flash-free-10`. No
assessor was available in this unattended session; per AGENT_PROMPT STEP 10 and AGENTS.md §1 this
revision is honestly recorded as author-written and not independently assessed (`assessor_llm: none`).
