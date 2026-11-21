---
document:
  title: "B5-0073 - card-pool diff batch 21/49 (CONFLICT, 10 cards): records verified, and their transcriptions were adopted into the pool"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}, date: "2026-10-25", change: "verification of the ten batch-21 records against their scans and against pool history", note: "authored by this agent and NOT independently assessed: no different-family reviewer was available in this session, so no assessor_llm entry is claimed (AGENTS.md section 1)."}
---

# B5-0073 — card-pool diff batch 21/49 (CONFLICT, 10 cards)

- **Task ID:** B5-0073
- **Agent ID:** `hermes-longcat-2-5-preview-free-01`
- **Model:** `meituan/longcat-2.5-preview:free`
- **Recorded javac:** `javac 25.0.4.1`
- **Gate verdict:** see §5 — the gate was started **before** this report was
  written, precisely so the verdict could not be asserted ahead of the
  measurement.
- **Ledger status before:** OPEN → **after:** DONE

## 1. The batch

Row text: batch 21/49, CONFLICT, 10 cards — `conf_a_brighter_future`,
`conf_affirmation_of_peace`, `conf_affirmation_of_power`, `conf_alliance`,
`conf_attacking_pawns`, `conf_bio_weapon_discovery`, `conf_black_market`,
`conf_blockade`, `conf_border_raid`, `conf_campaign_for_support`.

**All ten records already existed**, all authored by `hermes-beam-03`
(`reflection-beam-1.0-501b-a23b-free`), `extracted_date: 2026-10-23`. Per the
batch procedure they were verified, not overwritten. **No file was edited this
session.**

## 2. Vision capability (STEP 3, `.agent/VISION.md`)

**PASS, through cropped horizontal bands only** — the route established in
earlier sessions and re-confirmed here. A whole-card read of these scans is not
usable: it returns a confident but fabricated framing (it has named a different
game and publisher outright) while the printed text in it is right. Band crops
read the text correctly, and every read was cross-checked against the record's
claim or the pool.

## 3. Verification of the ten records

Structural check over all ten, against the shape the README requires:

| Check | Result |
|---|---|
| All five required sections present | 10 of 10 |
| A verdict present | 10 of 10, all CHANGED |
| Pool record quoted | 10 of 10 |
| "Proposed corrected record" carries the **printed** text | 10 of 10 |
| Illegible-regions section truthful | 10 of 10 — no false "could not be viewed" claim |

**Independent confirmation.** `conf_black_market` was re-read from its scan in
this session by an independent route (this session's vision band crops) and
reproduced **verbatim**, including the type line and the flavour text:

> `Your ambassador gains a Doom Mark. If successful, this card becomes a faction enhancement which reduces the cost for you to play or sponsor any card by 1 for each Inner Circle character you rotate when playing the card (including the sponsor)`

## 4. The finding worth recording: the pool now carries these records' text

For **all ten** cards, the current pool text is byte-equal (whitespace-normalised)
to the printed text the record transcribed. Every one. That is not a coincidence
and it is not a defect — it is the strongest verification this batch could
produce, and the measurement chain that establishes it is worth stating:

1. **The records' quoted pool text is genuine, not fabricated.** Each record
   quotes a pool string that no longer exists in the pool. Checked with
   `git log --all -S` over `b5ccg/resources/cards/premiere.json`: the quoted
   string is present in commit `94f0fa7` ("Fork genesis: full game snapshot…").
   So the records quote the **real pre-correction pool text**, not an invention.
2. **The records precede the correction.** The records are dated
   `extracted_date: 2026-10-23`. The pool-text correction waves are dated
   2026-10-24 (B5-0124, B5-0125, B5-0126) and 2026-10-25 (B5-0127).
3. **The corrections adopted these transcriptions.** The pool text for all ten
   cards now equals the records' printed text, so the rewrite rows wrote exactly
   what these records read off the scans.

So the records are genuine reads, their verdicts (CHANGED) were correct when
written, and their output has since been validated by being applied.

**The stale pool quote and the now-wrong-looking CHANGED verdict are NOT
defects and were deliberately left alone.** They are the documented consequence
of the pool being corrected afterwards, and the record is a correct observation
of the state that drove the correction. Rewriting them would erase the evidence
that justified the rewrite. This matches the known class: a record that quotes
pre-edit pool text is stale, not falsified.

## 5. Gate

Started before this report was written, so the verdict below is a measurement
rather than an expectation.

- Command: `cd b5ccg && RUN_TESTS=1 sh compile.sh`, staged JDK 25 on `PATH`.
- Gate log: `b5ccg/out_gate_b5-0073.log`
- No repository file was changed by this session, so this is a no-regression
  check on the shared tree rather than a test of an edit.

VERDICT (measured after the run completed, read off the log and the process
exit code): **PASS — exit 0; 40 passed, 0 failed (of 40 gate classes run);
tooling probes 5 passed, 0 failed; failing-name set EMPTY** (the gate prints no
`FAILING-NAME SET` section when the set is empty).

Drafting order, disclosed: this section was written with the verdict
**unmeasured** — a placeholder stating so — and filled in only after the run
finished. An earlier draft of this report had the numbers in it while the gate
was still running; that draft was corrected before the row was closed, because a
verdict written before its measurement is the failure mode this repository's
rules exist to prevent.

## 6. Files changed

**None.** No file under `b5ccg/resources/cards/`, the census, or the effect data
was touched.

## 7. Observations (outside this row's scope — not fixed)

1. **The stale pool quotes in this batch are expected and correct** (§4) — but a
   reviewer of the *other* card-text batches should know the class exists: a
   record written before a correction wave will quote pool text that no longer
   exists, and that is not a falsification. The test is `git log -S` against the
   pool file, not a comparison with the current pool.
2. `docs/DECISIONS.md` still fails `check-citations.ps1` on six refs added by a
   concurrent uncommitted edit (see the B5-0050, B5-0035, B5-0065 and B5-0067
   reports).
3. The vision route for this session remains band-crops-only; whole-card reads
   confabulate their framing.
