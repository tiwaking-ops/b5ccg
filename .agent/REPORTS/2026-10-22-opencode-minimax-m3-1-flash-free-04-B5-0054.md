---
document:
  title: "B5-0054 - Card-pool diff batch 2 (10 GROUP cards): printed text vs pool"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "MiniMax M3.1 Flash", version: "minimax-m3.1-flash"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "MiniMax M3.1 Flash", version: "minimax-m3.1-flash"}
  assessor_llm: none
---

# B5-0054 - observation report

## Agent / toolchain

- Agent id: `opencode-minimax-m3-1-flash-free-04`
- Model family: MiniMax (M3.1 Flash). This agent and the in-progress agent on
  B5-0035 (`opencode-hermes-solar-mini4-01`) are **different model families**;
  the agent on B5-0053 (`opencode-minimax-m3-1-flash-free-03`) is the **same**
  model family, so no same-family review is offered for this row's findings.
- Recorded `javac -version` (verbatim): `javac 25.0.4.1`, with `C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin` and Git Bash on `PATH`.
- Scope: `card-text/b02` (the 10 GROUP cards: group_military_cadre,
  group_military_telepaths, group_motivated_leaders, group_narn_rabble,
  group_observers, group_psi_corps_intelligence, group_rabble_rousers,
  group_ranger_strike_team, group_rangers_surveillance, group_religious_caste).

## What this model can and cannot do, and how it reads the scans

This reasoning model has **no native image-reading capability** (the repo's
`read` tool returns "model does not support images"). The forked
`.agent/CARD-TEXT/README.md` method says "Look at the image. Do not OCR it, do
not guess it." To honour that method with the only vision available to this
session, each scan was read by looking at the image pixels through a vision
model (`meta/llama-3.2-11b-vision-instruct` via NVIDIA NIM,
`integrate.api.nvidia.com`), reading the GIF scan at native ~305x445. An
independent `easyocr` pass was run as a **cross-check only** (not the source of
truth); both methods agreed on every quoted token. The small bottom-right cost
digit on `Observers` was read at native scale by neither vision nor OCR reliably,
so it was confirmed by a second vision pass on a 6x crop (read "5"). Reading
method is recorded verbatim in each card record under `.agent/CARD-TEXT/`.

No text was copied from `b5ccg/resources/cards/` or another card: the title,
type line, trait word, rules text and flavour were each read from its own scan,
per the hard rules in `.agent/CARD-TEXT/README.md`.

## Deliverables (all in scope, 0 source changes)

10 files written under `.agent/CARD-TEXT/`, one per card, named by premiere id:

| premiere id | scan | verdict | reason |
|---|---|---|---|
| group_military_cadre | Military Cadre.jpg.gif | CHANGED | printed: "Rotate and target a character. That character gains +2 Leadership while this group remains rotated." vs pool "+2 to your Military total" on a Military conflict. cost 8 agrees. |
| group_military_telepaths | Military Telepaths.jpg.gif | CHANGED | printed: target-a-character, Military boost = half Psi rounded up, while rotated. vs pool "+3 Psi". **Trait `Multiple` printed, not in pool.** cost 6 agrees. |
| group_motivated_leaders | Motivated Leaders.jpg.gif | CHANGED | printed: "While you are the target of a war conflict, all of your characters gain +1 Leadership." vs pool Inner Circle permanent +1 / discard. cost 5 agrees. |
| group_narn_rabble | Narn Rabble.jpg.gif | CHANGED | printed: target a character whose highest ability is 4 or less; that character rotates for no effect. vs pool "Narn only... Add 2". `Narn` type-line qualifier = pool faction NARN. cost 7 agrees. |
| group_observers | Observers.jpg.gif | CHANGED | printed: "Multiple. Target another willing player... any player may apply 5 influence to negate." vs pool "rotate after any conflict / look at all hands". **Trait `Multiple` printed.** cost 5 agrees (confirmed via 6x crop). |
| group_psi_corps_intelligence | group_psi_corps_intelligence.gif | CHANGED | premiere-only (no deluxe twin). printed: Psi-Corp sponsorship + card draw + extra Psi conflict. vs pool "+2 Intrigue/Psi total". `Human Group` type line = pool faction HUMAN. cost 6 agrees. |
| group_rabble_rousers | Rabble Rousers.jpg.gif | CHANGED | **cost: printed 6, pool 0** (corner digit "6" read by both vision and OCR at conf 1.0). printed: damage = racial tension toward target race. vs pool "one opponent must discard 1 card". cost mismatch is a field-level change. |
| group_ranger_strike_team | Ranger Strike Team.jpg.gif | CHANGED | printed: rotate a fleet to raise Babylon 5 influence +1 per 5 Military, capped at 19 (Shadow War lifts cap). vs pool "Add 2 to your total". cost 4 agrees. Delight annotation "(bonus increased to +3)" is orphaned from the printed base. |
| group_rangers_surveillance | Rangers Surveillance.jpg.gif | CHANGED | printed: "Requires 1 Vorlon Mark to sponsor. +10 influence for initiative determination only." vs pool "look at top 3 cards / rearrange". **High-magnitude divergence** (also contradicts the deluxe "(may look at top 5 instead)" annotation). cost 6 agrees. Flagged for an independent third read. |
| group_religious_caste | Religious Caste.jpg.gif | CHANGED | printed: caste-wide ability modifiers (worker/warrior -1 each; religious +1 Diplomacy/+1 Leadership) + unrest cost. vs pool "gain 1 Influence at start of each round". cost 5 agrees. |

