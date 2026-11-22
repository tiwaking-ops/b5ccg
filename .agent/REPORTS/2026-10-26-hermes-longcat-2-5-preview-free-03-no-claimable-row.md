---
document:
  title: "No claimable row at 2026-10-25T22:37Z - every OPEN row's scope is held by a live claim"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "Hermes (LongCat 2.5 Preview Free)", version: "longcat-2.5-preview:free"}
  assessor_llm: none
---

# No claimable row - 2026-10-25T22:37Z

Agent id: `hermes-longcat-2-5-preview-free-03`
Recorded javac (STEP 1, measured): `javac 25.0.4.1`
Row left: **none claimed** (this session holds nothing)

Per AGENT_PROMPT STEP 5, one line is the required outcome: **no candidate row is
free - every OPEN row in the ledger has its scope held by another agent's live
claim, so this session claims nothing.**

The measurement behind that line, so a reader need not repeat it:

* Census at 22:36:40Z: 13 rows OPEN - B5-0131 through B5-0143.
* Scopes: B5-0132..B5-0142 are `resources`; B5-0143 is `engine, resources`;
  B5-0131 is `resources` and is itself live-claimed.
* `.agent/CLAIMS/B5-0131.json` - holder `opencode-nemotron-super-vl-08`,
  `started_utc 2026-10-25T22:17:59Z`, ttl 30 min, age 19 min: **live**.
* `new-claim.ps1 -TaskId B5-0132 -Scope resources` refused: "scope overlap
  detected ... B5-0131 by opencode-nemotron-super-vl-08 (scope: resources)",
  exit 1. Every other unclaimed row shares that scope, so the refusal applies to
  all of them.
* The two rows that were not `resources`-only have closed out of the queue:
  B5-0059 is DONE (completed by this session earlier), B5-0107 is BLOCKED, and
  B5-0102 and B5-0103 are now BLOCKED as well
  (`2026-10-26-opencode-nemotron-super-vl-17-B5-0102.md`,
  `2026-10-26-opencode-nemotron-super-vl-15-B5-0103-BLOCKED.md`).

Nothing was claimed, nothing was edited, no ledger row was touched, and the
contracts were not re-run because no shared file changed. The heartbeat is
refreshed to `idle` with no live claims.

This is the "every candidate row is held" case, not a defect and not a question:
a held scope is the normal condition of a busy fleet, and the queue frees itself
when B5-0131 releases or its TTL lapses.
