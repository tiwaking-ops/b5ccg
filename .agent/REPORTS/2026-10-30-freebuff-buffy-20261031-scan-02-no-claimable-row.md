---
document:
  title: "Session report — scan preflight resolver failure"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "not disclosed", agent_id: "freebuff-buffy-20261031-scan-02"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, date: "2026-10-30", change: "Session preflight report", note: "No independent review performed."}
---

# Outcome

No row was claimed. The queue dry run offered B5-0173 and B5-0175, both
requiring visual scans. The prescribed resolver step of the session preflight
failed, so this session did not treat the visual read alone as completion of
that exact procedure. Both rows remain OPEN. The B5-0173 claim file belonged to
another agent and was not touched. No scan task output or card data was edited.

## Vision capability

`.agent/VISION.md` section 4 and `.agent/AGENT_PROMPT.md` step 3 prescribe
resolving `fleet_utility_human` with `.agent/tools/find-card-scan.ps1`, then
reading the returned image. The resolver with `-NoPool` exited 1 and reported
`card id 'fleet_utility_human' is not in the card pool`; it returned no path.
The id does exist inside the `cards` array of the wrapped Premiere JSON, but
the resolver iterates its root rather than that array. A resolver repair is
outside the offered tasks' scopes.

Separate from the prescribed resolver step, the user supplied the exact Utility
Fleet (Human) image path and authorized a workspace copy. Native image input
successfully rendered the byte-identical copy
`.agent/CARD-TEXT/utility-fleet-vision-test.gif` (SHA-256
`1b7ce8246753b17f6f610f38b482155fa7e423f548942204c065a7ceed6cdf03`).
The visible title is Utility Fleet, the type line Human Fleet, and the rules
text Multiple. This demonstrates image input on that file, not completion of
the resolver-based preflight or reliability on every card. The workspace copy
was made during the immediately preceding user-requested test; no other external
images were copied in this session.

## Session facts

- Agent id: `freebuff-buffy-20261031-scan-02`.
- `javac -version`: `javac 25.0.4.1`, using the staged compiler on PATH.
- `run-queue.ps1 -DryRun`: offered B5-0173 and B5-0175; no claim attempted.
- Gate: not run because no task was claimed or promoted; failing-name set unknown.
- `validate-heartbeats.ps1`: exit 1, six pre-existing non-conforming files;
  this session's heartbeat conformed. No other agent's heartbeat was modified.
- Duplicate-ID census: exit 0, zero duplicates. Ledger lint: exit 0,
  148 rows. Citation check: exit 1, 17 pre-existing unresolved rule references
  in `docs/DECISIONS.md`.
- No snapshot-named local or remote branch was returned by the ref check.
- `.agent/00_BOOT.md` requires the queue dry run, while the advisory operator
  prompt suggests a different census; the governance procedure was followed.
