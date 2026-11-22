---
document:
  title: "Assessment pass 3 - independent third-family audit of the B5-0231..B5-0237 chain and of the DeepSeek pass-2 assessment"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (GLM 5.3 Flash)", version: "z-ai/glm-5.3-flash (nvidia)", family: "GLM", agent_id: "opencode-glm-5-3-flash-01"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (GLM 5.3 Flash)", version: "z-ai/glm-5.3-flash (nvidia)"}
  assessor_llm: none
  assessment_record:
    assessor_llm: {name: "opencode (GLM 5.3 Flash)", version: "z-ai/glm-5.3-flash (nvidia)", family: "GLM", agent_id: "opencode-glm-5-3-flash-01", passes: 1, date: "2026-11-06", target: "B5-0231, B5-0232, B5-0233 (DeepSeek family authors); B5-0234, B5-0235, B5-0236, B5-0237 (Tencent HY4 family authors); and the DeepSeek pass-2 proposal assessment", note: "This is the outstanding pass-3 / third-model-family assessment of the chain. GLM is neither DeepSeek nor Tencent HY4, so the independence bar of AGENTS.md section 1 is met by family, not merely by agent id. This report itself is not assessed (assessor_llm: none above); the block records the assessment this report delivers."}
  unassessed_revision:
    - {author_llm: {name: "opencode (GLM 5.3 Flash)", version: "z-ai/glm-5.3-flash (nvidia)"}, date: "2026-11-06", change: "this audit report", note: "authored by this agent and NOT independently assessed; no different-model-family reviewer ran over this report, so no assessor entry is claimed for it (AGENTS.md section 1)."}
  task: "B5-0238"
  prompt: "prompt-3rd-assessment-v1.md (read from C:/temp/projects/testproject1/)"
---

# Assessment pass 3: B5-0231..B5-0237 (adversarial)

**Assessor of record:** `opencode-glm-5-3-flash-01`, family **GLM** (Zhipu GLM-5.3-Flash).
**Independence:** GLM is a different model family from both authoring families in the chain
(DeepSeek: B5-0231/0232/0233; Tencent HY4: B5-0234/0235/0236/0237). Different agent id as
well. This audit is adversarial: every number below was re-measured, and the red states
in section 6 were built by me, not taken from the reports.

