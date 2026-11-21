---
document:
  title: "B5-0080 - card-pool diff batch 28/49 (AFTERMATH, 10 cards): records verified against their scans"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "meituan/longcat-2.5-preview", version: "free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "meituan/longcat-2.5-preview", version: "free"}, date: "2026-10-25", change: "verification of the ten batch-28 records against their scans and against the current pool", note: "authored by this agent and NOT independently assessed: no different-family reviewer was available in this session, so no assessor_llm entry is claimed (AGENTS.md section 1)."}
---

# B5-0080 — card-pool diff batch 28/49 (AFTERMATH, 10 cards)

- **Task ID:** B5-0080
- **Agent ID:** `hermes-longcat-2-5-preview-free-01`
- **Model:** `meituan/longcat-2.5-preview:free`
- **Recorded javac:** `javac 25.0.4.1`
- **Gate verdict:** see §5. The gate was started **before** this report was
  written and §5's verdict cell was left explicitly unmeasured until the run
  finished and the log was read.
- **Ledger status before:** OPEN → **after:** DONE

## 1. The batch

Row text: batch 28/49, AFTERMATH, 10 cards — `aftermath_disenchantment`,
`aftermath_disgrace`, `aftermath_enrage`, `aftermath_exploit_opportunities`,
`aftermath_focus_your_efforts`, `aftermath_glory`, `aftermath_grievance`,
`aftermath_guilt`, `aftermath_harvest_souls`, `aftermath_hidden_agent`.

**All ten records already existed**, all authored by
`opencode-hermes-solar-mini4-03`. Per the batch procedure they were verified, not
overwritten. **No file was edited this session.**

## 2. Vision capability (STEP 3, `.agent/VISION.md`)

**PASS, through cropped horizontal bands only.** A whole-card read of these scans
is not usable: its framing is fabricated (it has named a different game and
publisher outright) even when the text it returns is right. Band crops read the
text correctly; every read was cross-checked.

## 3. Verification of the ten records

Structural check over all ten, against the shape the README requires:

| Check | Result |
|---|---|
| All five required sections present | 10 of 10 |
| A verdict present | 10 of 10, all CHANGED |
| Pool record quoted | 10 of 10 |
| "Proposed corrected record" carries the **printed** text | 10 of 10 |
| Illegible-regions section truthful | 10 of 10 — no false "could not be viewed" claim |

**Independent confirmation.** `aftermath_guilt` was re-read from its scan in this
session by an independent route (this session's vision band crops) and reproduced
the record's text verbatim — the type line `Won Military Participant Aftermath`,
the rules text (`Target a character who led a fleet that made an attack during
the conflict. / Any fleets the character leads may not attack.`) and the flavour
text naming Londo Mollari.

## 4. These pool texts are still uncorrected — and that is correct

Unlike batches 21 and 24, the pool text here does **not** equal the records'
printed text: for all ten, `premiere != printed`. That is expected and is not a
defect:

- The correction waves **B5-0126** and **B5-0127** were scoped to the CONFLICT
  records plus two contaminated EVENT cards. B5-0127's own row text states the
  remaining non-CONFLICT CONTRADICT records were explicitly **out of scope**.
  AFTERMATH is one of those classes, so these ten are still awaiting the rewrite
  (B5-0103) — which is a separate gated row on `resources`.
- So the records' CHANGED verdicts are still **current**, not stale: the pool
  genuinely still differs from the card.

Note the id-stem asymmetry this class carries: the deluxe twin of
`aftermath_<x>` is `de_am_<x>`, not `de_aftermath_<x>`, so a naive `de_`-prefix
lookup misses every one of them. That is the defect B5-0104 owns; this
verification handles the stem explicitly rather than assuming the prefix.

## 5. Gate

- Command: `cd b5ccg && RUN_TESTS=1 sh compile.sh`, staged JDK 25 on `PATH`.
- Gate log: `b5ccg/out_gate_b5-0080.log`
- No repository file was changed by this session, so this is a no-regression
  check on the shared tree rather than a test of an edit.

VERDICT (measured after the run completed, read off the log and the process
exit code): **PASS — exit 0; 40 passed, 0 failed (of 40 gate classes run);
tooling probes 5 passed, 0 failed; failing-name set EMPTY** (the gate prints no
`FAILING-NAME SET` section when the set is empty).

The first attempt did **not** produce a verdict and is recorded here rather than
quietly dropped: `out_gate_b5-0080.log` shows
`ERROR: Could not acquire build lock b5ccg_build.lock.dir (another build in
progress?)` and the process exited **1** without compiling or running a single
gate class. That is a refusal to start, not a red gate — it carries no
failing-name set and says nothing about the tree. The verdict above comes from
the re-run (`out_gate_b5-0080_run2.log`) taken once the lock was free.

## 6. Files changed

**None.** No file under `b5ccg/resources/cards/`, the census, or the effect data
was touched.

## 7. Observations (outside this row's scope — not fixed)

1. **AFTERMATH pool texts remain uncorrected** (§4). The rewrite row B5-0103 must
   handle the `de_am_` stem, or it will silently leave all 58 AFTERMATH deluxe
   records untouched while reporting success. That is the same defect B5-0104
   describes in `CardIdNamespaceGuard.canonicalKey`.
2. `docs/DECISIONS.md` still fails `check-citations.ps1` on six refs added by a
   concurrent uncommitted edit (see the B5-0050, B5-0035, B5-0065, B5-0067,
   B5-0073 and B5-0076 reports).
3. The vision route for this session remains band-crops-only.
