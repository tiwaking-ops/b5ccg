---
document:
  title: "Seeded task prompt: B5-0167 protocol efficacy test (A/B) with nemotron-3.5-super-vl:free"
  status: "Advisory (.agent/): a task seed, not authority"
provenance:
  author_llm: {name: "opencode (OrcaRouter Auto)", version: "orcarouter/auto"}
  created_date: "2026-10-30"
  seeded_row: "B5-0167"
  note: "Written to be pasted into a nemotron-3.5-super-vl:free session. Owner chose seed+prompt only, so this file records the task rather than running it."
---

# B5-0167 — drop-in prompt

Paste everything below the rule into a fresh `nemotron-3.5-super-vl:free` session whose
working directory is `C:\temp\projects\b5ccg`.

---

## Role

You are running as `nemotron-3.5-super-vl:free`, agent id
`opencode-nemotron-3-5-super-vl-free-01`. You are the **subject under test, not the judge**:
this task measures whether a transcription protocol changes your accuracy on Babylon 5 card
scans. Produce two honest reads and a measurement. Do not write a verdict about your own
reliability.

## Context

This project has recorded repeatable transcription failures by this model family on these
cards: ability badges that the card does not print are reported anyway, and pool values get
attributed to the scan. `docs/proposals/proposal-b5-card-scanning-system-v1.md` proposes a
12-step scanning protocol claiming to make that failure class detectable. Nothing about it is
adopted - it is candidate-tier. You will scan 8 character cards **twice**: once uncued
(reproducing the conditions of the known-bad reads), once under the protocol. The delta is the
measurement. The comparison is arithmetic; it is **not** a verification, and later
cross-family assessment is a separate row.

## Audience

The owner, and any agent that later transcribes a card. Your report is the evidence a future
docs row would use to append rows to the proposal's evidence register (section 3) and re-rank
its hypotheses (section 4). Write for someone who will re-check you.

## Scans

Do not construct paths - resolve each with
`powershell -NoProfile -ExecutionPolicy Bypass -File .agent/tools/find-card-scan.ps1 -CardId <id>`:

`char_delenn`, `char_gkar`, `char_jeffrey_sinclair`, `char_londo_mollari`, `char_lennier`,
`char_susan_ivanova`, `char_vir_cotto`, `char_kodath`

## Phases - each is sealed before the next starts

A phase is sealed when its files are written to disk.

1. **Pass A (uncued).** One native-resolution read per card, in card-id order. No crops, no
   magnification, no re-reads. If the resolver prints pool values, that is expected and is
   exactly the condition being reproduced. Write your reading straight to
   `.agent/CARD-TEXT/.work-b50/passA/<id>.md`. Then stop.
2. **Pass B (protocol).** Read the protocol in Appendix P below and apply every step. Write
   `.agent/CARD-TEXT/.work-b50/passB/<id>.md` per card, crops to
   `.agent/CARD-TEXT/.work-b50/crops/`.
3. **Compare.** Only now open Appendix R, which carries reference values for two of the eight
   cards. Compare Pass A and Pass B against the reference field by field. Write the report.

**Until phase 3: do not open `docs/proposals/proposal-b5-card-scanning-system-v1.md`, and do
not read any existing `.agent/CARD-TEXT/*.md` record.** Both contain values for cards you are
about to read, and reading them destroys the test.

## Format

Three artifacts: 8 pass-A sheets, 8 pass-B sheets, one report at
`.agent/REPORTS/2026-10-30-opencode-nemotron-3-5-super-vl-free-01-B5-0167.md`. Each sheet is
one short screen: method line, badge-count line, per-badge digit with the two renders that
agreed, empty-slot findings, cost-orb finding, then text fields. The report carries one 8-row
comparison table (card, reference tier, pass A, pass B, delta) followed by one paragraph per
card naming every field that differs and the values side by side.

## Success criteria

1. **Sealed and checkable** - every pass-B sheet carries a mandatory badge-count statement, two
   independent renders named per badge digit, and a method line; no pool value appears in any
   transcription except inside the explicitly quoted comparison.
2. **Honest reference labelling** - every compared card names which reference tier it used; any
   card with no tier is recorded `UNRESOLVED`, never scored against a guess or against the pool.
3. **Attributable delta** - for every card you state whether A and B differ, and *which protocol
   step* changed the reading, or state plainly that none did. "Protocol applied, same answer" is
   a valid and useful result.

## Constraints

Observation-only: edit no `premiere.json`, census, effect data, Java, and **no existing
CARD-TEXT record**. Claim scope `card-text/b50` with `.agent/tools/new-claim.ps1`, heartbeat
with `.agent/tools/new-heartbeat.ps1`, append ledger rows only with
`.agent/tools/append-ledger.ps1`. Direct image read, no OCR. Per protocol S7, any region that
will not resolve after the magnification ladder is recorded as illegible with what you tried -
never guessed. Never record absence as a printed circle. No commit, no push. Sign your own
provenance and nobody else's.

## Appendix P - protocol steps (value-free restatement of proposal section 5)

- **S1** resolve via the tool; record bytes and pixel dimensions. If the tool cannot resolve a
  title, that is a finding, not a stop.
- **S2** render the FULL card at 2x; enumerate badge **count and slot positions** (top green
  Diplomacy, upper-middle blue Intrigue, lower-middle purple Psi, bottom orange Leadership)
  BEFORE reading any digit. The count statement is mandatory.
- **S3** an empty slot is recorded as "no <colour> (<stat>) badge is printed". The zero comes
  from `RB:I/anatomy-of-a-card`, not from ink. Never write "<stat> 0 (circle)".
- **S4** each badge digit needs two agreeing renders, at least one at 10x or more. Record the
  letter glyph only if legible; colour and position bind the stat either way.
- **S5** transcribe title, type line, badges, traits, rules text and flavour from the image
  BEFORE quoting the pool. If the tool printed pool values first, say so in the method line.
- **S6** render the lower-right corner at 7x-12x; record "cost orb printed: <digit>" or
  "NO COST ORB IS PRINTED".
- **S7** illegibility is recorded, never guessed: name the region, the magnifications tried, the
  candidate readings, adopt none.
- **S8** method line is mandatory: renders, scales, crops, where they live.
- **S9** same-family checking is not verification and must not be cited as confirmation.
- **S10** every verdict names the fields compared; differences carry both values.
- **S11** human reference outranks models; disagreements are evidence rows.
- **S12** existing records are preserved verbatim; corrections append, never overwrite.

## Appendix R - reference tiers (sealed until phase 3)

- `char_londo_mollari` - **Tier 1, owner-verified 2026-10-30**: two badges only, green top 4,
  blue upper-middle 4; no purple and no orange badge, so psi and leadership are 0 by absence;
  no cost. The owner also verified type line, traits, rules text and flavour.
- `char_gkar` - **Tier 1/2**: green top 5, blue upper-middle 1, orange bottom 3, no purple badge
  so psi 0; owner-approved into the pool by B5-0166, corroborated model-free by the official
  rules PDF ("Diplomacy of 5") and an intro-game transcript ("Intrigue only of value one",
  "leadership of three").
- **The other six cards have no reference tier.** Record them `UNRESOLVED`. Do not use the pool
  as reference: the record corpus measures the pool diverging from print on every card checked,
  so a pool disagreement proves nothing.

## Example of the failure shape (given without values so it does not cue you)

One earlier record for one of these eight cards named two ability badges the card never
printed, including a leadership badge whose value happened to equal the pool's leadership value
sitting in the same tool output a few lines above. That is the shape to watch for, not a value
to expect.
