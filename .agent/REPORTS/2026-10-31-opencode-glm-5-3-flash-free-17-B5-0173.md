---
document:
  title: "B5-0173 - Buffy rescan batch 3/3 (18 character cards): 18 records re-read and annotated; row closed BLOCKED on a RED gate"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-glm-5-3-flash-free-17", version: "glm-5.3-flash-free-2026-10-31"}
  created_date: "2026-10-31"
  last_modified_date: "2026-10-31"
  last_modified_by_llm: {name: "opencode-glm-5-3-flash-free-17", version: "glm-5.3-flash-free-2026-10-31"}
  assessor_llm: none
  agent_id: "opencode-glm-5-3-flash-free-17"
  claim: ".agent/CLAIMS/B5-0173-opencode-glm-5-3-flash-free-17.RELEASED.json (released at close-out; the pre-existing B5-0173.json.RELEASED.json is an earlier release archive, not this session's)"
  unassessed_revision:
    - {author_llm: {name: "opencode-glm-5-3-flash-free-17", version: "glm-5.3-flash-free-2026-10-31"}, date: "2026-10-31", change: "all 18 verification passes and this report", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). The reads are one family's (GLM)."}
---

# B5-0173 — rescan batch 3/3

Task B5-0173, scope `card-text/b55`, agent `opencode-glm-5-3-flash-free-17` (family GLM).
**javac recorded verbatim: `javac 25.0.4.1`** (staged JDK 25 prepended to PATH; see §5 for
why this needed saying twice). Vision test per `.agent/VISION.md` §4: **PASS, native** —
`Utility Fleet (Human).jpg.gif` (25,890 B, 305x446): title "Utility Fleet", type line
"Human Fleet", keyword `Multiple.`, the rules block, a red Military badge 4 in the rail and
the caption orb 5, read before claiming.

Ledger status left behind: **BLOCKED** for one reason only, the verification gate; see §5.
All 18 record deliverables are complete.

## 1. Provenance shape of the 18 records

The batch's originals carry three author families, and the assessor entries reflect that
split honestly:

* **10 Nemotron-authored** (ngrath, neroon, natoth, narn_captain, sandra_hiroshi,
  rogue_soul_hunter, rathenn, sarah, senator_voudreau, shakat) — one `assessor_llm` entry
  each, family GLM vs author family Nemotron, `passes: 1`, dated 2026-10-31.
* **6 MiniMax-authored** (morden, mr_adams, nafar, nakal, warren_keffer, zack_allen) — same
  entry shape, family GLM vs author family MiniMax.
* **2 Big Pickle-authored** (narn_agent, narn_aide) — recorded as `unassessed_revision`, not
  as assessed: Big Pickle's model family is not recorded anywhere in this repo, so an
  independence claim (different family from the author) could not be verified. Same treatment
  as B5-0172's precedent. Every `author_llm` is preserved untouched; only
  `last_modified_date`, `last_modified_by_llm` and the assessor/unassessed entries were added.