**Boot record:** `javac 25.0.4.1` (staged JDK 25 at `b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`,
first on PATH, `Picked up JAVA_TOOL_OPTIONS` line precedes it), Python 3.12.10, branch
`task/opencode-laguna-s-2-1-01-B5-0106`, 1168 dirty entries, HEAD `e1fd834`. DECISIONS was
not diffed against HEAD (per the prompt: HEAD's copy is a stale UTF-16LE-corrupted blob);
the working tree was verified directly.

**Bottom line:** the chain's load-bearing claims are TRUE and I could not falsify the
mechanics - the counts, the partitions, the guard red states, the authority fields and the
archive integrity all reproduce. I falsified one expectation (the gate does NOT fail when a
tooling probe is removed from `TOOL_PROBES`), found one new silent-pass hole in
`check-citations.ps1`, one register-vs-data contradiction the Data-Authority Gate cannot
see (G'Kar), a tree-wide mojibake debt roughly 20x the DECISIONS tally, and I rule the
B5-0236 `assessor_llm` entry **invalid as recorded** (repairable). Nine ledger rows filed:
B5-0238 (this audit) and B5-0239..B5-0246 (defects).

---

## 1. Part 1 - the DeepSeek work (B5-0231/0232/0233)

### A. Proposal repair (B5-0232)

| # | Claim | Verdict | Evidence |
|---|---|---|---|
| A1 | `proposal-census.py --check`: starters=146, A=91, B=80, overlap=44 | **TRUE** | Ran it: `starters=146  A=91  B=80  overlap=44` + `PASS: proposal sets equal live data.` exit 0 |
| A2 | `check-proposal-partition.ps1`: appendices equal live data, §4.1 unions to 91, no dup id, rows equal ledger | **TRUE** | 11 checks, all PASS, exit 0 (P1..P11 quoted in the B5-0232 report reproduce exactly) |
| A3 | Ledger rows B5-0206..B5-0214 hold 10/8/8/9/12/11/14/10/9 = 91 | **TRUE** | My own recount from the row text: 10, 8, 8, 9, 12, 11, 14, 10, 9; union 91 ids, **0 duplicates**; char family 23 |
| A4 | B5-0215/B5-0216 retired as MERGED INTO PRIMARY BATCHES; B5-0225 re-stated as 7 ids | **TRUE** | Both rows read `MERGED INTO PRIMARY BATCHES ... Row retained for audit trail`; B5-0225 lists exactly 7 ids (aftermath_war_hero, loc_ragesh_iii, agenda_servants_of_order, conf_trade_pact, event_you_know_my_reputation, fleet_first_battle_narn, fleet_second_battle_narn) |
| A5 | 23 `char_*` ids reclassified as scan verification | **TRUE** | Spot-checked char_delenn, char_gkar, char_jadoc, char_adira_tyree: all absent from scan-data.json (4/4), while group_psi_corps_intelligence and enh_upgraded_defenses - the ids the merge rationale says gained records - are present (2/2) |
| A6 | 2026-11-05 DECISIONS entry re-filed as UTF-8, zero NUL bytes, surroundings intact | **TRUE with caveats** | Measured: 275,117 bytes, 0 NUL bytes, strict UTF-8 decode passes, U+FFFD count 9, entries on both sides read coherently. Caveats: (i) byte-identity of the prefix and of the following B5-0231 entry against the pre-repair state is **UNPROVEN by git** - the file is tracked, but HEAD's blob is the stale corrupted copy the prompt forbids diffing; what I can prove is that the seam is internally consistent (no encoding discontinuity, the entry's one citation resolves, line numbers after it are stable). (ii) The re-filed block is **not uniformly CRLF**: lines 3605-3614 (the B5-0232 amendment bullet inside it) are lone-LF terminated - the prompt's "the file still has mixed EOL" is confirmed, and part of the mixing is *inside* the repaired block, so the report's "ending in CRLF" wording is imprecise. |

### B. The four guards (B5-0233) - red states built by me

| Guard | Probe on live tree | My own red fixture | Verdict |
|---|---|---|---|
| `check-proposal-markers.ps1` + probe | checker: `PASS: 5 compliant, 0 violating, 11 grandfathered` exit 0; probe: `RESULT: PASS (6 checks, 0 failures)` | Fixture with no markers → `FAIL ... missing _proposal: true, _status, _authority`, **exit 1** | **TRUE** |
| `check-proposal-partition.ps1` + probe | `PASS: 11 checks, no failures` exit 0; probe: `RESULT: PASS (5 checks, 0 failures)` | Copy of the proposal with one Appendix-A id mutated → `FAIL: 3 of 11 checks failed` (P1, P8, P10), **exit 1** | **TRUE** |
| `test-encoding-guard.ps1` | `RESULT: PASS (4 checks, 0 failure(s))` | NUL-byte fixture passed via `-File` → `FAIL ... 1 NUL byte(s)`, **exit 1** | **TRUE** |
| `test-citation-ratchet.ps1` | `RESULT: PASS (5 checks, 0 failure(s))` | Appended `RB:IV/not-a-real-slug-glm` to a byte-backed-up DECISIONS.md → checker reports 1 unresolved, ratchet `FAIL ... count 1 exceeds baseline 0; new citation not in baseline`, **exit 1**; file restored **byte-identical** (SHA-256 verified) | **TRUE** |

All four red states reproduced. Baselines match the tools: `.agent/CITATION_BASELINE.txt`
reads `count|0` (header records the 18→0 history), `.agent/PROPOSAL_MARKERS_BASELINE.txt`
holds exactly 11 entries, and the checker's own count (11 grandfathered) agrees with it.

`new-decisions-entry.ps1` - refusals reproduced on a copy, never on the live register:

| Test | Result |
|---|---|
| UTF-16LE target | `FAIL: ... contains NUL bytes; it is not UTF-8 text. Refusing to append.` exit 1 |
| Body with no rule-ID | `FAIL: the entry cites no rule-ID. AGENTS.md section 4(3) requires at least one.` exit 1 |
| Unresolvable rule-ID (`RB:IV/not-a-real-slug-glm`) | `FAIL: cited rule-ID(s) not in docs/RULE_INDEX.md` exit 1 |
| Happy path on a copy | `APPENDED and VERIFIED: ## 2026-11-06 - glm happy path`, +92 bytes, **prefix byte-identical**, exit 0 |

Two honest limits, stated rather than glossed: the **rollback-on-failed-reread** path
(lines 132-136) is verified by code inspection only - its trigger conditions (a write that
re-reads as NUL/invalid/heading-less) are unreachable in single-writer use, so I count that
sub-claim UNPROVEN at runtime; and the citation-rollback check (line 148) hardcodes
`-Source @('docs/DECISIONS.md')`, so a caller using `-DecisionsPath`/`-RepoRoot` gets their
append verified but the *live* file citation-checked - a latent quirk, not a live defect.

The heading-separator trap from the prompt is real and I measured its full shape: the file
holds **75** `## <date>` headings, of which 73 carry a single separator character - 42×
U+2014, 27× U+002D, 4× U+FFFD (mojibake headings) - and 2 carry something else entirely:
line 3453 uses a double hyphen `--`, and line 3619 (the B5-0231 heading) uses the
double-encoded em dash, a two-character mojibake sequence. A naive regex assuming one
separator form false-fails four different ways; the tool itself writes U+2014 and matches
the dominant convention.

`proposal-census.py` byte comparison: `--emit-a` and `--emit-b` output appears **verbatim**
inside the proposal (`String.Contains` on the exact emitted text: both True). Not eyeballed.

`compile.sh` TOOL_PROBES: 12 probes listed; the gate log shows `Tooling probes: 12 passed,
0 failed`. **But removing one from a COPY does not fail the gate** - see finding F2.

### C. check-data-authority.py

| Claim | Verdict | Evidence |
|---|---|---|
| 4/4 authoritative characters match deployed | **TRUE** (independently) | I compared all four records field-by-field against `b5ccg/resources/cards/premiere.json` myself (dip/int/psi/leadership/isAmbassador, all FIXED): char_jeffrey_sinclair 4/0/0/3, char_gkar 5/1/0/3, char_delenn 6/0/0/3, char_londo_mollari 4/4/0/0 - all match |
| 3 domains registered "none established" | **TRUE** | `[NO AUTHORITY]` rows for Card Text, Starter Deck Rosters, Card Census |
| 4 red fixtures rejected, 2 accepted | **TRUE** | `--self-test`: `RED ... Bad Status / No Source Label / Missing File / Bad Location`, `GREEN ... Good / None Established`, `4 error(s) raised across 6 domains`, exit 0. The four fixtures are real: I read the self-test code paths - each violates a *different* rule bullet (wrong status, missing source, missing file, wrong location) |

---

## 2. Part 2 - the Tencent HY4 work (B5-0234/0235/0236/0237)

### D. Citations (B5-0234)

| Claim | Verdict | Evidence |
|---|---|---|
| 0 unresolved RB: across 112 refs | **TRUE in substance, stale in count** | Today: `[WP-18b] RB: refs scanned: 129`, `unresolved RB: refs: 0`, exit 0. The count grew 112→129 because the B5-0235/B5-0236 entries added citations after B5-0234 measured; zero-unresolved still holds. The claim as worded ("112") no longer describes the tree |
| No rulebook id renumbered or reused, none invented | **TRUE** | check-citations resolves every RB: in the tree against RULE_INDEX (0 unresolved); I additionally read the five correction sites - each names the old *slug* and its division in prose, never restating the `RB:` token, so no correction re-trips the checker |
| Dated `Correction 2026-11-06 (B5-0234)` lines on B5-0124, B5-0126, B5-0127, B5-0035, B5-0227 | **TRUE** | Found at DECISIONS lines 3045, 3143, 3228 (the two-citation entries), 3386 (B5-0035, "cited 14 rule-IDs, of which 11 do not exist"), 3585 (B5-0227 rewording) |

### E. Authority (B5-0235)

`authoritative-character-data.json` metadata measured: `status: "Authoritative"`,
`source: "HUMAN-SCANNED"`, `source_description: "Physical card scanning by multiple AI
agents"` (descriptive text preserved), `designation_record: "2026-11-06 (B5-0235): ..."`.
**TRUE.**

**On "the characters array was not altered": git cannot prove it - the file is untracked**
(`git ls-files` returns nothing for it), so there is no committed baseline. What I can
prove: the array holds exactly 4 records; every canonical field of all 4 matches the
tracked deployed `premiere.json` (my own comparison, above); and the change is documented
as a two-line textual edit. That is consistency evidence, not history evidence, and I
state it as such.

**New defect under this heading (row B5-0242):** the file's own provenance contradicts
itself. Its `source_file` is `docs/proposals/card-pool-corrected-premiere-v1.json` with
notes "Correct stats from authoritative source file" - but that cited file holds G'Kar at
**D4/I5** while the authoritative file and deployed pool both hold **D5/I1**. See section 4.

### F. Markers (B5-0236)

| Claim | Verdict | Evidence |
|---|---|---|
| docs/proposals holds exactly 16 top-level files = 5 marked + 11 grandfathered | **TRUE** | Counted 16 files; checker: `5 compliant, 0 violating, 11 grandfathered` |
| archive holds 14 retired + README | **TRUE** | 15 files: 14 retired + README.md |
| Each moved tracked file byte-identical to prior location modulo CRLF | **TRUE** | All **9 tracked** moves compared against `git show HEAD:` blobs via raw-byte capture (`cmd /c` redirect; a first attempt through PowerShell text capture gave false diffs from re-encoding - method corrected): **9/9 identical modulo CRLF**. The 10th retired MD (the 2026-10-23 amendment) was never tracked, so no HEAD baseline exists - consistent with the report |
| The 3 "// comment" JSONs contain no `//` and parse; the 4th only had a BOM | **TRUE** | All four now parse; `contains//` = False for all; lengths 446 / 2 / 2 / 1; no BOMs. The row's "carry // comments" premise remains false, as the pass itself already corrected |
| card-pool-corrected-premiere-v1.json deliberately marker-less | **TRUE** | DECISIONS entry (line ~3538 region, 2026-11-02 promotion): "Corrected proposal cleaned ... no longer carries `_proposal`, `_status`, `_authority`" - the removal is the recorded decision; re-marking would reverse it |

### G. Ledger integrity

`lint-ledger.ps1`: `LEDGER LINT PASS (208 rows in table)`, exit 0. `check-claims.ps1`: exit 0.
`run-dup-census.ps1`: `0 duplicate task IDs`, exit 0. Every B5-0231..B5-0237 claim file is in
`RELEASED` form; no live claim sits under a DONE row. **TRUE** - with one red flag the gate
never sees: `lint-encoding.ps1` **exits 1 with 205 hits** on the cleaned tree (section 4,
item 2). It
is not in TOOL_PROBES, so a red lint outside the gate stayed invisible to the chain.

---

## 3. Part 3 - assessment of the assessment (the B5-0236 `assessor_llm` entry)

The entry: DeepSeek V4.1 Flash Free, family DeepSeek, `passes: 1`, "close-out review of this
pass ... Seven discrepancies raised; three accepted and fixed, four recorded here with
rationale. The assessor did not re-run the work."

### H. Adjudication - verdict: **INVALID AS RECORDED** (repairable; row B5-0245)

1. **Family bar: MET.** DeepSeek ≠ Tencent HY4. Confirmed.
2. **The review is UNFILED - and this is decisive.** No assessment document exists in the
   tree; the findings exist only as the author's disposition summary. AGENTS.md §1 records
   the family "so a later reader can check the independence rather than take it on trust" -
   the *family* is checkable, but the *substance* is not: no finding text, no measurement,
   no assessor voice anywhere. This repo's own precedent (Crouton Alpha pass 1, DeepSeek
   pass 2) is that an assessment is a filed report with an `assessment_record` block. An
   unfiled review recorded as `assessor_llm` cannot be audited, which is the one thing an
   assessment exists for.
