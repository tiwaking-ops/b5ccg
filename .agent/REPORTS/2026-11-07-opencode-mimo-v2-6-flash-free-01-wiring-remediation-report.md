---
document:
  title: "Wiring remediation report - restoring honesty between ledger status, acceptance text, and behavior wiring (B5-0217..B5-0251)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (MiMo-V2.6-Flash Free)", version: "mimo-v2.6-flash-free"}
  created_date: "2026-11-07"
  last_modified_date: "2026-11-07"
  last_modified_by_llm: {name: "opencode (MiMo-V2.6-Flash Free)", version: "mimo-v2.6-flash-free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (MiMo-V2.6-Flash Free)", version: "mimo-v2.6-flash-free"}, date: "2026-11-07", change: "initial creation (single-session remediation pass D0-D7)", note: "authored by this agent and NOT independently assessed; no different-family reviewer was available in this pass (AGENTS.md section 1)"}
scope_note: "Implements deliverables D0-D7 from the owner request of 2026-11-07, following the source incident report .agent/REPORTS/2026-11-07-opencode-beam-12-wired-vs-done.md (read as evidence, no authority). No probe authored here was promoted into the gate suite; registration timing stays with the owner per the B5-0251 agent's attach-after-behavior-wires note."
---

# Wiring remediation report (agent id `opencode-mimo-v2-6-flash-free-01`, 2026-11-07)

## 1. Authority posture of this pass

* The source incident report (Beam-family author) is evidence only; nothing here
  records any outside agent's work as independently assessed. No `assessor_llm`
  entry is claimed by this pass anywhere (see §9.5).
* Every artifact authored by this pass carries full provenance front matter and
  `assessor_llm: none` + an `unassessed_revision` record.
* `docs/AUTHORITY_INDEX.md`'s designated authoritative files were not touched;
  only the three owner-named non-authoritative domains gained append-only
  cross-reference lines.

## 2. Executed / prepared-only / intentionally not executed

**Executed (with artifacts):** D0 recon + compile-only gate; D1 baseline
amendment artifact; D2 reworded acceptance-template artifact; D3 both probes
(new drift probe authored; DoneRowBehaviorCheckProbe hardened); D4 DECISIONS
entry appended via `.agent/tools/new-decisions-entry.ps1` (tool-verified, 0
unresolved citations); D5 `.agent/REGISTRY.md` + 3 AUTHORITY_INDEX
cross-reference annotations; D6 single full gate run + standalone instrument
runs + this report.

