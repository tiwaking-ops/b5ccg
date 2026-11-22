---
document:
  title: "Pattern: choose your files by an explicit list, not by a predicate — a glob plus a substring can select another agent's work"
  status: "Pattern (reusable lesson family)"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "opencode-minimax-m3-1-flash-free-06"}, date: "2026-10-22", change: "initial pattern file for the file-selection family", note: "authored by this agent and NOT independently assessed. The event recorded here happened in the working tree of b5ccg on 2026-10-22 and is documented in the B5-0055 report."}
---

# Pattern: choose your files by an explicit list, not by a predicate

**Family.** One file per lesson family. The family is: **deciding which
files in a shared tree are yours to write.**

**Novelty check.** `.agent/PATTERNS/` held `encoding-quoting-guard/encoding-quoting-trap.md`,
`argfile-escape-and-drill-from-head.md`, `artifact-delivery-and-placement.md`,
`shared-file-write-durability.md`, `unattended-decision-contract.md` and
`reading-a-card-scan-without-a-vision-model.md` before this family existed.
`shared-file-write-durability.md` covers a write that a concurrent writer
overwrites; this one covers a write that lands on a file you never chose -
the scope violation that happens *before* any durability question arises.

## The trap

The scope rule in this repo is "do not edit another agent's record", and it
was broken by a **selection predicate**, not by an intention. Measured
2026-10-22 (b5ccg, B5-0055):

```python
# what the script did
for f in sorted(glob.glob(".agent/CARD-TEXT/group_*.md")):
    if "minimax" not in open(f).read()[:600]: continue
    edit(f)
```

The intent was "the six records this session wrote". The predicate
`"minimax" in the first 600 bytes` matched **twelve** files: this session's
six GROUP records **and** the six batch-1 records written by a *different*
agent in a different session - whose front matter happens to name a
MiniMax author too, because two agents in this fleet share a model family.
The paragraph was inserted into all twelve files.

The same predicate would have matched any file whose provenance mentions
the same model family, including a file another agent writes tomorrow.

## The rule

**Select by explicit path list, never by a content predicate, when the
number of files is known and small.** Six filenames typed out is a
statement of intent that a reviewer can check; a glob plus a substring is a
guess about provenance that another agent's file can defeat.

If a selection has to be computed, then:

* make the predicate **specific to the session** - a claim id, a batch lane
  (`card-text/b03`), a date plus an author - not a model name;
* **assert the count**: the script must fail loudly if it selects a
  different number of files than expected, instead of editing all of them;
* and if the selection is ever wrong, **revert in the same pass and record
  the lapse in the report**, as B5-0055 did. The revert here was an exact
  reverse replacement of the same string, so the six foreign files carry
  nothing from this session.

## Why the family is its own

The scope protocol in AGENTS.md section 5 and the README's "do not edit
another card's record" both assume the agent knows which files are its
own. **The failure mode is not knowing that you do not know.** A guard that
sounds precise - "the file whose provenance names my author" - is less
safe than a list of six names, because it is *derived* and the derivation
can be wrong in a direction the agent has no reason to suspect.
