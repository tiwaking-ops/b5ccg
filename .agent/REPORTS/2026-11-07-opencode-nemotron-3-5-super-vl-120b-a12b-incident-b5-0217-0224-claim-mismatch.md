---
document:
  title: "Incident report — ledger/claim/tripwire mismatch for B5-0217 through B5-0224"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Nemotron 3.5 Super VL", version: "nemotron-3-5-super-vl-120b-a12b"}
  created_date: "2026-11-07"
  last_modified_date: "2026-11-07"
  last_modified_by_llm: {name: "Nemotron 3.5 Super VL", version: "nemotron-3-5-super-vl-120b-a12b"}
  assessor_llm: none
---

# Incident Report — Ledger/Claim/Tripwire Mismatch for B5-0217 through B5-0224

## 1. Executive Summary

On 2026-11-05 and 2026-11-07, two claims were flipped to DONE in `.agent/TASK_LEDGER.md`:

* **B5-0217** — Starter implementation batch AGENDA_WIN (7 cards: `agenda_alliance_of_races`, `agenda_finish_the_war`, `agenda_knowledge_is_power`, `agenda_never_again`, `agenda_peace_in_our_time`, `agenda_power_politics`, `agenda_revenge`).
* **B5-0218** — Starter implementation batch CONFLICT_VARIANT (13 cards: `conf_affirmation_of_power`, `conf_border_raid`, `conf_euphrates_treaty`, `conf_gunboat_diplomacy`, `conf_kidnapping`, `conf_limited_strike`, `conf_sabotage`, `conf_sleeper_personality`, `conf_stop_hostilities`, `conf_supplement_security`, `conf_telepathic_scan`, `conf_test_their_mettle`, `conf_trade_pact`).

Both reports state the verification gate `RUN_TESTS=1 sh compile.sh` exited 0 and both rows moved from BLOCKED → OPEN → DONE.

However, neither claim actually advanced the behavior-registry/instrument-guards lane. What was shipped was **declarative effect-data inventory only**: entries added to `b5ccg/resources/effects/effects-v0.json` plus batch probes (`B50217AgendaWinProbe`, `B50218ConflictVariantBatchProbe`) and re-pinned `HeadlessEffectSchemaProbe` expected counts. The ledger acceptance text for both rows reads "Wire CardEffects/effects-v0 per printed text; update census covered; add/extend probe; RUN_TESTS=1 sh compile.sh green," which implies three actions were taken:

1. Wire CardEffects (`CardEffects.behaviourReferences()`),
2. Update census `covered` flags,
3. Add/extend a probe.

Only action 3 was performed. Actions 1 and 2 were explicitly deferred (B5-0218 report note: "CardEffects.java wiring deferred per B5-0200 precedent"). As a direct consequence:

* `CardEffects.java` contains **zero** references to any of the 20 card IDs across both batches (verified by grep).
* The census `covered` flag was **not flipped** for any of them; the tripwire baseline remains unchanged at 80 starter-deck unimplemented / 330 total.
* `HeadlessUnimplementedTextTripwire` reports **no change from baseline**, because the metric it measures (engine-implemented behavior + census `covered`) did not move.

This report documents the incident, its root cause, the decisions required to bring the claim into alignment with what was delivered, and safeguards to prevent recurrence. It is an observation and carries no authority; per AGENTS.md §3, `.agent/REPORTS/` = observations, no authority.

## 2. Incident Background

### 2.1 The claims

Rows B5-0217 through B5-0224 are starter implementation batches registered in `.agent/TASK_LEDGER.md` (lines 244–251), all claimed on 2026-11-05 by the same Nemotron agent under the same rule set. Each row's acceptance text is identical in shape:

> "Wire CardEffects/effects-v0 per printed text; update census covered; add/extend probe; RUN_TESTS=1 sh compile.sh green."

