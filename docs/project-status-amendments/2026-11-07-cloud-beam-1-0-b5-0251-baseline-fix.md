---
document:
  title: "Amendment artifact - B5-0251 tripwire baseline arithmetic (starter-unimplemented 80 -> 60, total 330 -> 310)"
  status: "Candidate amendment artifact (reference-only; no ledger, source, resource, or probe file edited by this pass)"
provenance:
  author_llm: {name: "opencode (MiMo-V2.6-Flash Free)", version: "mimo-v2.6-flash-free"}
  created_date: "2026-11-07"
  last_modified_date: "2026-11-07"
  last_modified_by_llm: {name: "opencode (MiMo-V2.6-Flash Free)", version: "mimo-v2.6-flash-free"}
  assessor_llm: none
  unassessed_revision: none
correction:
  field: "B5-0251 tripwire starter-unimplemented baseline"
  quoted_by_remediation_request: "re-baseline tripwire starter-unimplemented 80 to 67 and total 330 to new measured value"
  live_ledger_text_2026_11_07: "re-baseline tripwire starter-unimplemented 80 to 60 and total 330 to 310"
  corrected_value: "{starter_unimplemented: 60, total_unimplemented: 310}"
  rule: "The '80 to 67' text quoted by the remediation request exists nowhere in this repository (grep for '80 to 67' across .agent/, docs/, b5ccg/: 0 hits as of 2026-11-07). Nothing in .agent/TASK_LEDGER.md is amended: the live B5-0251 row already records the correct values, and AGENTS.md section 5 forbids in-place ledger edits. This artifact establishes the corrected arithmetic independently and is the stable cross-reference target for docs/DECISIONS.md. Any present or future document that cites a 67-card starter-unimplemented baseline for B5-0251 is wrong and should be corrected to cite this file instead."
---

# AMENDMENT 2026-11-07 - B5-0251 baseline arithmetic: corrected starter-unimplemented value is 60, not 67

## 1. What was requested, and what the tree actually contains

The owner's remediation request (2026-11-07, deliverable D1) states that
B5-0251's acceptance text "currently reads 're-baseline tripwire
starter-unimplemented 80 to 67 and total 330 to new measured value'" and asks
for a stable amendment artifact recording the correct reduction of 80 -> 60.

Measured against the working tree at 2026-11-07:

1. The live `.agent/TASK_LEDGER.md` B5-0251 row reads (verbatim, task cell):

   > Behavior lane: wire the 13 CONFLICT_VARIANT (B5-0218) and 7 AGENDA_WIN
   > (B5-0217) cards into CardEffects/AI/Rules, flip census covered=true,
   > **re-baseline tripwire starter-unimplemented 80 to 60 and total 330 to
   > 310**. Engine registration and census covered were explicitly deferred
   > under B5-0217/B5-0218 (declarative v0 data lane only). This row owns the
   > deferred behavior claim. Acceptance: CardEffects.behaviourReferences()
   > includes all 20 card IDs; census covered=true for all 20 titles;
   > HeadlessUnimplementedTextTripwire starter baseline updated to measured new
   > value; RUN_TESTS=1 sh compile.sh green.

2. A repository-wide search for the string `80 to 67` across `.agent/`,
   `docs/`, and `b5ccg/` (markdown, Java, shell, JSON) returns **0 hits**.

**Conclusion.** The premise text ("80 to 67") does not exist anywhere in this
repository. There is nothing in the ledger to correct: the row already carries
the correct arithmetic. This artifact therefore does NOT edit the ledger row
(AGENTS.md section 5; the remediation request itself forbids in-place edits).
It records, with independent enumeration, that 60 (starter) and 310 (total)
are correct, and it invalidates the 67 figure for every future reader.

## 2. The corrected arithmetic, from independent enumeration (not copied)

The 80-card pre-B5-0251 starter-unimplemented baseline decomposes into exactly:

* **13 CONFLICT_VARIANT cards (B5-0218 batch):** conf_affirmation_of_power,
  conf_border_raid, conf_euphrates_treaty, conf_gunboat_diplomacy,
  conf_kidnapping, conf_limited_strike, conf_sabotage,
  conf_sleeper_personality, conf_stop_hostilities, conf_supplement_security,
  conf_telepathic_scan, conf_test_their_mettle, conf_trade_pact.
* **7 AGENDA_WIN cards (B5-0217 batch):** agenda_alliance_of_races,
  agenda_finish_the_war, agenda_knowledge_is_power, agenda_never_again,
  agenda_peace_in_our_time, agenda_power_politics, agenda_revenge.