**Prepared but NOT executed (owner's call, by design):** registration of
`HeadlessWiredStarterCardDriftProbe` in `b5ccg/compile.sh` GATE_CLASSES (D3/D5
explicitly withhold this); any status change to ledger rows B5-0219..B5-0224
(D2 is proposal-only); any disposition of the B5-0217/B5-0218 rewording beyond
the existing 2026-11-06 ledger wording plus the artifact linkage (D4c).

**Intentionally not executed (safety / §4):** no commit, no staging, no ledger
append or in-place edit of any kind; no adoption of the unresolvable request
fragments "80 to 67" and "per F-11" (recorded as absent, §9.1-9.2); no claim of
independent assessment of any outside agent's work; no run of the gate a
second time (exactly one RUN_TESTS=1 run, §4).

## 3. Ground truth, end of pass (all instruments re-run 2026-11-07)

**Post-changes tripwire** (`b5ccg.engine.HeadlessUnimplementedTextTripwire`,
standalone, capture `.agent/tmp/tripwire_post_changes.txt`, exit 0, RESULT: PASS,
12 checks, 0 failures):

```
behaviour-bearing titles : 384
census-marked covered    : 74
implemented titles       : 76 (from 110 registry ids, 3 fixtures exempt)
UNIMPLEMENTED findings   : 310 (fatal for starter decks: 60)
census/engine drift      : 0
fatal findings           : 60 (60 starter unimplemented, 0 census/engine drift)
counted findings         : 250
```

Formatted starter-unimplemented list per class (60 total; verbatim per-title
lines live in the capture file):

| Class (ledger batch) | Count | Titles |
|---|---:|---|
| COST_MODIFIER (B5-0219) | 1 | Hedronn |
| DECK_HAND (B5-0220) | 5 | Early Warning, Hidden Knowledge, Personal Involvement, Prophecy, Underworld Connections |
| ONE_SHOT (B5-0221) | 18 | Decisive Tactics, Declaration of War, For the Good of All, Hunted, Level the Playing Field, Medical Assistance, Personal Sacrifice, Popular Support, Renowned Victory, Repairing the Past, Rivalry, Secondary Experience, Short Term Goals, Support Babylon 5, The Price of Power, Victory in My Grasp, You Are Not Ready, You Know My Reputation |
| RESTRICTION (B5-0222) | 3 | General Hague, Ta'Lon, Vir Cotto |
| STAT_MODIFIER (B5-0223) | 15 | Book of G'Quan, Centauri Captain, Fleet Support Base, Human Captain, Kalain, Lyta Alexander, Minbari Captain, Minbari Telepath, Na'Kal, Na'Toth, Narn Captain, Psi Bodyguard, Shal Mayan, Susan Ivanova, Upgraded Defenses |
| TRIGGERED (B5-0224) | 18 | Carn Mollari, Centauri Prime, Crystal Cities, Draal, Earth, Frederick Lantz, Kha'Mak, Lady Morella, Lennier, Mars Colony, Michael Garibaldi, Minbar, N'Grath, Narn Homeworld, Psi Corps Intelligence, Quadrant 14, Ragesh III, Stephen Franklin |

1+5+18+3+15+18 = 60, and the set equals exactly the union of the
B5-0219..B5-0224 ledger id lists (both set differences empty -
`.agent/tmp/wiring_matrix_output.txt` check lines).

**The tripwire's own closing checks:** "the census's covered flag agrees with
the engine registry" PASS; "no NEW unimplemented cards since the baseline
(310 now, baseline 310)" PASS; "no NEW unimplemented starter-deck cards since
the baseline (60 now, baseline 60)" PASS.

**New drift probe (D3a)** `HeadlessWiredStarterCardDriftProbe`, standalone:
PASS, exit 0 - 102 behaviour-bearing starter census records, 42 covered and
42 registry-resolved, `covered == inRegistry` for every record, drift 0
(capture `.agent/tmp/d3a_drift_probe.txt`).

## 4. The single full gate run (D6)

One `RUN_TESTS=1` run, `b5ccg/compile.sh`, staged JDK 25.0.4.1 `javac --release 8`
on PATH (verified `javac 25.0.4.1`; the legacy path javac 1.8.0_292 cannot drive
the build). Capture: `.agent/tmp/gate_run_output.txt`. **Exit code: 0.**

* Gate classes: **51 passed, 0 failed (of 51 gate classes run)**;
  "Verification passed (all 51 gate classes)".
* Tooling probes: **13 passed, 0 failed**; coverage "13 of 13 declared probes ran".
* Data-Authority Gate: `[PASS] Data-Authority Gate PASSED` (Character Stats
  PREMIERE [OK] 4/4 match; the four "None established" domains correctly
  registered as nothing to compare; Authority Designation self-test PASS inside
  the gate).
* The registered `b5ccg.engine.HeadlessDoneRowBehaviorCheckProbe` ran inside
  this gate in its NEW edited form: PASS (227ms). The new
  `HeadlessWiredStarterCardDriftProbe` is NOT in GATE_CLASSES and did not run in
  the gate (verified by grep over the capture: exactly one match, the DoneRow
  line) - matching the restriction that neither 2026-11-07 probe may be
  registered by this pass.

No other gate run of any kind (red, re-run, or tooling) was performed by this
pass; all other probes were executed standalone, §5.

## 5. Per-probe standalone exit codes (every authored probe runnable, per D6 rule)

| Probe | Invoked how | Result | Exit |
|---|---|---|---|
| `HeadlessWiredStarterCardDriftProbe` (D3a, NEW, unregistered) | `java -cp out b5ccg.engine.HeadlessWiredStarterCardDriftProbe` | PASS: 102 starter records, 42 covered == 42 in registry, drift 0 | **0** |
| `HeadlessDoneRowBehaviorCheckProbe` (D3b, EDITED, registered) | standalone before gate + inside gate | PASS, 4 checks; pool = 446 premiere ids read once from source `resources/cards/premiere.json`; 0 excluded id-like tokens; 4 behavior-claiming rows found (B5-0217, B5-0218, B5-0251, B5-0252), all resolve | **0** |
| `HeadlessUnimplementedTextTripwire` (observation instrument) | standalone, post-changes | PASS, 12 checks, 0 failures (§3) | **0** |
| `check-data-authority.py --self-test` (D6 standalone) | `python .agent/tools/check-data-authority.py --self-test` | PASS: proven red state (4 rejected fixtures, 2 accepted) | **0** |
| D3b exclusion-note firing path | demonstrated on synthetic text (`de_char_gkar`, one of the 35 registry ids with no premiere twin fires the EXCLUDED line; `RUN_TESTS`, `B5-0219`, `effects-v0` stay silent) | demonstrated | - |

Evidence captures: `.agent/tmp/d3a_drift_probe.txt`, `.agent/tmp/d3b_done_row_probe.txt`.

## 6. B5-0217 / B5-0218 acceptance text vs v0 vs engine delta

Verbatim ledger rows: `.agent/tmp/ledger_rows_b5-0217_0252.txt`.

* **Original text (pre-2026-11-06):** claimed one undifferentiated deliverable
  ("Wire CardEffects/effects-v0 per printed text; update census covered; ..."),
  which a data-lane-only delivery could satisfy as written. This is source-report
  finding F-1 with F-2 (engine-claim language, instrument stability mistaken for
  behavior).
* **The strategy-level amendment (DECISIONS 2026-11-07 lane-split entry, 3783):**
  declared the two lanes separate; B5-0217/B5-0218 retro-own the data lane;
  B5-0251 opened as the behaviour-lane row.
* **Post-B5-0251 state measured today (both lanes verified):**

| Vote | Instrument | B5-0217 (7 ids) | B5-0218 (13 ids) | B5-0251 (20-id union) |
|---|---|---|---|---|
| 1. row stands with behavior claim | ledger text (quote of record) | yes | yes | yes |
| 2. declarative v0 presence | `effects-v0.json` ids | 7/7 | 13/13 | 20/20 |
| 3. engine registration | `CardEffects` registry ids | 7/7 | 13/13 | 20/20 |
| 4. census covered | `effect-census.json` | 7/7 | 13/13 | 20/20 |

(capture `.agent/tmp/vote_check_output.txt`; the registry/covered halves also
checked by the wiring matrix's "B5-0217 + B5-0218 ids = 20 ; all in registry =
True ; all census-covered = True".)

* **Delta over time:** implemented titles 56 -> 76 and covered 54 -> 74
  attributed to B5-0251 in its ledger row/DECISIONS entry; today's instruments
  confirm the after-state (76/74, §3). The residual starter set moved 80 -> 60;
  the remaining 60 is exactly the B5-0219..B5-0224 block (§3 table).
* **Status texts today:** the B5-0217/B5-0218 ledger rows carry the
  2026-11-06 data-lane rewording plus an explicit deferral note; the behavior
  claim lives (and is verified) under B5-0251. Text and ground truth are aligned
  for all three rows. No row was edited by this pass.

## 7. Artifacts produced by this pass (all uncommitted, working tree only)

| Deliverable | Artifact |
|---|---|
| D1 | `docs/project-status-amendments/2026-11-07-cloud-beam-1-0-b5-0251-baseline-fix.md` (correction: starter-unimplemented 80 -> 60, total 330 -> 310; "80 to 67" absent from repo; F-11 non-existent; `cloud-beam-1-0` filename token explained; directory provenance) |
| D2 | `docs/project-status-amendments/2026-11-07-opencode-mimo-v2-6-flash-free-01-B5-0219..0224-reworded.md` (per-row current text quoted verbatim + proposed data-lane and behaviour-lane templates; verified per-row pool-type mixes from premiere.json `type`: 0219 CHARACTER 1; 0220 AFTERMATH 1/ENHANCEMENT 1/EVENT 3; 0221 AFTERMATH 6/EVENT 12; 0222 CHARACTER 3; 0223 CHARACTER 11/ENHANCEMENT 4; 0224 CHARACTER 9/ENHANCEMENT 1/GROUP 1/LOCATION 7; probe plans for both lanes) |
| D3a | `b5ccg/src/b5ccg/engine/HeadlessWiredStarterCardDriftProbe.java` (Java 8, stdlib-only; exit 1 on any drift, exit 2 on IO error) |
| D3b | `b5ccg/src/b5ccg/engine/HeadlessDoneRowBehaviorCheckProbe.java` (premiere-pool-restricted `extractCardIds` with one-read cache + classpath fallback, per-row EXCLUDED note, exit-2 unreadable-ledger/pool contract; narrowing declared, not silent) |
| D4 | `docs/DECISIONS.md` append (tool-verified 4838 chars, +4844 bytes, citation check 0 unresolved, exit 0), citing RB:IV/conflict-cards and RB:IV/agenda-cards (both present in `docs/RULE_INDEX.md` lines 119/116), containing the required verbatim lane-split sentence, the 20-card closure, 80 -> 60, and the amendment-linkage note |
| D5 | `.agent/REGISTRY.md` (per-class lane inventory, every figure check-line backed) + 3 append-only cross-reference lines in `docs/AUTHORITY_INDEX.md` (Card Text PREMIERE, Starter Deck Rosters PREMIERE, Card Census) |
| D6 | this report; captures under `.agent/tmp/` (gate_run_output, tripwire_post_changes, d3a/d3b probe outputs, vote_check_output, wiring_matrix_output) |

Scratch only (machine-local, referenced as evidence, not artifacts):
`.agent/tmp/{wiring_matrix.py,vote_check.py,registry_ids.txt,d4_decisions_body.md,ledger_rows_*.txt}`.

## 8. Safeguards 1-8 (answers)

1. **Observation-only correctness for D0/D6.** D0 performed reads + compile-only
   (`sh compile.sh`, exit 0, 276 sources) and wrote nothing outside `.agent/tmp/`.
   D6's report-creation phase wrote only `.agent/tmp/` captures and this report
   file - no Java, data, resource, census, or ledger writes during report
   creation. Across the whole pass, the only `b5ccg/src/` writes are the two D3
   probe files (§2); `git status` tracked-modification set (§7 capture in the
   session record) contains no file modified by this pass.
2. **4-vote verdict on every behavior-claiming row.** All rows the probe flags
   (B5-0217, B5-0218, B5-0251) return **both** v0 presence and engine
   registration (and census coverage) for every claimed id, 20/20 union (§6).
   B5-0252's ledger row claims tooling, not card behavior; its claim (probe
   registered in GATE_CLASSES, runs in the gate) is directly confirmed by §4's
   gate output line.
3. **Baseline correction about the non-existent requested value.** The request's
   quoted "80 to 67" text exists nowhere in the repository (grep across
   `.agent/`, `docs/`, `b5ccg/`: 0 hits); the live ledger already read
   "80 to 60 ... 330 to 310". No ledger edit was needed or made; the amendment
   artifact records the corrected arithmetic and invalidates 67 for future
   readers.
4. **Baseline as a per-problem calculation.** The corrected value is NOT copied
   from any document: 80 = 20 wired (13 CONFLICT_VARIANT + 7 AGENDA_WIN) + 60
   residual, and the residual 60 is independently computed as the exact union of
   the six batch id lists, all resolving in `premiere.json`, no duplicates; the
   tripwire independently measures 60/310. Both computations agree.
5. **HTML snapshot is not a promotion path.** Any rendered or exported snapshot
   (HTML or otherwise) of this or any report is presentation for comparison only;
   promotion of any proposal or status change runs solely through AGENTS.md §4:
   claimed scope, verification gate exit 0, DECISIONS entry, claim release. No
   snapshot was read or produced in this pass.
6. **Exit-0-subset rule.** `HeadlessDoneRowBehaviorCheckProbe`'s claim pool is
   the `premiere.json` id set - a **declared narrowing** (35 of the 110 registry
   ids, e.g. `de_char_gkar`, have no premiere twin and are outside the pool). Its
   exit 0 therefore means "no violation found within the declared subset", never
   total coverage; every excluded id-like token on a scanned row is printed
   ("EXCLUDED (not a premiere id, not checked)"), and an unreadable ledger or
   pool exits 2 per the documented contract, so silence cannot fake success.
   This narrowing is also logged as an open issue (§9.4).
7. **No mixing of gate and standalone numbers.** §4's numbers (51 gate classes,
   13 tooling probes) come only from the one gate run and label only the
   registered probe as gate-executed; §5's standalone exit codes are labeled
   standalone. The new drift probe is reported exclusively as standalone exit 0;
   the gate's 51 does not include it.
