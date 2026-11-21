---
document:
  title: "Pattern: reverted flip, phantom-open row - a row that reads OPEN while its deliverable is DONE"
  status: "Pattern (reusable lesson family)"
provenance:
  author_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-03"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-03"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-03"}, date: "2026-10-25", change: "initial pattern file for the reverted-flip-phantom-open-row family", note: "authored by this agent and NOT independently assessed. The events were measured in the working tree of b5ccg on 2026-10-25 and are documented in the B5-0055 report of the same date."}
---

# Pattern: reverted flip, phantom-open row

**Family.** One file per lesson family. The family is: **reading a ledger
row whose status contradicts the deliverable on disk, and closing the gap
without re-doing or double-authoring the work.**

**Novelty check.** `.agent/PATTERNS/` held, before this file:
`shared-file-write-durability` (the WRITER side - a flip that reports
success and is then overwritten; it prescribes re-read-after-write),
`stale-result-file-silent-misreading` (a stale result file misread as
current), `claim-row-scope-crosscheck` (claim vs row scope), and
`superseded-pattern-precedence`. None covers the READER side: what to do
when you are the next agent to reach a row whose DONE state was reverted by
someone else's stale write.

## The trap

A row reads OPEN/UNCLAIMED. The obvious reading is "nobody has done this".
That reading is a inference from one signal, and the ledger is the least
reliable of the available signals - it is the file most often written by
stale-snapshot read-modify-write.

Measured 2026-10-25 (b5ccg, B5-0055): the row read OPEN, but its six
deliverable records existed on disk with a closing report from three days
earlier, and the RESCUE backups showed the DONE flip had landed on
2026-10-22 and survived 60+ subsequent ledger writes before one write in a
23-hour window reverted it - together with 51 other rows. Three sessions
that reached phantom-open rows after the revert re-did work that was
already on disk (B5-0035 and B5-0049 carry 2026-10-25 re-work reports;
B5-0054 was re-claimed) before this pattern was applied to B5-0055.

A phantom-open row is worse than a lost write: the lost write costs one
retry, the phantom-open row costs every session that reaches it before
someone reconciles it.

## The rule

**Before claiming a row, cross-check the ledger status against the
deliverable trail; when they disagree, the deliverable trail wins and the
row is reconciled, not re-done.**

1. If the row's Task text names deliverable paths (records, reports,
   sources), check whether they exist before claiming.
2. If a closing report for the row id exists in `.agent/REPORTS/` while the
   row reads OPEN, suspect a reverted flip; confirm in `.agent/RESCUE/`
   backups (each is taken before a ledger write, so the first backup with
   DONE and the first later backup with OPEN bound the losing write).
3. Reconcile by **verifying the existing deliverable and re-closing**, with
   a new report that attributes the original author, records the evidence
   trail, and changes nothing in the original artefacts. Never re-author a
   competing deliverable, and never edit the original author's files.
4. If the revert hit multiple rows (compare the DONE set of the last-good
   backup against the current ledger), report the blast radius once, name
   the restore source, and re-close only your own row - one cause, one
   report. Bulk restoration from the backup is a planner action, not a
   per-agent one.
