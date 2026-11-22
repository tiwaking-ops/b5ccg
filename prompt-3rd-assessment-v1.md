TASK: Independent third-model-family audit of the b5ccg B5-0231..B5-0237 chain, and
of the assessment that reviewed part of it. You are the reviewer of record. You are
NOT working for any agent named below; you are auditing them.

====================================================================
0. ROLE AND INDEPENDENCE
====================================================================
You must be a model family different from BOTH:
  - DeepSeek   (authors of B5-0231, B5-0232, B5-0233, and the pass-2 proposal assessment)
  - Tencent HY4 (authors of B5-0234, B5-0235, B5-0236, B5-0237)
If you are either family, STOP and say so; a same-family review is not an assessment
(AGENTS.md §1) and would be recorded as an unverified claim, not as assessor_llm.
Record yourself with the family named, so a reader can check the independence.

Your job is adversarial: try to FALSIFY the claims, not confirm them. Every number
below was measured and every one may be wrong or stale -- re-measure before you
repeat it. Find what the authors missed. A review that returns "all good" without a
red state you built yourself is worthless.

====================================================================
1. BOOT AND HARD CONSTRAINTS
====================================================================
- Read, in this order: AGENTS.md (§1 provenance, §2 build, §3 statuses + Authority
  Designation + Proposal Self-Identification, §4 promotion + gate, §5 shared files),
  .agent/00_BOOT.md, docs/DECISIONS.md (the 2026-11-05 and 2026-11-06 entries),
  docs/AUTHORITY_INDEX.md, docs/CENSUS_TO_RULE_MAP.md, docs/RULE_INDEX.md,
  docs/RULE_COVERAGE_MAP.md, and .agent/TASK_LEDGER.md.
- The repo is on branch task/opencode-laguna-s-2-1-01-B5-0106 with many agents'
  uncommitted work. Nothing is committed or pushed. Never commit to main/master,
  never push. HEAD is stale: `git show HEAD:docs/DECISIONS.md` is an old
  UTF-16LE-corrupted blob (~473 KB, ~237k NULs); do NOT diff DECISIONS against HEAD.
  Verify the working tree directly.
- PowerShell 5.1 Add-Content/Out-File default to UTF-16LE. NEVER hand-append
  docs/DECISIONS.md, .agent/TASK_LEDGER.md, or either baseline file; use the tools.
- Never edit another agent's report, claim, heartbeat, or ledger row text. Rows are
  appended, not rewritten. If you find a defect, open a claimed row for it; do not
  silently fix it in someone else's artifact.
- One writer per scope (engine/, model/, ai/, ui/, resources/, tooling/, docs/). Check
  for live claims before claiming. Claim with .agent/tools/new-claim.ps1 (it refuses a
  claim against a row that is not OPEN, and refuses duplicate rows -- seed the row
  first with .agent/tools/append-ledger.ps1). 30-min TTL; heartbeat with
  .agent/tools/new-heartbeat.ps1. Highest existing row id is B5-0237, so your rows
  start at B5-0238.

ENVIRONMENT (the gate needs all of this):
  $env:PATH = "C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin;C:\Program Files\Git\usr\bin;" + $env:PATH
  $env:RUN_TESTS = "1"; cd C:\temp\projects\b5ccg\b5ccg; sh compile.sh
  Record `javac -version` verbatim at boot (expected javac 25.0.4.1). `sh` is not on
  PATH otherwise. A full gate run takes ~6-7 minutes.
  Tool quirks: $PSScriptRoot is empty while PS param defaults are evaluated -- resolve
  repo-root defaults inside the body. test-report-required.ps1 keys on the ledger's
  UTC mtime date and needs .agent/RESCUE/ledger-backup-<that-date>.json; today that is
  ledger-backup-2026-11-05.json.