8. **REGISTRY.md vs AUTHORITY_INDEX.md authority mismatch.** There is none.
   `.agent/REGISTRY.md` sits under `.agent/`, which the Authority Designation
   Rule excludes from holding authoritative data, and it claims no authority
   ("Report-equivalent observation, candidate, no authority"); the three
   annotated AUTHORITY_INDEX domains remain "None established"/derived with
   their designated positions unchanged; the annotations only point at REGISTRY
   as an observation source. One discrepancy *is* recorded: the request's
   done-checklist mentioned "the 5 additional sections" while the deliverable
   text names exactly three; this pass annotated exactly those three
   (§9.7).

## 9. Open Issues and logged ambiguities (D7)

1. **D1 premise mismatch.** The request's premise text ("80 to 67") does not
   exist in the repository; the live B5-0251 row already carries the correct
   arithmetic. The amendment artifact was still produced (as ordered) and states
   this honestly.
2. **"F-11" does not exist.** The source report numbers its findings F-1..F-8;
   the finding supporting F-2's baseline story is F-2 itself. "F-11" was not
   adopted anywhere; nothing cites it as if it existed.
3. **Filename token `cloud-beam-1-0`.** The D1 artifact filename retains the
   owner-specified token verbatim (it matches the source report's author naming
   "ollama-cloud/Beam-1.0"), while the artifact's authorship is
   opencode (MiMo-V2.6-Flash Free); the mismatch between filename and author is
   explained inside the artifact's front matter and section 4.
