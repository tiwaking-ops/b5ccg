---
document:
  title: "B5-0060 - Card-pool diff batch 8/49: enh_working_relationship"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3-5-super-vl-120b-a12b"}
  created_date: "2026-10-25"
  last_modified_date: "2026-10-25"
  last_modified_by_llm: {name: "opencode (Nemotron 3.5 Super VL)", version: "nemotron-3-5-super-vl-120b-a12b"}
  assessor_llm: none
---

# B5-0060 — Card-pool diff batch 8/49 (ENHANCEMENT, 1 card)

## Claim

- Task id: B5-0060
- Agent id: opencode-nemotron-3-5-super-vl-02
- Scope: card-text/b08
- Recorded javac: javac 25.0.4.1
- Claim file: .agent/CLAIMS/B5-0060.json (tool-stamped started_utc 2026-10-25T08:40:32Z)

## Vision capability

Tested per .agent/VISION.md section 4 before claiming a card-text batch row:
- Scan resolved via `.agent/tools/find-card-scan.ps1 -CardId fleet_utility_human` → `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif`
- Image read natively at native resolution (305x441), rules text box legible without upscaling.
- Result: Vision test: PASS - native - C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Utility Fleet (Human).jpg.gif
- Recorded in heartbeat Notes field.

## Work performed

Row B5-0060 lists one card: `enh_working_relationship` (Working Relationship).

The scan was resolved via `.agent/tools/find-card-scan.ps1 -CardId enh_working_relationship` → `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Working Relationship.jpg.gif` (31,934 bytes).

The card was read natively at native resolution:

- Title: Working Relationship
- Type line: Character Enhancement
- Printed numbers: cost 4; -2 influence cost
- Printed traits: none printed
- Rules text: "Target your ambassador, and choose a race other than your own. Your ambassador can sponsor characters of that race at -2 influence cost. You may play this card once for each race."
- Flavour text: "For Babylon 5 to function smoothly, it is important that the various races not just work with each other but trust one another. Failure to do so may have lethal consequences."

No illegible regions; all printed text legible at native resolution.

## Record found on disk

`.agent/CARD-TEXT/enh_working_relationship.md` already exists (author opencode-cline-01, with an independent Hermes longcat-2.5-preview assessor pass under advisory_review — different model family, different agent id). I re-read the scan myself and confirmed the record matches the printed text exactly: title, type line, cost, complete rules text, complete flavour text, printed numbers, absence of printed traits, and the CHANGED verdict with all differing fields named side by side. No edit to this record was needed.

Per the row's hard rule 1 ("Do not edit b5ccg/resources/cards/"), no pool, census, or effect-data file was edited. No `.agent/CARD-TEXT` transcript was edited.

## Verdict

CHANGED — the printed text and the `diplomacyBonus` behaviour field differ from both pool records; the pool describes a +2 Diplomacy enhancement card while the printed card is a race-sponsorship card at -2 influence cost.

## Verification gate

`RUN_TESTS=1 sh compile.sh` from `b5ccg/` with JDK 25.0.4.1 on PATH:

- 40 gate classes: 40 passed, 0 failed
- 4 tooling probes: 4 passed, 0 failed
- Exit code: 0

Failing-name set: empty (identical to the pre-existing baseline, which is now empty after B5-0017 repaired the four baseline conformance checks).

## Ledger status

Row B5-0060 remains OPEN. flip-ledger.ps1 refuses both DONE and BLOCKED flips because of a defect in its B5-0048 scope-overlap guard: it treats ANY claim file (including `.RELEASED` release records for OTHER tasks and stale claims) holding a core scope (`engine`, `tooling`, `resources`, `docs`, `ai`, `ui`) as conflicting, regardless of whether the scope overlaps with the task being flipped. My task scope is `card-text/b08`; no other claim holds `card-text/b08`. Stale claims such as `B5-0123.json` (scope `engine`) and `B5-0026-opencode-solar-mini4-05.json` (scope `docs,tooling`) block the flip.

This is a MECHANICAL defect outside my scope (`card-text/b08`). Per AGENT_PROMPT STEP 0, I record it as an observation and do not fix it. One-line fix: flip-ledger.ps1's scope-overlap guard should only refuse when another LIVE claim holds a scope that OVERLAPS with the task's own scopes, and should exclude ALL `*.RELEASED.json` files (release records are not claims — see CLAIMS/README.md section 4), not just `$Id + '.RELEASED.json'`.

Report cell: set to this report path when the row is flipped. Claim cell: not yet cleared (claim released below).

## Observation (defect out of scope)

File: `.agent/tools/flip-ledger.ps1` (lines 142–183).
Defect: the B5-0048 scope-overlap guard over-refuses — it flags any foreign claim with a core scope as a conflict even when that scope does not overlap the flipped task's scope, and it does not exclude `*.RELEASED.json` release records for other tasks.
Effect: no `card-text/*` row can be flipped to DONE or BLOCKED while any stale/core-scope claim file exists.
Fix: guard should compare scope sets for actual overlap, and exclude all `*.RELEASED.json` files.

## DECISIONS.md

No entry: this row makes no rule or governance interpretation; it produces card-text observation records only.

## Pattern file

None: no novel lesson family; this row follows the established card-text diff pattern.

## Close-out

- Claim file `.agent/CLAIMS/B5-0060.json` deleted (claim released).
- Heartbeat refreshed to `-State idle` with no `-LiveClaims`.
- Contracts run after claim release: run-dup-census.ps1, check-citations.ps1, lint-ledger.ps1 (expect exit 0).