====================================================================
2. WHAT YOU ARE REVIEWING (the chain)
====================================================================
All reports are in .agent/REPORTS/. Read each, then verify it.

  id      family   scope                 artifact under review
  B5-0231 DeepSeek tooling               gate harness: per-run gate log dir, lock
                                         ownership, param-guard; report ...deepseek...-B5-0231.md
  B5-0232 DeepSeek docs                  starter-deck proposal repair + ledger
                                         re-partition + DECISIONS re-filing; ...-B5-0232.md
  B5-0233 DeepSeek tooling               four proposal-hygiene guards + baselines;
                                         ...-B5-0233.md
  B5-0234 Tencent  docs                  18 unresolved RB: citations repaired;
                                         ...hy4-preview-free-06-B5-0234.md
  B5-0235 Tencent  docs,tooling,resources Authority Designation enforced;
                                         ...-B5-0235.md
  B5-0236 Tencent  docs                  29 marker-less proposals disposed;
                                         ...-B5-0236.md
  B5-0237 Tencent  tooling               ratchet self-test hunk; SUPERSEDED;
                                         ...-B5-0237.md
  assessment pass 2 (DeepSeek)           ...deepseek...-assessment-starter-deck-proposal-v2.md

Also in scope: the assessor_llm entry now on the B5-0236 report (it names DeepSeek
V4.1 Flash Free as an independent assessor), and the deleted third-party file
docs/proposals/prompt-repair-b5-0233.md.

====================================================================
3. PART 1 -- PASS-3 on the DeepSeek work (B5-0231/0232/0233)
====================================================================
This is the outstanding different-family assessment. Verify, do not trust:

A. Proposal repair (B5-0232). Target:
   docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md
   - Recompute the sets yourself: `python .agent/tools/proposal-census.py --check`.
     Claimed: starters=146, Appendix A=91, Appendix B=80, overlap=44.
   - Confirm Appendix A/B equal the live data, the §4.1 partition table unions to 91
     with no duplicate id, and every §4.1 row equals its ledger row.
     `powershell -File .agent/tools/check-proposal-partition.ps1`.
   - Ledger: rows B5-0206..B5-0214 claimed to hold 10/8/8/9/12/11/14/10/9 = 91; B5-0215
     and B5-0216 retired as MERGED INTO PRIMARY BATCHES; B5-0225 re-stated as 7 ids.
     Read the rows and check the arithmetic and the stated reasons.
   - The 23 `char_*` ids were reclassified from "transcription" to "scan verification".
     Spot-check several against .agent/CARD-TEXT/ and scan-data.json.
   - DECISIONS 2026-11-05 entry was re-filed from a UTF-16LE block to UTF-8 by a
     surgical byte-range replacement. Verify the file is valid UTF-8 with zero NUL
     bytes AND that the surrounding content was not mangled. (See Part 4, item 2 -- the
     file still has mixed EOL and mojibake; decide whether the repair is complete.)

B. The four guards (B5-0233). For EACH guard, build the violating fixture yourself and
   require a non-zero exit. A guard whose red state you cannot reproduce is unproven:
   - check-proposal-markers.ps1 + test-proposal-markers.ps1
   - check-proposal-partition.ps1 + test-proposal-partition.ps1
   - test-encoding-guard.ps1
   - test-citation-ratchet.ps1
   Baselines: .agent/CITATION_BASELINE.txt (now count|0),
   .agent/PROPOSAL_MARKERS_BASELINE.txt (now 11 entries). The baselines "may only
   shrink"; check the headers match what the tools measure.
   - new-decisions-entry.ps1: verify it refuses a non-UTF-8 target, a body with no
     resolvable rule-ID, and an unresolvable rule-ID, and that it rolls back on a
     failed re-read. (Note: a pre-existing scratch probe at
     %TEMP%\opencode\test_new_decisions.ps1 exists; do not rely on it -- write your
     own, and note that a naive heading regex over the real file false-fails because
     the date separator is U+2014.)
   - proposal-census.py: verify the emitted appendices match the live data by byte
     comparison, not by eyeball.
   - b5ccg/compile.sh TOOL_PROBES must list 12 probes. Confirm the gate actually runs
     all 12 and that removing one from a COPY makes the gate fail.

C. check-data-authority.py: run it and `--self-test`. Claimed: 4/4 authoritative
   characters match deployed; 3 domains registered "none established"; 4 red fixtures
   rejected, 2 accepted. Verify the red fixtures are real.

====================================================================
4. PART 2 -- PASS-3 on the Tencent HY4 work (B5-0234/0235/0236/0237)
====================================================================
D. Citations (B5-0234). Claimed: 0 unresolved RB: across 112 refs. Run
   .agent/tools/check-citations.ps1. Then verify the claim that NO rulebook id was
   renumbered or reused and that no id was invented: cross-check every RB: id cited in
   DECISIONS against docs/RULE_INDEX.md. Verify each of B5-0124, B5-0126, B5-0127,
   B5-0035, B5-0227 carries a dated `Correction 2026-11-06 (B5-0234)` line, and that
   the corrections describe the bad id rather than restating it (restating re-trips
   the checker).
