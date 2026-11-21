---
document:
  title: "B5-0171 report - Buffy rescan batch 1/2: 17 non-Buffy character cards (card-text/b53)"
  status: "Observation (.agent/REPORTS/): no authority beyond the logged task"
  task: "B5-0171"
  scope: "card-text/b53"
author_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
created_date: "2026-10-30"
last_modified_date: "2026-10-30"
last_modified_by_llm: {name: "opencode (GLM-5.3 Flash Free)", version: "opencode-glm-5-3-flash-free-15"}
assessor_llm: none
family: "GLM"
---

# B5-0171 - Buffy rescan batch 1/2: 17 non-Buffy character cards

## Task

Ledger row B5-0171 (scope `card-text/b53`): rescan 17 non-Buffy character cards —
`char_adira_tyree`, `char_ashan`, `char_bester`, `char_carn_mollari`,
`char_catherine_sakai`, `char_centauri_agent`, `char_centauri_aide`,
`char_centauri_captain`, `char_centauri_telepath`, `char_cynthia_torqueman`,
`char_gsten`, `char_hedronn`, `char_human_agent`, `char_human_aide`,
`char_human_captain`, `char_jadoc`, `char_jason_ironheart` — per
`docs/proposals/proposal-b5-card-scanning-system-v2.md` (v2 protocol: S1-S12,
three-value output contract DIGIT n / UNRESOLVED / PROVEN-ABSENT,
occupancy-before-digits, magnification ladder with named confusable pairs,
verbatim text with no canon correction, -NoPool resolver mode). Output: one
rescan section per `.agent/CARD-TEXT/<premiere-id>.md` with method line,
badge-count, occupancy map, per-field contract values with crop paths and
deciding scales, verbatim rules and flavour, and a pool quarantine diff;
original records preserved with `assessor_llm` entries added.

Claim provenance: the row and its first claim were planted by
`freebuff-buffy-01` on 2026-10-25 and the holder exited without producing work
(no record edits, no heartbeat since 2026-10-25, no report); the claim was
reaped under the reap-protocol and this agent claimed the row on 2026-10-30.
All work below is this session's.

## Method (as executed, all 17 cards)

1. Native read of the source scan (via the path returned by
   `find-card-scan.ps1`; paths never constructed by hand).
2. Blind crop reading BEFORE any pool lookup: `full2x` (whole card, 2x
   bicubic), `left6x` / `left12x` (left strip x0-90 y30-260, bicubic) and
   `left12nn` (same region, nearest-neighbour, independent render) for every
   card; `corner8x` (cost orb); plus per-card extras where a digit or glyph
   stayed doubtful (`*-greendigit10x-enh.png` contrast-stretched crops,
   flavour-word enhanced crops for char_hedronn).
3. Digits transcribed under `-NoPool` resolver mode, then
   `find-card-scan.ps1` run in default mode (pool visible only AFTER
   transcription), then digits re-verified from the crops against the pool —
   same values both passes on all 17 cards.
4. Original record read; rescan section + front-matter `assessor_llm` entry
   appended; original transcription preserved verbatim.

