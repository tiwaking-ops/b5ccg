---
document:
  title: "Seeded task prompt: B5-0169 add a -NoPool mode to find-card-scan.ps1"
  status: "Advisory (.agent/): a task seed, not authority"
provenance:
  author_llm: {name: "opencode (OrcaRouter Auto)", version: "orcarouter/auto", agent_id: "opencode-orcarouter-auto-01"}
  created_date: "2026-10-30"
  seeded_row: "B5-0169"
  source: "docs/proposals/proposal-b5-card-scanning-system-v2.md section 5 stage 7 (pool quarantine) and section 7 item 5"
  note: "Seed+prompt only: this tool change is not made here."
---

# B5-0169 — drop-in prompt

Paste everything below the rule into a fresh session whose working directory is
`C:\temp\projects\b5ccg`.

---

## Role

You are fixing a **leak in the reading instrument**, not the cards. Every card-text task in this
repo resolves its scan with `.agent/tools/find-card-scan.ps1`, and that script prints the card's
pool values into the context *before* the reading agent transcribes anything. B5-0167's pass-A
and pass-B sheets both record that the pool values were visible above the read. The pool is
measured to diverge from print, so what the tool prints is not merely noise — it is an answer
key handed to the reader.

## Task

Add a `-NoPool` switch to `.agent/tools/find-card-scan.ps1`:

* With `-NoPool`: print the resolved scan path, file name, byte size and pixel dimensions only.
  **No numeric stat, no card text, no pool-derived field may appear in the output.**
* Without `-NoPool`: behaviour byte-for-byte as today. Existing callers must not change.
* Refuse the combination of `-NoPool` with any parameter whose purpose is to print card data;
  fail with a clear message rather than silently printing anyway.
* Keep the tool's existing exit codes and its existing scan-resolution logic untouched.

## Also required

1. **Caller audit.** Grep the repo for every invocation and every instruction that tells an
   agent to read the pool before transcribing (`.agent/` docs, seed files, `docs/`, `AGENTS.md`
   if applicable). List each in the report with file and line. Change none in this row; the
   report is the input to the adoption row that rewrites the method text.
2. **Test.** Extend or add the tool's test so `-NoPool` output is asserted to contain no card
   digit and no stat name, while the default output still does. Red first, then green.
3. **Nothing else changes.** No pool JSON, census, effect data or Java file is edited by this
   row, and no card-text record is re-read.

## Acceptance

`-NoPool` output demonstrably contains no pool-derived value; default output is unchanged; the
test fails without the change and passes with it; the report lists every pool-exposing caller
found by the audit with file and line. Wording changes to `.agent/CARD-TEXT/README.md`, the
card-text method and `docs/DECISIONS.md` are deliberately **not** this row — they belong to the
adoption row for `docs/proposals/proposal-b5-card-scanning-system-v2.md`.