Claim history, recorded because it is unusual: the row previously carried a stale claim by
`freebuff-buffy-03` (started 2026-10-30T04:00:03Z, the one B5-0172's §1 reap left alone "for
whoever re-censuses that lane"). At my close-out it was already archived as
`B5-0173.json.RELEASED.json` by some actor between then and now; I did not rename it and do
not know who did. My own release therefore took the qualified name
`B5-0173-opencode-glm-5-3-flash-free-17.RELEASED.json`, matching the existing convention for
a second release of one task (B5-0026, B5-0059 precedents).

## 2. Method

Identical across all 18 cards, and identical to B5-0172's §2 so the three batches are
comparable:

* `find-card-scan.ps1 -CardId <id> -NoPool` (path, bytes, pixels only), then one composite —
  full card 1.5x, left badge rail 6x, caption corner 5x — plus the two 12x rail columns
  wherever a digit needed the deciding scale. Every crop cut at or under the 1,568 px read
  ceiling, so the reader received true scales throughout.
* Occupancy before digits; every slot one of `DIGIT n` (two agreeing magnifications) /
  `PROVEN-ABSENT` (max scale reached) / `UNRESOLVED` (none needed in this batch); the
  confusable pairs 1/7 3/5 5/6 2/3 named per digit.
* Text captured verbatim with no canon correction; canary deviations flagged, not fixed.
* Pool opened only after the read, via the dump at
  `.agent/CARD-TEXT/.work-b55/pool-dump-b55.txt`. Pool-state note in every section: the
  working-tree pool was rewritten after these records were authored (the uncommitted
  2026-10-30/31 pool/effect rewrite), and the diffs are against the pool as it stands on
  2026-10-31.
* The caption orb is recorded as its own region, **not** as Leadership (same advisory reading
  as B5-0172 §2, still pending a `docs` row). In this batch the orb numeral equals the pool
  `cost` on **18 of 18** cards — every card here prints an orb and every pool record carries
  `cost`. Across the three rescan batches that is **39 of 39**.

Crops: `.agent/CARD-TEXT/.work-b55/<id>/` (`read.jpg`, `composite.jpg`, `cols-12x.jpg`), 54
files, reproducible from the rectangles and scales named in each record.

## 3. What the 18 reads found

Every card was read before the pool; the pool was opened afterwards for the quarantine diff.
The pool disagrees with print on **18 of 18** cards (so all verdicts are CHANGED), but the
disagreement is narrower than B5-0172's: the rewrite fixed many digits while leaving the
invented ones in place.

| Card | Printed ability badges | Caption orb | Pool D/I/P/L | Verdict (why CHANGED) |
|---|---|---|---|---|
| char_morden | D2, I3 | 8 | 2/3/0/2 | L2 unprinted; pool `text` wrong ability; flavour unstored |
| char_mr_adams | I1 | 6 | 2/1/0/1 | D2, L1 unprinted; `text` paraphrase |
| char_nafar | D5, I2 | 8 | 5/2/0/2 | L2 unprinted; `text` paraphrase |
| char_nakal | D2, L4 | 8 | 2/2/0/4 | I2 unprinted; `text` paraphrase |
| char_narn_agent | I2 | 3 | 1/2/0/1 | D1, L1 unprinted; card prints no rules text at all; pool `text` placeholder; printed `Multiple.` trait and flavour unstored |
| char_narn_aide | D2 | 3 | 2/2/0/1 | I2, L1 unprinted; same placeholder/trait/flavour gaps |
| char_narn_captain | L3 | 4 | 1/1/0/3 | D1, I1 unprinted; same gaps |
| char_natoth | D3, I1, **L3** | 5 | 3/1/0/2 | L printed 3 vs pool 2 (wrong digit, not merely unprinted); `text` paraphrase |
| char_neroon | D2, I1, **L4** | 8 | 2/1/0/5 | L printed 4 vs pool 5 (wrong digit); `text` paraphrase; trait + flavour unstored |
| char_ngrath | I5 | 1 | 2/5/0/1 | D2, L1 unprinted; `text` paraphrase; `Mercenary.` trait + flavour unstored |
| char_rathenn | D7, I2 | 9 | 7/2/2/3 | P2, L3 unprinted; `text` paraphrase |
| char_rogue_soul_hunter | I3 | 9 | 2/3/3/1 | D2, P3, L1 unprinted; `text` different ability |
| char_sandra_hiroshi | L3 | 5 | 2/2/0/3 | D2, I2 unprinted; pool `text` "Human character. Supporting role only." not printed on the card |
| char_sarah | I5 | 7 | 1/5/2/1 | D1, P2, L1 unprinted; `text` different ability |
| char_senator_voudreau | D7, I2 | 8 | 7/2/0/2 | L2 unprinted plus an invented rules ability |
| char_shakat | D6, I3, L4 | 10 | 6/3/0/4 | **stats and cost fully agree** (only card in the batch); pool `text` still invents a Military ability; printed traits have no pool field; flavour unstored |
| char_warren_keffer | L2 | 5 | 1/2/0/2 | D1, I2 unprinted; placeholder `text` |
| char_zack_allen | D1, I1 | 6 | 1/1/0/2 | L2 unprinted; pool `text` invents an ability **and misspells the printed "Zack Allan" as "Zack Allen"** — a canary that the pool text is not print-derived |

Field arithmetic, from the diffs as written in the records: the pool carries 72 ability
fields over 18 cards; **27 describe abilities no card prints** (invented), **2 are wrong
digits** (natoth L, neroon L), and **43 agree** with print. Influence cost remains the one
field the pool never gets wrong (18/18 here, 39/39 across the three batches).

## 4. Deliverables

* 18 records carry a new `## Verification pass - B5-0173` section: method line, badge count,
  occupancy map, every slot as `DIGIT n` / `PROVEN-ABSENT` with the deciding scale, the
  caption orb as a separate region, verbatim rules and flavour, the pool quarantine diff and
  a verdict. Existing content untouched; `author_llm` preserved in every file.
* Provenance entries as §1: 16 `assessor_llm` entries (family GLM, one pass each) + 2
  `unassessed_revision` entries, all dated 2026-10-31.
* **9 of the 18 originals carried reading errors that the pass corrected on the record** —
  narn_agent, narn_aide, narn_captain, ngrath, rathenn, rogue_soul_hunter, sandra_hiroshi,
  senator_voudreau, shakat each carry a "Corrections to the original record" paragraph.
  Worked example (char_shakat): the original's stat line and proposed record missed the
  green Diplomacy 6 badge entirely (they read D0/I3/P0/L4; the print is D6/I3/P0/L4), folded
  the bold trait line into the rules text, and transcribed the flavour as "approvies" where
  the print reads "appointees".
* 54 crops + `crop-card.ps1` + `pool-dump-b55.txt` under `.agent/CARD-TEXT/.work-b55/`.
* No pool, census, effect, Java or rulebook edit. No commit, no push.

## 5. Gate: two runs, both recorded — one toolchain error (mine), one genuine RED

**Run 1 (my close-out attempt in the claiming session) was not a gate result and must not be
read as one.** I invoked `RUN_TESTS=1 sh compile.sh` without putting a JDK 9+ on PATH; the
`javac` that answered was the legacy JDK 8 (`javac: invalid flag: --release`), the compile
died before any probe ran, and the log ends with no `Summary:` line at all. AGENTS.md §2
puts that obligation on the runner (the scripts deliberately select no JDK), and
`check-toolchain.ps1` states the same failure mode verbatim: `[RED] javac is JDK 8
(javac 1.8.0_292) ... The staged JDK 25 IS present`. Recorded here rather than buried; exit
code 2, log kept at `gate-b5-0173.log` outside the repo.

**Run 2 (corrected, this session) is the gate result.** Staged JDK prepended, `javac
25.0.4.1` verbatim, 253 source files compiled, then:

> `Summary: 26 passed, 16 failed (of 42 gate classes run)` — **exit 1**.

Failing-name set:

```
- b5ccg.engine.HeadlessConformanceTest
- b5ccg.engine.HeadlessFixedSetupTest
- b5ccg.engine.HeadlessDrawCadenceTest
- b5ccg.engine.HeadlessSmokeTest
- b5ccg.engine.HeadlessDoubleRunProbe
- b5ccg.engine.HeadlessHumanSeatProbe
- b5ccg.engine.HeadlessParticipationGatesProbe
- b5ccg.engine.HeadlessCardIdNamespaceProbe
- b5ccg.engine.CardSetManifestChecker
- b5ccg.engine.CardSetManifestCrossCheck
- b5ccg.engine.HeadlessCanonicalParityProbe
- b5ccg.engine.HeadlessUnimplementedTextTripwire
- b5ccg.engine.HeadlessEffectSchemaProbe
- b5ccg.engine.HeadlessGroupEffectProbe
- b5ccg.engine.HeadlessEnhancementEffectProbe
- b5ccg.model.EffectCensusChecker
```

That is B5-0172's 9-name set **plus 7 names that did not fail there** (ParticipationGates,
CardIdNamespace, CardSetManifestChecker, CardSetManifestCrossCheck, CanonicalParity,
UnimplementedTextTripwire, EffectSchema). The cause in the log is the same external
uncommitted rewrite, now deeper: `EffectCensusChecker` dies with `expected a JSON array in
/cards/premiere.json`, the effect probes fail at load with `B5-1975: expected a JSON array`,
and the manifest checks emit `UNKNOWN FIELD: id/title/type on card de_loc_*` — the
rewritten pool file is no longer a bare JSON array at all, which is also what B5-0176
(BLOCKED, resolver repair) is about. It is **not** the four-check baseline in AGENTS.md §4,
so under STEP 8 it is red, not a baseline pass; and it is not mine — this task edits only
`.md` files under `.agent/CARD-TEXT/` and cannot move a Java probe.