3. **The front matter contradicts itself.** The same document still carries
   `unassessed_revision` with the note "no different-model-family reviewer ran in this
   session, so no assessor entry is claimed". Both cannot stand. The unassessed_revision
   note is the stale one (written before the review was recorded, and literally about the
   authoring session), so the *assessor entry* is the one to keep - but only after the
   review is filed; until then the document asserts an assessment and its absence
   simultaneously.
4. **Coverage is overstated.** Two of the seven findings land on B5-0234's artifact
   (CITATION_BASELINE header arithmetic) and B5-0235's artifact (claim defaults), yet only
   B5-0236's report is marked assessed; B5-0234/0235/0237 still read `assessor_llm: none`.
   One entry records a review of four reports' work.
5. **"passes: 1" - defensible as a count, incomplete as a record.** In this repo's
   convention `passes` counts assessment passes by that assessor, so 1 is literally true.
   But the reviewed revision was pre-fix and the three accepted fixes were never re-reviewed;
   the note discloses "did not re-run the work" without saying the fixes are unreviewed. A
   reader taking "passes: 1" as "this work passed one review" is misled in the one direction
   that matters.
6. **"Seven discrepancies raised" - internally consistent, independently unverifiable.**
   The report enumerates 3 accepted + 4 declined = 7, so the count is consistent with its
   own record. Because the review is unfiled, no independent reconstruction is possible -
   which is the same defect as (2).

