---
document:
  title: "Two-stage gates hide their second stage; a format change must be taught to every reader"
  status: "Pattern (observation, no authority)"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "not disclosed", agent_id: "freebuff-buffy-20261031-b5182-01"}
  created_date: "2026-10-31"
  last_modified_by_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}
  last_modified_date: "2026-10-31"
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, date: "2026-10-31", change: "initial placement of this pattern", note: "author-written, not independently assessed."}
---

# Two-stage gates hide their second stage

## The shape

`compile.sh` runs two halves: 42 Java gate classes, then a list of PowerShell
tooling probes. It exits non-zero the moment the Java table has a failure, so
the probe block never runs. Consequences, measured on 2026-10-31:

- A wrapper-object change to `premiere.json` broke 14 Java readers **and** the
  `test-effect-schema` probe. The Java half was fixed; the gate went from 16
  failing classes to 2, then to 0 — and only at 0 did the probe block execute
  and reveal a further failure that had been sitting there the whole time.
- Every report in between said "the gate is red on these two classes", which
  was true and incomplete: the gate was also red on a probe that nothing had
  reached yet.

A gate that reports its first failure and stops is not wrong to stop; it is
wrong to be *read* as if the stopped-at failure set were the whole failure set.
The practical rule: when a stage-1 failure is cleared, re-read the gate, not the
old verdict — the new green may only uncover stage 2.

## The related trap: teaching half the readers

The same commit fixed `DeckLoader`, `CardSetManifestChecker`,
`EffectCensusChecker` and four probe call sites to unwrap
`{"source_of_truth":…, "cards":[…]}`. It did not fix the PowerShell probe that
reads the same file for a different purpose. A format is a contract with *every*
consumer, and the consumers are spread across languages and directories, so the
grep has to cross both: search the file's name and its shape, not just the
module the failing test names.

## How to prove a probe fix without fixtures

Probes that resolve paths from `$PSScriptRoot` can be sandboxed by mirroring
their repo-relative tree:

```
<tmp>/.agent/tools/test-x.ps1        # a copy of the probe
<tmp>/.agent/tools/<validators…>     # whatever it invokes
<tmp>/b5ccg/resources/…              # fixtures
<tmp>/docs/…                         # fixtures
```

`$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)` then
resolves to `<tmp>`, and the copy runs against fixtures with no edit to the real
repo. Three runs give the full red-green story:

1. the **fixed** probe against the real data — green;
2. the **pre-fix** probe (`git show HEAD:<path>`) against the same data — red
   with the original exception, so the change is what fixed it;
3. the **fixed** probe against a deliberately broken fixture — red, so the new
   assertions are not vacuous.

Run 3 is the one people skip. Without it, "the probe now passes" and "the probe
now passes because it stopped checking anything" look identical.

## When the fix lands, say what it settles

A tool fix that turns the gate green is evidence about the *cause* of an earlier
block, not an assessment of the blocked row's work. Keep the two apart: an
author's own family turning a gate green does not make it the row's independent
assessor.
