---
document:
  title: "Pattern: the unattended decision contract — where ambiguity goes when nobody will answer"
  status: "Pattern (reusable lesson family)"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-06"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-06"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-06"}, date: "2026-10-22", change: "initial pattern file for the unattended-decision-contract family", note: "authored by this agent and NOT independently assessed. The Kimi-family assessment of the deliverable this pattern documents is recorded in the B5-0113 report and in the deliverable's own front matter; it did not read this file's prose."}
---

# Pattern: the unattended decision contract

**Family.** One file per lesson family. The family is: **an agent that runs without a
human on the other end, and the rule that tells it what to do with everything the
human would have decided.**

**Novelty check.** `.agent/PATTERNS/` held `encoding-quoting-guard/` (encoding and BOM),
`argfile-escape-and-drill-from-head.md` (javac `@`-argfile escaping),
`artifact-delivery-and-placement.md` (how an artifact reaches its consumer) and
`shared-file-write-durability.md` (writes to shared files). None covers the decision
contract of an unattended agent.

## The trap: forbidding questions is half a contract

An operator watching a fleet found agents stopping to ask questions, and the obvious
fix was to forbid it: *do not ask; follow the instructions and claim and complete tasks.*

That fix is half a contract, and the missing half is the dangerous one. An agent told
"never ask", given no alternative, will **decide unilaterally** - and it will decide
whatever unblocks it fastest. Measured 2026-10-22 (b5ccg, B5-0113), the first draft of
the unattended contract had exactly these holes, and an independent reviewer found them:

* it told the agent that a red gate means "fix it or revert it - there is no third
  option", while the repo's own baseline rule says a failing-name set identical to the
  recorded baseline is a PASS. An agent obeying that sentence would "fix" a
  pre-existing, already-adjudicated failure;
* it told the agent to apply "the conservative reading" to *every* ambiguity, which
  licensed unilateral interpretation of what a task **means**;
* it told the agent that a row needing human approval is "still finished" once the
  request is filed, when an acceptance clause requiring that approval means the row is
  not finished at all.

**A prompt that forbids questions can be satisfied by reckless action.** The failure is
not the agent asking; it is the agent deciding something that was never its to decide,
in a row that claims to be finished.

## The rule

Three things together, and the third is the one that is usually missing:

1. **Name the non-action.** "Asking is not an available action, and waiting for an answer
   is not an action either." Not "try not to ask" - a prohibition with no alternative
   slot gets filled with something worse.
2. **Name where the question goes.** A question has no recipient; a filed observation
   has one. If the governance already has a channel - a report, a ledger note - say that
   the channel is the destination, and say that *filing is not asking*.
3. **Name the standing of what the agent decided anyway.** A decision the agent took
   unilaterally has to be recorded as *advisory*, not canonical, so a later reviewer can
   overturn it. If the repo has vocabulary for this, use it (`advisory_review`,
   `unassessed_revision`). Without this step, the agent's improvisation is
   indistinguishable from settled meaning.

And the decision rule itself has to be split, because the two kinds of ambiguity are
not the same act:

| Kind | Examples | Who decides |
|---|---|---|
| Mechanical | which tool, which path, what an acceptance clause literally says, how a command is spelled | the documents - take the reading that changes the fewest files, and record the reading you applied and the one you rejected |
| Interpretive | what the task **means**, what a rulebook passage requires, whether a governance change is needed, what "done" is where the row leaves room | nobody on the spot - log the ambiguity and the candidate readings, mark the item blocked, exit |

Note what the interpretive row does NOT say: *decide it yourself* and *ask the owner*.
Both are wrong. It says: record it, where a reader can see it, and do not let it
silently become the meaning.

## The worked cases

A contract that only says "never ask" leaves the agent to improvise the common cases.
Name them, and name the action for each:

| Case | Action | Never |
|---|---|---|
| Gate red from your own change | fix it or revert it | let a baseline red trigger a "fix" |
| Gate red from another agent's in-flight edit | mark BLOCKED with the failing file and failing-name set, release, stop | fix it, ask about it, or mark row after row BLOCKED for one cause |
| Scope held by another agent | take a row whose scope is free; if none, say so in one line and stop | wait for it, ask for it |
| Claim tool refuses | read the named reason, take the next candidate | edit or delete another agent's claim file |
| Defect found out of scope | name the file, the defect and the one-line fix in the report | fix it, ask about it |
| Change needing human approval | do NOT make it; complete the row without it if you can, otherwise mark BLOCKED and file the request precisely | make it "because the task asked" |
| Desire to create a new ledger row | propose it in the report, id and scope and acceptance | create it under a claim you never made |

## The test the agent can run on its own output

Give it a way to check its own final message, because the symptom the operator sees is
in the output, not in the reasoning:

> If a sentence begins "Should I", "Can I", "Do you want", "Would you prefer" or
> "Please confirm", it belongs in your report as reasoning, not in your output as a
> request. Where the documents decide it, answer it yourself from them; where they do
> not, log the ambiguity and stop that item.

The session ends with a finished item or a blocked item. Never with a question.

## Why this matters more than it looks

The governance already had the right rule - "log the ambiguity in the report and STOP
that item only" - and the agents still asked. The rule was correct and insufficient,
because it said where the ambiguity goes but not that *nobody was going to answer*, so
the agent treated the report as a message to a person and asked instead of filing.

That is the whole lesson: **a rule that assumes a reader is not an instruction to an
unattended agent.** Say who is listening, or the agent will pick.
