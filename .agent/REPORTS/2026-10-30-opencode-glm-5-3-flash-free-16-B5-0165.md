---
document:
  title: "B5-0165 report - G'Kar scan verification (card-text/b35)"
  status: "Observation (.agent/REPORTS/): no authority"
  task: "B5-0165"
  scope: "card-text/b35"
  batch: "card-text/b35"
author_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "glm-5-3-flash-free"}
created_date: "2026-10-30"
assessor_llm: []
family: "GLM"
protocol: "docs/proposals/proposal-b5-card-scanning-system-v1.md (S1-S12)"
---

# B5-0165 - G'Kar scan verification

## Task

Seed claim (by this agent, ledger line 195): verify
`.agent/CARD-TEXT/char_gkar.md` (batch `card-text/b35`, authored by
`freebuff-buffy-01`, 2026-10-26) against the scan
`C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\G Kar.jpg.gif`
(305x439), applying the structured scanning protocol proposed in
`docs/proposals/proposal-b5-card-scanning-system-v1.md`. Observation only:
no pool record was edited and no `b5ccg/resources/` file was touched.

## Method

Protocol steps as in the proposal: full-card 2x render, badge-count-first
(S2), empty-slot absence statement (S3), per-badge digit double-render at
10x-24x bicubic and nearest-neighbour (S4), pool-blind first pass with pool
quote after transcription (S5), lower-right corner at 8x for the cost orb
(S6), rules/flavour box at 3.2x verbatim (S8). Crops are machine-local in
`C:\Users\Tiwa Pene\AppData\Local\Temp\opencode\gkar\` and were kept as small
JPEGs to stay under the image-display size guard.

## Findings

1. Badge count: this card prints exactly 3 ability badges (green top,
   blue upper-middle, orange bottom). No purple (Psi) badge is printed; Psi 0
   follows from the rulebook absence rule (RB:I/anatomy-of-a-card item 4),
   matching the original record.
2. Digits: green 5 (Diplomacy), blue 1 (Intrigue), orange 3 (Leadership). The
   original record left the orange digit UNRESOLVED among 2/3/8; three
   independent renders in this pass agree on 3, satisfying the S4 threshold
   (two or more agreeing renders). Adopted 3.
3. Cost: NO COST ORB IS PRINTED (8x corner recheck). Confirms the original
   record's positive finding.
4. Rules and flavour text: the 3.2x box render confirms the original
   transcription verbatim - "Starting Narn Ambassador. / Member of the
   Kha'Ri. / G'Kar gains +2 Intrigue while he is the target of an Intrigue
   conflict." plus the five-line flavour block. No corrections to text.
5. Pool disagreement (new finding): the pool structured stats
   {"diplomacy":4,"intrigue":5,"psi":0,"leadership":3} contradict the print on
   Diplomacy (print 5) and Intrigue (print 1). The print/pool 5/5 pairing
   fits the H2 slot-binding transposition signature from the scanning
   proposal; the pool's printed-4 is unexplained by this scan.
6. Model-free corroboration (the load-bearing independence check, since my
   GLM family vs the unestablished `freebuff-buffy-01` family does not
   satisfy the AGENTS.md section 1 independence rule):
   - The official rules compendium (b5quest.pbworks.com/f/rulings.pdf) and
     the Psi Corps rules PDF (obj.vassalengine.org/images/6/60/B5r13.pdf)
     render G'Kar at "Diplomacy of 5" in a worked example.
   - An introductory game transcript renders G'Kar "Intrigue only of value
     one" and "leadership of three".
   Both agree with the pixel reads on all three nonzero printed stats.

## Verdict

Confirmed with two corrections (recorded as an additive verification section
in `.agent/CARD-TEXT/char_gkar.md`; original authorship preserved verbatim,
additive `assessor_llm` provenance entry appended):

1. Third badge digit resolves to 3: printed badges are [5, 1, 3].
2. Pool diplomacy/intrigue are wrong against print; corrected proposal now
   carries diplomacy 5, intrigue 1, psi 0 (by absence), leadership 3. The
   original proposed record's "stats keep the pool values" is superseded on
   exactly that point.

## Same-family / independence caveat

By AGENTS.md section 1, independence is by model family and an assessor from
the author's family is no assessor. The author's family is unestablished, so
this pass cannot be recorded as independent on its own. The verification
section therefore leans on the two model-free corroborations above rather
than on this agent's agreement with the prior read. Scan-method limitations
(text-flavoured oligo evidence, small JPEG crops) are recorded per proposal
S11-style honesty: both the 10x/20x/24x renders and the external texts agree,
so the digits are adopted with a documented basis rather than guessed.

## Reconciliation with 2026-10-29/26 records

- B5-0163 (Londo): unrelated card; its pool-transposition signature (printed
  4s against a claimed leadership 4) is the same error class later observed
  here as slot-binding transposition. Evidence column in the scanning
  proposal gains G'Kar as row 2.
- The original record's honest UNRESOLVED treatment of the third digit is the
  correct behaviour under the proposal's rules (S4/adopt-not-guess); this
  pass resolves it with the extra renders, no criticism of the original.

## Escalations

- The pool `premiere.json` fields for char_gkar contradict the printed card
  (diplomacy/intrigue). Any update is a gated `resources` rewrite row, not
  this observation task. Owner attention recommended, together with the
  2026-10-29 ungated mass-update escalation already recorded in the B5-0164
  report.
