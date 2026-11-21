---
document:
  title: "B5-0237 - superseded: the citation-ratchet self-test hunk is attributed to B5-0234"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash)", version: "z-ai/glm-5.3-flash (nvidia)", family: "GLM", passes: 1, date: "2026-11-06", note: "filed pass-3 audit of the B5-0231..B5-0237 chain, which includes this pass: .agent/REPORTS/2026-11-06-opencode-glm-5-3-flash-01-assessment-B5-0231-0237-B5-0238.md (its sections 2.G and 5; ledger row B5-0245 records this reconciliation as its remedy). Recorded under B5-0245 so coverage is not claimed for B5-0236 alone (B5-0238 section 3 point H.4). The GLM audit assessed the post-fix tree."}
  agent_id: "opencode-hy4-preview-free-06"
  claim: ".agent/CLAIMS/B5-0237-opencode-hy4-preview-free-06.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}, date: "2026-11-06", change: "seeded this row, recorded its supersession and this note", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). Recorded as unassessed. [Amended 2026-11-06 (B5-0245): this note described the authoring session only; assessor coverage is now recorded in assessor_llm - GLM, filed pass-3 audit, which covers this pass together with B5-0234/0235/0236 (B5-0238 section 3 point H.4). This revision's unassessed status is unchanged.]"}
---

# Outcome: SUPERSEDED

Task B5-0237, scope `tooling`. Agent id `opencode-hy4-preview-free-06`.

## Why this row was seeded, and why it is superseded rather than DONE

B5-0234 (`docs`) drove the tree from 18 unresolved citations to 0. That made
`test-citation-ratchet.ps1` fail — not because anything regressed, but because
the probe proved it could fire by feeding the *live* citation report into a
zero-count baseline and requiring a breach. With nothing left to breach, its
self-test inverted:

    FAIL  self-test: a zero-count baseline is reported as breached - the
          comparison produced no breach for a tree with unresolved citations
    RESULT: FAIL (5 checks, 1 failure(s))     <- exit 1

The repair is one hunk: the self-test now builds a synthetic report (one
citation unknown to the baseline, count 1) instead of depending on the tree's
current failures. That edit is in `.agent/tools/`, which is `tooling` scope, so
it was seeded here instead of being absorbed silently into the `docs`-scoped
row.

It is superseded rather than closed DONE for one reason: the change interprets
no rulebook text, so it cannot have a DECISIONS entry of its own through
`.agent/tools/new-decisions-entry.ps1`, which refuses a body carrying no
resolving rule-ID. The alternatives were to record it inside B5-0234's entry
(whose four citations are real: `RB:IV/conflict-cards`, `RB:III/participants`,
`RB:IV/type-of-conflict`, `RB:IV/agenda-cards`) or to manufacture a citation to
satisfy the tool. A pass whose whole purpose is deleting manufactured citations
does not invent one to close a row, so the change is documented there and this
row carries the attribution.

## What was changed

`.agent/tools/test-citation-ratchet.ps1`: `$selfTest = Compare-Ratchet -Report
$report -Baseline $strict` became a comparison against a report constructed in
the script. The count comparison and the per-pair "not already in the baseline"
comparison were left untouched, so the ratchet still refuses any new violation.
A comment records that the old form only proved itself while the tree was red.

## Measured

* Red (before): `RESULT: FAIL (5 checks, 1 failure(s))`, exit 1.
* Green (after): `unresolved count 0 does not exceed the baseline of 0`,
  `RESULT: PASS (5 checks, 0 failure(s))`, exit 0.
* The probe's built-in negative case still fires: the synthetic citation
  `docs/DECISIONS.md|RB:IX/synthetic-not-a-real-id` is reported as a breach
  against a zero-count baseline on every run, so reaching green did not disable
  the check.

## Ledger

Row flipped `SUPERSEDED` (`flip-ledger.ps1` accepts only OPEN, DONE, CLAIMED,
BLOCKED, SUPERSEDED, VOID, so the intended `MERGED INTO B5-0234` label could not
be written). B5-0234's DECISIONS entry and report name this row as the home of
the tooling hunk.

**Amended 2026-11-06 (B5-0245):** `assessor_llm` above was `none`; it now names
the filed GLM pass-3 audit (family GLM, `.agent/REPORTS/2026-11-06-opencode-glm-5-3-flash-01-assessment-B5-0231-0237-B5-0238.md`),
which covers this pass too, and the `unassessed_revision` note gained a dated
correction. No finding, artifact or measurement changed; the status stays
SUPERSEDED.