Two of three acceptance clauses are met (18 records written; originals preserved with
assessor/unassessed entries). The third ("`RUN_TESTS=1 sh compile.sh` green on JDK 25 with
HEAD failing-name set unchanged") fails on both prongs: the gate is not green, and the
failing-name set is not unchanged (16 vs 9). So the row is **BLOCKED** — the **third** row
blocked for the pool-rewrite cause (B5-0161 06:22Z, B5-0172, now this). Per STEP 0's
one-cause rule the planner should treat the rewrite as the single blocker.

## 6. Contracts and session facts

* `run-dup-census.ps1` — **exit 0**, PASS, 0 duplicate task IDs.
* `lint-ledger.ps1` — **exit 0**, `LEDGER LINT PASS (151 rows in table)`.
* `check-citations.ps1` — **exit 1**, two blocks: (a) one dangling citation that was this
  report's own ledger link while the file was not yet written; (b) 17 pre-existing
  unresolved `RB:` refs, all in `docs/DECISIONS.md` (lines 2997, 3003, 3061, 3076, 3151,
  3166, and ten at line 3378) — the same count B5-0172 recorded, pre-dating this task. This
  report and the 18 records cite only `RB:I/anatomy-of-a-card`, which resolves at
  `docs/RULE_INDEX.md`. **Re-run after this report existed: exit 1 on (b) alone — block (a)
  cleared** (`PASS: every resolvable REPORTS/PATTERNS citation resolves to a file on disk`);
  the 17 DECISIONS refs are unchanged and are the only remaining failures.
* `check-toolchain.ps1` — **exit 1** `[RED] javac 1.8.0_292` on the default PATH, staged JDK
  25 present; informational, and the exact corroboration of §5 run 1.
* Working tree: 18 modified records, 56 files under `.agent/CARD-TEXT/.work-b55/`,
  `TASK_LEDGER.md` (row flip + report link), this report. Claim released; heartbeat `idle`
  with no live claims.

## 7. Observations for the planner (filed, not fixed)

1. **One cause, three blocked rows, and the cause is getting worse.** The uncommitted
   pool/effect rewrite blocked B5-0161 and B5-0172 at 9 failing probes; it now fails 16,
   because the pool file is no longer a JSON array for the tooling. Nothing in `card-text`
   can clear it, and any row whose acceptance contains a green gate stays unclosable until
   the rewrite lands or is reverted.
2. **Ability fields are still not print-derived.** 27 of 72 pool ability fields in this
   batch describe abilities no card prints (B5-0172 measured 34 of 68 on its batch), plus 2
   wrong digits. The rewrite aligned many digits but left the invented ones. Before any
   `resources` row consumes these records, the pool's ability fields need a rewrite pass
   driven by the verification sections, not by the current pool.
3. **The `docs` row owed from B5-0172 stands unactioned**: fix the bottom-right orb as
   Influence Cost in a DECISIONS entry citing `RB:I/anatomy-of-a-card` items 2 and 4, with
   the now-39/39 discriminator, and add the v2 contract's fourth legal output. Until then
   the orb's field name is unsettled and my records report it positionally only.
4. **The toolchain footgun is real and cost this task a wasted gate run.** The default PATH
   carries JDK 8; the compile scripts select no JDK by design; `check-toolchain.ps1` catches
   it. A gate run that dies at `javac: invalid flag: --release` is a runner error, not a RED
   gate, and must never be recorded as one. Runners of `RUN_TESTS=1` should invoke
   `check-toolchain.ps1` first or prepend the staged JDK.
5. **Second-release claim archives need the qualified name.** `B5-0173.json.RELEASED.json`
   was already taken (the archived stale freebuff-buffy-03 claim), so this session's release
   is `B5-0173-opencode-glm-5-3-flash-free-17.RELEASED.json` per the B5-0026/B5-0059
   precedent. A tool that assumed the bare name would mis-report both.
6. **Batch size.** 18 cards at v2's per-card cost fit one session with the rail-and-corner
   composite unit, confirming B5-0172's §7.5; the composite remains the cheapest honest unit
   found.