That is **20 wired cards** (13 + 7). The residual set is:

* **60 starter cards** = the exact union of the B5-0219..B5-0224 batch id
  lists (B5-0219: 1, B5-0220: 5, B5-0221: 18, B5-0222: 3, B5-0223: 15,
  B5-0224: 18; 1+5+18+3+15+18 = 60, no duplicates, all 60 ids resolve in
  `b5ccg/resources/cards/premiere.json`). Set difference in both directions:
  empty.

So **80 = 20 wired + 60 residual**, and the corrected baseline is
**starter-unimplemented 80 -> 60**, with the total **330 -> 310**
(310 = 250 counted non-starter findings + 60 starter findings, extended by the
B5-0251 re-baseline; the non-starter counted set is unchanged at 250).

## 3. Instrument confirmation (2026-11-07, working tree)

`HeadlessUnimplementedTextTripwire` run standalone against the current tree:

```
behaviour-bearing titles : 384
census-marked covered   : 74
implemented titles       : 76 (from 110 registry ids, 3 fixtures exempt)
UNIMPLEMENTED findings  : 310 (fatal for starter decks: 60)
fatal findings          : 60 (60 starter unimplemented, 0 census/engine drift)
counted findings        : 250
```

The new `HeadlessWiredStarterCardDriftProbe` (2026-11-07, compiled but NOT yet
registered in compile.sh GATE_CLASSES - registration sequencing is the
owner's, per the B5-0251 agent's note) reports over all 102 behaviour-bearing
starter census records: `covered == inRegistry` for every record (42 covered,
42 in registry, drift 0), exit 0.

Every number above is consistent with 80 -> 60 and 330 -> 310. No
measurement in this session produced a 67 anywhere.

## 4. Two citation-hygiene notes forced by the request text

1. **"per F-11" does not resolve.** The source incident report
   (`.agent/REPORTS/2026-11-07-opencode-beam-12-wired-vs-done.md`) numbers its
   detailed findings F-1 through F-8 only; F-11 does not exist. The evidence
   that supports the 80->60 correction is **F-2** (instrument stability treated
   as behavior) with F-1 (the wire-claim that became a spec-only change). This
   artifact deliberately does not cite "F-11" as if it existed.
2. **Filename token.** The owner-specified filename carries the token
   `cloud-beam-1-0`, which matches the source report's author naming
   ("ollama-cloud/Beam-1.0"). The artifact is authored by
   opencode (MiMo-V2.6-Flash Free), agent id `opencode-mimo-v2-6-flash-free-01`
   - see provenance. The filename is retained verbatim because the owner's
   deliverable list names this exact path.

## 5. Directory provenance

`docs/project-status-amendments/` did not exist before this pass (path test:
False; the string `project-status-amendments` appears nowhere in `docs/` or
`AGENTS.md`). The directory is created here on the owner's explicit instruction
which describes it as a "project convention"; the convention evidence is this
creation itself, not a prior practice. Logged as an ambiguity in the
companion remediation report.

## 6. Cross-references

* `docs/DECISIONS.md` - the 2026-11-07 lane-split entry (B5-0217/B5-0218) and
  the B5-0251 behaviour-lane entry; a new reconciliation-extension entry
  pointing back to this file is appended in the same remediation pass.
* `docs/project-status-amendments/2026-11-07-opencode-mimo-v2-6-flash-free-01-B5-0219..0224-reworded.md`
  - the residual-60 remediation-row rewording proposals (D2), which inherit the
  corrected baseline established here.
* `.agent/TASK_LEDGER.md` - rows B5-0217 through B5-0251 (read-only reference;
  no row was edited, appended, or flipped by this pass).
* `.agent/REPORTS/2026-11-07-opencode-beam-12-wired-vs-done.md` - source
  incident report (evidence; status "Report (observation, no authority)").

## 7. Sign-off line

Authored by opencode (MiMo-V2.6-Flash Free) v `mimo-v2.6-flash-free`,
agent id `opencode-mimo-v2-6-flash-free-01`, 2026-11-07. Status: candidate
amendment artifact, reference-only. No different-family reviewer was available
in this pass (AGENTS.md section 1), so the artifact is recorded as an
`unassessed_revision` and carries `assessor_llm: none`. It changes no ledger,
source, resource, or probe file; the full verification-gate evidence for this
remediation pass lives in the companion
`.agent/REPORTS/` report, not here.
