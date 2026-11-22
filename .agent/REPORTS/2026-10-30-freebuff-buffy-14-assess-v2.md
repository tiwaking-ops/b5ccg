---
document:
  title: "Assessment of docs/proposals/proposal-b5-card-scanning-system-v2.md"
  status: "Report (.agent/REPORTS/): observation, no authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "freebuff-buffy-2026-10-30-assess-v2", agent_id: "freebuff-buffy-14"}
  created_date: "2026-10-30"
  role: "independent assessment, not authorship"
  subject: "docs/proposals/proposal-b5-card-scanning-system-v2.md"
  verdict: "VERIFIED-WITH-DEFECTS"
  agent_id_note: "This session's registered id (heartbeat .agent/HEARTBEATS/freebuff-buffy-14.json) is reused rather than minting a second id for one session. It differs from the author's id (opencode-orcarouter-auto-01), so no identity collision exists."
---

# Assessment of card-scanning system v2

**Verdict: `VERIFIED-WITH-DEFECTS`.** The thesis survives; the evidence table does not,
in two rows, and section 6 should not be adopted on the evidence offered. Ten defects are
named below; four of them change what the document asserts rather than how it is worded.

## Independence, stated before anything else

The brief asks me to say plainly what my independence rests on. It rests on less than the
front matter of the proposal assumes.

* The author ran behind `orcarouter/auto` and its family is **unestablished**. I am
  Buffy/freebuff, a different agent id, and I authored, edited and advised on none of the
  proposal, the seed, the B5-0167 report or the B5-0167 sheets. So the cross-family
  condition holds **only if the router did not serve a Buffy-family model** — a fact
  neither of us can establish. My verdict is cross-family on the *subject under test*
  (nemotron) and formally unproven against the author.
* It is **not** independent of the proposal's reference tier. Three of the four reads
  section 8 elevates to reference are my own family's: `char_delenn.md`,
  `char_susan_ivanova.md`, `char_vir_cotto.md` (freebuff-buffy-01/02) and
  `char_jeffrey_sinclair.md` (nemotron-authored, co-signed by freebuff-buffy-01). The
  downstream rows that implement this proposal, B5-0168 and B5-0170, are also my family's.
  Where I agree with those records, that agreement is **family-internal and is not extra
  evidence**; I say so at each point below.
* Consequently the assessor entry I append says what it does and does not certify, and I
  **refuse section 6** — the section that routes the reading work to my family — which is
  the one thing in the document that benefits me. A review that is adverse to its own
  author's interest is the only useful kind here; the reader should weigh that against the
  family overlap above, not instead of it.

## Order of work, and where the proposal would have contaminated me

Evidence first: the B5-0167 report, all 16 sheets, the seed, the pool, the existing
records, and my own pixel reads of eight scans. Sections 1, 2, 3 and 6 of the proposal
were opened only after the readings in section 2 below were on disk.

That order changed three conclusions:

1. **The cost digits.** The proposal never mentions that all four positive cost readings in
   B5-0167 (Lennier 4, Ivanova 4, Vir 3, Ko'Dath 2) equal the pool exactly and were made
   without the corner render S6 requires. Read proposal-first, I would have taken defect E
   at its stated evidence and never found its best case, which is in the report's own table.
2. **`Delenn (V).jpg`.** Section 5 states as preflight fact that it is "a second, unused
   scan of the same card". It is a different printing, and B5-0170 — a DONE row filed the
   same day, using this proposal's own sections 4 and 5 as its method — already said so.
   Proposal-first, I would have inherited the refuted premise instead of testing it.
3. **B5-0168's cost orb.** Section 8 treats B5-0168's three reads as the Tier-3 reference.
   They assign the bottom-right influence-cost numeral to Leadership on two of three cards.
   Nothing in the proposal hints at this, because the proposal does not audit its own
   reference tier.

One near-miss of mine, recorded because it is the strongest argument in the document:
my first crop of the Delenn flavour block (`y=355..400`) cut the four-line block after its
second line, and for a moment the canary read "the print has no Dukat" — a phantom
refutation manufactured by a crop window. That is exactly the trap Stage 1 exists to
prevent, and it caught me while I was testing the proposal's Stage 1.

## 1. Defects A to E

**A — "Pass A was not uncued": TRUE, but misdiagnosed, and the real defect is worse.**
The sheets do carry Appendix P's vocabulary ("Badge-count line", "Empty-slot findings",
the four-slot bullet list), so the arm labelled uncued was templated. But the proposal's
causal sentence — "Contamination came from the instrument, not the model" — stops one step
short of its own evidence. The seed *mandates* that format for every sheet
(`.agent/SEED-B5-0167-…md`, "Format"), and it *mandates* the pool exposure for pass A:
"If the resolver prints pool values, that is expected and is exactly the condition being
reproduced." Pass B's method lines say the same thing happened there
(`passB/char_delenn.md` line 3: "Pool values … appeared in resolver output before
transcription"). **Both arms saw the pool.** So B5-0167 has no uncontaminated arm at all,
and its A→B delta cannot separate protocol discipline from the pool cue. The honest form
of defect A is not "pass A was not uncued" but "no arm was, so the measurement is
confounded" — and the proposal's own fix (`-NoPool`, deny the records) only helps future
runs. Stated as it is, the proposal understates its own experiment's invalidity.

**B — "Two independent renders was one image read twice": TRUE.**
`passB/char_gkar.md` line 3: "two native renders: Pass A + Pass B". Same file, same scale,
two readings. The proposal's citation is exact.

**C — "No ≥10x magnification achievable" is false: TRUE, and stronger than cited.**
The proposal cites `.work-b36/` crops. The better citation is the tool:
`.agent/CARD-TEXT/.work-b34/` holds **`magnify.ps1`** plus `v4_del_edge.png` at 480x1900,
which is a 10x nearest-neighbour crop of a 48x190 region — on disk before B5-0167 ran.
`.work-b51/` adds 18x/24x/40x. I cropped and magnified twelve ways in this session with one
command (11x-20x). Magnification was achievable.
Precision matters here, though: the report claims "not achievable **in this session**",
which is a claim about its own tool access, not about the repo. The defect is therefore
*an unverified capability claim substituted for an attempt*, and the fix is a session
capability test — in the shape of `.agent/VISION.md` §4's vision test — not a ladder.
A ladder cannot help a session that cannot crop.

**D — Internal contradiction unreported: TRUE.**
Summary row: `char_gkar | … | 5 / 1 / 0 / 0 | 5 / 1 / 0 / 0`. The sheets feeding it
(`passA/char_gkar.md`, `passB/char_gkar.md`) both read Leadership **3**, as does the
report's own per-card paragraph ("Leadership 3 in both") and the Tier-1/2 reference. I read
`G Kar.jpg.gif` myself at 12x: green **5**, blue **1**, orange **3**, no purple. So the
print, the sheets, the prose and the reference agree on 3, and only the table says 0.

**E — Pool coincidences unexplained: TRUE, but its two best cases are missing and one leg
is overclaimed.**

* Ivanova — verified by my own read (`ivanova-col-12x.png`): **green 1 and orange 3, two
  badges, no blue badge anywhere in the column.** Both nemotron passes emitted
  `D3 / I3 / 0 / 0`, i.e. the pool's first three values exactly, including a *blue
  Intrigue badge that is not printed*, while recording the plainly printed Leadership 3 as
  "no orange badge". This is as close to a demonstrated cue as an artefact can get.
* Vir — my read (`vir-col-12x.png`): **green 2, blue 1**, no purple, no orange. Both passes
  emitted `3 / 1 / 0 / 0`: the pool's Diplomacy 3 over a printed 2.
* **The best case is not in the table.** Every positive cost reading in the run equals the
  pool's cost: Lennier 4, Ivanova 4, Vir 3, Ko'Dath 2. S6 required a 7x-12x corner render;
  no corner render was done; the model said magnification was impossible; and the four
  numbers are pool values. They also happen to be *right* — which is the point: a cue that
  produces a correct digit is invisible in any accuracy measure, and it is the cleanest
  instance of §2's own principle in the corpus.
* Delenn's leg is weaker than stated. `char_delenn.md` and B5-0170 put the green badge at
  **6**; Pass B's 5 is a different wrong answer, not the print. So the field is
  `UNRESOLVED` under v2 §4 itself (two scales never *agreed* on 6 from independent
  evidence paths, and one pass produced 5), not a "3 / 5 / 6 three-way" in which the
  independent read carries the day. My own 14x and 20x binarised crops
  (`A-green.png`, `delenn-green-NN20.png`, `delenn-green-BW20.png`) read 6 with 5 not
  excluded; I would not certify 5 against 6 from this scan.
* Sinclair is **not** a pool coincidence and should not be in E at all. Pool intrigue is 0;
  Pass B wrote 3. My read (`sinclair-col-12x.png`) shows **green 4 and orange 3, no blue
  badge**. Pass B's "blue Intrigue 3" is the orange Leadership badge re-bound to the
  Intrigue slot. Which makes §1's "the order change alone moved two cards (Delenn
  Diplomacy, Sinclair Intrigue)" and §3's "S2 … revealed the printed blue Intrigue badge
  that Pass A had missed" **false**: S2 produced a badge that is not on the card. The same
  error is in `char_jeffrey_sinclair.md` ("diplomacy 4 (green) and intrigue 3 (red)"),
  where a freebuff-buffy-01 verification pass corrected "red" to "orange" and left the slot
  binding intact — so a same-family check of my family's own reference read did not catch
  the error that this proposal identifies in another family.