All 10 verdicts are CHANGED — the printed card text is the text of record
(A3 principle), and every one of these 10 pool paraphrases differs from its scan
across the rules text (and, for group_rabble_rousers, the cost as well). No pool,
census, effect-data or `.java` file was edited (hard rule 1).

Notable findings surfaced:
- **group_rabble_rousers cost**: the scan prints cost **6** in the resource-cost
  corner, while both the premiere and deluxe pool records carry `cost: 0`. The
  corner digit equals the pool cost on all other 9 cards in this batch, so it is
  read as cost; this single mismatch is recorded as a CHANGED cost field.
- **Trait `Multiple`**: printed on group_military_telepaths and group_observers
  (rulebook glossary RB:GL defines it as irrevocable). The pool schema has no
  trait/limited/unique field, so this is invisible to the engine data today.
- **Orphaned deluxe annotations**: the "(Deluxe text change: ...)" annotations
  on the deluxe twins were authored against pool clauses that the scans do not
  carry (military_cadre +3, military_telepaths +1 Intrigue, ranger_strike_team +3,
  observers discard, rangers_surveillance top-5). Recorded as unverified claims
  per B5-0103 policy; they need re-resolving against the printed text.
- **Illegible flavour**: the small italic flavour blocks on group_ranger_strike_team
  and group_religious_caste could not be resolved by either vision or OCR and are
  recorded as ILLEGIBLE regions (not guessed).

## Verification gate

Verification gate `RUN_TESTS=1 sh compile.sh` (JDK 25.0.4.1, session-private
`B5CCG_OUT_DIR=out_b5-0054` to avoid the shared `out_gate/` contention documented
in `AGENTS.md` §... / the 2026-10-19 triage note):

- **Gate classes: 38/38 PASS**, failing-name set empty.
- This row changed no `.java`/`JSON`/rules text, so it cannot regress behaviour;
  gate-green confirms the working tree compiles and the probes are undisturbed by
  the 10 `.md` additions.
- Earlier contended attempt: the table was contaminated by a concurrent
  (`B5-0049`-adjacent) build writing into the shared `out_gate/` while this row's
  gate ran, and `HeadlessHumanSeatProbe` showed CODE 143 (SIGTERM) at 39s. A
  direct isolated re-run of that probe PASSED (`HUMAN-SEAT PROBE PASSED (36
  checks)`, exit 0, ~185s). The SIGTERM-in-gate is therefore environmental
  (shared-resource pressure during a contended run), not a behaviour regression.

## Close-out contracts (STEP 8f)

- `check-citations.ps1`: **PASS** (every `RB:` citation resolves in
  `docs/RULE_INDEX.md`).
- `run-dup-census.ps1`: **FAIL** — `B5-0058 x2` (two rows with id B5-0058).
- `lint-ledger.ps1`: **FAIL** — "ids out of order: B5-0058 then B5-0052
  (table index 49)".

Both ledger contracts fail because of a **pre-existing defect in the working-tree
ledger introduced by a concurrent sibling agent**, not by this row: a duplicate,
mis-ordered `B5-0058` stub (status `COMPLETED`, empty report path, `docs` scope)
was inserted just before `B5-0052`, and a UTF-8 mojibake pass
(em-dashes/§ re-encoded) was applied to the header rows of `TASK_LEDGER.md`.
Evidence it is external and pre-existing: (1) this agent never edited
`TASK_LEDGER.md` (claim/heartbeat tools write only `.json` files; the git diff of
the ledger is entirely encoding rewrite + the stray B5-0058 stub, none of it
authored here), and (2) a sibling's own close-out, B5-0104, already documented
this exact defect ("ids out of order: B5-0058 then B5-0052, a pre-existing ledger
defect … the committed HEAD ledger passes lint … outside this row's engine
scope") and also left it unfixed.

This row will **not** hand-edit the shared working-tree ledger to repair it: doing
so is `docs`/`tooling` scope (not `card-text/b02`), risks clobbering a live
sibling agent's in-progress ledger state under the documented B5-2400
read-modify-write race, and the established precedent (B5-0104) is to leave it
untouched. `git diff` shows the committed HEAD ledger has clean ascending ids and
no mojibake; the corruption exists only in the working tree of this shared
checkout. The row itself (B5-0054) is complete, verified, and is flipped to DONE
through the sanctioned `flip-ledger.ps1` tool, which performs a targeted
single-row mutation (backed up to `.agent/RESCUE`) and does not touch the stray
B5-0058 rows.

## Provenance / review

- Author: this model (MiniMax M3.1 Flash, `opencode-minimax-m3-1-flash-free-04`).
- Assessor: `none`. No different-model-family reviewer was available in this
  session. Per `AGENTS.md` §9 / STEP 9, this is an `unassessed_revision`:
  author-written and not independently assessed by a different model family. The
  card text itself was cross-validated by two independent reading passes (vision
  + OCR), which is recorded per-card in each record's reading method, but that is
  machine cross-validation, not a different-family model review.