E. Authority (B5-0235). authoritative-character-data.json must carry
   status:"Authoritative" and a provenance source, with the descriptive text preserved
   (source_description). Verify the `characters` array was not altered: the only
   machine-check is the gate's 4/4 field comparison -- state plainly that git cannot
   prove it (the file is untracked) and say what else you can prove.
F. Markers (B5-0236). docs/proposals/ must hold exactly 16 top-level files = 5 marked +
   11 grandfathered. docs/proposals/archive/ must hold the 14 retired files + README,
   with a written reason per file. Verify each moved file is byte-identical to its
   prior location modulo CRLF (the 9 tracked ones can be diffed via git show HEAD).
   Verify the 3 "// comment" JSONs contain no `//` and parse, and the 4th only had a BOM.
   Verify card-pool-corrected-premiere-v1.json is deliberately marker-less (DECISIONS
   line ~3538 records its markers were removed at promotion).
G. Ledger integrity. Run .agent/tools/lint-ledger.ps1, .agent/tools/lint-encoding.ps1,
   .agent/tools/check-claims.ps1. Confirm no live claims remain where rows are DONE.

====================================================================
5. PART 3 -- ASSESSMENT OF THE ASSESSMENT
====================================================================
The B5-0236 report front matter now carries an assessor_llm entry naming DeepSeek V4.1
Flash Free (family DeepSeek) as an independent assessor, "passes: 1", based on a
close-out review conducted in a prior session. That review raised roughly six findings;
HY4 accepted and fixed three and declined four. Adjudicate:

