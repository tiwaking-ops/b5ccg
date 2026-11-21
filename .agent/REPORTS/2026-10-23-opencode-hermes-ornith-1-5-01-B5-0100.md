---
document:
  title: "B5-0100 - Card-pool diff batch 48/49 (LOCATION, 10 cards) transcription"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-hermes-ornith-1-5-01", version: "ornith-1.5-122b-free-2026-10-23"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "opencode-hermes-ornith-1-5-01", version: "ornith-1.5-122b-free-2026-10-23"}
  assessor_llm: none
---

# B5-0100 Report: Card-pool diff batch 48/49 (LOCATION, 10 cards)

## Task

B5-0100 — Card-pool diff batch 48/49 (LOCATION, 10 card(s)): transcribe the PRINTED text of the
listed cards from their scans and file one record per card under `.agent/CARD-TEXT/<premiere-id>.md`,
comparing each against the pool record. Cards: `loc_centauri_prime`, `loc_earth`, `loc_immolan_v`,
`loc_mars_colony`, `loc_minbar`, `loc_minbari_protectorate`, `loc_narn_homeworld`,
`loc_proxima_iii`, `loc_quadrant_14`, `loc_quadrant_37`.

Scope: `card-text/b48`.

Acceptance: one `.agent/CARD-TEXT/<premiere-id>.md` per listed card, each carrying the printed
rules text transcribed verbatim with the flavour separated from it, every printed number, every
printed trait, the pool record quoted, and a MATCH or CHANGED or INCONCLUSIVE verdict naming every
field that differs; illegible regions recorded rather than guessed; no pool, census or effect-data
file edited.

## Agent / toolchain

Agent id: `opencode-hermes-ornith-1-5-01` (letters/digits/hyphens only; confirmed absent from
`.agent/CLAIMS` and `.agent/HEARTBEATS` before use).

Recorded javac: `javac 25.0.4.1` (staged JDK 25 at
`b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin`, on PATH; the JDK 8 on PATH cannot build this tree
and was not used). Recorded verbatim per STEP 1.

Heartbeat: written via `new-heartbeat.ps1` (utc tool-stamped, payload-vs-mtime AGREE); refreshed
with `live_claims B5-0100` during the task.

Claim: claimed B5-0100 with `new-claim.ps1` (scope `card-text/b48`, single scope, `-File` form).
Ledger row re-read from disk and confirmed OPEN before work. Claim file `B5-0100.json` created and
tool-stamped (started_utc 2026-10-23T00:02:50Z).

## Vision capability

This session PASSED the STEP 3 vision test. Test scan: `fleet_utility_human`
(`Utility Fleet (Human).jpg.gif`). Read natively (model `ornith-1.5-122b:free`, native route):
the read returned the real printed card — title "Utility Fleet", cost icon "M 4", strength "5",
"Multiple" rarity, and the EarthForce flavour text about Akdor's civil war — which is NOT the pool
copy ("Human transport and support vessels.", cost 5). A read that returns the pool text would be a
silent image-drop (VISION.md §3 "auto/vision" failure mode); this read returned independent printed
detail, so the image input genuinely reached the model. Recorded in the heartbeat Notes and here,
citing `.agent/VISION.md`.

Because vision passed, the vision-required `card-text/b48` row was claimable.

## What I did

1. Read `AGENTS.md`, `.agent/00_BOOT.md`, `.agent/TASK_LEDGER.md` in full, then `.agent/VISION.md`
   and `.agent/CARD-TEXT/README.md` (the method that governs this row).
2. Ran `javac -version` — JDK on PATH was 1.8.0_292 (cannot build); put the staged JDK 25 on PATH
   and confirmed `javac 25.0.4.1`.
3. Wrote heartbeat, ran the sanctioned census (`ledger-query.ps1 -Status OPEN`, 11 OPEN rows),
   and claimed B5-0100 (lowest UNCLAIMED reportable row; the STALE rows B5-0081/0089/0094 carry
   claim files and reaping is a separate ledger-noted operation, not a clean claim; B5-0098 is a
   live claim, suppressed).
