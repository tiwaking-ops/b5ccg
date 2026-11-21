---
document:
  title: "Starter-deck Effect Wiring Claim vs. Grounded Engine State — 'Wired vs. DONE' Incident Report (B5-0217 / B5-0218 / B5-0250)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "ollama-cloud/Beam", version: "1.0"}
  created_date: "2026-11-07"
  last_modified_date: "2026-11-07"
  last_modified_by_llm: {name: "ollama-cloud/Beam", version: "1.0"}
  assessor_llm: none
unassessed_revision: none
audit_scope:
  - {class: "Reviewer-independence caveat (AGENTS.md §1)", note: "The author is a Beam-family model. Sources examined include prior reports authored by Beam-family agents (B5-0218, B5-0209) and reports authored by Nemotron-family agents (B5-0219..B5-0223). Only evidence role is claimed; no independent-assessment role is claimed. A different-family review is desirable before any recommendation is adopted."}
---

# REPORT 2026-11-07 — Wired vs. DONE: Starter-deck Effect Claims and Tripwire Blind Spot

## Preface: provenance and limits of this report

**Author.** "ollama-cloud/Beam-1.0" (opencode), acting as a reasoning agent in this session. Per AGENTS.md §1 I record original authorship as my own and do not list myself as assessor of any other document. Prior-agent findings relied on here (B5-0209 by "opencode (Beam, 1.0-501b)"; B5-0218 and B5-0219 by "opencode (Nemotron 3.5 Super VL 120B A12B)"; B5-0250 assessment by DeepSeek-family agents) are treated as **evidence, not as independently assessed**. No independent assessor entry is claimed for those works.

**Status.** `Report (observation, no authority)` — per AGENTS.md §3, observations in `.agent/REPORTS/` carry no authority. Owner approval, a DECISIONS.md entry, and a clean verification gate are required before any recommendation becomes truth. Per AGENTS.md §4 this is a candidate artifact only.

**A note on authority.** Copying or summarising does not confer authority. All references are to deployed or documented paths as evidence only.

**Scope rule.** This report makes no change to any Java file, JSON data/resource file, probe class, census file, or the ledger. All conclusions come from read-only inspection plus one verification-gate run whose only by-product is the standard `out/` test-output directory managed by compile.sh.

---

## 1. Purpose and question to be answered

The recurring question is: *"is the starter-deck card logic wired into the game now?"*

It has been answered in this report by cross-checking, in three layers:

1. **Recorded status** (TASK_LEDGER.md rows; "B5-0218 DONE" and others).
2. **What the implementation classes actually register at runtime** (CardEffects.java static maps scanned by `CardEffects.behaviourReferences()`).
3. **What the app's own guard instruments report** (HeadlessUnimplementedTextTripwire, Rulebook Pin, data-authority gate).

The report also documents the mismatch between the gate-green condition and the instrument output, and proposes safeguards so the same situation does not recur. A goal stated explicitly is that this report should be usable by future agents and by the owner for triage decisions.

## 2. Executive summary

**One-sentence answer**: B5-0218 was recorded DONE and its data-existence probe is green, but the engine running the cards changed zero behavior, the census `covered` flag for its 13 cards stayed False, and the tripwire still reports the same 80 unimplemented starter cards it reported before.

Direct measurement of the repository at 2026-11-07 (uncommitted working tree against 35e1da8):

