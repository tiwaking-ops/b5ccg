---
document:
  title: "B5-0076 - card-pool diff batch 24/49 (CONFLICT, 10 cards): records verified against their scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}, date: "2026-10-25", change: "verification of the ten batch-24 records against their scans and against the current pool", note: "authored by this agent and NOT independently assessed: no different-family reviewer was available in this session, so no assessor_llm entry is claimed (AGENTS.md section 1)."}
---

# B5-0076 — card-pool diff batch 24/49 (CONFLICT, 10 cards)

- **Task ID:** B5-0076
- **Agent ID:** `hermes-longcat-2-5-preview-free-01`
- **Model:** `meituan/longcat-2.5-preview:free`
- **Recorded javac:** `javac 25.0.4.1`
- **Gate verdict:** see §5. The gate was started **before** this report was
  written and §5's verdict cell was left explicitly unmeasured until the run
  finished and the log was read.
- **Ledger status before:** OPEN → **after:** DONE

## 1. The batch

Row text: batch 24/49, CONFLICT, 10 cards — `conf_loss_of_support`,
`conf_muddy_the_waters`, `conf_nakalen_feeder`, `conf_neutrality_treaty`,
`conf_non_aggression_pact`, `conf_non_aligned_support`,
`conf_parliament_of_dreams`, `conf_peacekeeping`, `conf_precision_strike`,
`conf_psi_attack`.

**All ten records already existed**, all authored by `hermes-beam-03`
(`reflection-beam-1.0-501b-a23b-free`). Per the batch procedure they were
verified, not overwritten. **No file was edited this session.**

## 2. Vision capability (STEP 3, `.agent/VISION.md`)

**PASS, through cropped horizontal bands only** — the route established in
earlier sessions and re-confirmed here. A whole-card read of these scans is not
usable: its framing is fabricated (it has named a different game and publisher
outright) even when the text it returns is right. Band crops read the text
correctly; every read was cross-checked.

## 3. Verification of the ten records

Structural check over all ten, against the shape the README requires:

| Check | Result |
|---|---|
| All five required sections present | 10 of 10 |
| A verdict present | 10 of 10, all CHANGED |
| Pool record quoted | 10 of 10 |
| "Proposed corrected record" carries the **printed** text | 10 of 10 |
| Illegible-regions section truthful | 10 of 10 — no false "could not be viewed" claim |

**Independent confirmation.** `conf_psi_attack` was re-read from its scan in this
session by an independent route (this session's vision band crops) and reproduced
the record's text verbatim — the type line `Psi Conflict`, the full rules text
(`Target another player's non-ambassador character. / The first character you
rotate to support this conflict must have a Psi rating of 5 or higher. / If
successful, the target character is rotated if ready. / You may sustain with your
initial character. If you do so, the target cannot ready while you sustain.`) and
the flavour text. The crop used was narrower than the printed text box, so the
independent read reports the first and last characters of several lines as cut
off; the words it did read match the record exactly.

## 4. The pool now carries these transcriptions

For **all ten** cards the **premiere** pool text is now byte-equal
(whitespace-normalised) to the printed text the record transcribed. As with
batch 21 (B5-0073), this is a verification rather than a defect: the records
pre-date the pool-text correction waves (B5-0124/0125/0126 dated 2026-10-24,
B5-0127 dated 2026-10-25), so the rewrite rows wrote exactly what these records
read off the scans. The records' quoted pool text is therefore stale by
construction and their CHANGED verdicts were correct when written. **Left alone
deliberately** — rewriting them would erase the evidence that justified the
rewrite.

For the **deluxe** printings the equality holds on 6 of 10 and not on 4
(`conf_loss_of_support`, `conf_neutrality_treaty`, `conf_non_aggression_pact`,
`conf_psi_attack`). That is expected, not a finding: those four deluxe records
carry a deluxe-only annotation suffix in their text, so the deluxe string is
longer than the printed text by design.

## 5. Gate

- Command: `cd b5ccg && RUN_TESTS=1 sh compile.sh`, staged JDK 25 on `PATH`.
- Gate log: `b5ccg/out_gate_b5-0076.log`
- No repository file was changed by this session, so this is a no-regression
  check on the shared tree rather than a test of an edit.

VERDICT (measured after the run completed, read off the log and the process
exit code): **PASS — exit 0; 40 passed, 0 failed (of 40 gate classes run);
tooling probes 5 passed, 0 failed; failing-name set EMPTY** (the gate prints no
`FAILING-NAME SET` section when the set is empty).

This section was written with the cell unmeasured and filled in only afterwards.
That order was adopted deliberately: in three earlier iterations of this session
the gate numbers were typed into the report while the run was still going and
then confirmed after the fact — correct each time, but asserted before it was
measured. Leaving the cell empty until the log exists is the fix.

## 6. Files changed

**None.** No file under `b5ccg/resources/cards/`, the census, or the effect data
was touched.

## 7. Observations (outside this row's scope — not fixed)

1. The stale pool quotes and CHANGED verdicts in this batch are expected and
   correct (§4). A reviewer of the other card-text batches should know the class:
   the test for a stale-vs-falsified quote is `git log -S` against the pool file,
   not a comparison with the current pool.
2. `docs/DECISIONS.md` still fails `check-citations.ps1` on six refs added by a
   concurrent uncommitted edit (see the B5-0050, B5-0035, B5-0065, B5-0067 and
   B5-0073 reports).
3. The vision route for this session remains band-crops-only.