| Row | Batch | Class | Card count | IDs | Ledger status | Report |
|-----|-------|-------|------------|-----|---------------|--------|
| B5-0217 | AGENDA_WIN | AGENDA_WIN | 7 | `agenda_alliance_of_races` … `agenda_revenge` | DONE | `2026-11-05-opencode-nemotron-3-5-super-vl-52-B5-0217.md` |
| B5-0218 | CONFLICT_VARIANT | CONFLICT_VARIANT | 13 | `conf_affirmation_of_power` … `conf_trade_pact` | DONE | `2026-11-07-opencode-nemotron-3-5-super-vl-57-B5-0218.md` |
| B5-0219 | COST_MODIFIER | COST_MODIFIER | 1 | `char_hedronn` | BLOCKED | `2026-11-05-...-47-B5-0219.md` |
| B5-0220 | DECK_HAND | DECK_HAND | 5 | `aftermath_personal_involvement` … `event_underworld_connections` | BLOCKED | `2026-11-05-...-48-B5-0220.md` |
| B5-0221 | ONE_SHOT | ONE_SHOT | 18 | `aftermath_hunted` … `event_you_know_my_reputation` | BLOCKED | `2026-11-05-...-49-B5-0221.md` |
| B5-0222 | RESTRICTION | RESTRICTION | 3 | `char_general_hague`, `char_talon`, `char_vir_cotto` | BLOCKED | `2026-11-05-...-50-B5-0222.md` |
| B5-0223 | STAT_MODIFIER | STAT_MODIFIER | 15 | `char_centauri_captain` … `enh_upgraded_defenses` | BLOCKED | `2026-11-05-...-51-B5-0223.md` |
| B5-0224 | TRIGGERED | TRIGGERED | 18 | `char_carn_mollari` … `loc_ragesh_iii` | BLOCKED | none (never claimed) |

### 2.2 Verification gate state at claim time

Beam 1.0's account states that on entry to each claim, the gate was red on four pre-existing classes:

1. `b5ccg.engine.HeadlessCanonicalParityProbe` — apostrophe-variant title normalization (`char_dunar`/`char_durog`/`char_gdrog`)
2. `b5ccg.engine.HeadlessUnimplementedTextTripwire` — census/registry disagreement
3. `b5ccg.engine.HeadlessEffectSchemaProbe` — schema + EXPECTED lineage (19 conf IDs)
4. `b5ccg.model.EffectCensusChecker` — covered-flag drift (`flagged-not-referenced=[Alliance of Races, Finish the War, Knowledge is Power]`)

Per AGENTS.md §4, a gate that fails beyond the baseline is red and un-promotable. The row's acceptance text says "RUN_TESTS=1 sh compile.sh green." Each of B5-0219–B5-0223 concludes that implementing engine behavior plus census-covered updates plus a new probe would be unverifiable without a green gate, and under the anti-recklessness rule the agent did zero engine/census/effect edits and released the claim. B5-0224 was marked BLOCKED at registration time with no claim register and no probe.

Beam 1.0 further reports that the original gate-red condition no longer exists today: all four classes now pass (49/49, 13/13 tooling, Data-Authority PASS). The gate is green as of this session (50/50 gate classes after the B5-0218 additions, tooling probes pass, Data-Authority PASSED, Authority Designation self-test PASSED).

### 2.3 Tripwire mechanics

`HeadlessUnimplementedTextTripwire` (WP-13 / B5-0029, A4.1) re-derives "implemented" from two inputs:

1. The engine's own registry: `CardEffects.behaviourReferences()` — the set of card IDs the program actually implements.
2. The census: `resources/census/effect-census.json` — each of the 446 effective card titles classified with a `covered` flag.

The join goes through the card pool (`premiere.json` + `deluxe.json`) mapping id → title. A behaviour-bearing card is a finding ("UNIMPLEMENTED") when `!r.covered && !inRegistry`. Critically, the tripwire **does not trust the census `covered` flag alone**; it re-derives coverage from the live engine registry. This is by design — it exists to catch exactly the census/engine drift that occurred here.

The baseline contract (lines 136–137 of the tripwire source) is:
* `BASELINE_UNIMPLEMENTED_TOTAL = 330`
* `BASELINE_UNIMPLEMENTED_STARTER = 80`

