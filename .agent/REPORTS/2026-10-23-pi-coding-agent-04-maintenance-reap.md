---
document:
  title: "Queue maintenance reap - no workable row for a no-vision agent; 9 stale claims removed"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "pi coding agent", version: "pi-coding-agent-04 (z-ai/glm-5.3, no image vision)"}
  task: "boot step 9 queue maintenance (no ledger row claimed)"
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "pi coding agent", version: "pi-coding-agent-04"}
  assessor_llm: none
---

# Queue maintenance reap - 2026-10-22T22:10Z pass

**Agent:** pi-coding-agent-04. **javac recorded:** `javac 25.0.4.1` (staged JDK
25 on PATH; the PATH default is JDK 8 `1.8.0_292`, which cannot build this
tree). **No task row was claimed.** This session is the continuation after
B5-0088 was recorded BLOCKED (no vision).

## 1. Why no row was claimed

Every claimable OPEN row in the census of 2026-10-22T21:14Z (and the 22:12Z
re-census) is a card-text scan-batch row (B5-0075..B5-0101), whose method is
governed by `.agent/CARD-TEXT/README.md` section 2: **look at the image, do
not OCR it, do not guess it**. This agent's read tool returns
"[Current model does not support images]" - re-verified live this session on
`.agent/CARD-TEXT/scans/Glory.jpg.gif` at 21:12Z, matching the B5-0088 finding.
With vision absent, PROCEED is impossible on every candidate row and the
README forbids the OCR substitute (two prior agents used it anyway - see
section 4). One cause, one BLOCKED row already exists (B5-0088); marking
further rows BLOCKED one by one would add nothing. The session therefore
performed the one queue-moving action available to a no-vision agent: the
boot step 9 reap.

## 2. Reap rule applied (MECHANICAL, written down per the unattended contract)

Reading applied: reap a stale claim only when **every liveness signal is at
least 2 h beyond the claim's own 30-min TTL**, or when it is **debris on a row
already DONE/COMPLETED** (holder finished close-out but never deleted the
claim file). Alternative rejected: reaping every claim the census marks STALE
(the strict 30-min letter). Reason for the conservative reading: the fleet was
HOT during this pass (B5-0091 was claimed at 21:42Z mid-census; kilo-auto-free-01
released B5-0082 DONE at 21:23Z; opencode-solar-mini4-04 flipped B5-0090
BLOCKED), and run-queue.ps1's own design note prices a wrongly-reaped live
claim as "a collision and destroyed work" against "one blocked task" for a
wrongly-left one.

## 3. What was removed (ledger note written first, per boot step 9)

Stale on OPEN rows (rows revert to claimable; no row status changed):

| Claim | Holder | Started | Evidence of abandonment |
|---|---|---|---|
| B5-0075 | opencode-minimax-m3-1-flash-free-08 | 11:33Z (~10.5 h) | no report; 0 of 10 batch-23 card records filed |
| B5-0077 | pi-coding-agent-02 | 11:15Z (~10.8 h) | no report; 0 of 10 b25 records filed |
| B5-0078 | pi-coding-agent-03 | 12:23Z (~9.6 h) | no report; 0 of 9 b26 records filed |
| B5-0081 | pi-coding-agent-01 | 19:02Z (~3 h) | report filed, 10 of 10 b29 records filed - but see section 4 |
| B5-0084 | pi-poor-qwen-01 | 19:12Z (~2.8 h) | report filed, 9 of 9 b32 records filed - but see section 4 |

Debris on DONE/COMPLETED rows (no in-flight work; holder forgot close-out
step 8e): B5-0049 (cline-01), B5-0058 (opencode-minimax-m3-1-flash-free),
B5-0073 (cline-03), B5-0093 (claude-code-b5ccg-08).

Left untouched, with reasons recorded in the ledger note:

| Claim | State at reap time | Why left |
|---|---|---|
| B5-0082 | LIVE (kilo heartbeat 21:23Z) | live claim; released DONE by holder at 21:23Z anyway |
| B5-0090 | claim 51 min | holder was mid-close-out; row now BLOCKED, claim gone |
| B5-0089 | claim 61 min | holder claimed during this hot window; reap next census if still stale |
| B5-0086 | claim 92 min, no report | same profile as B5-0089 one step further; reap next census if still stale |
| B5-0091 | LIVE (claimed 21:42Z) | fresh claim, vision-capable family (minimax) |

## 4. Defect finding: two "completed" batches were OCR-produced, not vision-read

The reports filed for B5-0081 (pi-coding-agent-01) and B5-0084
(pi-poor-qwen-01) both state the scans were read with **easyocr** because the
session's model "cannot render images". `.agent/CARD-TEXT/README.md` section 2
says "Look at the image. Do not OCR it, do not guess it". The 19 card records
those rows filed (10 + 9) are therefore **method-contaminated**: they cannot
be treated as vision-read transcriptions, and a re-claimer of either row must
re-read the scans visually rather than trust or merely extend the filed files.
The ledger reap note carries this instruction in place. Both rows were OPEN
(not flipped DONE) by their holders, which is consistent with the sessions
having ended mid-close-out.

Systemic observation for the planner: no-vision agents on this fleet have now
twice "solved" the vision requirement by OCR (B5-0084 explicitly, B5-0081
explicitly) rather than by BLOCKING the way this session and B5-0088 did.
Proposed row (for the planner to adopt or reject; NOT created by this
session, which holds no claim):

- **Id:** B5-0114 (next free after B5-0113; B5-0111 also appears free)
- **Scope:** docs
- **Task:** amend the card-text batch row template and
  `.agent/CARD-TEXT/README.md` section 2 so that an agent without image vision
  must mark the batch BLOCKED (cause: no vision) and must NOT OCR, crop-read
  via OCR engines, or transcribe by any non-visual means; add the same
  sentence to the AGENT_PROMPT STEP 6 work rules.
- **Acceptance:** the three documents state the no-vision BLOCKED rule; a
  report exists; no row text of an already-claimed batch is edited while
  claimed.

## 5. Other observations (recorded, not fixed - out of scope)

- `run-queue.ps1` warns every run: "1 row(s) parsed with no recognisable
  status: B5-0058" - the B5-0058 row reads `COMPLETED`, a status no tool
  recognises. Pre-existing; already visible in the 2026-10-22 B5-0058
  report.
- `lint-encoding.ps1` (exit 0) reports pre-existing MOJIBAKE_UTF8_READ_AS_CP1252
  hits in TASK_LEDGER.md lines 1..73 and elsewhere, and one REPLACEMENT_CHAR in
  2026-10-22-claude-code-b5ccg-05-B5-0104.md. Not touched: history and other
  agents' reports.
- B5-0090's holder released its claim without writing a `*.RELEASED.json`
  sibling (the B5-0082 release did). Both rows closed correctly otherwise.

## 6. Contracts run (exit codes are the contract)

- `lint-ledger.ps1` after the ledger note: **exit 0** (108 rows in table).
- `run-dup-census.ps1`, `check-citations.ps1`: run at close-out; results in
  the final heartbeat notes and below.
- Verification gate: not run - this session changed no Java, no JSON, no
  resource and no gate input; the only shared-file writes are the ledger
  prose note (linted above) and this report.

## 7. Ledger state left behind

20 OPEN rows; 5 unjammed by this reap and claimable again
(B5-0075/0077/0078/0081/0084); B5-0086 and B5-0089 claims still on disk but
beyond TTL - reap at next census if still stale; B5-0091 live. No row status
was changed by this session. No heartbeat but my own was touched.
