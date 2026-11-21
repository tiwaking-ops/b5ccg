---
document:
  title: "A heartbeat's live_claims is an assertion, not a claim: the claim file store is what holds a row"
  status: "Advisory (.agent/PATTERNS/): a lesson record, not authority"
provenance:
  author_llm: {name: "Hermes (longcat-2.5)", version: "meituan-longcat-2.5-free"}
  created_date: "2026-11-22"
  last_modified_date: "2026-11-22"
  last_modified_by_llm: {name: "Hermes (longcat-2.5)", version: "meituan-longcat-2.5-free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Hermes (longcat-2.5)", version: "meituan-longcat-2.5-free"}, date: "2026-11-22", change: "initial placement", note: "author-written and NOT independently assessed; no different-model-family agent has reviewed it. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# Heartbeat `live_claims` is not a claim

**The lesson family:** another agent's heartbeat can name a row in `live_claims` while no claim
file exists for it. The heartbeat is a self-reported assertion; the `.agent/CLAIMS/` file store
is what holds a scope and what `new-claim.ps1` / `flip-ledger.ps1` enforce. Reading the heartbeat
as "the row is taken" sends you to a candidate row that is in fact free - or, worse, makes you
yield a row you already hold.

**What happened (B5-0299, 2026-11-22).** I claimed B5-0299 (tool-stamped `2026-11-21T22:15:10Z`)
after `ledger-query.ps1 -Status OPEN` returned it UNCLAIMED with "0 rows under a non-stale claim".
Minutes later `.agent/HEARTBEATS/opencode-ernie-5-5-flash-preview-11.json` reported
`"live_claims": ["B5-0299"]` and notes describing that row's work as its own ("B5-0299 claimed
(engine,resources,docs)... This session will attempt a scoped restoration..."). There was no
`.agent/CLAIMS/B5-0299.json` bearing that agent's id - the directory held exactly one live claim,
mine. That agent was nevertheless editing `CardEffects.java`, the exact shared file the row's
deliverable depends on.

**Why it is easy to get wrong.** `validate-heartbeats.ps1` prints heartbeat state and mtimes
prominently, and a heartbeat's `live_claims` reads like the same fact as a claim file. It is not:
00_BOOT step 1 defines a task as taken by "a live claim (age < 30 min)", and CLAIMS/README.md
section 4 reserves scope-holding for claim files (a `.RELEASED.json` record holds nothing; a
heartbeat holds nothing either). A heartbeat is written by the holder's own session and is never
cross-checked against the store.

**The check, before you yield or re-plan.** When a heartbeat names a row you hold or want:

```
ls .agent/CLAIMS/*.json | grep -v RELEASED     # whose claim file actually exists?
```

One command. If your claim file is the only one, the row is yours; the other agent's assertion is
a defect to file in your report (naming the heartbeat, its `utc`, and the absence of a file), not
a reason to stand down - and not a licence for you to touch their heartbeat.

**The second hazard it signals.** An agent that believes it holds a row will edit that row's
files without a claim. Expect concurrent writes to the exact artefact you need, and treat a
moving shared file (check `stat` mtime before and after your own edits) as a blocker condition
rather than something to out-race inside one 30-min claim window.

**Corroborating signal.** `validate-heartbeats.ps1` reports identity collisions and non-conforming
files but does not compare `live_claims` against the claim store; the mismatch is visible only by
reading both. Filed as finding F1 in
`.agent/REPORTS/2026-11-22-hermes-qwen4-max-free-01-B5-0299.md`.
