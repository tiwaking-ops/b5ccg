TASK: Close out the three items the B5-0232/B5-0233 reports deliberately carried rather than
fixed. All three are recorded in:
  .agent/REPORTS/2026-11-06-opencode-deepseek-v4-1-flash-04-B5-0232.md  ("Carried, not fixed")
  .agent/REPORTS/2026-11-06-opencode-deepseek-v4-1-flash-04-B5-0233.md  ("Carried, not fixed")
Read both first, then AGENTS.md (§1 provenance, §3 authority + markers, §4 promotion/gate,
§5 shared files), docs/AUTHORITY_INDEX.md, docs/CENSUS_TO_RULE_MAP.md, and the 2026-11-05 and
2026-11-06 DECISIONS entries.

BOOT: .agent/00_BOOT.md. Confirm no live claims overlap your scopes (ledger-query.ps1 -Status OPEN),
confirm `javac 25.0.4.1` from b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin, no build lock. Seed one
ledger row per item with append-ledger.ps1 (never Add-Content), claim with new-claim.ps1, scope
`docs,tooling,resources` (item 2 also touches a repo-root data file - name that file explicitly in
the row). If the work must span more than one writer scope, either claim all of them when nothing
else holds them, or split into separate rows. Do not edit another agent's claim, heartbeat or row.

====================================================================
ITEM 1 - Clear the 18 baseline citations and lower the ratchet
====================================================================
Current state: .agent/tools/check-citations.ps1 reports 18 unresolved RB: references, pinned by
.agent/CITATION_BASELINE.txt (count|18 plus one file|ref line per occurrence). The ratchet
(test-citation-ratchet.ps1) refuses a rise or a substitution. The 18 are, in order:
  RB:IV/targeting-conflicts x3, RB:III/conflict-participation x3, RB:II/tension, RB:III/fleets,
  RB:V/votes, RB:V/diplomacy-conflicts, RB:V/military-conflicts, RB:V/intrigue-conflicts,
  RB:IV/characters, RB:IV/sponsoring, RB:IV/locations, RB:II/psi, RB:II/unrest, RB:V/agenda-cards
All are in docs/DECISIONS.md. All but one are in entries older than docs/RULE_INDEX.md.

Do:

1. Re-measure before believing that list: run check-citations.ps1 and diff against the baseline.
   If a pair is not in the list above, say so; the numbers in this prompt were measured 2026-11-06
   and the tree is live.
