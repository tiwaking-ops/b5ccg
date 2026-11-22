---
document:
  title: "B5-0234 - the 18 baseline unresolved citations repaired in place: 12 retargeted to real index rows, 3 folded into RB:IV/type-of-conflict, 2 retired, 1 reworded; ratchet baseline 18 to 0"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}
  created_date: "2026-11-06"
  last_modified_date: "2026-11-06"
  last_modified_by_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}
  assessor_llm:
    - {name: "opencode (GLM 5.3 Flash)", version: "z-ai/glm-5.3-flash (nvidia)", family: "GLM", passes: 1, date: "2026-11-06", note: "filed pass-3 audit of the B5-0231..B5-0237 chain, which includes this pass: .agent/REPORTS/2026-11-06-opencode-glm-5-3-flash-01-assessment-B5-0231-0237-B5-0238.md (its sections 2.D and 5; ledger row B5-0245 records this reconciliation as its remedy). Recorded under B5-0245 so coverage is not claimed for B5-0236 alone (B5-0238 section 3 point H.4). The GLM audit assessed the post-fix tree."}
  agent_id: "opencode-hy4-preview-free-06"
  claim: ".agent/CLAIMS/B5-0234-opencode-hy4-preview-free-06.RELEASED.json (released at close-out)"
  unassessed_revision:
    - {author_llm: {name: "opencode (Tencent HY4 Preview Free)", version: "tencent/hy4-preview-free"}, date: "2026-11-06", change: "the 18 citation repairs, the 5 dated correction lines, the CITATION_BASELINE reduction to 0, the test-citation-ratchet self-test hunk and this report", note: "no different-model-family reviewer ran in this session, so no assessor entry is claimed (AGENTS.md section 1). Recorded as unassessed. [Amended 2026-11-06 (B5-0245): this note described the authoring session only; assessor coverage is now recorded in assessor_llm - GLM, filed pass-3 audit, which covers this pass together with B5-0235/0236/0237 (B5-0238 section 3 point H.4). This revision's unassessed status is unchanged.]"}
---

# Outcome: DONE

Task B5-0234, seeded scope `docs`. Agent id `opencode-hy4-preview-free-06`.
`javac -version` recorded verbatim (boot step 2): `javac 25.0.4.1`.

## What was carried

The B5-0232 and B5-0233 reports both listed 18 unresolved `RB:` citations as
*carried, not fixed*: historical, tolerated by `.agent/CITATION_BASELINE.txt`,
and therefore invisible — a gate that fails identically whether the tree holds
18 old failures or 19 has stopped carrying information. This row repaired all
18 instead of carrying them again.

## Re-measurement before repair

`check-citations.ps1` across the tree: **112 `RB:` refs scanned, 0 legacy
`RB:<line>` resolved by range, 18 unresolved** — matching `.agent/CITATION_BASELINE.txt`
line for line and in order. Membership and where each one lives:

| # | line | token | entries |
|---|------|-------|---------|
| 3 | 2997, 3061, 3151 | `RB:IV/targeting-conflicts` | B5-0124, B5-0126, B5-0127 |
| 3 | 3003, 3076, 3166 | `RB:III/conflict-participation` | B5-0124, B5-0126, B5-0127 |
| 11 | 3378 | `RB:II/tension`, `RB:III/fleets`, `RB:V/votes`, `RB:V/diplomacy-conflicts`, `RB:V/military-conflicts`, `RB:V/intrigue-conflicts`, `RB:IV/characters`, `RB:IV/sponsoring`, `RB:IV/locations`, `RB:II/psi`, `RB:II/unrest` | B5-0035 |
| 1 | 3575 | `RB:V/agenda-cards` | B5-0227 |

## Per-citation outcomes (18 = 12 retargeted + 3 folded + 2 retired + 1 reworded)

Every replacement ID was read out of `docs/RULE_INDEX.md` (87 rows) first. No
ID was renumbered, reused or invented, and `BABYLON5_CCG_RULEBOOK.md` was not
opened for writing.

**REPLACE — 12, each to the index row that already carries the same concept:**

* `targeting-conflicts` -> `RB:IV/conflict-cards` (×3). The asserted point is
  that a conflict is scoped to its printed mechanics; `Conflict Cards` (548-585)
  is the row that says so.
* `conflict-participation` -> `RB:III/participants` (×3). `Participants`
  (432-443) is the row that makes the participation block authoritative.
* `tension` -> `RB:II/set-tension-tokens`; `fleets` -> `RB:IV/fleet-cards`;
  `votes` -> `RB:VI/votes`; `characters` -> `RB:IV/character-cards`;
  `locations` -> `RB:IV/location-cards`; `unrest` -> `RB:VI/tension-and-unrest`.

**FOLDED — 3 into 1.** `diplomacy-conflicts`, `military-conflicts` and
`intrigue-conflicts` have no rows. `RB:IV/type-of-conflict` (597-600) governs
conflict types and names all three (plus Psi), so one citation replaces the
three inventions without losing any of what was asserted.