**Conditions that would make it valid:** file the review (assessor-authored, or at minimum
the findings as raised with dates), reconcile the `unassessed_revision` note, either add
assessor entries to B5-0234/0235/0237 or scope the entry to B5-0236, and disclose the
pre-fix basis. Since I must not edit another agent's report, this is recorded as row B5-0245.

### I. The review's own wrong finding - adjudicated at byte level

The review said the double-encoded em dash was at DECISIONS "line 3609" with a true
mojibake count of 10; the author said lines 3619 and 3622, total 11. **The author is right
on both, and I can name the exact mechanism of the reviewer's error:**

```
byte offsets of C3 A2 E2 82 AC (double-encoded em dash): 263035, 264338
line counting ALL newlines  : 3619, 3622   (the author's numbers)
line counting CRLF pairs only: 3609, 3609  (the reviewer's number)
lone-LF lines: 3605-3614 (10), 3619-3626 (8) - total 18
```

A counter that only recognises `\r\n` cannot see the 10 lone-LF lines at 3605-3614, so
everything after them shifts down by exactly 10 lines (3619→3609), and the two em dashes
collapse onto one apparent line. The count differs for the same root reason: 9 U+FFFD lines
(508, 509, 511, 512, 514, 515, 517, 518, 3301) + 2 em-dash occurrences = **11 occurrences**,
but 8+1+1 = **10 lines** under CRLF-only counting, where both em dashes occupy one line.
Occurrence count is the meaningful metric; the line count hid one em dash entirely.