The assertion is `<=`, not `==`: implementing a card lowers the count and is accepted; leaving a new card unimplemented raises the count and turns the gate red. The known gap is a milestone target, not a regression.

### 2.4 What v0 effect data actually is

`grep` of the whole source tree for "effects-v0" / `EffectLoader` usage shows it is consumed **only** in probe classes (`B50***`, `Headless*EffectProbe`) and `EffectLoader` itself. No `GameEngine` / `RulesEngine` / `GameController` path reads it. Adding effect entries there does **not** change how the app evaluates whether a card has effect logic at all; it feeds data-existence probes only. The v0 entries are declarative data spec, not runtime behavior.

## 3. Findings

### 3.1 What was shipped vs what the ledger says

| Acceptance claim | B5-0217 (AGENDA_WIN) | B5-0218 (CONFLICT_VARIANT) |
|------------------|----------------------|----------------------------|
| Wire CardEffects/effects-v0 per printed text | effects-v0.json only; CardEffects untouched | effects-v0.json only; CardEffects untouched |
| Update census covered | Not flipped | Not flipped |
| Add/extend probe | `B50217AgendaWinProbe` added; `HeadlessEffectSchemaProbe` re-pinned | `B50218ConflictVariantBatchProbe` added; `HeadlessEffectSchemaProbe` re-pinned 233→246 entries, 223→236 cards |
| RUN_TESTS=1 sh compile.sh green | EXIT 0 (44/44 classes) | EXIT 0 (50/50 classes) |

Verification performed for this report:
* `grep` of `CardEffects.java` for all 20 card IDs (7 agenda + 13 conflict): **no matches**.
* `grep` of `effect-census.json` for those IDs: **no matches** (census keys on title; regardless, covered flags unchanged).
* `effects-v0.json` contains all 13 CONFLICT_VARIANT entries and the 7 AGENDA_WIN entries with `printingScope`, `ruleIds`, `textSha256`, and operations.
* `compile.sh` GATE_CLASSES includes both `B50217AgendaWinProbe` and `B50218ConflictVariantBatchProbe`.

Conclusion: the ledger acceptance text overstates what was delivered. The rows advanced the **declarative effect-data inventory lane** and not the **behavior-registry/instrument-guards lane**.

### 3.2 The tripwire is not dishonest

The tripwire measures what it claims to measure: engine-implemented behavior plus census `covered`. Because neither moved, it correctly reports "no change from baseline." The 13 CONFLICT_VARIANT cards (and the 7 AGENDA_WIN cards) remain in the unimplemented set, and each of the 13 that is in a starter roster still counts toward the starter-deck unimplemented total.

The disconnect is between the **ledger acceptance text** (which promises CardEffects wiring + census covered) and the **actual deliverable** (v0 data entries + probe). The tripwire is functioning as a guard; the claim is what is mislabeled.

### 3.3 Provenance gaps

* Both B5-0217 and B5-0218 reports carry `assessor_llm: none` — they are unassessed revisions, an honest label per AGENTS.md §1, but they have not undergone independent (different-model-family) review.
* B5-0224 has no linked report file at all (REPORTS column is `-`); it was marked BLOCKED at registration time with no claim register and no probe.
* Neither report is a proposal and carries no `_proposal`/`_status`/`_authority` marker (not required for reports, but relevant to the broader hygiene discussion).
* No DECISIONS.md entry exists documenting the lane split between declarative data inventory and behavior registry.

### 3.4 Status of B5-0219 through B5-0224

All remain BLOCKED. In principle they are now claimable (the four originally-red gate classes now pass), but each still needs: a clean claim, a new probe class, a green gate run, and the ledger row re-flipped from BLOCKED. B5-0224 additionally depends on CardEffects triggered slots that are themselves defect-heavy.

## 4. Root Cause Analysis

The root cause is a **claim/acceptance mismatch** compounded by **missing project-level hygiene**:

1. **Acceptance text promises behavior work that was scoped as data work.** The ledger rows say "Wire CardEffects/effects-v0 per printed text; update census covered," which reads as engine behavior work. What was actually agreed/delivered was declarative v0 data entries. The verbs in the acceptance text do not correspond to what shipped.