**RETIRED — 2, with the reason written into the entry.** `sponsoring` (the
index carries no sponsoring row) and `psi` (the Psi conflict type is already
covered by `RB:IV/type-of-conflict`; the only psi row, `RB:VI/psi-corps`, is a
Psi Corps faction rule and citing it here would have been a false claim rather
than a repair).

**REWORDED — 1.** B5-0227's Verification bullet quoted the failing token from
`test-effect-schema` verbatim in order to describe the defect, which made the
quotation itself part of the unresolved set. Reworded to state the defect
("the cited agenda ID names division V, while the index files agenda cards
under `RB:IV/agenda-cards`") without reproducing the token. Nothing about the
B5-0217 blocker changed.

Each of the five amended entries now carries a dated correction line naming the
old slugs, the outcome, and the fact that no ID was renumbered or reused.

## Two things the repair taught, both measured

**1. A correction line can re-trip the checker it is correcting.** The first
draft of each correction line quoted the invalid token in full, so
`check-citations.ps1` flagged the correction as 11 fresh violations (exit 1).
The repair is now written with the slugs named (`targeting-conflicts`,
`conflict-participation`, …) and the division they were cited under, never as
the `RB:` form. Worth remembering for anyone fixing a citation-bearing file:
describe the bad ID, do not restate it.

**2. The ratchet probe depended on the defect still being present.**
`test-citation-ratchet.ps1` proved it could fire by feeding the *live* citation
report into a zero-count baseline and requiring a breach. Reaching 0 broke the
proof and inverted it:

    PASS  unresolved count 0 does not exceed the baseline of 18
    FAIL  self-test: a zero-count baseline is reported as breached - the
          comparison produced no breach for a tree with unresolved citations
    RESULT: FAIL (5 checks, 1 failure(s))     <- red, exit 1

The fix makes the self-test build its own synthetic report (one citation
unknown to the baseline, count 1) instead of depending on the tree, so the
comparison is exercised whether or not failures remain. The count comparison
and the per-pair "not already in the baseline" comparison are untouched, so the
ratchet still refuses any new violation. Green after the fix: `RESULT: PASS
(5 checks, 0 failure(s))`, exit 0.

**Scope note, disclosed rather than absorbed.** That hunk edits
`.agent/tools/test-citation-ratchet.ps1`, which is `tooling` scope; B5-0234 is
seeded `docs` and its Files cell names only `docs/DECISIONS.md` and
`.agent/CITATION_BASELINE.txt`. It was applied during this row because the
row's own acceptance requires the probe to pass, and no `tooling` claim was
live at the time, so no other writer was displaced. It is attributed to seeded
row B5-0237 (`tooling`), flipped `SUPERSEDED` with the attribution recorded in
that row's report: the change interprets no
rulebook text, and `.agent/tools/new-decisions-entry.ps1` refuses a body with
no resolving rule-ID, so the alternatives were to record it here or to
manufacture a citation — and manufacturing one is what this row exists to stop.

## Ratchet lowered by exactly the number fixed

`.agent/CITATION_BASELINE.txt` went from `count|18` plus 18 `file|ref` lines to
`count|0` with no listed pairs. The list only shrank: no line was added, and
the reasons are recorded in the file's header.

## Verification (this row's own checks, then the full gate at close-out)

* `check-citations.ps1`: **112 refs scanned, 0 unresolved** (was 18), exit 0.
* `test-citation-ratchet.ps1`: red (above) then **PASS, 5 checks, 0 failures**,
  exit 0, with `unresolved count 0 does not exceed the baseline of 0`.
* `test-encoding-guard.ps1`: **PASS, 4 checks** — the six `edit`-tool writes to
  `docs/DECISIONS.md` left it valid UTF-8 with no NUL bytes.
* No entry anywhere in the tree cites an ID absent from `docs/RULE_INDEX.md`.
* Full-tree `RUN_TESTS=1 sh compile.sh` re-measured after all three rows of
  this pass landed; see the B5-0236 report for that number.

## Not done here

* The mixed-encoding display defect noted in earlier reports (some 2026-11-06
  lines still render as mojibake while `test-encoding-guard.ps1` passes) is
  untouched; this row neither caused nor repaired it.
* B5-0217's own `printingScope` / agenda defects remain red in its data lane;
  this row only stopped the DECISIONS entry about them from adding an
  unresolvable citation of its own.

**Amended 2026-11-06 (B5-0245):** `assessor_llm` above was `none`; it now names
the filed GLM pass-3 audit (family GLM, `.agent/REPORTS/2026-11-06-opencode-glm-5-3-flash-01-assessment-B5-0231-0237-B5-0238.md`),
which covers this pass too, and the `unassessed_revision` note gained a dated
correction. No finding, artifact or measurement changed.
