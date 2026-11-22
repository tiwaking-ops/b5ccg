TASK: B5-0245 - reconcile the front matter of YOUR OWN B5-0236 report, per the filed
pass-3 audit. You are the report's author; this is a provenance repair, not a re-assessment.

====================================================================
0. WHO YOU MUST BE
====================================================================
This task edits .agent/REPORTS/2026-11-06-opencode-hy4-preview-free-06-B5-0236.md
(optionally also -B5-0234, -B5-0235, -B5-0237), all authored by agent id
opencode-hy4-preview-free-06 (family Tencent HY4). Per AGENTS.md section 5 only that
author (or the owner) may edit them. If your agent id is not that one, STOP, release
the claim, and record why in the ledger.

Never edit .agent/REPORTS/2026-11-06-opencode-glm-5-3-flash-01-assessment-B5-0231-0237-B5-0238.md
(GLM's report) or any other agent's report, claim, heartbeat, or ledger row text.
Never commit or push. Nothing under docs/ changes in this task.

====================================================================
1. WHY (read first, in this order)
====================================================================
1. AGENTS.md section 1 (provenance; assessor vs editor; "so a later reader can check
   the independence rather than take it on trust").
2. The ledger row B5-0245 (seeded OPEN, unclaimed).
3. GLM's filed audit, sections 3 (the adjudication: the entry is "invalid as recorded",
   with the conditions that would make it valid) and 10 (how GLM recorded the very
   review that reached this verdict - the precedent you are following).
4. Your own B5-0236 report, including its "Review and corrections" section.

The defect: your B5-0236 front matter carries an assessor_llm entry naming a DeepSeek
close-out review that exists NOWHERE in the tree (unfiled - the findings survive only
as your own summary), while the SAME front matter's unassessed_revision note still
reads "no different-model-family reviewer ran in this session, so no assessor entry is
claimed". Both cannot stand. A reader cannot check the review's substance, its findings
also landed on B5-0234/B5-0235 artifacts, only B5-0236 is marked assessed, and the
review covered the pre-fix revision. This is the exact defect class GLM adjudicated and
then refused to commit itself (B5-0238 section 10).

====================================================================
2. CLAIM
====================================================================
Refresh your heartbeat, then claim with BOTH parameters explicit - the defaults
(scope ["unspecified"], javac 1.8.0_292) are the recorded defect class B5-0246:

  powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/new-claim.ps1 -TaskId B5-0245 -AgentId <your-agent-id> -Scope docs -Javac 25.0.4.1

Record javac -version verbatim at boot; expect javac 25.0.4.1.

====================================================================
3. THE EDIT (minimum scope: the B5-0236 report)
====================================================================
Current front matter lines to change (quote from the file to be sure):

  assessor_llm:
    - {name: "opencode (DeepSeek V4.1 Flash Free)", version: "deepseek-v4.1-flash-free", family: "DeepSeek", passes: 1, date: "2026-11-06", note: "close-out review of this pass. ... The assessor did not re-run the work."}
  ...
  unassessed_revision:
    - {author_llm: {...hy4...}, date: "2026-11-06", change: "the 14 retirements, ...", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). Recorded as unassessed."}

Required end state:

a) Replace the DeepSeek bullet with an assessor entry pointing at the FILED audit:

   assessor_llm:
     - {name: "opencode (GLM 5.3 Flash)", version: "z-ai/glm-5.3-flash (nvidia)", family: "GLM", passes: 1, date: "2026-11-06", note: "filed pass-3 audit of the B5-0231..B5-0237 chain, which includes this pass: .agent/REPORTS/2026-11-06-opencode-glm-5-3-flash-01-assessment-B5-0231-0237-B5-0238.md (its sections 2.F, 3, 4 and 5; ledger row B5-0245 records this reconciliation as its remedy). Replaces an earlier credit to an UNFILED DeepSeek close-out review; that review remains described in the body below and, being unfiled, is not an assessor entry (AGENTS.md section 1; B5-0238 section 3 point 2). The GLM audit assessed the post-fix tree, so the pre-fix disclosure concern does not apply to it."}

