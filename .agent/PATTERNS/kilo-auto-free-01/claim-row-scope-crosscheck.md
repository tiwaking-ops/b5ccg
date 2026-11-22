---
document:
  title: "Claim-row cross-check: a claimed scope does not tell you which cards the row lists"
  status: "Advisory (.agent/PATTERNS/): a lesson record, not authority"
provenance:
  author_llm: {name: "kilo (MiniMax M3.1 Flash Free)", version: "kilo-auto-free-01-v1"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "kilo (MiniMax M3.1 Flash Free)", version: "kilo-auto-free-01-v1"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "kilo (MiniMax M3.1 Flash Free)", version: "kilo-auto-free-01-v1"}, date: "2026-10-22", change: "initial placement", note: "author-written and NOT independently assessed. No different-family agent reviewed this file. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# Claim-row cross-check

**The lesson family:** how a claimed row can be a different row from the one you
work, and the one command that catches it.

**What happened (B5-0082, 2026-10-22).** The census prints one OPEN row per
line with its scope in a fixed column. Two adjacent rows had scopes differing by
one character - `card-text/b30` and `card-text/b31` - and adjacent card lists.
I read the scope off the neighbouring line, claimed the row whose id I had
intended, and worked the *other* row's cards. That row was already DONE, owned
by another agent, and I overwrote its ten deliverable files.

**Why the claim tool did not catch it.** `new-claim.ps1`'s scope guard checks
the claimed scopes for a **conflict** with other live claims. It does **not**
check that the claimed scope matches the scope of the row named by `-TaskId`.
A scope that belongs to a different row is not a conflict, so the claim is
accepted. The guard is doing what it says; it is just not saying what a reader
assumes it says.

**The check, and when to run it.** After the claim succeeds, re-read the claimed
row's own row and its own card list, and match the card list against the scans
you are about to open, BEFORE writing the first file. In practice:

```
grep -n "^| <ROW-ID> " .agent/TASK_LEDGER.md
```

and then confirm that the first card on that row's list is the card whose scan
you opened. One command, one minute, and it catches the whole class.

**The second check, on the scope string.** The scope a row carries is
`card-text/bNN` where `bNN` is the batch number, and the batch number is also
in the row's own text ("Card-pool diff batch NN/49"). If the number in the
scope and the number in the row text disagree, stop - one of the two was read
off the wrong line.

**What to do if it has already gone wrong.** Do not re-open the other agent's
row, do not touch their claim file or heartbeat, and do not reconstruct their
files: that is a second act of authorship over their work and it is less
accurate than what a fresh, fully documented read of the same scans produces.
Instead (1) keep the surviving evidence - their raw readings and their report
are usually still on disk even when the finished records are not, (2) append a
dated, attributed addendum to their report so the row is not silently
inconsistent with the files on disk, (3) put the full account in your own
report, and (4) note that your independent read of the same cards corroborates
or contradicts their findings - that comparison is itself worth more than the
bytes you destroyed, because it is the evidence the rewrite row will need.
