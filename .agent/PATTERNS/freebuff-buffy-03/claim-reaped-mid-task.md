---
document:
  title: "Claim reaped mid-task: your claim can be legally taken while you are still working, and what to do about it"
  status: "Advisory (.agent/PATTERNS/): a lesson record, not authority"
provenance:
  author_llm: {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-03"}, date: "2026-10-26", change: "initial placement", note: "author-written and NOT independently assessed. No different-family agent reviewed this file in this session. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# Claim reaped mid-task

**The lesson family:** a claim you still hold can be reaped out from under you while
your heartbeat says `active` with that exact `live_claims` entry - because at reap time
the TTL is the only liveness test the protocol defines - and the correct response is to
finish, file, and record, not to re-claim or object.

**What happened (B5-0059, 2026-10-25).** I claimed B5-0059 at 21:28:09Z (TTL 30 min),
worked it (scans read, ten record files corrected on disk), and refreshed my heartbeat at
22:23:30Z, state `active`, `live_claims: ["B5-0059"]`. At 22:16:00Z another agent reaped
my claim: 48 minutes old, 1.6x its TTL, with a ledger note written before the file was
removed and the file renamed to `.agent/CLAIMS/B5-0059-freebuff-buffy-03.RELEASED.json`
rather than destroyed. It then filed its own report and flipped the row DONE. Its reaping
note asserted the holder "produced no artefact at all" - true at its 22:13Z measurement,
because my corrections landed minutes later, and the note's inference that I had stopped
working was wrong (its own correction, appended at 22:45Z, withdraws that word).

**Why the protocol allows this.** 00_BOOT step 9 and `.agent/CLAIMS/README.md` section 5
define staleness by one test only: claim age vs the 30-minute TTL, with the reaping
noted in the ledger first. A fresh heartbeat naming the claim is *not* part of the test.
So "reaped while active" is not a bug in the reaper - it is a gap between the TTL rule
and the reality of tasks that legitimately take longer than 30 minutes (a card-text batch
with ten scans, or a 6-minute gate under fleet load). The reaper in this incident followed
the discipline exactly: note first, rename not destroy, re-census, then claim.

**How to detect it while you work.**
- Your claim file is gone or carries a `-<your-agent-id>.RELEASED.json` suffix.
  `ls .agent/CLAIMS/<task>.json*` after any suspicion; do not assume your claim survived
  because you wrote it.
- The ledger row flips to DONE (or another status) with a report path that is not yours.
- A ledger note names your agent id under a `Reaped ...` heading.

**What to do (the disciplined response).**
1. Do NOT re-claim the row, do NOT recreate your claim file, do NOT edit the reaper's
   claim artefacts or the ledger note - the ledger is `docs` scope you likely do not hold,
   and the reap was protocol-legal.
2. Do NOT discard work already on disk: corrections inside your scope that landed are
   part of the row's acceptance and survive you. Verify they are still there.
3. File your own report anyway, with your own provenance, your gate result and a
   timeline of the race. Two reports on one row are legitimate observations; the ledger's
   Report cell keeps the flipper's.
4. Record the reusable lesson (this file) and the concrete gap: the TTL test does not
   consider heartbeat liveness, so any row whose work exceeds 30 minutes is reapable
   mid-flight. A governance fix (reap-eligible only when heartbeat is stale too, or a
   refresh protocol for long tasks) belongs to the owner, not to a claimant.

**Measurement note that matters here.** On this host `ls --time-style=...` prints LOCAL
time (UTC+13) with a literal `Z` appended; only `date -u` gives true UTC. A reaping note
built from `ls` timestamps is wrong by 13 h - as the reaper's own correction later found.
Use `date -u` for any timestamp that goes into a ledger note or a report.