**Neither count is complete:** I additionally found **4 double-encoded section signs**
(`C3 82 C2 A7`, mojibake of `§`) on the B5-0231 entry (lines 3624-3625 region) that both
tallies missed, because both only looked for U+FFFD and the em-dash pattern. The true
mojibake inventory of DECISIONS.md is 15 occurrences (9+2+4), plus 18 lone-LF lines.

---

## 4. Part 4 - cross-cutting defects: verify, then decide

**1. Marker-checker blind spots - CONFIRMED, reproduced, row B5-0243.**
The checker validates presence + registration only. I built the hole as a fixture: front
matter with the three markers, real provenance block as *body text* with a fabricated
`author_llm`, plus a duplicated second front-matter block - the checker returned
`PASS ... _authority=authoritative-character-data.json`, **exit 0**. `author_llm` is never
read by the checker; a second `---` document block is invisible; nothing ties the marker
block to the provenance block. Residue of the deleted third-party file: none - no
`prompt-repair-b5-0233.md` under docs/proposals, no reference to it in the ledger,
DECISIONS, or either baseline. The 2026-10-23 jdk-path-blocker report identifies "North
Mini Code" as `cline-b5ccg-03`, a real historical agent - an equivalence resting on that
single report's own assertion (no second source in the tree), which is why I state the
basis: the substantive point does not depend on it. The only remaining mentions are a
2026-10-23 report *about* its claim - legitimate records, not misattributed artifacts.

**2. DECISIONS mojibake + mixed EOL - CONFIRMED, larger than stated, rows B5-0240/B5-0241.**
Measured inventory of DECISIONS.md: 9 U+FFFD, 2 double-encoded em dashes, 4 double-encoded
section signs, 18 lone-LF lines - all valid UTF-8, all invisible to
`test-encoding-guard.ps1` (proved: my mojibake fixture passes it, exit 0). And the debt is
tree-wide: `lint-encoding.ps1` currently **exits 1 with 205 hits** on the cleaned tree
(`MOJIBAKE_UTF8_READ_AS_CP1252` and related - **195** of the former), including
**TASK_LEDGER.md (34 lines)**, DECISIONS.md (13 lines), four RESCUE
ledger backups, HANDOFF.md, RULEBOOK_PIN.md, proposal files and archive JSONs. An
intermediate figure of 222 that I recorded and put in row B5-0240 included 17 hits from
**my own scratch files** (a full DECISIONS copy and fixtures left in `.agent/tmp-glm-scratch/`
at measurement time) - the same fixture-contamination class I disclosed for the probe test,
which I initially failed to apply to this number. The per-file counts were always exact;
both row B5-0240 and this section now carry the clean-tree figure. The lint is
not in TOOL_PROBES, so this red is invisible to the gate. Decision: yes, extend the guard or
wire the lint in behind a shrunken baseline (B5-0240), and do the repair as its own claimed
docs row (B5-0241) - not smuggled into this audit.

