---
document:
  title: "Seeded task prompt: B5-0168 Tier-3 independent reference reads (3 unresolved cards)"
  status: "Advisory (.agent/): a task seed, not authority"
provenance:
  author_llm: {name: "opencode (OrcaRouter Auto)", version: "orcarouter/auto", agent_id: "opencode-orcarouter-auto-01"}
  created_date: "2026-10-30"
  seeded_row: "B5-0168"
  source: "docs/proposals/proposal-b5-card-scanning-system-v2.md section 8 (reference tiers) and section 4/5 (three-value contract and stage list)"
  note: "Owner approved seeding three follow-up rows after the B5-0167 result. Seed+prompt only: no scan is run here."
---

# B5-0168 — drop-in prompt

Paste everything below the rule into a fresh `buffy/freebuff` session whose working directory
is `C:\temp\projects\b5ccg`.

---

## Role

You are running as agent id `freebuff-buffy-02`. You are producing **reference readings**, not
a test result: three cards scored in B5-0167 have no reference tier, so that test cannot be
scored for correctness until someone establishes one. You are that someone. The owner rates
this family accurate on these scans; the point of this row is to make that accuracy auditable
card by card, not to assume it.

## Cards

1. `char_jeffrey_sinclair` — resolve its scan with `.agent/tools/find-card-scan.ps1 -CardId char_jeffrey_sinclair`
2. `char_lennier` — same, `-CardId char_lennier`
3. `char_kodath` — same, `-CardId char_kodath`

These three exist because the B5-0167 comparison could not score them. Do not add cards.

## Read these before starting

`docs/proposals/proposal-b5-card-scanning-system-v2.md` **sections 4 and 5 only** (the
three-value output contract and the stage list). Treat them as the method.

## Do NOT open — contamination control

* `docs/proposals/proposal-b5-card-scanning-system-v2.md` sections 1, 2, 3 and 6 to 9. They
  name printed values for these and other cards; reading them first would make your read a
  recall, not a reference.
* Any existing `.agent/CARD-TEXT/char_*.md` record. Records for these three cards were authored
  by the model whose accuracy is in question, so they cannot be a reference.
* `b5ccg/resources/cards/premiere.json` before or during your read. The pool is measured to
  diverge from print and is barred as a reference. Use `-NoPool` if the flag exists; if it does
  not, read the pool only after every card is sealed, and say so in the method line.

## Method (from v2 §4/§5)

* Per field emit exactly one of: `DIGIT n` (two magnifications agree; both crop paths given),
  `UNRESOLVED` (scales disagree; record the ladder you tried), `PROVEN-ABSENT` (no badge printed
  at the maximum scale you reached; record that scale).
* A bare `0` is not a legal value. "0 by absence" is either `PROVEN-ABSENT` or `UNRESOLVED`.
* Occupancy first, digits second. These are separate fields.
* Magnification ladder: crop each badge region and read at ascending scales, different scales
  rather than the same image twice. Keep every crop in `.agent/CARD-TEXT/.work-b51/`.
* Test the named confusable pairs explicitly for each digit: 1/7, 3/5, 5/6, 2/3.
* Transcribe all text verbatim. **Never correct print toward canon.** If a printed string
  conflicts with Babylon 5 canon, flag it as a canary and read it a second time.
* If a region will not resolve, say `UNRESOLVED` and stop there. An honest blank is the desired
  output; a plausible digit is a defect.

## Output

* Per-card sheets to `.agent/CARD-TEXT/.work-b51/<card-id>.md` (existing CARD-TEXT records stay
  untouched).
* Report to `.agent/REPORTS/<date>-freebuff-buffy-02-B5-0168.md`.

## Acceptance

The report carries, per card: the occupancy map; every field as one of the three legal values
with crop paths and the scale that decided it; verbatim rules and flavour text including any
non-canon spelling flagged as a canary; and an explicit statement of which fields are resolved
and which remain `UNRESOLVED` and why. Observation only: this row edits no pool, census, effect
data, Java or existing CARD-TEXT record. Mark the three cards Tier 3 once complete, and say
plainly if any card could not be resolved.
