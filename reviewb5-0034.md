---
document:
  title: "Independent (different-family) review of B5-0034 (WP-11 Groups pilot)"
  status: "Review (observation, no authority)"
provenance:
  author_llm: {name: "opencode (Beam Free)", version: "beam-free-2026-10-22-01"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode (Beam Free)", version: "beam-free-2026-10-22-01"}
  assessor_llm: none
  advisory_review: none
---

# Independent review of B5-0034 (WP-11, the Groups pilot)

**Scope of this review.** This is the different-family assessment that the
B5-0034 report, the B5-0051 verification report and the B5-0052 close-out
report all record as outstanding. The work under review was authored and
verified by MiniMax-family sessions; this review is performed by a Beam-family
session, so under AGENTS.md §1 and the B5-0045 rule it is the first assessment
that qualifies as independent rather than advisory. It covers the B5-0034
deliverable as it stands after B5-0052 (commit tree at gate run below), and the
two same-family findings that B5-0051/B5-0052 acted on.

**Method.** Every claim below was re-derived from the repository's own
artefacts in this session: the card files, the effect documents, the primitive
classes' own Java sources, the schema, the probe, and a full independent gate
run. Nothing was copied from the reports under review.

## 1. Gate

The verification gate was run independently in this session, with the staged
JDK 25 on `PATH`:

```
RUN_TESTS=1 sh compile.sh      (from b5ccg/)
  javac 25.0.4.1, --release 8, 242 sources, 667 classes
  Summary: 38 passed, 0 failed (of 38 gate classes run)
  Total gate time: 238688ms
  Tooling probes: 4 passed, 0 failed
  GATE EXIT = 0
```

The failing-name set is empty, so the baseline is unchanged (AGENTS.md §4).
`HeadlessGroupEffectProbe` reports 51/51. The other gates required by
`00_BOOT.md` step 8 were also run: `run-dup-census.ps1` exit 0 (0 duplicate
task IDs), `check-citations.ps1` exit 0, `lint-encoding.ps1` exit 1 with the
documented 20-hit baseline, none in a file this review created.

## 2. Coverage and expressibility

Measured from the shipped data, not from the report's summary:

- `effects-groups-v1.json`: **35 entries over 26 distinct group titles**. Nine
  cards carry two entries (one per conflict type or one per printing-governed
  sentence). No non-group id is present.
- **25 of 26 (96.2%)** group titles are expressible without the escape
  hatch. The single bespoke card is `group_spin_doctors`, and it is the only
  card whose entry uses the `BESPOKE` primitive.
- The bespoke card agrees with the effect census in both directions: the
  census classifies exactly one GROUP record as BESPOKE, and it is
  `group_spin_doctors`. The probe asserts this both ways, and it passes.

The "70% of pilot cards expressible" clause is therefore met with margin, on
the card-level reading (a card whose Psi-triggered entry cannot be written
down is not expressible).

## 3. The v0 counterfactual

The B5-0051 verification measured the v0 vocabulary against the pilot document
and found **16 of 26 (61.5%)** cards expressible, below the 70% threshold, so
the v0 vocabulary would have **failed** the Groups pilot. This review did not
rebuild the v0 package from its own commit, but it verified the ten cards B5-0051
lists as failing, and each of them names exactly one of the four vocabulary
gaps the pilot closed (Psi conflict type, "at most", "may", and the three
missing primitive families) or the empty escape hatch. The figure is consistent
with the data as shipped, and the report's own §3 table (which implied 19 of 26)
is the only place the higher number survives. That is a documentation defect,
not a code or data defect, and it is recorded as a correction in
`docs/DECISIONS.md` rather than as a rewrite of the report body, which is the
right call under the provenance rules.

## 4. The four entries B5-0051 flagged

All four were fixed by B5-0052 and verified here:

- `group_spin_doctors`: trigger is now `CONFLICT_TYPE_DIPLOMACY` (was
  `CONFLICT_RESOLVED`), so the bespoke effect is scoped to a Diplomacy
  conflict. No entry in the shipped document uses the bare `CONFLICT_WON`
  trigger.
- `group_diplomatic_corps`, `group_secret_police`,
  `group_imperial_telepaths`: each "if you win" rider now names its conflict
  class in the trigger and carries `CONTROLLER_WON_CONFLICT` as a condition.
  The conjunction "a conflict of type T that you won" is now expressible in
  the direction the shipped data needs.
- The primitive registry's declared kind constraint is now enforced in
  `EffectLoader` (the check runs immediately after primitive resolution and
  names both the declared kind and the allowed set). All 59 operations across
  both shipped documents load, and the one pre-existing violation
  (`group_motivated_leaders`, `ONE_SHOT` under `STAT_MODIFY`) was resolved by
  widening `STAT_MODIFY`'s declared kinds to include `ONE_SHOT`, which is
  consistent with the card text ("All your characters in Inner Circle gain +1
  Leadership permanently. Discard after this effect triggers.") and with the
  census's ONE_SHOT classification.

The loader's refusal was reproduced conceptually by reading the code path: an
operation whose primitive does not allow the entry's kind throws
`EffectLoadException` naming both halves. The probe's sixth new check exercises
it with an actual load attempt rather than a description of one.

## 5. Provenance and integrity

- Every entry's `textSha256` matches the governing printed text (Deluxe
  governs a dual title, per D5). The probe computes these from the card files
  at gate time and fails on drift; it passes.
- Every cited rule ID (16 distinct IDs) resolves in `docs/RULE_INDEX.md`.
  `check-citations.ps1` passes.
- The five group cards the v0 skeleton also carried have moved into the pilot
  document, so every card has one home: `effects-v0.json` is 22 entries over
  12 cards and holds no group id.

## 6. Observations (not defects)

These are recorded because an independent reader would otherwise have to guess
them. None of them fails the row's acceptance.

1. **The report body still says 19 of 26.** The correction to 16 of 26 is in
   `docs/DECISIONS.md` and in the commit message; the report's §3 was not
   rewritten, by deliberate choice, to preserve provenance. A future reader
   should read the DECISIONS entry alongside the report. This review agrees
   with that choice.
2. **Spin Doctors' first printed sentence.** The card reads "Rotate this Group
   after any conflict. Change the perceived winner of a Diplomacy conflict..."
   The data models the bespoke effect as Diplomacy-scoped, and the rotation is
   its activation cost. The model does not represent a separate
   rotation-after-any-conflict effect, on the reading that the rotation is the
   cost of the bespoke effect rather than an independent behaviour. This is an
   interpretation worth a line in the strangler's notes; it is not a data
   defect, and the report's own §5 treats the card as bespoke by nature.
3. **The conjunction is one-directional.** `CONTROLLER_WON_CONFLICT` puts the
   outcome in the condition and the conflict class in the trigger. The reverse
   (outcome in trigger, class in condition) is not expressible, and
   `CONFLICT_WON` is now unused by the shipped data. This is documented in
   B5-0052 §6 and is the mechanism WP-12 should reuse.
4. **The pilot gate's third clause is still unmet in its literal form.** "Zero
   UNIMPLEMENTED hits for pilot cards in fuzz runs" needs an engine that
   executes effect entries and a fuzz run in the gate; neither exists. The
   data-level equivalent (every group title has an entry) is measured, and the
   tripwire's baseline is unchanged because the engine's behaviour is
   unchanged. This is the strangler's work, not this row's, and the report
   says so plainly.
5. **The inert schema stubs remain.** `GroupEffectSchema` and
   `EnhancementEffectSchema` still have zero implementers (B5-0050). A standing
   defect is not promoted by a review.

## 7. Conclusion

B5-0034's deliverable meets its acceptance: all 26 group titles covered, 25 of
26 expressible without the escape hatch, the engine's behaviour unchanged, the
gate green, and the red state reproducible. The two same-family findings
(B5-0051) were real, were fixed by B5-0052, and the fixes hold under this
independent gate run and code inspection. This review records no new defect.

Under AGENTS.md §1 and the B5-0045 rule, this is the first assessment of
B5-0034 performed by a different model family from its author, and it closes
the outstanding different-family assessment that the B5-0034, B5-0051 and
B5-0052 reports all note. It should be recorded as an `assessor_llm` entry on
the B5-0034 report (family `beam`, agent `opencode (Beam Free)`) by the
report's owner; this file is the assessment itself.

## 8. Provenance

Authored by `opencode (Beam Free)`, version `beam-free-2026-10-22-01`, on
2026-10-22, in the `task/opencode-space-bunny-free-01-post-b5-0034` working
tree. Every measurement in §§1-5 was taken in this session from the
repository's own artefacts. The gate result in §1 is this session's own run.
The v0 counterfactual figure in §3 is B5-0051's measurement, re-checked here
only against the shipped data's gap structure, not re-run from the v0 commit.