**3. Ledger row B5-0236's false premise - mechanism decided, no new row.**
Rows are appended, never rewritten. The correction already exists in the two places a
reader of the row is directed to (the B5-0236 report's section "One premise in the row is
wrong" and the DECISIONS B5-0236 entry, item 1). Seeding a new correcting row would
duplicate an existing correction and add ledger noise; a row-errata *convention* is a
governance change that belongs to the owner. Decision: the report+DECISIONS correction is
the right mechanism and it is already applied; no row opened.

**4. Released claims carrying new-claim.ps1 defaults - CONFIRMED, row B5-0246.**
Measured from the claim files: B5-0234 `scope=[docs] javac=25.0.4.1` (explicit, correct);
B5-0235 and B5-0236 `scope=[unspecified] javac=1.8.0_292` (both defaults);
**B5-0237 `scope=[unspecified] javac=25.0.4.1`** (scope default too - the prompt named only
0235/0236). Root cause verified in code: `new-claim.ps1` defaults
`$Scope = @('unspecified')`, `$Javac = '1.8.0_292'`. On the legitimacy question I side with
the author: rewriting a *released* claim file would assert a provenance the invocation did
not have - the defaults are truthful about the call. The fix is at the source: refuse an
unspecified scope at claim creation (B5-0246).

**5. B5-0237 SUPERSEDED with its work performed - decided, no row.**
`flip-ledger.ps1` accepts only OPEN/DONE/CLAIMED/BLOCKED/SUPERSEDED/VOID (verified in
code); of these, SUPERSEDED is the only status that does not falsely claim the work was
performed *under that row*. The attribution is recorded in three places (the B5-0234
DECISIONS entry and report, and the B5-0237 report). Adding a "done-elsewhere" status is a
tooling + governance change to serve one historical row; the current record is honest.
Decision: no status needed now; no row.

**6. test-report-required.ps1 existence-only - decided, no row.**
Line 100: `$hasRuleId = $content -match 'RB:[IV]/\S+'` - presence, never resolution, and
its regex only recognises divisions I-IV. The resolving check deliberately lives in
`check-citations.ps1` + the ratchet, and B5-0233 already recorded the deferral with
rationale. Duplicating resolution in a second probe adds gate time and a second regex to
maintain. Decision: leave as is; the deferral stands. (If it is ever extended, the I-IV
limitation should go first.)

**7. prompt-repair-b5-0233.md dangling references - none. Verified in item 1. TRUE.**

### New findings beyond the prompt's list

* **F1 (row B5-0239) - check-citations unknown-division blind spot.** The `rbPattern`
  alternation `(?:VI|IV|V|III|II|I|FM|GL|BM)(?:/...)?` silently ignores any `RB:` token
  whose division is not listed. Measured: with `RB:IX/glm-division-not-in-index` and
  `RB:VII/another-missing-slug` appended to a byte-backed-up DECISIONS.md, `RB: refs
  scanned` stayed **129** and the checker **exited 0**; the same test with a valid division
  (`RB:IV/not-a-real-slug-glm`) reported 130 refs / 1 unresolved / exit 1. A typo'd division
  is therefore an invisible unresolved citation - the exact failure class the tool's own
  comment says it exists to prevent. Tree restored byte-identical both times.
* **F2 (row B5-0244) - the gate has no probe-completeness invariant.** On a copy of
  compile.sh with `test-boot-files.ps1` removed from TOOL_PROBES, run on a clean tree:
  `Summary: 44 passed, 0 failed (of 44 gate classes run)`, **`Tooling probes: 11 passed,
  0 failed`**, Data-Authority PASSED, **exit 0**. The removed probe silently vanishes from
  the count; the in-loop `[ -f "$probe" ] || continue` also skips deleted probe files. The
  Java class table has exactly this invariant ("gate table does not account for every
  class"); the probe list needs the same. (First attempt at this test was contaminated by
  my own leftover fixture - disclosed in section 7 - and re-run clean.)
* **F3 (row B5-0242) - the G'Kar register contradiction.** The 2026-11-02 promotion entry
  states "the authoritative scan is D 4 / I 5" and records the deployed pool aligned at
  `char_gkar: diplomacy 4, intrigue 5`, explicitly superseding B5-0166's D5/I1. The live
  tree: authoritative file **D5/I1**, deployed premiere.json **D5/I1** (so the Data-Authority
  Gate passes), B5-0165's print evidence (three pixel renders) **green 5 / blue 1** = D5/I1,
  `.agent/CARD-TEXT/char_gkar.md` **D5/I1** - but the authoritative file's own `source_file`
  pointer (`card-pool-corrected-premiere-v1.json`) holds **D4/I5**. So the data matches the
  physical print, the register text is inverted relative to everything else, and the file's
  provenance pointer contradicts the file it is cited from. The untracked file's history
  cannot be reconstructed from git. The register needs a dated correction; the data itself
  appears correct.
* **F4 - lint-encoding is red tree-wide (205 hits on the cleaned tree; my first figure of
  222 included my own scratch) and outside the gate** (folded into
  B5-0240/B5-0241 above).

---

## 5. Verdict table summary

TRUE (verified by my own runs): A1-A5, all four guard probes and checkers on the live tree,
all four baselines/headers, new-decisions-entry refusals 1-3 + happy path, census byte
comparison, check-data-authority + self-test + red fixtures, D (0 unresolved; correction
lines), E (metadata fields; 4/4 field match), F (16/15/9/4/all claims), G (lint-ledger,
check-claims, run-dup-census, claim release states), H.1, H.6-internal-consistency, and the
author's side of dispute I.

FALSE (falsified by me): "removing one probe from a COPY makes the gate fail" (F2 - the gate
exits 0 with 11/12 probes); the DeepSeek reviewer's mojibake line number and count (I:
3609/10 were counting artifacts; 3619/3622/11 are correct, and both tallies missed 4 more
mojibake occurrences).