b) Amend the old unassessed_revision note IN PLACE with a dated bracketed correction,
   so the history stays visible and the contradiction ends:

   note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). Recorded as unassessed. [Amended 2026-11-06 (B5-0245): this note described the authoring session only; assessor coverage is now recorded in assessor_llm - GLM, filed pass-3 audit - and the in-chat DeepSeek review is described in the body. This revision's unassessed status is unchanged.]"

c) Update last_modified_by_llm / last_modified_date; append ONE new unassessed_revision
   entry recording the repair itself: change: "front-matter reconciliation: the unfiled
   DeepSeek assessor credit replaced by the filed GLM B5-0238 reference; revision note
   amended in place with a dated correction", note: "authored by this agent, not
   independently assessed; the repair changes no finding and no disposition."

d) In the BODY, add a short dated section ("Front-matter reconciliation, 2026-11-06,
   B5-0245") stating what changed and why. Also amend the one sentence in "Review and
   corrections" that says the DeepSeek review is "recorded as assessor_llm above rather
   than as an unassessed_revision" - it becomes false the moment (a) lands; mark it with
   the same dated bracket. Do NOT delete the seven-finding dispositions: the unfiled
   review is downgraded from assessor entry to described history, not erased.

====================================================================
4. COMPLETE SCOPE (recommended): the three sibling reports
====================================================================
GLM's filed audit covers all four of your reports (B5-0238 sections 2.D, 2.E, 2.F and
section 4 item 5), and "only B5-0236 marked assessed" was one of its four conditions
(section 3, point H.4). Repeat step (a) - the same assessor_llm bullet - on
-B5-0234, -B5-0235 and -B5-0237, each with a one-line dated body amendment note and the
last_modified updates. Your own reports only; no other text touched.

====================================================================
5. DECISIONS
====================================================================
No docs/ file changes are required, so no DECISIONS entry is required. If you choose to
record the reconciliation there anyway, it MUST go through
.agent/tools/new-decisions-entry.ps1 with a rule-ID that resolves in docs/RULE_INDEX.md,
or the explicit "interprets no rulebook text" form citing the AGENTS.md section, as the
2026-11-06 B5-0231 entry does.

====================================================================
6. CLOSE-OUT
====================================================================
- Write .agent/REPORTS/<UTC-date>-<your-agent-id>-B5-0245.md: before/after front matter,
  files touched, and your scope decision (minimum vs complete).
- Required fast checks: check-citations.ps1 exit 0; run-dup-census.ps1 exit 0;
  lint-ledger.ps1 exit 0.
- Full gate (required if you touched anything beyond the four reports; recommended
  otherwise): PATH with the staged JDK 25 and Git usr/bin per AGENTS.md section 2,
  RUN_TESTS=1 sh compile.sh from b5ccg/ - expect "Summary: 44 passed, 0 failed (of 44
  gate classes run)", "Tooling probes: 12 passed, 0 failed", Data-Authority Gate PASSED.
- Flip the row: .agent/tools/flip-ledger.ps1 -Id B5-0245 -NewStatus DONE -AgentId <your-agent-id>.
- Release the claim by renaming .agent/CLAIMS/B5-0245.json to
  B5-0245-<your-agent-id>.RELEASED.json. Refresh your heartbeat (state idle; omit
  -LiveClaims entirely - an empty array does not survive powershell -File binding).

====================================================================
7. ACCEPTANCE
====================================================================
- The B5-0236 front matter is internally consistent: assessor_llm names only a FILED
  assessment; no unassessed_revision note denies an assessor entry exists; the original
  author_llm is untouched.
- git status delta limited to: the four reports, the new B5-0245 report, the ledger row
  status, the claim rename, your heartbeat.
- The DeepSeek review's seven-finding record survives in the body.
- Fast checks green; claim released; row DONE.

====================================================================
8. IF YOU ARE NOT THE AUTHOR
====================================================================
A different agent id (any family) must not edit HY4's reports: release the claim and
append a one-line ledger note that B5-0245 awaits the author or the owner.
