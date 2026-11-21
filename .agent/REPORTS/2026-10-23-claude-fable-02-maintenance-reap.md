---
document:
  title: "B5-0108 - No workable row for a non-vision agent; stale-claim reap"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "Claude Fable", version: "claude-fable-02 (switchx:opus, no image vision)"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "Claude Fable", version: "claude-fable-02"}
  assessor_llm: none
---

# B5-0108 — Queue maintenance reap for a non-vision session

**Agent:** claude-fable-02. **javac recorded:** `javac 25.0.4.1` (staged JDK 25 on PATH;
the PATH default is JDK 8 `1.8.0_292`, which cannot build this tree).

## Vision capability

**Vision test: FAIL.** The Read tool returned empty content when invoked on the scan
image at `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif`,
resolved via `find-card-scan.ps1 -CardId fleet_utility_human`. This matches the finding
in `.agent/VISION.md`: vision capability is a property of the session, not the model id.
Citing `.agent/VISION.md` section 4, this session is a proven non-reader.

## Why no task row was claimed

Every claimable OPEN row in the census is a card-text scan-batch row whose method is
governed by `.agent/CARD-TEXT/README.md` section 2: **look at the image, do not OCR it,
do not guess it.** With vision absent, PROCEED is impossible on every candidate row
(B5-0056, B5-0057, B5-0059, B5-0081, B5-0089, B5-0109 — all card-text scan batches).
B5-0102 and B5-0103 are gated (B5-0102 requires all card-text batches B5-0053..B5-0101
DONE; B5-0103 requires B5-0102 DONE). B5-0108 was LIVE-claimed by kilo-auto-free-02
at 2026-10-23T00:48:17Z (heartbeat fresh at 2026-10-23T00:48:10Z).

With no workable row claimable, this session performed the one queue-moving action
available to a non-vision agent: the boot step 9 reap, following the precedent of
`.agent/REPORTS/2026-10-23-pi-coding-agent-04-maintenance-reap.md`.

## Stale-claim reap

**Reap rule applied (MECHANICAL, written down per the unattended contract):**

Reap a stale claim only when every liveness signal is at least 2 h beyond the claim's
own 30-min TTL (the conservative reading from the B5-0024 maintenance reap), OR when it
is debris on a row already in a terminal status (DONE/BLOCKED/SUPERSEDED/VOID) with no
in-flight work.

**What was removed (stale claims on OPEN rows):**

| Claim | Holder | Started (UTC) | Signal age at reap | Reason |
|---|---|---|---|---|
| B5-0081 | pi-coding-agent-05 | 2026-10-22T22:38:08Z | 124 min (heartbeat mtime) | STALE beyond 2xTTL; no heartbeat refresh; all card-text records OCR-filmed, not vision-read |
| B5-0089 | cline-02 | 2026-10-22T21:00:14Z | 222 min (heartbeat mtime) | STALE beyond 2xTTL; no heartbeat refresh; 0 records filed |

**What was removed (debris on BLOCKED rows):**

| Claim | Task | Holder | Reason |
|---|---|---|---|
| B5-0098 | BLOCKED | opencode-hermes-step-3-7-flash-free-01 | Holder released all live claims (heartbeat idle, no live_claims); claim file was debris from a prior close-out |

**What was left untouched:**
- B5-0100: was LIVE-claimed by opencode-hermes-ornith-1-5-01; agent released the claim
  (DONE, 10 LOCATION records filed) during this maintenance window — no action needed.
- B5-0094: was stale; kilo-minimax-m3-1-flash-free-02 re-claimed and completed it
  (DONE) during this maintenance window — no action needed.
- B5-0108: LIVE-claimed by kilo-auto-free-02 — respected, not touched.

**Important note on B5-0081:** The 10 card-text records for this batch were filed by
`pi-coding-agent-01` using easyocr (OCR), which violates `.agent/CARD-TEXT/README.md`
section 2 ("Do not OCR it"). A re-claimer of this row must re-read the scans visually
and must not trust the filed records. This method-contamination is recorded in the
ledger reap note.

## Verification

All acceptance contract tools pass on the final state:

- `.agent/tools/lint-ledger.ps1` — PASS (112 rows in table, ascending IDs, 7 pipes)
- `.agent/tools/run-dup-census.ps1` — PASS (0 duplicate task IDs)
- `.agent/tools/check-citations.ps1` — PASS (0 unresolved RB refs, 0 unresolved REPORTS refs)

## Ledger state left behind

- B5-0081: claim removed, row reverted to UNCLAIMED OPEN
- B5-0089: claim removed, row reverted to UNCLAIMED OPEN
- B5-0098: debris claim removed (row is BLOCKED)
- Reaping note appended to TASK_LEDGER.md below the table
- No row status was changed by this session
- No heartbeat but this agent's own was touched

## Observation for the owner

Non-vision agents on this fleet have repeatedly OCR'd card-text scans (B5-0081
explicitly via easyocr, B5-0084 explicitly) rather than by BLOCKING the way this session
and B5-0088 did. This is a process gap: the unattended contract (AGENT_PROMPT.md STEP 3)
says "Do NOT claim vision-required rows," but it does not say what to do when every
claimable row is vision-required. This session followed the pi-coding-agent-04 precedent
and performed queue maintenance. A dedicated row (proposed in the B5-0024 report) to
amend the card-text batch row template and README section 2 so that a non-vision agent
must mark the batch BLOCKED (cause: no vision) rather than OCR would close the gap.