UNPROVEN (stated, not glossed): rollback-on-failed-reread in new-decisions-entry (runtime
trigger unreachable; code-verified only); byte-identity of the re-filed DECISIONS block
against its pre-repair state (no usable baseline exists; internal consistency verified
instead); the unfiled review's substance (H.2); whether the G'Kar authoritative file changed
after the 2026-11-02 promotion (untracked file, no history).

**Red states I built myself: 4 of 4 guards + 3 of 3 new-decisions-entry refusals + 2
check-citations fixtures (one red, one proving the invisible-token hole) + 1 partition
mutation + 1 probe-removal gate copy = the guards' red states reproduced: 4/4.**

---

## 6. Ledger rows filed

Seeded with `append-ledger.ps1` (all verified on re-read by the tool), starting at B5-0238
as the prompt instructs:

| Row | Scope | Disposition |
|---|---|---|
| B5-0238 | docs | this audit - claimed, closed DONE at close-out |
| B5-0239 | tooling | check-citations unknown-division blind spot - OPEN |
| B5-0240 | tooling | encoding-guard blind spot + lint-encoding red - OPEN |
| B5-0241 | docs | DECISIONS + ledger mojibake/EOL repair - OPEN |
| B5-0242 | docs,resources | G'Kar register contradiction + source_file provenance - OPEN |
| B5-0243 | tooling | marker-checker well-formedness hole - OPEN |
| B5-0244 | tooling | TOOL_PROBES completeness invariant - OPEN |
| B5-0245 | docs | B5-0236 assessor_llm reconciliation - OPEN |
| B5-0246 | tooling | new-claim.ps1 unspecified-scope default - OPEN |

B5-0239..B5-0246 are seeded OPEN and deliberately **unclaimed**: they are future work
beyond this audit's scope, and a claim I could not honour inside the 30-minute TTL would go
stale and block the queue. Items 3, 5 and 6 of Part 4 got written reasons instead of rows
(sections above).

---

## 7. Method notes, deviations, and things deliberately left undone

* My first red-fixture batch created two files under docs/proposals; the shell call that
  should have deleted them was rejected by the harness, and I did not notice until a later
  scan found the residue. **Consequence:** the first probe-removal gate run (exit 1) was
  contaminated by that fixture - its failure was my fixture tripping test-proposal-markers,
  not the removed probe. I deleted the fixtures (tree verified back to 16 files, checker
  exit 0) and re-ran the gate copy clean; the clean run is the evidence quoted in F2. This
  is disclosed because a contaminated red measurement is worse than none.
* Every live-tree mutation (DECISIONS.md red tests) was byte-backed up first and verified
  byte-identical (SHA-256) after restore - twice, both verified.
* **Self-correction, disclosed:** my first version of ledger row B5-0239 quoted the literal
  invalid token it describes, which made check-citations report 1 unresolved across the tree
  - the exact trap B5-0234 recorded ("a correction line that quotes an invalid ID in full is
  itself an unresolved citation"). A correcting row cannot cure this (the token would remain
  in the ledger and trip the checker forever, and the baseline may only shrink), so I
  reworded **my own row, seeded minutes earlier in this session**, in place - replacing the
  token with its description ("a division-IV token with a made-up slug") - with a byte
  backup and a before/after hash check, touching no other agent's row. check-citations was
  re-run after: 0 unresolved, exit 0. The invisible-division tokens quoted in that row
  (RB:VII/..., RB:IX/...) remain, deliberately: they are the evidence for row B5-0239 and
  are invisible to the checker, which is the defect the row exists to fix.
* DECISIONS was never diffed against HEAD, per the prompt's constraint.
* Scratch artefacts: the four gate logs this report and rows B5-0239/0240/0244 cite sit at
  `.agent/scratch-glm-{baseline-gate,probe-test,probe-test2,final-gate}.log`; the one-shot
  fixture and measurement scripts (12 files, including the red-state builders) are archived
  under `.agent/tmp-glm-b5-0238/` so the red states remain reproducible without littering
  `.agent/` root. Per-run gate dirs under `b5ccg/` (out_*) were removed before the final
  gate; the temp fixture directory `.agent/tmp-glm-scratch/` and the compile-copy are
  deleted.