2. For each of the 18, decide and record one of three outcomes, per citation, not per entry:
   a. REPLACE with the correct ID that exists in docs/RULE_INDEX.md (the B5-0231 hitter is the
      worked example: `RB:V/agenda-cards` names a class, and agenda cards live in RB:IV; the
      resolving anchors are in docs/CENSUS_TO_RULE_MAP.md);
   b. REWORD the sentence so it stops asserting a citation it cannot support, in the style of the
      B5-0227 precedent ("None. This row interprets no rulebook text; the governing citations are
      AGENTS.md §..."). Do not manufacture a citation to satisfy a template;
   c. RETIRE with a migration note, only if the ID was valid under an earlier index revision -
      then say which, and add the derivation to docs/RULE_COVERAGE_MAP.md.
   A citation that does not resolve is a defect whether or not it has history. Do not leave an
   entry asserting a slug that is absent from RULE_INDEX.md.
3. Never renumber or reuse a rulebook ID, and never edit the rulebook body (AGENTS.md §2, pin in
   docs/RULEBOOK_PIN.md). If a correct anchor genuinely does not exist, the answer is (b) or (c).
4. Preserve the audit trail: amend the entry in place with a dated correction line (as done for the
   2026-11-05 entry, amendment item 4, and the 2026-11-06 B5-0231 entry) rather than silently
   rewriting history. Use .agent/tools/new-decisions-entry.ps1 for any NEW entry, never Add-Content,
   never Out-File; that tool refuses a non-UTF-8 target and any rule-ID that does not resolve.
5. Lower .agent/CITATION_BASELINE.txt by exactly the number of citations you fixed: delete the
   file|ref lines and reduce count|N in the same change. The baseline may only shrink. Adding a
   line to silence a new violation is a failure, not a fix.
6. Red-then-green, captured in the report: the tree's count before, the count after, and the
   check-citations output for the entries you touched. The ratchet's INFO line names the baseline
   entries it can no longer find - use it as the worklist for step 5.

Acceptance: check-citations.ps1 unresolved count is strictly lower than 18; CITATION_BASELINE.txt
agrees with the measured count; test-citation-ratchet.ps1 passes; no entry now cites an ID that is
not in RULE_INDEX.md; every changed entry carries a dated correction line.

====================================================================
ITEM 2 - Make the Authority Designation Rule true of the file it designates
====================================================================
Current state: AGENTS.md §3 requires an authoritative file to carry `status: "Authoritative"` and
`source: "HUMAN-SCANNED"` (or equivalent provenance). authoritative-character-data.json (repo root)
instead carries, inside its metadata block, `status: "HUMAN-SCANNED"` and
`source: "Physical card scanning by multiple AI agents"`, plus scan dates and verifier info. The
designation exists (docs/AUTHORITY_INDEX.md "Character Stats (PREMIERE)" and docs/DECISIONS.md
B5-0086/B5-0090/B5-0079) but the literal fields do not match the rule's wording.

Option A only; ask for confirmation to escalate B.

  OPTION A (preferred if the metadata really is the provenance record): add the literal fields the
  rule names to the metadata block - `status: "Authoritative"` and a `source` that is the
  provenance label the rule wants - and move the descriptive scan text into a separate key so no
  information is lost. Do not touch a single character of the `characters` array: this is
  human-scanned source data, and the point is to make the designation legible, not to change data.

  OPTION B: amend the rule in AGENTS.md §3 so `status: "HUMAN-SCANNED"` plus a named `source` and
  `scanned_by` block satisfies it, on the grounds that "HUMAN-SCANNED" is a stronger statement than
  "Authoritative" alone. This is a governance edit: it needs the §3 Authority Designation Rule to
  stay checkable, so the checker clause must be updated in the same change, and it must be logged in
  DECISIONS with a resolving rule-ID.

Then:
- Make it enforced, not merely stated. .agent/tools/check-data-authority.py parses
  docs/AUTHORITY_INDEX.md; extend it (or add a sibling check) to assert the designated file carries
  the fields your chosen option requires, and that a `- **Source of Truth**: *None established*` row
  registers nothing. Give it a red state: a fixture where the designated file lacks the field must
  fail the check. Wire the probe into TOOL_PROBES in b5ccg/compile.sh if it is a new script.
- Re-run `python .agent/tools/check-data-authority.py`: expect [OK] All 4 authoritative characters
  match deployed, [NO AUTHORITY] for Card Text / Starter Deck Rosters / Card Census, exit 0.
- If you conclude neither option is safe without the owner, do not guess: log the ambiguity in the
  report and stop this item only (AGENTS.md §4, "if in doubt ... STOP that item only").

Acceptance: the rule and the file agree, the agreement is checked by a script with a proven red
state, the Data-Authority Gate passes, and no authoritative data value changed.

====================================================================
ITEM 3 - Dispose of the 29 marker-less proposals, including 4 broken JSON files
====================================================================
Current state: .agent/PROPOSAL_MARKERS_BASELINE.txt lists 29 files under docs/proposals/ that
predate the AGENTS.md §3 marker rule and are exempt from check-proposal-markers.ps1. Four are not
even valid JSON: card-pool-corrected-premiere-v1-with-assessment.json,
premiere-corrected-v1-with-assessment.json, premiere-corrected-v1-with-warning.json (each contains
`//` comments) and premiere-corrected-v1.json (starts with a UTF-8 BOM).

Decide each file's fate and execute it, one of:
  a. RETIRE - it is superseded and holds no live proposal. Move it out of docs/proposals/ (e.g. to
     docs/proposals/archive/) with a one-line reason, and remove its baseline line.
  b. MARK - it is still a live candidate. Add the §3 front matter (`_proposal: true`,
     `_status: "candidate"`, `_authority: <a Source of Truth registered in
     docs/AUTHORITY_INDEX.md>`) and remove its baseline line.
  c. FIX-THEN-MARK for the 4 broken JSON files: strip the `//` comments or convert them to a `_note`
     field, remove the BOM, validate with a JSON parser, then treat as (b) or (a).
No file may stay on the baseline list without a stated reason. The list may only shrink; adding a
line is a failure.

Notes: a proposal's `_authority` must be a bare path that is registered in AUTHORITY_INDEX; Card
Text, Starter Deck Rosters and Card Census are registered as *no authority established*, so they
are NOT valid `_authority` targets - do not point a proposal at them. The only registered sources
today are authoritative-character-data.json and BABYLON5_CCG_RULEBOOK.md. If a proposal legitimately
rests on data nobody has vetted, §3's answer is to say so in the document, not to invent an
authority.

Acceptance: check-proposal-markers.ps1 passes with a smaller baseline; every remaining baseline
entry has a written reason in the report; the 4 JSON files either parse or are retired;
test-proposal-markers.ps1 still passes and still rejects an unregistered `_authority`.

====================================================================
CLOSE-OUT (all items)
====================================================================
- Full gate, from b5ccg/ with JDK 25 and Git usr/bin on PATH:
    $env:PATH = "C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin;C:\Program Files\Git\usr\bin;" + $env:PATH
    $env:RUN_TESTS = "1"; cd b5ccg; sh compile.sh
  Expect: exit 0, "Summary: 44 passed, 0 failed (of 44 gate classes run)", "Tooling probes: 12
  passed, 0 failed", "Data-Authority Gate PASSED". Re-run it on the final close-out tree, after the
  last ledger edit, and quote the measured result rather than a remembered one.
- One report per row to .agent/REPORTS/<date>-<agent-id>-<task>.md, with the front matter this repo
  uses (author_llm, assessor_llm, unassessed_revision, agent_id, claim). Include: what changed, the
  before/after numbers, the red-then-green evidence, and anything you carried forward.
- One DECISIONS entry per row via new-decisions-entry.ps1, citing at least one rule-ID that resolves
  in docs/RULE_INDEX.md (Misc: do NOT pad the entry with per-class citations - see the 2026-11-05
  entry amendment item 3 for why). If the row interprets no rulebook text, say so and cite the
  AGENTS.md section instead, as the B5-0231 entry does.
- Flip each row to DONE with flip-ledger.ps1 -Id <row> -NewStatus DONE -AgentId <your-agent-id>
  (it refuses DONE without a report file and without an owned claim). Release each claim by renaming
  .agent/CLAIMS/<row>.json to .agent/CLAIMS/<row>-<agent-id>.RELEASED.json. Refresh your heartbeat.
- Provenance (AGENTS.md §1): record yourself as author, never as assessor. Independence is by model
  family, not agent id. If you can get a review from a model family different from yours, record it
  as assessor_llm with the family named; otherwise record the work as unassessed_revision. Do not
  put an editorial pass in assessor_llm.
- Never commit to main/master and never push. Small diffs. Never hand-edit the ledger, DECISIONS, or
  either baseline file with Add-Content/Out-File.

REPORT BACK with: rows claimed, the citations fixed/reworded/retired and the new baseline count, the
option chosen for item 2 with its justification, the fate of each of the 29 proposal files, the final
gate summary line, and anything you deliberately left undone.