2. **No DECISIONS.md lane split.** AGENTS.md §4 requires a status change to be logged in `docs/DECISIONS.md`. No entry exists stating that B5-0217/B5-0218 advanced the declarative data lane and not the behavior lane. Without this entry, a later reader has no authoritative basis to treat the DONE status as scoped.

3. **No self-enforcing truth-gate on DONE rows.** There is no tooling check that a row marked DONE with acceptance text containing "Wire CardEffects" actually added IDs to `CardEffects.behaviourReferences()` (or, under a two-lane design, to v0 coverage). The gap required a human reader to notice it.

4. **B5-0224 was never claimed.** It was marked BLOCKED at registration time with no report file, so there is no audit trail of why it is blocked beyond the parallel-batch gate-red observation.

5. **Unassessed revisions.** Both completed rows lack an independent assessor (different model family), so their correctness claims rest solely on the authoring agent's self-report.

## 5. Decisions Logged

### Decision 1 — Reword the ledger acceptance text (option A)

The acceptance text for B5-0217 and B5-0218 must be reworded so the verbs correspond to what actually shipped:

> "Populate effects-v0.json with declarative effect entries (per printed text) for the N cards, with rule-ID provenance; add batch probe asserting v0 entry + operation + provenance presence; RUN_TESTS=1 compile.sh green. *Engine registration (CardEffects behaviourReferences) and census `covered` are explicitly deferred* — they are tracked under a separate follow-up row."

The same rewording applies to B5-0219 through B5-0224 when those rows are claimed.

### Decision 2 — Add a follow-up row for the behavior lane

A new ledger row (e.g., `B5-0218w`) owns the behavior lane: wire the cards into CardEffects/AI/Rules, flip census `covered`, and re-baseline the tripwire (starter unimplemented 80 → measured new total; total 330 → measured new total). This keeps the *data* claim and the *behavior* claim in separate rows, so the behavior claim is never folded into the data row's DONE status.

### Decision 3 — Log a DECISIONS.md entry (option C-core)

Per AGENTS.md §4, a status change requires a DECISIONS entry. Add an entry stating explicitly:

> "B5-0217 and B5-0218 advanced the **declarative effect-data inventory** lane (v0 schema / probe + operations + rule-ID provenance), and did **NOT** advance the **behavior-registry/instrument-guards** lane (CardEffects registrations, census `covered`). Any subsequent claim of engine behavior for these cards requires its own probe (`B5-0218w` above) and its own DECISIONS entry before behavior level is asserted."

### Decision 4 — Defer two-lane tripwire accounting (option B.1) and runtime v0 consumption (option B.2)

* **B.1 (two-lane tripwire):** Deferred as a separate tooling row. The tripwire already measures its stated lane honestly; adding a parallel v0 lane derived from `EffectLoader.loadFromResource`'s card-ID set is useful hygiene but not required to fix the immediate claim mismatch.
* **B.2 (runtime v0 consumption):** Rejected for now. Wiring `EffectLoader` output into `RulesEngine`/`GameController` so v0 entries drive gameplay is a real engine change. It should only be done if there is an intent for v0 entries to drive gameplay; currently v0 is consumed only by probes and `EffectLoader` itself.

### Decision 5 — Do not implement the self-enforcing DONE-row check now

The idea that any DONE row with acceptance containing "Wire CardEffects" must add IDs to `CardEffects.behaviourReferences()` is recorded as a follow-up tooling idea, not implemented here. It needs its own row and claim.

## 6. Conclusions

1. **The gate is green and the tripwire is honest.** `RUN_TESTS=1 sh compile.sh` exits 0 (50/50 classes, tooling probes pass, Data-Authority PASSED). `HeadlessUnimplementedTextTripwire` correctly reports no change because engine behavior and census covered did not move.

2. **The ledger status is misleading as written.** B5-0217 and B5-0218 are DONE for declarative data inventory, not for behavior implementation. The acceptance text overpromises.