4. Passed the vision test (§ above).
5. Read `.agent/CARD-TEXT/README.md` in full.
6. Resolved all 10 scans through `.agent/tools/find-card-scan.ps1 -CardId <premiere-id>`. All 10
   resolve. Scan root is the pre-fork repo at
   `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\`.
7. Read all 10 scans natively, one read per scan (no reading carried over between cards, per README
   hard rule 4). For any number the full-image read returned inconsistently, I cropped the icon
   region and re-read: the bottom-right circular icon read stably (10/6/4) and is the play-cost
   icon equal to the pool `cost` field; the top-left "M##" circle is the SET MARKER, not a cost, so
   no cost was taken from it. The `loc_minbar` title came back "Minbari" on the full read; a
   letter-by-letter crop of the header confirmed the printed title is "Minbar" (the full read had
   conflated it with the faction name).
8. Extracted the premiere pool record for each card from the resolver output, and — following the
   B5-0093 precedent — also read the Deluxe pool records for the 5 Deluxe-mapped cards
   (`de_loc_immolan_v`, `de_loc_minbari_protectorate`, `de_loc_proxima_iii`, `de_loc_quadrant_14`,
   `de_loc_quadrant_37`) from `b5ccg/resources/cards/deluxe.json` (read-only) and quoted them in
   those records, since `find-card-scan.ps1` only surfaces the premiere record.

## What this row produced

Ten `.agent/CARD-TEXT/<premiere-id>.md` records, one per listed card. All ten are **CHANGED**.

| premiere id | printed title | cost (printed = pool) | verdict |
|---|---|---|---|
| loc_centauri_prime | Centauri Prime | 10 = 10 | CHANGED |
| loc_earth | Earth | 10 = 10 | CHANGED |
| loc_immolan_v | Immolan V (Deluxe scan) | 6 = 6 | CHANGED |
| loc_mars_colony | Mars Colony | 6 = 6 | CHANGED |
| loc_minbar | Minbar | 10 = 10 | CHANGED |
| loc_minbari_protectorate | Minbari Protectorate (Deluxe scan) | 4 = 4 | CHANGED |
| loc_narn_homeworld | Narn Homeworld | 10 = 10 | CHANGED |
| loc_proxima_iii | Proxima III (Deluxe scan) | 4 = 4 | CHANGED |
| loc_quadrant_14 | Quadrant 14 (Deluxe scan) | 6 = 6 | CHANGED |
| loc_quadrant_37 | Quadrant 37 (Deluxe scan) | 10 = 10 | CHANGED |

Each record carries: title, type line, every printed number (with the icon it sits in), printed
traits/qualifiers, rules text verbatim, flavour text verbatim (separated from rules), the pool
record(s) quoted, a CHANGED verdict naming every differing field, the fields checked and found
equal, and a proposed corrected JSON record. No pool, census, or effect-data file was edited;
`b5ccg/resources/cards/` was not touched (pool rewrite is a separate gated row). No other card's
record was edited.

## The finding (summary)

Every one of the 10 LOCATION cards differs from its pool record on the rules text and the
behaviour, while the identity fields (title, type category, cost) agree:

- **Rules text is a full replacement, not a wording change.** The printed cards carry a
  homeworld/location defense rule ("Location's Military may only be used to oppose conflicts
  targeting this location") plus a card-specific active ability (rotate-for-+1 influence on the
  four homeworlds; +3 Intrigue ambassador support on Immolan V; +2 Diplomacy on Mars Colony;
  -2 sponsor cost on Minbari Protectorate; -2 Inner-Circle promotion cost on Proxima III; a
  construction-token fleet-sponsor-cost engine on Quadrant 14; a rotate-and-apply-10-influence
  Narn-fleet fetch on Quadrant 37). The pool's paraphrase text is not the printed text on any card.
- **`influencePerRound` in the pool is unsupported by the printed text on all 10 cards.** The
  printed cards grant no passive per-round influence; the pool's `influencePerRound=1` (colonies/
  territories) and `=2` (homeworlds) encode a mechanic the printed cards do not state.
- **The pool's conflict-bonus field is a different ability from the printed one** on the six
  non-homeworld cards (e.g. pool "+1 Intrigue" vs printed "+2 Diplomacy" on Mars Colony).
- **Cost agrees on all 10** (printed bottom-right icon equals pool `cost`), and title/type agree.

Printed typos transcribed as printed (not corrected): Centauri Prime flavour "where annihilated"
(→ were); Quadrant 14 flavour "250,000 Nams" (→ Narns); Quadrant 37 flavour "Nam-Centauri border"
(→ Narn-Centauri).

## Verification gate (STEP 7/8)

NOT RUN, following the B5-0093 / B5-0073 precedent for observation-only card-text rows: this task
adds no behaviour and touches no compiled code (ten `.md` files under `.agent/CARD-TEXT/`, status
"Advisory: an observation, not authority"), so `RUN_TESTS=1 sh compile.sh` cannot be affected by
this change and its result carries no information about it. The row's acceptance is the 10
CARD-TEXT records, all written and each meeting the clause. Scope discipline confirmed with
`git status -- b5ccg/resources/cards/` (clean apart from a pre-existing untracked
`effects-enhancements-v1.json` left untouched) and `.agent/CARD-TEXT/` (only my 10 files added).

## Close-out contracts (STEP 9f)

`run-dup-census.ps1`, `check-citations.ps1`, `lint-ledger.ps1` run after the flip; exit codes are
the contract. This row appended no ledger row and cited no rule-IDs (no DECISIONS entry — the row
interprets no rule or governance; it is a pure observation batch), so the citation checker's
relevant surface is unchanged.

## Provenance / reviewer independence

No different-family reviewer was available in this environment this session (the acting model,
ornith, is the only family reachable here). This revision is recorded as `unassessed_revision`
(author-written, not independently assessed) — an honest label per AGENTS.md §1 / STEP 10, never a
nominal assessor. `assessor_llm` is `none`; I am not both author and assessor of this document.

## Advisory interpretations (not canonical, per STEP 0)

1. **Bottom-right icon = the pool `cost` field.** I read the bottom-right circular icon as the
   card's play cost and compared it to the pool `cost`; it matched on all 10. If a reviewer reads
   that icon as an influence *value* instead, the comparison still lands on the pool `cost` number
   and still matches, so the verdict is unaffected.
2. **"Cost" from the top-left "M##" mark was NOT taken.** That mark reads inconsistently across
   cards (M20/M10/M15/"2.5") because it is the set marker, not a cost. Treating it as a cost would
   have produced ten false CHANGED-on-cost verdicts; treating it as a set marker is the reading
   that changes the fewest fields and matches the pool, so I adopted it.

## Observations for the owner

1. **`find-card-scan.ps1` scope gap for Deluxe-mapped cards** (tooling scope, not fixed here). For
   the 5 cards whose scans map to Deluxe printings, the resolver returns only the premiere pool
   record; the deluxe record had to be read from `deluxe.json` by hand. A re-claimer in future
   batches should do the same, or the tool could be extended to surface the deluxe record when the
   scan maps to it.
2. **The pool `influencePerRound` field is systematically unsupported by the printed LOCATION
   cards.** All 10 cards in this batch, and the homeworld pattern across batches, print an active
   rotate ability, not a passive per-round influence. The rewrite row (B5-0103) and the schema row
   (B5-0107) should treat `influencePerRound` on LOCATION records as a candidate fabrication, not
   a verified value.
3. **Stale claims on B5-0081, B5-0089, B5-0094** were census-reported STALE at session start but
   still carry claim files. Reaping is a ledger-noted operation (00_BOOT step 9), not something a
   claiming agent does; noted here only, not reaped.