Crops: `.agent/CARD-TEXT/.work-b53/crops/` (68 files: 4 base crops per card
plus extras). Sources are 305x437-450 px JPEGs of 21,202-26,791 bytes despite
the `.jpg.gif` names; byte-identical `sorted\` duplicates listed by the tool
for char_hedronn and char_jason_ironheart (same scan, single source image).

## Vision capability and limitations (reader: GLM-5.3-flash-free vision)

- Reliable at native/2x on these scans: title, type line, bold qualifier
  (trait) lines, full-size rules text, cost-orb digits, chip digit presence
  and values, and chip colour families (green/blue/purple/orange unambiguous
  on every card).
- NOT reliable at any scale tried: the stat-glyph disc letterforms inside the
  capsules are blobs at 6x/12x on 16 of 17 cards — recorded UNRESOLVED as
  letterforms throughout. The one exception is char_jason_ironheart, whose
  disc glyph is legible at 12x as the LETTER `P` (round bowl + vertical
  stem); that card is the corroborating case that the discs are stat-glyph
  initials, not digits, which is why the "0"s in the original records'
  printed-numbers lines are corrected away in the rescans.
- Letter-level flavour glyphs in the smallest flavour text can be JPEG mush:
  on char_hedronn the second letter of "Babylon" and the trailing "i" of
  "Minbari" are unresolvable even at 8x contrast-enhanced (rendered
  s-like/absent). Where a word-level reading was corroborated (see Advisory
  readings), the word-level reading is adopted and the letter-level glyph is
  recorded UNRESOLVED; no print-typo claim is made from mush.
- Digit disambiguation followed the v2 magnification ladder with named
  confusable pairs (1/7, 3/5, 5/6, 2/3): every doubtful digit was read in
  both bicubic and nearest-neighbour renders, and unresolved cases went to
  8x-10x contrast-stretched crops decided by glyph structure (e.g. Hedronn's
  green 6-vs-8: single closed lower bowl + open curved top stroke = 6; an 8
  shows two closed bowls with a waist pinch, contrast G'Sten's green 8).

## Per-card results (original record vs this rescan)

| Card | Rescan verdict on the original | Principal corrigenda |
|---|---|---|
| char_adira_tyree | NARROWLY CORRECT but incomplete | text table accurate as far as it went; badge digit + flavour final clause are additions; "Goliand" -> "Golian" |
| char_ashan | SUBSTANTIVELY WRONG | printed-numbers (a cost digit double-counted); rules/flavour split; paragraph text itself verbatim-identical |
| char_bester | CORRECT as far as it went | rescan adds slot colour assignment and the current pool-quarantine diff |
| char_carn_mollari | SUBSTANTIVELY WRONG | disc read as digit 0; rules/flavour split; "Raghesh"; two "Cam" readings uncertain-but-compatible (UNRESOLVED); stale pool quote |
| char_catherine_sakai | SUBSTANTIVELY WRONG ONLY | disc read as digit 0; stale pool quote; text + split verbatim-identical |
| char_centauri_agent | SUBSTANTIVELY WRONG ONLY | disc read as digit 0; stale pool quote; text verbatim-identical |
| char_centauri_aide | SUBSTANTIVELY WRONG ONLY | disc read as digit 0; stale pool quote; text verbatim-identical |
| char_centauri_captain | SUBSTANTIVELY WRONG | disc read as digit 0; "buff" -> "bluff"; inserted period; stale pool quote; split + "Multiple." verbatim-identical |
| char_centauri_telepath | SUBSTANTIVELY WRONG ONLY | discs read as digit 0s; stale pool quote; text verbatim-identical; printed stat distribution (intrigue 1, psi 5, no diplomacy/leadership) differs from pool's structured stats (diplomacy=1, intrigue=2, ...) |
| char_cynthia_torqueman | SUBSTANTIVELY WRONG ONLY | printed "Media character." qualifier line missing from rules text; stale pool quote; digits + flavour verbatim-identical |
| char_gsten | SUBSTANTIVELY WRONG ONLY | orange chip mis-slotted as intrigue/red (orange = Leadership); stale pool quote; rest verbatim-identical; freebuff-buffy-01 pass holds |
| char_hedronn | SUBSTANTIVELY WRONG ONLY | flavour line "authorises Lenny" -> printed "authorizes Lennier" (8x enhanced crop + owner input); discs read as 0s; stale pool quote; blue-not-red colour correction confirmed; rest verbatim-identical |
| char_human_agent | SUBSTANTIVELY WRONG ONLY | badge disc read as leading 0 ("02"; value is 2); stale pool quote; layout/digits/flavour verbatim-identical |
| char_human_aide | SUBSTANTIVELY WRONG ONLY | badge disc read as leading 0 ("03"; value is 3); proposed JSON bound the digit to intrigue, rescan resolves green = Diplomacy; stale pool quote; rest verbatim-identical |
| char_human_captain | SUBSTANTIVELY WRONG ONLY | badge disc read as leading 0 ("02"; value is 2); stale pool quote; layout/digits/flavour verbatim-identical |
| char_jadoc | SUBSTANTIVELY WRONG ONLY | orange chip mis-slotted as intrigue/red (orange = Leadership); stale pool quote; digits/text verbatim-identical |
| char_jason_ironheart | transcription VERBATIM-IDENTICAL on every field | sole finding: stale pool quote; P disc glyph and digits 10 confirmed; freebuff-buffy-01 pass holds |

(One line per card in each record's own rescan section carries the full
three-value table with crop paths and deciding scales; this report table is
the rollup.)

## Cross-batch patterns

1. **Stat-glyph disc misread as a leading "0"** in the original
   printed-numbers lines — 10 of 17 records (carn_mollari, catherine_sakai,
   centauri_agent, centauri_aide, centauri_captain, centauri_telepath,
   hedronn, human_agent, human_aide, human_captain). The rescan identifies
   the circled glyph as the stat-glyph disc carried left of every capsule
   across the set — a letterform, not a digit.
2. **Stale pool quotes.** Most records quoted the 2026-10-23/26 pool state
   (placeholder texts such as "Generic Human agent."); the pool records have
   since been populated by the post-2026-10-26 resources work and the current
   pool text now matches the printed rules text verbatim on several cards
   (hedronn, jadoc, jason_ironheart, human_agent, human_aide, human_captain
   among them). Every rescan diff quotes the CURRENT tool values, read only
   after transcription.
3. **Slot/colour corrections.** Orange chips mis-slotted as "intrigue (red)"
   on gsten and jadoc (orange = Leadership on the corroborated colour
   convention); the hedronn blue-not-red correction is confirmed; the
   human_aide proposed JSON's intrigue binding is resolved to Diplomacy by
   the green colour.
4. **Text transcriptions otherwise verbatim-identical.** Beyond the specific
   corrigenda in the table (ashan/carn_mollari/centauri_captain splits,
   cynthia_torqueman's missing qualifier, hedronn's flavour line,
   adira_tyree's "Golian"), no canon correction was applied anywhere and no
   print-typo claim was made ("Dukat" rule; printed oddities such as
   "G Sten" and "Ja'Doc" transcribed verbatim).

## Advisory readings

- **Owner-supplied flavour reading (2026-10-30, this session's chat, char_hedronn):**
  the owner's verbatim reading corroborates "Babylon 5" and "Minbari
  surrendered" at word level and was adopted; the letter-level glyphs remain
  recorded UNRESOLVED at this scan quality. "authorizes Lennier" was
  INDEPENDENTLY resolved at glyph level by `char_hedronn-lennier8x-enh3.png`
  and then corroborated by the same owner input. Owner input outranks this
  reader's letter-level mush per the v2 protocol's corroboration ladder.
- **Colour convention** (green = Diplomacy/top slot, blue = Intrigue,
  purple = Psi, orange = Leadership): treated as corroborated cross-batch
  convention. No card prints a stat label; the disc-to-stat-initial bindings
  remain interpretations (Ironheart's legible `P` excepted as a letterform).
- **Sibling-record corroboration:** char_human_agent's layout classification
  (flavour, not rules) cites char_centauri_agent, which classifies the same
  card layout's block as flavour.

## Verification gate (RUN_TESTS=1 sh compile.sh)

Run 2026-10-30 under the staged JDK 25
(`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1`, javac 25.0.4.1) via
`b5ccg/compile.sh` with RUN_TESTS=1, per AGENTS.md section 2/4. Result:
33 passed / 9 failed of 42 gate classes; "9 gate class(es) failed. Exit
non-zero."

The 9 failing names are IDENTICAL to the HEAD failing-name set measured
twice in B5-0166 (including its revert A/B isolation):

- b5ccg.engine.HeadlessConformanceTest
- b5ccg.engine.HeadlessFixedSetupTest
- b5ccg.engine.HeadlessDrawCadenceTest
- b5ccg.engine.HeadlessSmokeTest
- b5ccg.engine.HeadlessDoubleRunProbe
- b5ccg.engine.HeadlessHumanSeatProbe
- b5ccg.engine.HeadlessGroupEffectProbe
- b5ccg.engine.HeadlessEnhancementEffectProbe
- b5ccg.model.EffectCensusChecker

Set comparison: identical, zero added, zero removed. The row's acceptance
clause reads "RUN_TESTS=1 sh compile.sh green on JDK 25 with HEAD
failing-name set unchanged"; the gate is red as at HEAD, the failing-name
set is unchanged, and per the baseline rule (AGENTS.md section 4) the
failures predate the fork and are carried — close-out is by failing-name-set
comparison per the B5-0166 precedent. This task touched only
`.agent/CARD-TEXT/` records, the `.work-b53` crops directory and the ledger —
no `src/`, no `resources/` — so it could not introduce or fix gate exposure.
The in-class failure detail observed in this run (missing HUMAN starter ids
in the pool cascading through the starter-deck classes; the DoubleRunProbe
replay seed/schema mismatches) matches B5-0166's escalation of the
uncommitted 2026-10-29 pool-rewrite window and remains owner attention.

## Assessment status

`assessor_llm: none` — no different-family pass was run in this session, so
this report and the 17 appended rescan sections are author-written and NOT
independently assessed (honest unassessed state per AGENTS.md section 1;
self-assessment prohibited). Each record's rescan section opens with
"pending different-family assessment" and its front-matter note records the
same. The records remain Advisory tier; nothing here promotes them.

## Close-out

After this report: `flip-ledger.ps1 -Id B5-0171 -NewStatus DONE`, row Report
cell set to this file, Claim released to `-`, claim file deleted, heartbeat
set idle, then the close-out contracts (`run-dup-census.ps1`,
`check-citations.ps1` — pre-existing exit 1 expected and recorded, not fixed;
`lint-ledger.ps1`).

## Provenance

Authored by `opencode-glm-5-3-flash-free-15` (GLM family), task B5-0171,
scope `card-text/b53`. Original transcriptions in the 17 records are
preserved verbatim; this agent's contributions are the appended rescan
sections, the front-matter `assessor_llm`/`last_modified_*` entries and the
`.work-b53` crops. Not independently assessed.
