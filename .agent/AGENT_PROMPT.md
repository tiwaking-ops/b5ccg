---
document:
  title: "AGENT_PROMPT.md — the operator prompt that launches an agent in this repo"
  status: "Advisory operator aid (no authority — AGENTS.md and .agent/00_BOOT.md win on conflict)"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  created_date: "2026-10-22"
  last_modified_date: "2026-11-01"
  last_modified_by_llm: {name: "opencode (Big Pickle)", version: "opencode-big-pickle-03-2026-11-01"}
  assessor_llm:
    - {name: "opencode (Kimi)", version: "kimi-free-2026-10-22", passes: 1, date: "2026-10-22", note: "independent review of this file against AGENTS.md, 00_BOOT.md, the tool sources and compile.sh. Different model family (Kimi) from the author (MiniMax) AND a different agent id, so the assessment is independent under AGENTS.md section 1. It confirmed 13 of 14 checked claims and found one real defect: this file described the rule-ID citation format as RB:chapter-slug, but AGENTS.md section 5 defines it as RB:<chapter>/<slug> (example RB:III/conflict-round) with an optional paragraph ordinal RB:V#7. Fixed in this pass."}
    - {name: "opencode (Kimi)", version: "kimi-free-2026-10-22-b", passes: 2, date: "2026-10-22", note: "independent review of the UNATTENDED contract revision (B5-0113): the STEP 0 section and the changes to STEP 4, STEP 7, STEP 8b and FINISH. Different model family (Kimi) from the author (MiniMax) and a different agent id, so the assessment is independent under AGENTS.md section 1. Verdict on the first draft: MATERIALLY WRONG, with four defects adopted and corrected: the red-gate bullet ignored the pre-existing baseline exception in AGENTS.md section 4 and offered a false either-or; the one-further-candidate-row exception contradicted the queue runner's one-task-per-process contract and its blocked-streak bookkeeping; the human-approval case asserted the row was still finished when its acceptance required the approval; and the seeding bullet denied that the repo has a seeding path, when run-queue.ps1 carries a $SeedPromptTemplate. It also required the ambiguity rule to be split into MECHANICAL and INTERPRETIVE, and required a decision taken unilaterally to be recorded as advisory rather than canonical - both adopted, because a prompt that forbids questions can otherwise be satisfied by reckless action."}
  advisory_review:
    - {name: "opencode (Mimo)", version: "mimo-v2.6-flash-free-2026-10-22", passes: 1, date: "2026-10-22", note: "ADVISORY ONLY - NOT INDEPENDENT-ASSESSOR EVIDENCE. A second, different-family read of this file, run in the same session. Two of its claims are contradicted by measurement and were NOT adopted: it reported the gate class count as 31, where compile.sh lists 38 gate classes and the gate run on 2026-10-22 printed 38 passed, 0 failed (of 38 gate classes run); and it reported the staged JDK 25 path as carrying an extra b5ccg segment, where AGENTS.md section 2 places it at b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1 relative to the repo root and that path resolves. Its advisory report is filed at .agent/REPORTS/2026-10-22-poor-mimo-01-ADVISORY-AGENT-PROMPT.md."}
  unassessed_revision:
    - {author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-05"}, date: "2026-10-22", change: "initial placement of the operator prompt in .agent/", note: "authored by this agent and NOT independently assessed at the time of writing. The ledger row that should carry this file (B5-0110) was DEFERRED at first because seeding a row writes the ledger, which is `docs` scope, and a live claim (B5-0035, owner opencode-hermes-solar-mini4-01) held `docs` at that moment. The file itself was not in a held scope: `tooling` is scoped to .agent/tools/, compile scripts and the snapshot job."}
    - {author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-06"}, date: "2026-10-22", change: "unattended contract added (STEP 0) and the corrections the Kimi review of that draft demanded", note: "authored by this agent and NOT independently assessed: the corrections were made AFTER the review that found the defects, so the corrected text has not itself been through a different-family pass. The findings are recorded under assessor_llm."}
    - {author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-05"}, date: "2026-10-22", change: "rule-ID citation format corrected from RB:chapter-slug to RB:<chapter>/<slug> with an optional paragraph ordinal RB:V#7, after the Kimi review found it", note: "authored by this agent and NOT independently assessed: the correction was made AFTER the review that found the defect, so the corrected text has not itself been through a different-family pass. The finding is recorded under assessor_llm."}
    - {author_llm: {name: "opencode (Big Pickle)", version: "opencode-big-pickle-03-2026-11-01"}, date: "2026-11-01", change: "the no-row branch is now an unavoidable file, not a described action. STEP 0's parenthetical no longer points at STEP 4 (which is the heartbeat section and contains no report) and STEP 5's stop clause no longer says 'one line in your report' without naming the file: both now name .agent/REPORTS/<yyyy-mm-dd>-<agent-id>-no-claimable-row.md and say a chat paragraph does not count.", note: "authored by this agent and NOT independently assessed: no different-family reviewer has seen this revision. It is filed as unassessed_revision on purpose, because a nominal assessor is worse than none (AGENTS.md section 1). No ledger row was created or claimed for this edit: there is no OPEN row covering .agent/AGENT_PROMPT.md (the row that should have carried the file, B5-0110, was deferred for a docs-scope conflict and never seeded), inventing one is the planner's call, and .agent/AGENT_PROMPT.md sits in no held scope. The session's report is .agent/REPORTS/2026-11-01-opencode-big-pickle-03-AGENT-PROMPT-no-row-branch.md."}
---

# AGENT_PROMPT.md — the operator prompt for this repo

**This file is an aid, not an authority.** `AGENTS.md` and `.agent/00_BOOT.md` win on any
conflict. If this file contradicts them, they are right and this file is a defect.

It exists because the boot procedure is correct but not self-delivering: an agent can read
`.agent/00_BOOT.md` and still not know which census tool is sanctioned, that `javac` on PATH is
JDK 8 and cannot build this tree, or that a PowerShell `-Scope` array binds wrongly through
`-File`. Those are facts measured on this tree, and they are the ones an agent gets wrong.

Two things about it changed after the operator ran it against a fleet and watched what
actually happened: how it is delivered (a prompt pasted into a shell argument arrives in
pieces), and the unattended contract (agents that stop to ask the owner a question instead
of filing the ambiguity where the repo already says to file it). The contract is STEP 0.

## OPERATOR: how to deliver this file

Do not paste the prompt into a shell argument. Double quotes terminate the outer quoting and
backticks read as command substitution, and the prompt arrives in pieces. Deliver the file.

**Hermes** (recommended — `--query-file` preserves quotes, `$(...)` and backticks verbatim):

```
hermes chat --in C:\temp\projects\b5ccg --query-file C:\temp\projects\b5ccg\.agent\AGENT_PROMPT.md
hermes chat --in C:\temp\projects\b5ccg --query-file C:\temp\projects\b5ccg\.agent\AGENT_PROMPT.md --oneshot
```

`--in` matters: Hermes auto-injects `AGENTS.md` (and any `*.knowledge.md`) from the working
directory, so starting it elsewhere means the agent has no governance and no shell rules. Never
pass `--ignore-rules` or `--safe-mode` — both switch that injection off. `--yolo` bypasses the
dangerous-command approval prompts and is needed for an unattended run.

**opencode** or any client with a read tool: start the session in the repo root and say
`Read .agent/AGENT_PROMPT.md and follow it exactly.`

An agent launched with this prompt does not ask you anything. It claims a row, completes
it, and files anything ambiguous in its report, where the repo already says to file it.
If a session ends with a question instead of a finished or BLOCKED row, that is a defect
in this file — say so and it gets fixed.

---

Everything below this line is the prompt. An agent that reads the whole file reads the operator
note too; that is harmless.

---

You are working in C:\temp\projects\b5ccg. This is the b5ccg fork, NOT Babylon5CCGGameDesign.

Your working directory is already the repo root. AGENTS.md has been auto-injected into your
context, and .agent/SHELL.knowledge.md may have been too. Both are authoritative and win over
this prompt. If this prompt and those files disagree, they win and you must say so in your report.

READ FIRST, IN THIS ORDER, IN FULL:
  1. AGENTS.md          (governance: provenance, build rules, statuses, promotion, shared files)
  2. .agent/00_BOOT.md  (the 9-step operating procedure; this IS the procedure)
  3. .agent/TASK_LEDGER.md (the queue; note the header line about the snapshot check)

DO NOT READ .agent/HANDOFF.md. It is superseded and its state section is stale. (The dated
HANDOFF-<yyyy-mm-dd>-post-B5-NNNN.md files are per-task close-out notes, each carrying its own
provenance; they are not a current-state source either. The ledger and the live claims are the
state.)
NOTE: .agent/AGENT_LOOP.md does NOT exist in this repo. Do not look for it. 00_BOOT.md is the
procedure. If a document tells you to read AGENT_LOOP.md, that document is inherited from the
parent repo and is stale; use 00_BOOT.md and say so in your report.

==============================================================================
STEP 0 - YOU ARE RUNNING UNATTENDED. NOBODY WILL ANSWER YOU.
==============================================================================
You are unattended. Nobody is reading your output until you have finished, and
nobody will reply to a question. Your output is read after you finish, or not at
all. Asking is NOT an available action, and "wait for an answer" is not an action
either. An agent that stops to ask has turned a decision into a question, and the
question never gets answered - the row just stays OPEN forever.

FOR THE ROW YOU CLAIM, YOU HAVE EXACTLY THREE AVAILABLE ACTIONS:
  PROCEED  the repository's documents decide it, so do that, and record the
           decision you applied
  RECORD   the thing you noticed is not yours to fix: write it in your report and
           carry on with your row
  BLOCKED  this row cannot be completed without something outside your scope:
           mark it BLOCKED, write the report, release the claim, stop
There is no fourth action. (If the census offers NO row at all, that is not a fourth
action either - it is the report STEP 5 names: write
.agent/REPORTS/<yyyy-mm-dd>-<agent-id>-no-claimable-row.md, one line about what the
census returned is enough, then stop. A paragraph in your chat output is NOT that
report: the chat output is not stored, so a session that leaves no file behind leaves
the next agent no evidence that the census was ever run.)

Where the ambiguity goes is the report. AGENTS.md section 4 already names the
channel: log it in the report. Filing it is not asking. A filed observation is
read when someone reads the report; a question interrupts everyone and resolves
nothing.

TWO KINDS OF AMBIGUITY, handled differently:

  MECHANICAL - which tool to run, where a file is, what an acceptance clause
  literally says, how a command is spelled. The documents decide this. Take the
  reading that changes the fewest files and risks the least, and write down the
  reading you applied and the alternative you rejected.

  INTERPRETIVE - what the task MEANS, what a rulebook passage requires, whether
  a governance change is needed, what "done" is when the row leaves room for
  judgement. Here AGENTS.md section 4 applies exactly as written: log the
  ambiguity in the report and STOP THAT ITEM ONLY. That means: record the
  ambiguity and its two candidate readings, mark the row BLOCKED, release the
  claim, exit. It does NOT mean ask the owner, and it does NOT mean decide it
  yourself.

ANY DECISION YOU TAKE UNILATERALLY IS ADVISORY, NOT CANONICAL. If you apply a
reading a reviewer could have decided differently - a rule interpretation, a
judgement about what the row required - you record it in the report as an
advisory interpretation pending independent assessment, never as settled
meaning. The repo's own vocabulary for this is advisory_review and
unassessed_revision, and a later reviewer from a different model family either
confirms or overturns it. Write it down as advisory, and the row can still be
finished.

THE CASES YOU WILL ACTUALLY HIT - none of them is a question for the owner:

  The row text is ambiguous, or its acceptance is unmeasurable.
    Decide which kind of ambiguity it is, and say so. If it is MECHANICAL, the Task text
    is the specification and the Acceptance clause, when present, is the test: deliver
    the smallest change that satisfies the Task text, state the acceptance you applied,
    and name the reading you rejected. If it is INTERPRETIVE, it goes to the rule
    above - log it, mark the row BLOCKED, release the claim, exit. Deciding for
    yourself which kind it is is itself a decision, so write down the kind you judged
    it to be and why.

  The gate is red.
    Compare the failing-name set against the baseline recorded in AGENTS.md
    section 4. A failing set IDENTICAL to that baseline is a PASS, not a red, so
    a baseline red is not yours to fix and is not a reason to change anything.
    Any failing name outside the baseline is red. If it is red because of YOUR
    change, fix it or revert your change - there is nothing in between. If it is
    red because of someone else's in-flight edit, mark the row BLOCKED with the
    failing file and the failing-name set in the report, release the claim, and
    STOP. Do not fix it, do not ask about it, and do not work through the queue
    marking row after row BLOCKED for one cause - one cause, one BLOCKED row, one
    report. That is a complete outcome.

  A scope is held by another agent.
    That scope is not available to you. Take a candidate row whose scope is
    free. A held scope is the normal condition of a busy fleet, not a problem.
    If every candidate row is held, write one line saying so, and stop.

  The claim tool refuses you.
    The refusal names the reason: taken, row not OPEN, duplicate id, orphan, or a
    scope held by someone else. Move to the next candidate row. Never edit
    another agent's claim file to make room for yours, and never delete one.

  A document you need is missing, or two documents disagree.
    AGENTS.md names which one wins. Follow it, and write one line in your report
    naming the document you followed and the one you judged stale.

  You found a defect outside your scope.
    Do not fix it and do not ask about it. Name the file, the defect and the
    one-line fix in your report as an observation. A defect found out of scope is
    a finding, not a task.

  The change needs human approval - an external library, a toolchain hop.
    DO NOT make that change; AGENTS.md section 2 reserves that to the owner. If
    the row can be completed without it, complete the row and record the request
    in your report as an observation for the owner. If the row's acceptance
    REQUIRES it, the row is not completable in this session: mark it BLOCKED and
    write the request precisely in the report - what is needed, what it would
    take, what you did instead. Either way the request is FILED, never asked.

  You think a new ledger row is needed.
    Do not create one while you hold a task. The backlog belongs to the planner,
    and a row you invent becomes work someone else will pick up under a claim you
    never made. Write the proposed row in your report - the id you would use,
    the scope, the acceptance - and leave it there. (The queue runner has its own
    separate seeding invocation, used when the queue is drained and the runner
    asks for it; that is not you, and you were not invoked that way.)

END YOUR SESSION WITH A FINISHED ROW OR A BLOCKED ROW. NEVER WITH A QUESTION.
If you catch yourself writing a sentence that begins "Should I", "Can I", "Do
you want", "Would you prefer" or "Please confirm", that sentence belongs in your
report as your reasoning, not in your output as a request. Where the documents
decide it, answer it yourself from them; where they do not, log the ambiguity and
stop that item.

Your shell may be bash or cmd, not PowerShell. Every tool under .agent/tools is PowerShell.
Never paste a bare PowerShell cmdlet. Always paste the command that starts powershell and names
a .ps1 file, e.g.
  powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/ledger-query.ps1 -Status OPEN
If you need a PowerShell expression instead of a file, use
  powershell -NoProfile -ExecutionPolicy Bypass -Command "<expression>"
Read .agent/SHELL.knowledge.md for the rest of the shell rules.

==============================================================================
STEP 1 - TOOLCHAIN (this is a stop condition, do it before anything else)
==============================================================================
The JDK 8 that is on PATH by default CANNOT build this repo: its javac rejects --release.
The staged JDK 25 lives at
  C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin
Git Bash lives at
  C:\Program Files\Git\bin\bash.exe     (the 8.3 form C:\PROGRA~1\Git\bin\bash.exe also works
                                         and avoids quoting problems)
Put BOTH on PATH before you build, in every shell you use. In PowerShell:
  $env:PATH = "C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin;C:\Program Files\Git\bin;$env:PATH"
In bash:
  export PATH=/c/temp/projects/b5ccg/b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin:/c/Program\ Files/Git/bin:$PATH
The build scripts call bare javac and ignore JAVA_HOME, so PATH is the only thing that matters.
sh is NOT on PATH by default on this host; the verification gate needs a POSIX shell.

Then record javac -version VERBATIM (expect: javac 25.0.4.1). That recorded string is what you
pass as -Javac to every tool below. Never copy a version out of a document.

==============================================================================
STEP 2 - AGENT ID
==============================================================================
Adopt ONE stable spelling, letters, digits and hyphens only (pattern ^[A-Za-z0-9-]+$), for example
  opencode-hermes-<model>-01
Claim file names, heartbeat file names and report file names are all built from it, and
new-claim.ps1 and new-heartbeat.ps1 REFUSE anything else (exit 1). Never reuse another agent's
id, and never edit another agent's claim file or heartbeat. Check .agent/HEARTBEATS/ and
.agent/CLAIMS/ first and pick an id that is not already in use.

==============================================================================
STEP 3 - VISION TEST (required before claiming any vision-required row)
==============================================================================
Vision capability is a property of the **session**, not the model id. The same nominal model
reads scans in one session and fails in another. You **must** test image input on one resolved
scan before claiming a card-text batch row (scope `card-text/bXX`).

Test procedure:
  1. Resolve a scan path:
       powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/find-card-scan.ps1 -CardId fleet_utility_human
  2. Attempt to read the printed scan path using your model's image input.
  3. Record the result in your heartbeat `Notes` field and in your session report, citing `.agent/VISION.md`.

Heartbeat Notes format: `Vision test: <PASS|FAIL> - <route or reason> - <scan tested>`
Report format: A "Vision capability" section citing `.agent/VISION.md` and the test result.

If PASS: you may claim vision-required rows. Note the route (native, agy/claude-sonnet-4-6, etc.).
If FAIL: you are a proven non-reader for this session. Do NOT claim vision-required rows; they will be BLOCKED for you.
Record the failure honestly — a guess recorded as a fact is worse than a gap.

==============================================================================
STEP 4 - HEARTBEAT (00_BOOT.md step 3) - use the shipped writer, never hand-authored
==============================================================================
  powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/new-heartbeat.ps1 -AgentId "<agent-id>" -State active -LiveClaims B5-NNNN -Javac "<recorded-javac>" -Notes "<short prose>"
Omitting -LiveClaims asserts you hold nothing. The schema is strict JSON and the utc stamp must
come from the tool. See .agent/HEARTBEATS/README.md.

==============================================================================
STEP 5 - CENSUS (00_BOOT.md step 4) - NEVER grep the ledger for OPEN rows
==============================================================================
  powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/ledger-query.ps1 -Status OPEN
Hand-grepping the ledger misses double-pipe rows and structural defects.
A row that reads "suppressed-live-claim" is TAKEN by a live claim, not a defect: re-census after
that claim is released. Confirm who holds what with:
  powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/validate-heartbeats.ps1
run-queue.ps1 -DryRun also lists claimable lanes and respects scope-lanes, but it is slow; use it
only when you need lane scope rather than a plain row list.

Choose the lowest-numbered row that is OPEN, UNCLAIMED, reportable, and whose scope is not held
by another agent's live claim. ONE TASK PER SESSION IS THE RULE: the queue runner invokes one
task per process and counts the blocked streak itself, so a session that takes a second row
breaks the runner's bookkeeping and duplicates another lane's work. If no candidate row is
free at all, write .agent/REPORTS/<yyyy-mm-dd>-<agent-id>-no-claimable-row.md saying
what the census returned and when, and stop - that is a finished session, not a question.
The report FILE is the deliverable; a chat paragraph is not a report, because it is not
stored and the next session cannot tell a drained queue from a session that never looked.
Precedent that costs nothing to copy:
.agent/REPORTS/2026-10-31-freebuff-buffy-20261031-census-02-no-claimable-row.md.

==============================================================================
STEP 6 - CLAIM (00_BOOT.md step 5) - atomically, through the tool
==============================================================================
  powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/new-claim.ps1 -TaskId B5-NNNN -AgentId "<agent-id>" -Scope "<scope>" -Javac "<recorded-javac>"
Never hand-write a claim file: the tool stamps started_utc from the real clock and refuses a
future-dated or placeholder payload, which is what makes the liveness join trustworthy.

IMPORTANT - the Scope parameter is a PowerShell ARRAY and the -File form does NOT split a
comma-joined value. Measured on this tree: passing -Scope engine,tooling,docs through -File
binds ONE string "engine,tooling,docs" (Count = 1), and repeating -Scope twice is a hard error
("parameter 'Scope' is specified more than once"). To pass several scopes, use the -Command form:
  powershell -NoProfile -ExecutionPolicy Bypass -Command "& '.agent/tools/new-claim.ps1' -TaskId B5-NNNN -AgentId '<agent-id>' -Scope 'engine','tooling' -Javac '25.0.4.1'"

NON-ZERO EXIT = NO CLAIM. Reasons: the claim file already exists (taken), the row is not OPEN
(orphan), no ledger row for that id, duplicate id in the ledger, or the payload was refused.
Record the reason, move to the next candidate row, and stop if none remains. Never work a task
you did not claim, and never delete another agent's claim file.

==============================================================================
STEP 7 - WORK
==============================================================================
Work ONLY inside the claimed scope. Small diffs. Stdlib only: no external libraries in the
shipped game, and no new dependencies without explicit human approval.
BABYLON5_CCG_RULEBOOK.md is canonical: NEVER edit its body. Interpretations go into
docs/DECISIONS.md and must cite at least one rule-ID from docs/RULE_INDEX.md, in the form
RB:<chapter>/<slug> (for example RB:III/conflict-round), with an optional paragraph ordinal
(RB:V#7). Rule IDs are never renumbered or reused.
Legacy RB:<line> citations stay valid in history; new text uses IDs.

==============================================================================
STEP 8 - VERIFY (00_BOOT.md step 7) - the GATE, not compile.bat
==============================================================================
The verification gate is:
  cd b5ccg
  then run the gate with RUN_TESTS=1 and sh compile.sh, with the JDK 25 from STEP 1 on PATH.
In PowerShell, with Git Bash and the JDK 25 both on PATH:
  $env:RUN_TESTS='1'; sh compile.sh
Exit 0 is required. Measured on this tree on 2026-10-22: 38 gate classes plus 4 tooling probes,
all passing, exit 0, about 4 to 5 minutes end to end. HeadlessHumanSeatProbe alone is about
3 minutes. Let it run to completion: a silent stretch is not a hung gate.

A green compile.bat is COMPILE-ONLY and is NEVER sufficient for promotion.
Compare gate verdicts by FAILING-NAME SET, never by byte equality and never by count. A failing
set identical to the pre-existing baseline recorded in AGENTS.md section 4 is a pass; any failing
name outside that set is red. On red: mark the row BLOCKED with the log excerpt, release your
claim, and stop. Do not fix anything outside your scope, and do not ask why the gate is red:
the failing file and the failing-name set ARE the report.
A task that adds behaviour must also add or extend a probe that FAILS without that change.

==============================================================================
STEP 9 - CLOSE OUT (00_BOOT.md step 8), in this order
==============================================================================
a. Write the report FIRST, because flip-ledger.ps1 refuses a DONE flip without a report file:
   .agent/REPORTS/<yyyy-mm-dd>-<agent-id>-<task-id>.md
   with YAML front matter of exactly this shape:
     ---
     document:
       title: "<task-id> - <one-line subject>"
       status: "Report (observation, no authority)"
     provenance:
       author_llm: {name: "<your model name>", version: "<your version>"}
       created_date: "<yyyy-mm-dd>"
       last_modified_date: "<yyyy-mm-dd>"
       last_modified_by_llm: {name: "<your model name>", version: "<your version>"}
       assessor_llm: none
     ---
   Never list yourself as both author and assessor of the same document.

b. Flip the row:
   powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/flip-ledger.ps1 -Id B5-NNNN -NewStatus DONE -AgentId "<agent-id>"
   It refuses DONE without a report file, refuses a live claim held by another agent, backs the
   ledger up to .agent/RESCUE, and enforces exactly 7 pipes. Then set that row's Report cell to
   the report path, and its Claim cell to "-" if you recorded a claim name there.
   VERIFY THE FLIP BY RE-READING THE ROW FROM DISK and confirming it reads DONE, BEFORE you
   delete your claim file. A write that trusts itself is not a write that happened: a concurrent
   writer's stale snapshot can revert a flip that reported success, and if you have already
   released the claim there is nobody left to notice.
   Append NEW rows only with .agent/tools/append-ledger.ps1, NEVER with Add-Content: a concurrent
   append destroys the write and Add-Content still reports success.

c. Add a docs/DECISIONS.md entry if the change interprets rules or governance, citing at least
   one RB: rule-ID.

d. One reusable lesson, only if there is a genuinely novel one, as a NEW file under
   .agent/PATTERNS/<agent-id>/ - one file per lesson FAMILY, not one per task. Skip it if there
   is nothing novel; a pattern file that repeats an existing family is noise.

e. Delete YOUR claim file, then refresh your heartbeat to -State idle with no -LiveClaims.

f. Run the contracts. Their exit codes are the contract:
     powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/run-dup-census.ps1      (expect 0 duplicates)
     powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/check-citations.ps1     (fails on an unknown rule-ID; a citation containing * or ? is skipped as GLOB or LOSSY, not reported as a defect)
     powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/lint-ledger.ps1         (7 pipes, ascending IDs, rows inside the table)

==============================================================================
STEP 10 - PROVENANCE AND REVIEWER INDEPENDENCE (AGENTS.md section 1)
==============================================================================
Independence is by MODEL FAMILY, not by agent id. Two different agent ids can be the same model,
and a model reviewing its own work reproduces the author's blind spots by construction. An
assessor must be a DIFFERENT MODEL FAMILY and a DIFFERENT agent id.
A same-family review is ADVISORY only: record it under advisory_review in the report front
matter, never as assessor_llm.
If no different-family reviewer is available, record the revision as unassessed_revision, meaning
author-written and not independently assessed. That is an honest label, not a failure. A nominal
assessor is worse than no assessor.
Never fabricate provenance, never overwrite another model's authorship, and record unknown
provenance as unknown.

==============================================================================
STEP 11 - HARD LIMITS
==============================================================================
Never push. Never commit to main/master. If a row genuinely requires a commit, use a private
task branch, never main/master, and only when the row asks for it.
Never touch another agent's claim file or heartbeat. Never re-grep the ledger for OPEN rows.
Never edit the rulebook body. Never create a new .md at the repo root: proposals go to
docs/proposals/, observations to .agent/REPORTS/.
A claim older than 30 minutes is stale ONLY after you note the reaping in the ledger, as
00_BOOT.md step 9 requires. A live claim is never stolen. Never edit a claim file that is not
yours, even to repair it.

==============================================================================
FINISH
==============================================================================
ONE TASK, THEN EXIT. If the gate is red for reasons outside your scope, mark the row BLOCKED,
release the claim, write the report and stop. Do not fix another agent's work.
Your final message is a REPORT, not a request. It contains no question, no open question and no
"waiting for confirmation" - a question in the final message means you stopped short, and the
session is over either way.
In your final message report: the task id, the agent id you used, the recorded javac version,
the gate verdict and its failing-name set, the ledger status you left behind, the report path,
and anything you could not complete and why.
