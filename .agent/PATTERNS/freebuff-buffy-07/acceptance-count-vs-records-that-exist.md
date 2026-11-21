---
document:
  title: "Acceptance counts that count records which do not exist (Nx2 across two printings)"
  status: "Advisory (.agent/PATTERNS/): a lesson record, not authority"
provenance:
  author_llm: {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-07"}
  created_date: "2026-10-26"
  last_modified_date: "2026-10-26"
  last_modified_by_llm: {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-07"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "freebuff (Buffy / Claude)", version: "freebuff-buffy-07"}, date: "2026-10-26", change: "initial placement", note: "author-written and NOT independently assessed. No different-family agent reviewed this file. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# Acceptance counts that count records which do not exist

**The lesson family:** an acceptance clause that states a record *count* can assume
records that no file contains, and how to settle that without blocking or inventing data.

**What happened (B5-0137, 2026-10-26).** The row read: "Add participation blocks to both
Premiere and Deluxe records. Acceptance: 24 records (12x2) have participation". The 12
named cards produce only **22** records: `Affirmation of Peace` and `Euphrates Treaty` are
Premiere-only — Deluxe ships no record for them under any id or title. The arithmetic
`12x2` had been written by whoever seeded the batch row, assumed to hold, and never checked
against the data.

**Why it is not a BLOCKED.** The Task text ("add participation blocks to both records where
a record exists") is the specification; the count is a test that was miscounted. Under
AGENT_PROMPT STEP 0 this is MECHANICAL, not interpretive: take the reading that changes the
fewest files, write down the reading applied and the one rejected, and continue. The row
went DONE with all 22 existing records carrying participation and the discrepancy recorded
in the report. The rejected reading — synthesising two Deluxe records so the number reaches
24 — invents card data outside a participation edit.

**The check, and when to run it.** Before treating an `N x M` acceptance count as a test,
resolve it against the files:

```
node -e 'const d=JSON.parse(require("fs").readFileSync("b5ccg/resources/cards/deluxe.json","utf8")); console.log(d.filter(c=>/Euphrates|Affirmation of Peace/.test(c.title)).map(c=>c.id))'
```

If the count cannot be met because records are missing, count the records that exist, say
so in the report, and name both readings. Do not pad, do not block.

**Why it matters beyond this row.** B5-0138..B5-0142 were seeded by the same planner with
the same `Nx2` arithmetic (`22 records`, `20 records`, `48 = 24x2 diplomacy`, `76 = 38x2
intrigue`). Each should be checked against actual Premiere/Deluxe membership the same way;
a Premiere-only or Deluxe-only title in a batch is enough to break the arithmetic.