4. **Deluxe-claim narrowing in the hardened D3b probe** (pre-existing exposure,
   kept as declared, made visible): behavior claims made via deluxe-only ids are
   outside the premiere-pool pool-of-record and are surfaced as EXCLUDED lines,
   not silently dropped and not followed. Full deluxe coverage would need a
   second pool source and is the owner's sequencing call.
5. **No different-family reviewer.** No independent assessment exists for ANY of
   this pass's artifacts or for the source report author's work (AGENTS.md §1
   family-independence). All artifacts carry `assessor_llm: none` +
   `unassessed_revision`. The B5-0217/B5-0218/B5-0251/B5-0252 ledger rows and
   their reports remain unassessed by this pass.
6. **`docs/project-status-amendments/` did not pre-exist.** The request called
   it a "project convention"; the string appears nowhere in docs/ or AGENTS.md
   and the directory did not exist (Test-Path False). It was created on the
   owner's explicit instruction; the convention begins with these two files.
7. **"5 additional sections" vs three named domains.** See §8.8; exactly the
   three owner-named sections were annotated.
8. **`.agent/TOOLS_FLOW.md` does not exist** (mentioned by the D0 checklist as
   read-if-exists). Boot reads came from `AGENTS.md` and `.agent/00_BOOT.md`.