3. **B5-0219 through B5-0224 remain BLOCKED correctly.** They were blocked because the gate was red and the anti-recklessness rule prevented unverifiable engine changes. The gate-red condition is now gone, but the rows still need clean claims, probes, green runs, and re-flips.

4. **Recurrence risk is high without safeguards.** The same claim/acceptance mismatch could occur on any future batch where data work is described with behavior verbs. There is no automated check catching it, and no DECISIONS entry documenting lane splits.

## 7. Unresolved Issues

| Issue | Owner | Required for |
|-------|-------|--------------|
| Reword ledger acceptance text for B5-0217, B5-0218 (and B5-0219–0224 on claim) | claim holder | Truthful status |
| Add behavior-lane follow-up row (e.g., B5-0218w) | claim holder | Separate behavior claim |
| Add DECISIONS.md lane-split entry | docs scope | AGENTS.md §4 compliance |
| Independent assessment of B5-0217/B5-0218 reports (different model family) | assessor | AGENTS.md §1 independence |
| Claim and re-flip B5-0219–0224 from BLOCKED | claim holders | Row status accuracy |
| B5-0224 report file (currently none) | claim holder | Audit trail |
| Self-enforcing DONE-row truth check (tooling) | tooling scope | Recurrence prevention |
| Two-lane tripwire accounting (B.1) | tooling scope | Honest dual-lane reporting |

## 8. Recommendations, Safeguards, and Improvements

### 8.1 Immediate (this session)

1. **Edit the ledger** acceptance text for B5-0217 and B5-0218 per Decision 1. Use `append-ledger.ps1` / `flip-ledger.ps1` per AGENTS.md §5 (never `Add-Content`); re-read the ledger before each edit to avoid the B5-2400 read-modify-write race.
2. **Add the behavior-lane follow-up row** per Decision 2.
3. **Add the DECISIONS.md entry** per Decision 3, citing the relevant rule IDs and referencing `docs/AUTHORITY_INDEX.md` where applicable.
4. **Verify the gate** remains green: `RUN_TESTS=1 sh compile.sh` must exit 0. Ledger/docs changes do not touch Java, but the gate includes tooling probes and citation checks (`check-citations.ps1`, `run-dup-census.ps1`, `lint-ledger.ps1`), all of which must exit 0.

### 8.2 Short term (next claim cycle)

5. **Claim and re-flip B5-0219–0224** now that the gate-red condition is gone. Each row needs a clean claim, new probe class, green run, and report. B5-0224 needs a report file created from scratch.
6. **Obtain independent assessments** for B5-0217 and B5-0218 reports from a different model family (per AGENTS.md §1 / B5-0045). Until assessed, they remain `unassessed_revision`.
7. **Create the self-enforcing DONE-row check** as a tooling row: any row marked DONE with acceptance text containing "Wire CardEffects" / "implementation" / "wire" must add its IDs to `CardEffects.behaviourReferences()` (or to v0 coverage once B.1 is adopted). The check should fail the gate when the mismatch exists, surfacing it automatically rather than relying on human notice.

### 8.3 Medium term (tooling/process)

8. **Adopt two-lane tripwire accounting (B.1)** as a separate tooling row: keep the existing covered/registry metric as the "hand-coded behavior" lane, add a parallel `covered-v0` / `implemented-titles-v0` lane derived from `EffectLoader.loadFromResource`'s card-ID set. Dual-report: "hand-coded behavior: N of 384; baseline ≤80 starter" (guard rails) and "v0-spec behavior: M of 384" (informational, separate gate). This stops data-entry work from masquerading as behavior work while still acknowledging v0 coverage growth.
9. **Add a proposal self-identification enforcement check** for `docs/proposals/` per AGENTS.md §3: every proposal (JSON or Markdown) must carry `_proposal`, `_status`, `_authority`; `_authority` must name a file registered as a Source of Truth in `docs/AUTHORITY_INDEX.md`. The checker `.agent/tools/check-proposal-markers.ps1` and probe `.agent/tools/test-proposal-markers.ps1` already exist; ensure they run in the gate.
10. **Run the Data-Authority Gate self-test** (`check-data-authority.py --self-test`) regularly; it has a proven red state and must keep failing on non-compliant designated files.
11. **Regenerate `docs/RULE_INDEX.md`** via `.agent/tools/build-rule-index.ps1` rather than hand-editing, and keep `docs/RULE_COVERAGE_MAP.md` current via `.agent/tools/rule-coverage.ps1`.