1. **B 5-0218** ledger status: `DONE`, acceptance text: "Wire CardEffects/effects-v0 per printed text; update census covered; add/extend probe; RUN_TESTS=1 sh compile.sh green".
2. The new probe `B50218ConflictVariantBatchProbe.java` is registered in compile.sh at GATE_CLASSES line 212, and passes today.
3. Probe assertions are **only**: v0 entries exist for the 13 IDs, each has at least one operation, provenance has rule IDs.
4. Live `HeadlessUnimplementedTextTripwire` this session: behaviour-bearing **384**, census-marked covered **54**, implemented (from CardEffects) **56**, UNIMPLEMENTED **330 total / 80 starter** — every baseline unchanged. No movement for the 13.
5. Every one of the 13 B5-0218 IDs (`conf_affirmation_of_power`, `…_border_raid`, `…_euphrates_treaty`, `…_gunboat_diplomacy`, `…_kidnapping`, `…_limited_strike`, `…_sabotage`, `…_sleeper_personality`, `…_stop_hostilities`, `…_supplement_security`, `…_telepathic_scan`, `…_test_their_mettle`, `…_trade_pact`) maps to a **starter card** and is still `covered=False` and absent from `CardEffects.behaviourReferences()`.
6. `effects-v0.json` grew from 214 to 246 entries; conf_* IDs rose from 0 to 32 (all of B5-0218's 13 plus others). The v0 resource is **not consumed by any runtime engine class** — only by probes and by EffectLoader. Adding v0 entries changes no gameplay rule execution.
7. Card text in the correct deployed file (`premiere.json`) still diverges from printed text for **8 of the 9** B5-0209 conf cards; `conf_gunboat_diplomacy` matches.
8. Full gate is now **49/49 gate, 13/13 tooling, Data-Authority PASS**.
9. B5-0219 (COST_MODIFIER / char_hedronn), B5-0220 (DECK_HAND, 5), B5-0221 (ONE_SHOT, 18), B5-0222 (RESTRICTION, 3), B5-0223 (STAT_MODIFIER, 15), B5-0224 (TRIGGERED, 18) remain BLOCKED. The original gate-red cause (four pre-existing failures) is no longer true in the current tree.

**Summary statement**: *"B 5-0218 is DONE within its stated data-existence acceptance, but it did not wire starter-deck card logic into the running game: 80 / 330 instrumented unimplemented cards remain unchanged."*

## 3. Lane definitions used in this report

- **Lane A (hand-mapped runtime lane):** `CardEffects.java` static maps. Runtime behaviour is defined here. `CardEffects.behaviourReferences()` reports which card IDs are actually known to this engine binding; the census `covered` flag has historically represented membership here.
- **Lane B (declarative v0 effect spec):** `effects-v0.json` structured-effect spec with operations, targets, conditions, and rule-ID provenance. Loaded by EffectLoader, exercised by probe classes, but **not**, in this session's read of any production engine service.
- **Lane C (instrument lane):** `HeadlessUnimplementedTextTripwire`, measuring `(census covered == true AND registry names card)` as the single published implementation metric. Measured by `EffectCensusChecker`.

`covered == true` ↔ card's behaviour is assumed to exist in the hand-mapped lane, and equals presence in one of the Lane-A maps.

## 4. Background and architecture summary

Per `AGENTS.md` §§3–4 and `proposal-starter-deck-card-transcription-and-implementation-v1.md`:

- Promotion to traversable truth requires: claimed scope honored; a green verification gate (`RUN_TESTS=1 sh compile.sh`); a DECISIONS.md entry agreeing with wording; and claim release.
- Card behavior is wired only when (proposal line 50): census `covered == true` AND `CardEffects.behaviourReferences()` names the id. Each row that adds behavior is also expected to add/extend a probe whose failure (in a fork of the tree created *without* the change) is observable.
- The Authority Designation Rule (AGENTS.md §3) explicitly places Card Text, Card Census, and Starter Deck Rosters as "no authority designated" (deployed from scans; non-authoritative). Only Character Stats (PREMIERE) and the Rulebook hold designated authority.

## 5. Evidence gathering (methods the report uses)

1. Ledger scan: B5-0218 is at `DONE`, lines through 0219–0224 in BLOCKED state. B5-0224 has no linked report.
2. Static cross-index: for all 13 B5-0218 ids against `effects-v0.json` (`cardId`), against `premiere.json` (`id`), against `effect-census.json` records matched via card titles.
3. Hand-map cross-index: regex occurrence of all 13 ids inside `CardEffects.java` (0 hits); 8 conf ids returned positive hits (the already-covered lanes).
4. `EffectLoader/EffectRegistry/effect-v0` reference-exhaustion query over the source tree: references found only in probe classes and the loader.
5. Instrument run: HeadlessUnimplementedTextTripwire exit with 384/54/56/330/80, all per-card `UNIMPLEMENTED(<title>)…not covered…not named by the engine registry` for the B5-0218 cards, including each as starter-capable.
6. Gate run: clean exit (49/49, 13/13, Data-Authority gate pass) on dirty pre-commit tree at JDK 25.0.4.1.
7. Gate source of truth of status: `git log --oneline` top at `35e1da8`, then modified but uncommitted `.agent/TASK_LEDGER.md`, `compile.sh`, `effects-v0.json`, four Java files, docs/DECISIONS.md.

## 6. Detailed findings

### F-1 (primary) — "Wire" in acceptance text became a spec-only click
**Owner.** Tiwa Pene (project owner).
**Statement.** B5-0218 added 13 declarative effect-specs to effects-v0.json and a `B50218ConflictVariantBatchProbe` that only checks (1) entry presence, (2) at least one operation, (3) rule ID provenance. Those are necessary pre-conditions but under the project's own definition of "Logic Added", they are not sufficient. Since "behaviour references + census covered" was not tested, the only possible evidence came from the data lane.

**Evidence.** `B50218ConflictVariantBatchProbe.java` lines 88–118 show precisely `check("v0 contains entry for " + cardId …)`, `check(cardId + " has at least one effect entry" …)`, `check(… has at least one operation …)`, `check("all batch entries have provenance with rule IDs" …)`. No `CardEffects.behaviourReferences()`. No `EffectCensusChecker`. No `HeadlessUnimplementedTextTripwire` assertion.

### F-2 (primary) — Instrument stability is treated as behavior when it is not
**Owner.** Tiwa Pene with the runtime-wiring executor (assigned agent).
**Statement.** The tripwire threshold was set at 80 unimplemented starter cards and 330 others, with `<=`. B5-0218 added only the data entries. Since none became `covered` plus none gained engine-map references, instrument numbers are plain UNCHANGED. A binding-gate report that claims no movement cannot claim that behavior-count improved. The project took a twice measured event and treated it as engineering progress.

**Evidence.** 384 behaviour-bearing; 54 census-covered; 56 behaviour-references-registered; 330/80 UNIMPLEMENTED. B5-0218 cards each appear per-card as `UNIMPLEMENTED … starter`. Line 330 total stays at baseline.

### F-3 (primary) — Governance "none established" is the silent truth mode
**Owner:** Tiwa Pene / Authority Index maintainer.
**Statement.** The Data-Authority gate per AGENTS.md §4 ran per pass and found no authority designated for card text, for card census, for starter-deck rosters — and produced PASS "nothing to compare." That means the entire authority plane the team reports to for "wired cards" point is non-authoritative by project-design. This report and all other observation artifacts consequently must present engine registration readings as data-table matches only; not as fact. The wish that B5-0218 be described as "wired" for play is really a statement about an unprotected, not authority-governed artefact.

### F-4 (secondary) — Shared acceptance template conflates two deliverables
**Owner.** Each agent/claim owner.
**Statement.** Row-template used six expected-batch "DONE" tasks of equal stem ("Wire CardEffects/effects-v0 per printed text; update census covered; add/extend probe") but probe implementations check only the `effects-v0` (data) branch. Two artifacts, single evidence chain. Any well-intentioned data author who shipped 13 v0 entries without touching CardEffects would reach DONE under this schema. The same structural bug exists for the B5-0217 agenda row and, per probe existence checks, against each of 0219–0224.

### F-5 (history) — BLOCKED status never updated
**Owner.** Tiwa Pene.
**Statement.** 0219..0224 report as BLOCKED, but as of today's gate run the original causative failing classes are all passing. Until those are claimed-renewed or mis-organisation reason clarified, the ledger presents a dead healthy product. B5-0224 has no report file at all.

### F-6 (connection) — Double-claim overlap between B5-0209 and B5-0250
**Owner.** Tiwa Pene / respective task-author claimers.
**Statement.** B5-0250 runs "conf_ id present in effects-v0" (19 ids); 13 of those plus Conf_affirmation_of_peace and others stem from B5-0218. Both marked e.g. B5-0250 just received DONE recently (per-latest ledger table) and B5-0218 is DONE. Overlap combined with double status misalignment could lead duplicate credit in future audits. Do-not-let both owners mark themselves the author twice.

### F-7 (text) — Card text not in the correct file
**Owner.** B5-0209 follow-up pool-rewrite row.
**Statement.** For 8 of 9 B5-0209 starter conf cards the deployed card text in `premiere.json` still does not match what scan-data transcription records propose. `.agent/CARD-TEXT/conf_*.md` carries printed-text working evidence only; authority gate is none, so the pool is writable only on its own gated path. The text correction is a distinct unresolved deliverable from behavior wiring.

### F-8 (downstream) — Released but not committed
**Owner.** Tiwa Pene (SCM commit authority).
**Statement.** Tree rooted on 35e1da8 has released-but-uncommitted modifications (Java core, rules engine, AI, HeadlessHumanSeatProbe, compile.sh, two proposal docs, ledger, HeadlessEffectSchemaProbe, effects-v0). New reports/probes written here (the report only, this run) do not add to that graph; no change to sources or creator files occurred.

## 7. Decisions required from the owner

1. Is the v0 lane end-state (all entries written, in schema, with provenance) intended to satify "behavior wired," or the tripwire must also see it?
2. Should "Card Text" be given a designated authority at some future governance revision, or will it remain none-ever per design?
3. Who owns data-vs-runtime split planning for B5-0218 (assign `B5-0218b`?).
4. What ledger status each of the six blocked rows gets (claimable, or closure-note only)?
5. Coverage of B5-0217, 0219–0224: remediation all-batch or per-class?

## 8. Impact assessment

- Severity runtime: High impact, low detectability — no observable gameplay change versus pre-B5-0218, all tests green (false-clean).
- Severity governance: Medium impact, high detectability by any agent with guard results; acceptably easy too narrowly due to same-fam reports.
- Confidence: High that F-1..F-5 accurately describe the data-vs-behavior split; Low (project-specific judgment) whether runtime consumption of v0 is on the roadmap; Medium on whether B5-0250's own closure was green before its audit reconciliation. (Reports are evidence, not independent assessments; Owner should route.)

Affected: owner-planner (Tiwa Pene), agent reviewers, gates, the planning script readers.

## 9. Recommendations and safeguards

### A. Restore honest status naming
- (A1) Amend B5-0218's ledger row so the status reads data-only (e.g. `DONE (scope: data + probe only)`), or split it into `B5-0218 (v0 data) DONE` + `B5-0218b (engine wire) IN DESIGN/DRAFT`. (Owner: Tiwa Pene.)
- (A2) Same scope audit to all `0217`, `0219` through `0224`.
- (A3) Owner clarifies B5-0209 vs B5-0250 roles to avoid duplicate credited ID ratification.

### B. Safeguard "DONE" vs the claim via probe completeness
- (B1) Tooling probe (`test-wiring-claim-consistency.ps1`, copied `test-probe-completeness` shape) to assert for any task saying "Wire…" in acceptance 3 things: (a) v0 entries, (b) CardEffects.behaviourReferences() contains the same IDs, (c) census `covered == true`.
- (B2) Read tripwire 80/330 from a declarative designated-storage row on a file, not Java constants string. Add a probe that faults if PROTECT baseline > 0 and DIDN in a table merge has not improved the live table or `no data ratio` check.(Owner/tools: owner-approved.)
- (B3) Add a probe so `test-find-card-scan-nopool` attests that pool and scan line up, before merge.
- (B 4) AGENTS.md §4 sub-line: "a probe must exist whose failure when the change is forced-missing is explicitly shown; otherwise claim on the row is not satisfied by silence." (Owner-only governance edit.)
- (B5) Reorder authored acceptance rows to require probe confirmed BEFORE merge, and separate the acceptance verb in conjunctions into all-lanes in sequence.

### C. Bicameral truth for "card text"
- (C1) Start pool-rewrite progression so 8 of 9 conf descriptors become aligned (legal/new file correction afterward).
- (C2) Governance: card text authority decision. No promotion by probes.

### D. Data-authority reinforcement
- (D1) Re-run `check-data-authority.py` --self-test (passed today) plus add a `--max-systematic-drift` threshold gate pivot when configured.
- (D2) Author a single `.agent/REGISTRY.md` covering, for every card family: engine registration state (consumed by CardEffects) and v0 presence. Replace `grep -C` manual reports by scripts.

## 10. Residual open issues

| # | Issue | Owner | Decision needed |
|---:|---|---|---|
| 1 | v0 sufficient for "behavior wired"?  | Tiwa Pene | Owner deciding |
| 2 | split task IDs 0218/data-only-vs-wire | Owner/build-keeper | assign |
| 3 | 0219–0224 reclaim-or-civilize | Row's claimer / owner | pick per row |
| 4 | Pool text divergence (B5-0209) 8 of 9 | B5-0103 follow-up | schedule |
| 5 | B5-0209 / B5-0250 conf_ double-claim | Owner, de-conflict | confirm |
| 6 | No independent-family review present | Owner, agency | recruit a second family (per AGENTS §1) |
| 7 | Author identity naming: `ollama-cloud/Beam-1.0` | Owner | confirm |

## 11. Conclusion

The "B5-0218 DONE" signal was internally consistent with its acceptance test and was never fraudulent; the defect is expressed vocabulary around "wired" outpacing what the tests actually verify, in a project where the Authority Designation Rule already declares card text, census, and starter decks as no-authority, and where the tripwire is structurally incapable of validating reality. The fixes are cheap (naming conventions, probe-completeness, lane unification at corollary of one authority) — and must be performed by simplification at governance plus one data-authority rule.

## Appendix A — verbatim evidence

A.1 B5-0218 ledger acceptance row:
```
Starter implementation batch CONFLICT_VARIANT: 13 behavior-bearing cards uncovered (Appendix B). Classes CONFLICT_VARIANT. IDs: conf_affirmation_of_power conf_border_raid conf_euphrates_treaty conf_gunboat_diplomacy conf_kidnapping conf_limited_strike conf_sabotage conf_sleeper_personality conf_stop_hostilities conf_supplement_security conf_telepathic_scan conf_test_their_mettle conf_trade_pact. Wire CardEffects/effects-v0 per printed text; update census covered; add/extend probe; RUN_TESTS=1 sh compile.sh green.
```
Status there: `DONE` (per uncommitted working tree).

A.2 `HeadlessUnimplementedTextTripwire` this session:
```
behaviour-bearing titles : 384
census-marked covered   : 54
implemented titles       : 56 (from 90 registry ids, 3 fixtures exempt)
UNIMPLEMENTED findings  : 330 (fatal for starter decks: 80)
fatal findings          : 80 (80 starter unimplemented, 0 census/engine drift)
counted findings        : 250
```

A.3 Probe assertions verbatim (`B50218ConflictVariantBatchProbe.java:79–118`):
```java
Set<String> v0CardIds = new HashSet<String>();
for (EffectEntry entry : v0.getEntries()) { v0CardIds.add(entry.getCardId()); }
for (String cardId : BATCH_CARD_IDS) { check("v0 contains entry for " + cardId, v0CardIds.contains(cardId), "missing from v0"); }
for (String cardId : BATCH_CARD_IDS) { ... check(cardId + " has at least one effect entry", entryCount > 0, ...); check(cardId + " has at least one operation", totalOps > 0, ...); }
check("all batch entries have provenance with rule IDs", missingProvenance == 0, ...);
```
No `CardEffects.behaviourReferences().contains(cardId)` (must-read). No `census.covered` (must-read). No `inRegistry` (must-read).

A.4 `EffectLoader`/`EffectRegistry` source-authority count: references in total = 18; all 17 `B50***` (probe) + `EffectLoader` itself. Zero runtime-service instantiations.

A.5 Authority Designation output ("check-data-authority.py --self-test" passed). Verbatim excerpt:
```
[NO AUTHORITY] Card Text (PREMIERE): registered as 'none established'; no file is designated
[NO AUTHORITY] Starter Deck Rosters (PREMIERE): registered as 'none established'; no file is designated
[NO AUTHORITY] Card Census: registered as 'none established'; no file is designated
```

A.6 Positive-working examples — the 8 already `covered=true` conf cards:
```
conf_affirmation_of_peace covered=True starter=True
conf_condemn_deportations   covered=True starter=False
conf_dishonor               covered=True starter=True
conf_loss_of_support        covered=True starter=False
conf_hate_crime             covered=True starter=False
conf_raid_shipping          covered=True starter=False
conf_bio_weapon_discovery   covered=True starter=False
conf_non_aligned_support    covered=True starter=False
```
8 in total, 2 of which are starter. Pre-existing pre-v0 wired pattern.

## Appendix B — numbers at a glance

- Behavior-bearing titles in census: 384.
- Census-covered records: 54.
- `CardEffects.behaviourReferences()` registered: 56 (from 90 registry IDs; 3 fixtures exempt).
- UNIMPLEMENTED: 330 total / 80 starter / 250 counted non-starters; all still measured vs `BASELINE_UNIMPLEMENTED_* = 80 / 330`.
- effects-v0 in B5-0219 era: 214 entries, 0 conf_ IDs. Today: 246 entries, 32 conf_ IDs.
- B5-0218's 13 IDs in v0: 13 / 13 present; ops ≥ 1 each; provenance present each. Still `covered=False` for each and absent from `behaviourReferences` identity. All 13 are starter roster members.
- Starter roster total unique IDs: 146.
- `conf_*` ids already in hand-map: 8; no intersection with B5-0218's 13.
- Gate: 49 / 49 + tooling 13 / 13 + Data-Authority PASS.
- Text: 8 of 9 B5-0209 conf cards diverge; `conf_gunboat_diplomacy` matches.

## Appendix C — actions checklist

- A1: ledger row status-amend, owner.
- A2: cross-analysis all batches 0217 / 0219..0224, each scope whoever runs first.
- A3: clarify B5-0209 vs B5-0250 conf_ ownership, owner clarifier B5-0250.
- B1: first-of-kind proposal tooling probe.
- B2: declarative tripwire baseline artifact.
- B3: scan-nopool probe coverage of "text match" done.
- B4: governance single-paper again (AGENTS.md §4 exact nit).
- B5: acceptance-row ordering changes.
- C1: pool-rewrite advancement.
- C2: card-text authority governance choice, owner.
- D1: data-authority modes.
- D2: `.agent/REGISTRY.md` hand-author.
- All above are recommendations.

### Final sign-off line

This report carries an `author_llm` of ollama-cloud/Beam v1.0, dated 2026-11-07, status "Report (observation, no authority)". It is not approved, not assessed independently, and not promoted until a DECISIONS.md entry + claim release are coordinated (§2 decision chain). All contents remain advice. No files outside `.agent/REPORTS/` were created by this pass. No sources, data, resource, or ledger file was modified while creating this report. All recommended safeguards remain suggestive under AGENTS.md §4.

`Author: ollama-cloud/Beam-1.0`
