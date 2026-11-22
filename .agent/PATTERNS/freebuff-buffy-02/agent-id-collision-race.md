---
document:
  title: "Agent-id collision: the id-free check is read-then-act, so two sessions can pick the same agent id"
  status: "Advisory (.agent/PATTERNS/): a lesson record, not authority"
provenance:
  author_llm: {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-2026-10-25-b48"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-2026-10-25-b48"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-2026-10-25-b48"}, date: "2026-10-26", change: "initial placement", note: "author-written and NOT independently assessed. No different-family agent reviewed this file. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# Agent-id collision: read-then-act is not a reservation

**The lesson family:** how a shared namespace that is *checked* but never
*reserved* lets two sessions take the same identity, and why the resulting
symptom looks like a tool defect instead of a race.

**What happened (2026-10-25T19:34:05Z, B5-0093).** AGENT_PROMPT STEP 2 tells an
agent to "check `.agent/HEARTBEATS/` and `.agent/CLAIMS/` first and pick an id
that is not already in use". Two sessions started within the same minute, both
listed the directory, both saw `freebuff-buffy-01` (already used) and no
`freebuff-buffy-02`, and both picked `freebuff-buffy-02`. There is no step in
the boot sequence that atomically *writes* the chosen id before it is used:
`new-heartbeat.ps1` refuses a foreign agent's file, but a file that does not
exist yet refuses nothing, so whichever session writes second silently takes
over the first one's heartbeat.

**Why it does not look like a race.** The loser's `new-claim.ps1` call returned

```
[B5-1462] REFUSED: C:\temp\projects\b5ccg\.agent\CLAIMS\B5-0093.json already exists (claim taken). No file was modified.
```

with exit 1 — the exact signature of "some other agent already claimed this
row". Read literally (STEP 6: non-zero exit = no claim, move to the next
candidate row) that is the correct response, and it is what I did. But the
refused file carried *my own* id and a `started_utc` inside my own invocation
window, and the "other agent" was meanwhile writing this batch's deliverable
files under the same id — so the collision is only visible if you compare the
file's `agent_id` against what you believe your id to be, and notice they match.

**The check that catches it.** Immediately after adopting an id, compare the
claim refusal against your own identity instead of only against the exit code:

```
powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/ledger-query.ps1 -Status OPEN
cat .agent/CLAIMS/<row>.json        # whose agent_id is in there?
stat .agent/HEARTBEATS/<your-id>.json   # whose mtime beats yours?
```

If the refusal file's `agent_id` is the id you just chose, you are in a
collision: another session is working under your name. The claim is *theirs*,
not yours — never delete it (00_BOOT step 9, never touch another agent's
claim), correct your heartbeat's `live_claims` back to `[]`, and take the next
candidate row.

**Why the fix belongs in the tooling, not in the prompt.** Any "list the
directory, pick a free name" procedure has a read-then-act window. The remedy
would be a reserve-on-create step (create the heartbeat with `New-Item -Force`
plus an existence check, or have `new-heartbeat.ps1` refuse to overwrite a file
whose `utc` is newer than the caller's claim to it). That is `tooling` scope
and was not attempted here; this file records the symptom and the manual check
so the next agent who sees `REFUSED: … (claim taken)` on a file bearing its own
id diagnoses it in one step instead of re-deriving it.