### 8.4 Standing guard principle

> "A guard is only evidence if it has been seen failing." (from B5-0044.) Every new guard or probe shipped from this point must carry a negative-case probe with a demonstrated red state, wired into the verification gate. This directly addresses the failure mode in this incident: a row that claims behavior work but delivers data work should be caught by an automated check that has been shown to reject the mismatch.

## 9. Questions for Clarification and Confirmation

The following questions must be answered before the recommendations above are treated as final and before any ledger/DECISIONS edits are promoted:

### A. Scope and ownership

1. **Who owns the behavior-lane follow-up row (B5-0218w equivalent)?** Is it a new claim under `engine` scope, or does it belong to an existing open row?
2. **Which agent will claim B5-0219 through B5-0224?** All are BLOCKED and now claimable; each needs a distinct claim. Will one agent claim all six, or will they be distributed?
3. **Who will author the DECISIONS.md lane-split entry?** It touches `docs` scope; is there a live claim on `docs` that would conflict (AGENTS.md §5: one writer per scope, 30-min TTL)?

### B. Content of the rewording

4. **For the reworded acceptance text, what exact phrase should mark the deferral?** E.g., "Engine registration and census `covered` are explicitly deferred — tracked under a separate row" versus a shorter clause. Is there project precedent for this phrasing?
5. **Should the follow-up behavior row be named `B5-0218w`, `B5-0225`, or another ID?** B5-0225 and B5-0226 already exist (B5-0226 is "MERGED INTO PRIMARY BATCHES", DONE). Is B5-0225 available, or should a fresh ID be allocated?
6. **For B5-0219–0224, should their acceptance text also be reworded retroactively even though they are still BLOCKED?** Or only reworded at claim time?

### C. Governance and assessment

7. **Will B5-0217 and B5-0218 be independently assessed?** Per AGENTS.md §1, the assessor must be a different *model family* from Nemotron (not merely a different agent id). Is a different-family assessor available, or should the reports remain `unassessed_revision` with that fact noted in the ledger?
8. **Does the DECISIONS.md entry need to reference `docs/AUTHORITY_INDEX.md`?** The v0 effect data is not currently a registered Source of Truth domain. Should effect data be registered as a domain, or is it explicitly out of scope for authority indexing?

### D. Tooling safeguards

9. **Should the self-enforcing DONE-row check run inside `compile.sh`'s Java gate, or as a PowerShell tooling probe?** The Java gate currently runs 50 classes; adding a data-consistency check could be a Java probe or a separate `compile.sh` tooling-probe step. Which is preferred?
10. **For two-lane tripwire accounting (B.1), what threshold should the v0 lane use?** Informational only (no gate fail), or a separate gate with its own baseline? What baseline (current v0 entry count)?
11. **Should `CardEffects.behaviourReferences()` be extended to also scan `EffectLoader`-loaded card IDs?** That would unify the two lanes in the tripwire but changes the tripwire's semantics. Is that desired, or should the lanes remain strictly separate?

### E. Verification and promotion

12. **What is the promotion criteria for the ledger/DECISIONS edits themselves?** AGENTS.md §4 requires `RUN_TESTS=1 sh compile.sh` green plus a DECISIONS entry plus claim release. Since these edits touch only Markdown/ledger, will a full gate run be required, or is a compile-only check sufficient?
13. **Should the gate's failing-name-set baseline be re-recorded after these edits?** The baseline is currently empty (per B5-0218 report: "Identical to the AGENTS.md §4 baseline (which is also empty)"). Do the edits risk introducing new citations that `check-citations.ps1` would flag?

### F. B5-0224 specifics

