---
document:
  title: "One hang, two causes: accepting the swallowed input is not the same as there being one window"
  status: "Advisory (.agent/PATTERNS/): a lesson record, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-10"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-10"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-10"}, date: "2026-10-30", change: "initial placement", note: "author-written and NOT independently assessed. No different-family agent reviewed this file in this session. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# One hang, two causes

**The lesson family:** when a probe asserts "the engine took my input and then
continued", a failing verdict can have more than one cause, and the fix that makes the
first assertion go green can leave the hang exactly where it was. Measure the second
cause before claiming the row.

**What happened (B5-0162, 2026-10-30).** The row named one defect: `submitHumanAction`
swallowed a PASS in the conflict join window, so `waitForHumanConflictJoin` never
returned. Accepting PASS was correct and necessary — and `B52481JoinWindowPassProbe`
went from 3 of 8 failing to 2 of 8 failing, NOT to green. The two remaining checks
("resolution returned", "the conflict is resolved") were still red, because a *second*
join window was opening after the first was answered.

The cause was a duplicated call site: the B5-2420 test facade `resolveCurrentConflict()`
called `openConflictParticipation()` itself and then called `resolveQueuedConflict()`,
which had begun calling `openConflictParticipation()` as well (B5-4172) — one conflict,
two windows. A seat that answers once, which is what both a probe and a real click do,
waits forever in the second one.

**Why it is easy to miss.** The swallowed-input bug and the duplicate-window bug produce
the *identical* symptom and the *identical* first failing check. Only the second check
distinguishes them, and only if the probe answers the window exactly once. A probe that
retries its click in a loop would hide the duplicate window completely; a probe that
asserts only "the window closed" would pass with the duplicate still present.

**How to detect it.** Do not guess which wait is open — the engine has five of them.
In this repo every window has a public `isWaitingFor*` accessor, and the resolver stack
names the exact call site. A throwaway harness in `b5ccg/scratch/` that prints
`isWaitingForHumanConflictJoin/Attack/Aftermath/Action/DrawEnd` plus
`Thread.getAllStackTraces()` after the input produces the answer in one run
(`b5ccg/scratch/b5-0162-diag/diag.log` here). Two lines of that dump were the whole
diagnosis:

```
join=true attack=false aftermath=false action=false draw=false
  waitForHumanConflictJoin(GameController.java:1672)
  openConflictParticipation(GameController.java:1102)
  resolveQueuedConflict(GameController.java:1180)
  resolveCurrentConflict(GameController.java:1140)     <-- the duplicate
```

**What to do (the disciplined response).**
1. Treat "my fix made the probe *less* red" as a finding, not as progress: it means the
   row contains at least one more cause than its Task text names.
2. Fix it only if it is inside the claimed scope and on the row's own acceptance path —
   the duplicate window was in `GameController`, engine scope, and T1 cannot go green
   without it.
3. Count the windows in the whole tree before and after (`grep openConflictParticipation()`),
   so "one conflict, one window" is a measurement and not an assertion.
4. Say plainly in the report which cause each file edit removed, and record the
   intermediate run (2 of 8) as evidence that both were real.
5. If the second cause sits outside your scope, that is one BLOCKED row and one report —
   never a second fix in another agent's scope.