H. Decide whether the entry is valid under AGENTS.md §1. Points you must weigh and
   state a verdict on:
   1. Family: DeepSeek != Tencent HY4, so the family bar is met. Confirm.
   2. The review is UNFILED -- no assessment document exists in the tree; the findings
      exist only in a chat. §1 says name the family "so a later reader can check the
      independence rather than take it on trust". Can the substance be checked? Is an
      assessor entry valid with no filed assessment?
   3. The SAME report still carries an unassessed_revision entry whose note says "no
      different-model-family reviewer ran in this session, so no assessor entry is
      claimed." The two now contradict. Which should stand?
   4. The review covered the whole pass (two of its findings land on B5-0234's baseline
      comment and B5-0235's claim defaults), yet only B5-0236 is marked assessed while
      B5-0234/0235/0237 still read assessor_llm: none.
   5. The review was of the PRE-FIX revision; the three fixes were never re-reviewed by
      the assessor. Does "passes: 1" overstate? Does the note disclose it?
   6. The entry says "seven discrepancies raised". Independently reconstruct the count
      from the findings if you can; a miscount is minor but should be stated.
I. One of the review's own findings was WRONG and the author caught it. The review said
   the extra double-encoded em dash was at DECISIONS "line 3609" and that the true
   mojibake count was 10; the author said lines 3619 and 3622, total 11. Verify with
   byte offsets: find every occurrence of the byte sequence C3 A2 E2 82 AC in
   docs/DECISIONS.md and every U+FFFD. Decide who is right and why the two differ
   (hint: count `\n`, not `\r\n`; one DECISIONS entry uses lone-LF line endings). This
   matters because the assessor's own record must be accurate.

====================================================================
6. PART 4 -- CROSS-CUTTING DEFECTS AND OPEN ITEMS (each: verify, then decide)
====================================================================
1. check-proposal-markers.ps1 BLIND SPOTS. It validates presence + registration only.
   It cannot see: a non-front-matter archetype (a stub marker block with the real
   provenance block as body text), a duplicated front-matter block, or a fabricated
   author_llm. This is the exact hole that let a third-party file
   (docs/proposals/prompt-repair-b5-0233.md, "North Mini Code") pass the checker while
   misattributing its author to another agent. That file has since been DELETED;
   confirm no residue and confirm no other file in the tree carries that hand. Then
   decide whether to open a claimed tooling row to require exactly one well-formed
   front-matter block and a real author_llm matching a live heartbeat or released claim.
   Reproduce the hole: build a fixture with a stub marker block + a body provenance
   block and show the checker passes it.
2. DECISIONS mojibake + mixed EOL. Nine U+FFFD (lines 508-518, 3301) and two
   double-encoded em dashes (lines 3619, 3622), all predating this pass.
   test-encoding-guard.ps1 cannot see any of them (all are valid UTF-8). Also the
   B5-0231 entry uses lone LF internally, which is why line counting diverges. Decide
   whether the guard should be extended (e.g. reject U+FFFD, reject mojibake patterns,
   or enforce uniform EOL) and open a row if so.
3. Ledger row B5-0236 still states a false premise ("carry // comments"). Rows are
   appended; decide the right mechanism (a correcting row, or a convention for row
   errata) rather than editing history in place.
4. Released claim files B5-0235-...RELEASED.json and B5-0236-...RELEASED.json carry
   new-claim.ps1 defaults (scope ["unspecified"], javac 1.8.0_292), contradicting the
   rows' scopes and the reports' javac 25.0.4.1. Decide whether rewriting a released
   claim is legitimate (the author argued it would assert provenance it did not have)
   or whether the claim tool should refuse to create a claim without an explicit scope.
5. B5-0237 is SUPERSEDED though its named work was performed (attributed to B5-0234).
   flip-ledger.ps1 has no "done elsewhere" status. Decide if a status is needed.
6. test-report-required.ps1 only requires an RB: token to EXIST, not to resolve; the
   resolving check lives in check-citations.ps1. Decide if that probe should resolve.
7. Confirm the deleted prompt-repair-b5-0233.md leaves no dangling reference in the
   ledger, DECISIONS, or either baseline.

====================================================================
7. DELIVERABLES
====================================================================
- One assessment report at .agent/REPORTS/<UTC-date>-<your-agent-id>-assessment-B5-0231-0237.md.
  Use the front-matter shape of the existing pass-2 assessment report as a template:
  author_llm = you; assessor_llm: none (the report itself is not assessed); an
  `assessment_record` block naming you as the assessor, your family, the target set,
  and passes: 1; and unassessed_revision for the report itself. State clearly which
  revision (pre-fix / post-fix) each verdict applies to.
- A per-claim verdict table: TRUE / FALSE / UNPROVEN, each with the command you ran and
  its raw output, plus any red state you built yourself.
- For every defect you confirm: an OPEN ledger row (seeded with append-ledger.ps1,
  claimed with new-claim.ps1) or a written reason you did not open one.
- If you create or change any file under docs/, log it in docs/DECISIONS.md ONLY via
  .agent/tools/new-decisions-entry.ps1, with at least one rule-ID that resolves in
  docs/RULE_INDEX.md (or an explicit "interprets no rulebook text" statement citing the
  AGENTS.md section, as the 2026-11-06 B5-0231 entry does). Do not pad the entry with
  per-class citations.
- If your finding is that docs/DECISIONS.md needs a mojibake/EOL repair, that is a
  claimed docs row, not an edit smuggled into this audit.
- Provenance: record yourself as author and (independently) as the assessor of the
  audited work; never as both author and assessor of the same document. If you cannot
  get a different-family review of YOUR report, record it unassessed -- do not claim
  one.
- Full gate on your final tree: RUN_TESTS=1 sh compile.sh; expect exit 0,
  "Summary: 44 passed, 0 failed (of 44 gate classes run)", "Tooling probes: 12 passed,
  0 failed", "Data-Authority Gate PASSED", "designation check has a proven red state".
  Quote the measured line, not a remembered one.
- Flip your rows DONE with .agent/tools/flip-ledger.ps1 -Id <row> -NewStatus DONE
  -AgentId <your-agent-id> (needs a report file matching *<Id>*.md and an owned
  claim). Release each claim by renaming .agent/CLAIMS/<row>.json to
  <row>-<your-agent-id>.RELEASED.json. Refresh your heartbeat.

====================================================================
8. REPORT BACK
====================================================================
Return: your model family; the row(s) you claimed; a TRUE/FALSE/UNPROVEN verdict per
Part 1-4 item with the command and raw result; every falsified claim; the count of
guards whose red state you reproduced; your verdict on the B5-0236 assessor_llm entry
(valid / invalid / valid-with-conditions) and why; the final gate summary line; and
anything you deliberately left undone with the reason.