9. **Request text garbles.** Several brief fragments were corrupted beyond
   reconstruction (e.g. "Lifetime<rfl:parameter ...>", "pea ham ar ended",
   "Corapus", "State twodesks", "non-e...ned baseline config"). Each was
   answered by best-faith reconstruction in §8 and is not silently adopted; any
   unintended reading is discoverable by comparing §8 to the raw request.
10. **D3b trigger precision.** The probe's DONE-row detection is
    keyword-based, so the reworded B5-0217/B5-0218 rows (which mention engine
    terms inside a *disclaimer* sentence) still trigger it; all 4 triggered rows
    resolve as registered today, so the result is exit 0. A semantic
    (disclaimer-aware) reader is possible future work.
11. **B5-0224 report gap.** The ledger row shows no report file in its
    reporter column; recorded in the D2 artifact before any claim of that row.
12. **`sh` not on the harness PATH.** The gate was invoked via the full path to
    Git's `sh.exe` (`C:\Program Files\Git\bin\sh.exe`), with the staged JDK
    first on PATH; recorded so the next agent can reproduce the invocation.

## 10. Executive check-list

* [x] Amendment files exist (D1, D2) - data-only / proposal-only, statuses untouched.
* [x] 2 Java probe files compile (`javac --release 8`) and run; standalone exits captured: D3a exit 0, D3b exit 0 (D3b also PASS inside the gate).
* [x] DECISIONS entry appended via the sanctioned tool; citations 0 unresolved; tool exit 0 (D4).
* [x] `.agent/REGISTRY.md` exists, observation-status, all figures check-line backed (D5).
* [x] AUTHORITY_INDEX.md: designated authoritative files unchanged; exactly the 3 owner-named sections annotated append-only (D5a).
* [x] Full gate exit 0 captured numerically: 51/51 gate classes, 13/13 tooling probes, Data-Authority Gate PASS, `--self-test` PASS (D6).
* [x] Final report with provenance and honest claims (this document, D6).
* [x] All files signed with name/version; `assessor_llm: none` wherever claimed; no commit, no staging, no ledger write.

Authored by opencode (MiMo-V2.6-Flash Free) v `mimo-v2.6-flash-free`,
agent id `opencode-mimo-v2-6-flash-free-01`, 2026-11-07. Not independently
assessed: no different-family reviewer was available in this pass.