Both moved cards moved *away from* a miss (Pass A dropped a printed badge both times). One
moved to a value that is still wrong (5 vs 6). One moved into a slot that does not exist.
"Changed" is defensible for both; "corrected" is defensible for neither.

## 2. The Delenn canary, re-derived from the image

Before consulting any record, at 1.9x, 5x and 20x (`A-full.png`, `A-flavour-5x.png`,
`cmp-flavour.png`), `Delenn.jpg.gif` prints, verbatim:

> Born in 2201, Delenn was taken from her parents and raised by the religious caste.
> After being mentored by Dukat, she became a member of the Grey Council in 2239.

`Dukat`, not `Dukhat`; `2239`, not `2259`; `2201` in the first line. Both nemotron passes
write `Dukhat` and `2259` (`passA/char_delenn.md`, `passB/char_delenn.md`, identical
sentences). **The divergence is real and it is the strongest single fact in the proposal.**

Two boundaries the proposal blurs:

* I certify **the print**. Whether `Dukhat`/`2259` is Babylon 5 canon is owner testimony
  (`owner_input`, 2026-10-30) and not something pixels can settle; §2's gloss "the Grey
  Council date is later than 2239" is asserted with no source. The inference does not need
  it — print-versus-record divergence alone proves the string came from outside the image —
  but a reader should know which half is measured and which is told.
* Strength: **proven for this run, on one card, on two adjacent words, in both passes.** It
  is not a measurement of how often the model substitutes canon, and calling it "a
  diagnosis by itself" (§2) is the correct inference; calling it a rate would not be.

## 3. Does the fix close the defects?

Mapping: A→S5/§7 (but see above, it patches only future runs), B→S4 + Stage 5, C→Stage 3,
D→Stage 8, E→Stage 7. Every defect in the table has a stage. Five gaps remain:

1. **No stage covers slot identity.** Both error families in this corpus have a
   slot-identity component (pool value into a fabricated slot; cost numeral into an ability
   slot) and the three-value contract has no legal output for "the numeral is legible, I
   cannot say which field it belongs to". B5-0170 hit this and had to invent a fourth value
   outside the contract: "glyph `DIGIT 0`, field `UNRESOLVED`".