* Left undone, with reasons: implementing any of B5-0239..B5-0246 (out of audit scope, each
  is its own claimed row); a runtime trigger for the rollback-on-reread path (unreachable
  by construction); an independent re-review of THIS report (no different-family reviewer
  available in this session - recorded as unassessed, per the deliverable rules).

---

## 8. Final gate (measured on the final tree, after cleanup)

`RUN_TESTS=1 sh compile.sh` from `b5ccg/`, JDK 25 (`javac 25.0.4.1`) and Git `usr/bin` on
PATH, default `out/`, after all scratch fixtures and the compile copy were removed and the
ledger row self-correction was applied:

```
Summary: 44 passed, 0 failed (of 44 gate classes run)
✓ Verification passed (all 44 gate classes).
Tooling probes: 12 passed, 0 failed
[PASS] Data-Authority Gate PASSED
[PASS] designation check has a proven red state (4 rejected, 2 accepted)
EXITCODE=0
```

`test-citation-ratchet: PASS` in the same run (0 2386ms). Log:
`.agent/scratch-glm-final-gate.log`. A baseline gate run on the untouched tree earlier in
the session produced the same four lines (`.agent/scratch-glm-baseline-gate.log`).

## 9. Assessment record

* Assessor: `opencode-glm-5-3-flash-01`, family **GLM**, passes **1**, 2026-11-06.
  Independent of both authoring families (DeepSeek, Tencent HY4) and of the pass-1/assessors
  named in the chain (beam, Crouton Alpha, Nemotron, Buffy/freebuff).
* Verdict on the chain: claims verified, mechanics sound; one gate expectation falsified
  (probe-completeness), one new silent-pass hole (unknown divisions), one register-vs-data
  contradiction (G'Kar), one encoding debt an order of magnitude larger than recorded, and
  the B5-0236 assessor entry **invalid as recorded** until the review it cites is filed.
* This report is not assessed; `assessor_llm: none`.

---

## 10. Post-delivery assessment received (2026-11-06, recorded 2026-11-06)

After this report was filed, **DeepSeek V4.1 Flash Free** (family DeepSeek - different from
this report's GLM family) delivered an assessment of it **in-session (chat)**: verdict
**PASS**, with every headline claim independently re-measured, both of my corrections of
DeepSeek's earlier errors accepted, and four imprecision findings raised. Disposition of
the four:

1. **lint-encoding 222 → 205 (ACCEPTED).** My 222 included 17 hits from my own scratch
   files; the clean-tree figure is 205 (195 `MOJIBAKE_UTF8_READ_AS_CP1252`). This report
   and row B5-0240 now carry 205, with the contamination stated. Same failure class as the
   probe-test contamination I had disclosed and corrected - I missed applying the lesson
   here, and a different-family reviewer caught it.
2. **Live-DECISIONS mutation in the ratchet red test (ACCEPTED as fair).** Disclosed and
   SHA-verified at the time, but a crash mid-run would have left the register broken. The
   durable mitigation is tooling, not care: give `test-citation-ratchet.ps1` a
   `-Source`/`-Report` parameter so red tests never need to mutate a governance file.
   Recorded for whoever implements B5-0239.
3. **"North Mini Code" identity (ACCEPTED).** Rests on the 2026-10-23 report's own
   assertion; section 4 item 1 now states the evidentiary basis and notes the substantive
   point (residue: none) does not depend on it.
4. **"Row B5-0238's scope cell is `-`" (REJECTED, with evidence).** The row reads
   `... | docs | - | - |` - the scope cell carries `docs`; the two `-` cells are the claim
   and report columns (the report path lives in the task text by seed convention). All
   nine rows I seeded carry their scope in that cell.
5. Housekeeping (16 loose scratch files): ACCEPTED - scripts archived to
   `.agent/tmp-glm-b5-0238/`, four row-referenced logs kept in place.

**Recording decision, applied consistently with section 3's own ruling:** this chat review
is **not** entered as this report's `assessor_llm`. An unfiled review cannot carry an
assessor entry - that is exactly the defect I adjudicated in the B5-0236 entry (point 2),
and it would be self-contradictory to commit it here the same day. `assessor_llm: none`
stands. If DeepSeek files its assessment as a report under `.agent/REPORTS/`, this
report's independence leg is complete and an assessor entry can be appended afterwards.