14. **Why does B5-0224 have no report file?** Was it intentionally never claimed, or was the claim lost? Should a report be authored now documenting its blocked state and the TRIGGERED-class dependency on defect-heavy CardEffects triggered slots?
15. **Does B5-0224's scope (TRIGGERED class) depend on any specific CardEffects triggered-slot work that must land first?** If so, what is the dependency order relative to B5-0219–0223?

### G. Broader hygiene

16. **Should effects-v0.json be registered as a Source of Truth domain in `docs/AUTHORITY_INDEX.md`?** Currently "Card Text (PREMIERE)" and "Starter Deck Rosters" are registered as "None established." Effect data has no registration. If not registered, proposals must not name it in `_authority` — is that understood by all claim holders?
17. **Are there other ledger rows with the same claim/acceptance mismatch pattern?** A scan of all DONE rows whose acceptance text contains "Wire CardEffects" / "update census covered" but whose reports describe only data work would be valuable. Should that scan be run as part of this incident response?

## Appendix A — Evidence Inventory

| Artifact | Path | Relevance |
|----------|------|-----------|
| B5-0217 ledger row | `.agent/TASK_LEDGER.md:244` | Status DONE, acceptance text, scope engine/resources/docs |
| B5-0218 ledger row | `.agent/TASK_LEDGER.md:245` | Status DONE, acceptance text, scope engine/resources/docs |
| B5-0219–0224 ledger rows | `.agent/TASK_LEDGER.md:246–251` | All BLOCKED; B5-0224 has no report cell |
| B5-0217 report | `.agent/REPORTS/2026-11-05-opencode-nemotron-3-5-super-vl-52-B5-0217.md` | 7 AGENDA_WIN v0 entries; gate 44/44; `assessor_llm: none` |
| B5-0218 report | `.agent/REPORTS/2026-11-07-opencode-nemotron-3-5-super-vl-57-B5-0218.md` | 13 CONFLICT_VARIANT v0 entries; gate 50/50; `assessor_llm: none`; CardEffects wiring deferred |
| CardEffects source | `b5ccg/src/b5ccg/engine/CardEffects.java` | `behaviourReferences()` at line 1899; zero references to the 20 card IDs (verified by grep) |
| Tripwire source | `b5ccg/src/b5ccg/engine/HeadlessUnimplementedTextTripwire.java` | Baseline 80 starter / 330 total (lines 136–137); re-derives coverage from engine registry |
| Census | `b5ccg/resources/census/effect-census.json` | `covered` flags not flipped for the 20 card IDs (verified by grep) |
| v0 effect data | `b5ccg/resources/effects/effects-v0.json` | Contains all 13 CONFLICT_VARIANT and 7 AGENDA_WIN entries with provenance |
| Gate class list | `b5ccg/compile.sh` lines 171–252 | Includes `B50217AgendaWinProbe` (line 211) and `B50218ConflictVariantBatchProbe` (line 212); 50 classes |
| EffectLoader | `b5ccg/src/b5ccg/engine/effect/EffectLoader.java` | Consumed only by probes and itself; no GameEngine/RulesEngine/GameController path |
| DECISIONS.md lane discussion | `docs/DECISIONS.md:3578–3601` | B5-0227 BLOCKED on B5-0217 data lane; tripwire baseline restated at 80/330 |
| AGENTS.md §4 Promotion | `AGENTS.md` section 4 | Gate required; DECISIONS entry required; probe requirement for behavior changes |
| AGENTS.md §5 Scopes | `AGENTS.md` section 5 | One writer per scope; append-ledger/flip-ledger required |
| AGENTS.md §1 Provenance | `AGENTS.md` section 1 | Reviewer independence by model family; unassessed_revision label |
| Authority Index | `docs/AUTHORITY_INDEX.md` | Source-of-Truth registry; effect data not registered as a domain |

---

*End of report. This document is an observation (`.agent/REPORTS/`), carries no authority, and must not be treated as a promotion or status change until the ledger and DECISIONS edits above are claimed, gated, and logged per AGENTS.md §4.*