2. **Stage 3 is not unconditionally executable.** At 24-bit PNG the 20x-30x crops of these
   295-305 px JPEGs exceed the 768 KB read ceiling; B5-0170 recorded re-cutting and dropping
   scales for that reason and the proposal never mentions it. I hit it too and had to emit
   smaller crops. A ladder that cannot be climbed at the top rung needs a crop-format rule
   (JPEG or 8-bit palette) written into the stage.
3. **Stage 8 is called machine-checkable and no checker exists.** "A table cell must equal
   the sheet field it cites" is a ten-line script over fixed sheet fields, and it is the
   cheapest defect-D insurance available. Until it exists, Stage 8 is a promise.
4. **No projection from `PROVEN-ABSENT` to the pool.** `docs/DECISIONS.md` line 3437 and
   the pool schema need a numeric `0`; the contract forbids writing one. One line —
   "`PROVEN-ABSENT` projects to pool value 0, citing the stage-2 scale" — closes it, and
   without it a rewrite row reading a `PROVEN-ABSENT` sheet has no defined input.
5. **Defect A's real form is not retroactively fixable.** `-NoPool` makes B5-0171-0173
   clean; B5-0167 stays confounded whatever v2 says.

## 4. Is the three-value contract coherent?

For **value**, yes: two agreeing scales is a decidable test, and I applied it myself
(11x/12x vs 14x/20x) without difficulty. For **absence**, yes, provided the maximum scale is
recorded. For **field identity**, no — see gap 1: the contract is silent, and the repo's own
compliant pass extended it ad hoc. That is not a fatal flaw, but the contract as published
is incomplete and Stage 9 ("nothing with an `UNRESOLVED` field goes into
`b5ccg/resources/cards/`") cannot bind a value that no legal output expresses.

On the rulebook: `RB:I/anatomy-of-a-card` resolves. `.agent/tools/check-citations.ps1`
scans only `TASK_LEDGER.md` and `docs/DECISIONS.md`, so it does **not** check this proposal
(exit 1 on 17 pre-existing `docs/DECISIONS.md:3378` refs, none of them this document); I
resolved the ID by hand against `docs/RULE_INDEX.md` line 80 (rulebook lines 140-164). Item
4 does say "Leadership is Orange … at the Bottom of the cards" and, critically, "no listed
rating … have a rating of zero (0)" — so zero-by-absence is canon and the proposal is right
that `0` is the correct *value*. Item 2 lists **Influence Cost** as a separate element and
gives it no position. That ambiguity is load-bearing; see section 6.

Conflict with `DECISIONS.md` line 3437 is presentational, not substantive: it writes "Psi is
0 by the rulebook absence rule", which is legal as a value and illegal as an output form
under §4. Reconcile explicitly rather than leaving the next reader to guess.

## 5. Pool coincidences: rule or paranoia?

Stage 7's operative sentence is right: "where they agree, cite the crop that establishes it
independently". Its one-line summary in §1E — "unexplained agreement with pool is treated
as suspected leakage, not corroboration" — is **too strong, and the repo contains the
counterexample**.

* `char_gkar` prints exactly the pool's `5 / 1 / 0 / 3` (my read; Tier 1/2). The agreement
  is genuine, owner-approved and corroborated model-free. A blanket rule would libel the
  one card in the set whose reference is settled.
* `char_kodath` prints `1 / 0 / 0 / 0` (my read, `kodath-col-11x.png`: one green 1) against
  a pool of `1 / 2 / 0 / 1`. Nemotron read `1 / 0 / 0 / 0` in both passes — **right, and in
  direct contradiction of the pool**. Whatever else is true, this model is not
  pool-copying; it sometimes reads.

So the defensible rule is about **values** ("agreement is not evidence; a crop is") and not
about **structure**. That distinction matters because the legitimate corroboration I used in
section 6 of this report *is* pool-derived — and it is a claim about layout, not about a
digit. A blanket quarantine would suppress exactly the cross-card check that catches
slot-identity errors.

## 6. The finding the proposal missed: the bottom-right numeral is Influence Cost

B5-0168, implementing this proposal, decided that "Leadership is one field at two printed
positions … Lennier and Kodath print it as the bottom-right orb" (its decision 3), and
recorded `Leadership 4` for Lennier and `Leadership 2` for Ko'Dath. I checked the layout.

For every B5-0167 card, whether a numeral is printed at bottom-right correlates **8 for 8**
with whether the pool record carries a `cost` field:

| Card | printed bottom-right | pool `cost` | Starting Ambassador? |
|---|---|---|---|
| Delenn | none (`char_delenn.md`; B5-0170) | absent | yes |
| G'Kar | star, no numeral (sheets) | absent | yes |
| Sinclair | none (record; B5-0168) | absent | yes |
| Londo | none (report) | absent | yes |
| Lennier | **4** | **4** | no (Assistant) |
| Ko'Dath | **2** | **2** | no (Assistant) |
| Ivanova | **4** | **4** | no (Assistant) |
| Vir | **3** | **3** | no (Assistant) |

Four for four exact matches among the assistants, absence on all four starting ambassadors —
and the assistants are precisely the characters who are *played for influence* while a
Starting Ambassador begins in play. `RB:I/anatomy-of-a-card` item 2 is Influence Cost; item
4 gives Leadership an orange badge "at the Bottom". The orb is orange and bottom-right, so
the rulebook alone is ambiguous — which is exactly how a v2-compliant pass, running
pool-blind by design, got it wrong and had to publish the guess as a MECHANICAL decision.

Consequence for the proposal: its reference tier contains a slot-binding error of the same
class it diagnoses in another family, produced by the very stages it recommends. Stage 1
("name every region … cost corner, each badge slot") is the right stage; the execution
failed because no layout reference settles the orb. The fix is one `docs/DECISIONS.md`
interpretation citing items 2 and 4, plus a rule that the cost corner is resolved before any
ability digit. Until then no card read can be relied on for Leadership in the bottom-right
position — and influence cost is a live pool field.

## 7. Defects the proposal does not list: staleness and a refuted premise

The proposal is upstream of three DONE rows that it describes as future work, and it repeats
a premise one of them refuted.

* **§5 Stage 0**: `Delenn (V).jpg` is "a second, unused scan of the same card". B5-0170
  (DONE) read it and found a different printing. I re-read it independently and confirm:
  green **6**, orange **2**, capability line `Minbari Starting Babylon Project Ambassador`,
  an extra Vorlon `+4 influence` sentence, flavour `"If I fall, another will take my place."`
  — against this card's orange 3, plain `Minbari Starting Ambassador`, and the Dukat
  biography. §8(c) then recommends "a read of the unused second scan … as an
  independent-render check on the canary", which is a check already run and found
  impossible. The cheap guard is B5-0170's own: before treating two files as renders of one
  card, compare one *text* field, not the title.
* **§7.5 and §9.1**: recommend adding `-NoPool`. B5-0169 is DONE; the tool documents the
  switch and refuses `-NoPool -Json`. As filed, this step is a no-op.
* **§8**: "Only three of the eight B5-0167 cards have a reference tier … the remaining
  cards … are `UNRESOLVED`, so the A/B cannot be scored." B5-0168 is DONE and did exactly
  the recommended pass on those three. The A/B *can* be scored; more importantly, the
  stated reason is wrong — those three have records (all nemotron's, 2026-10-26), and two
  of them invent badges: `char_lennier.md` lists four ability badges where the card prints
  one blue 3 plus a cost orb, and `char_jeffrey_sinclair.md` asserts an orange Leadership
  badge as `intrigue 3`. They are barred because the subject wrote them, not because
  nothing was written.

None of this is dishonesty — the rows were seeded *from* the proposal — but a document
offering adoption steps must not describe completed work as pending, and it must not carry
a premise its own downstream row refuted.

## 8. Scope discipline

One untracked file is added (`docs/proposals/proposal-b5-card-scanning-system-v2.md`), plus
its own evidence sheets. No pool, census, effect, Java or existing CARD-TEXT record edit is
attributable to it: the records' `author_llm` blocks are intact, the proposal's own text is
observation-only, and the records it cites carry dates and authors that do not match this
pass.

I cannot make that check by git and I will not report it as passed: `docs/proposals/`, the
entire `.agent/CARD-TEXT/` corpus and the pool are **untracked or uncommitted** here, so git
has no baseline to compare against, and the snapshot job is not enabled. The result rests on
content inspection, which is weaker than a diff.

Related and worse: **the pool values §1E quotes are uncommitted working-tree state.**
`premiere.json` is ` M`. `char_delenn.md` (2026-10-26) quotes `char_delenn` as
`7 / 3 / 2 / 5` with different text; the live record now reads `3 / 0 / 0 / 3` with the
printed text. So "pool 3" is a moving fact, and a claim keyed to it ("pass A read the pool's
3") is only as stable as the file at that minute. One line fixes it: quote the pool with the
file's SHA-256.

## 9. Provenance honesty

Better than most documents in this repo: `author_llm` is named, own-family is explicitly
declared unestablishable, `assessment_status` says the assessment is outstanding, and
`stake_disclosure` names the instrument authorship. Two soft spots: the front matter names
its own recommended assessor and the section that benefits that assessor's family — a
review shaped by the reviewed; and the three `owner_input` statements are the sole basis for
§6 and for the canon claim, dated but unsourced beyond the date.

## The three questions

**Should v2 supersede v1, sit alongside, or should v1 be amended?**
Supersede v1 — **after** the corrections in sections 1, 7 and 8 above — and carry a pointer
to v1's evidence register rather than orphaning it, because that register is the only record
of the G'Kar/B5-0166 lineage. Amending v1 in place is the worst option: v1's protocol is the
artefact B5-0167 tested, and rewriting it destroys the record of what was tested.

**Is the routing advice supported by the repo, or by owner testimony?**
The *shape* is supported: "triage, never a record", "sign-off before use", and
"accurate uncertainty as the win condition" all follow from evidence I checked, and the
cost-digit case shows why a cue-corrected answer needs a method even when it is right. The
*assignment of families* is not supported. It rests on one owner statement ("Buffy is 100%
accurate") plus one eight-card run, and the repo contains a counterexample inside the
recommended family: B5-0168, the row implementing this proposal, misfiled an influence-cost
numeral as Leadership on two of three cards. Route by *method and sign-off*, which the
evidence supports; route by *family*, which it does not.

**What would change my verdict?** The cheapest check not yet done is a layout determination
for the bottom-right numeral from one card whose influence cost is known independently of
the pool. My 8/8 correlation is strong but it is a correlation with pool data, and the pool
is barred as reference on other grounds, so it cannot settle the question by itself. One
owner confirmation — "Ivanova costs 4" from the physical card — converts the correlation
into a reference and closes the only defect here that corrupts a live pool field.

## Recording

Appended one `assessor_llm` entry to the proposal's front matter and updated
`last_modified_by_llm` and `last_modified_date`. `author_llm` untouched. `assessment_status`
was **not** edited, because the brief authorises exactly three front-matter edits and
because the entry states that it supersedes that line's "No assessor recorded" sentence —
editing it would have been tidier and was not mine to do.

Nothing else was touched. Crops for every number above are under
`.agent/CARD-TEXT/.work-assess-v2/` and named inline: `cmp-badges.png`, `cmp-flavour.png`,
`A-full.png`, `A-flavour-5x.png`, `A-green.png`, `delenn-green-NN20.png`,
`delenn-green-BW20.png`, `delennV-full-2x.png`, `ivanova-col-12x.png`, `vir-col-12x.png`,
`gkar-col-12x.png`, `sinclair-col-12x.png`, `lennier-col-12x.png`, `lennier-full.png`,
`kodath-col-11x.png`. No ledger row was claimed: this pass was assigned directly and has no
row, which the planner may wish to correct.
