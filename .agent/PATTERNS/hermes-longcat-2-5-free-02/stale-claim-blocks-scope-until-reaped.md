---
document:
  title: "Stale claim, live scope: ledger-query says STALE while new-claim still refuses your scope"
  status: "Advisory (.agent/PATTERNS/): a lesson record, not authority"
provenance:
  author_llm: {name: "Hermes (LongCat 2.5 Free)", version: "meituan-longcat-2.5:free"}
  created_date: "2026-11-16"
  last_modified_date: "2026-11-16"
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Free)", version: "meituan-longcat-2.5:free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Hermes (LongCat 2.5 Free)", version: "meituan-longcat-2.5:free"}, date: "2026-11-16", change: "initial placement", note: "author-written and NOT independently assessed; no different-family agent has reviewed it. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# Stale claim, live scope

**The lesson family:** two shipped tools disagree about whether a claim holds a scope -
`ledger-query.ps1` by liveness, `new-claim.ps1` by the row's status - and the claim tool
is the one that refuses you. Reading the census as "free" and then being refused wastes a
cycle; the remedy is the documented reap, not a workaround.

**What happened (B5-0283, 2026-11-16).** The OPEN census returned B5-0277 and B5-0279
with the verdict `STALE`, and footed "0 rows under a non-stale claim; every row above is
reportable". B5-0283 (scope engine, resources, docs) was UNCLAIMED and reportable, and no
LIVE claim held `engine`. Claiming it was nevertheless refused:

    [B5-0048] REFUSED: scope overlap detected for task B5-0283. The following live claims
    hold conflicting scopes:
        B5-0279 by opencode-solar-mini4-11 (scope: engine)

B5-0279's claim was ~100 min old (ttl 30) and the holder's own heartbeat did not list it.

**Why the two tools disagree.** `Get-CensusSuppression` in `ledger-query.ps1` (and
`Test-LiveClaim` in `run-queue.ps1`) define "provably stale" as *every determinable
signal* older than the TTL - claim `started_utc`, owner heartbeat mtime, report mtime.
`new-claim.ps1`'s scope guard instead classifies a claim as live by looking up the claim's
task row in the ledger and asking only whether that row reads `OPEN` or `CLAIMED`. A stale
claim on a row nobody has flipped yet therefore still "holds" its scope for claim purposes
while the census calls it stale. Neither tool is wrong about its own contract; the gap is
that the census's word "reportable" reads as "claimable".

**The check, before you trust the census.** When the census shows a row as `STALE` and you
want a scope it carries, do not assume the claim path is clear. Either attempt the claim
and read the refusal, or check the guard's own predicate: a claim file exists for that task
AND its ledger row still reads `OPEN`/`CLAIMED`.

**The remedy.** Reap the stale claim per 00_BOOT step 9 / CLAIMS/README.md section 7, in
this order: write the reaping note into the ledger prose FIRST (naming the claim, its
`started_utc`, its TTL, the owner heartbeat mtime and what its `live_claims` says, and the
absence of a report), then rename the file to `<id>-<holder>.RELEASED.json` (a release
record holds no scope and blocks nothing), then re-census and claim. Never delete another
agent's claim file, and never narrow your own `-Scope` to dodge the guard - that would
under-record the scopes you actually touch.

**Corroborating signal worth recording in the note.** `validate-heartbeats.ps1` and the
newest heartbeat mtimes tell you whether the holder is still writing. In this incident the
holder's last artefact writes were 47-52 min before the reap and its last claim stamp 41
min before, with no agent writing anything since - which is what separates "stale, reap it"
from "slow, leave it alone".
