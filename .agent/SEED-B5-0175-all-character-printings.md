---
document:
  title: "Seeded task: rescan every Premiere and Deluxe character printing"
  status: "Advisory task seed; observation only, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "not disclosed", agent_id: "freebuff-buffy-seed-0175"}
  created_date: "2026-10-31"
  seeded_row: "B5-0175"
  user_direction: "2026-10-31: seed a task and OPEN ledger row; freshly scan every available Premiere and Deluxe character printing, including previously scanned cards; preserve existing records."
  assessor_llm: []
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, date: "2026-10-31", change: "Initial task seed", note: "No independent different-family assessment performed."}
---

# B5-0175 — Premiere and Deluxe character-printing scan

This is a task for a later session. Seeding it does not claim that any scan has
been performed, that an image matches a printing, or that a card record is true.
Follow `AGENTS.md`, `.agent/00_BOOT.md`, the ledger row, and
`.agent/CARD-TEXT/README.md`; on conflict, governance wins. Claim the `docs`
and `resources` writer scopes through the normal shared-files protocol before
writing task outputs, and respect all live claims. The existing card-text batches, especially
B5-0173, may overlap: coordinate or wait; do not steal a claim or overwrite
another agent's work.

## Goal and scope

Identify every record whose `type` is `CHARACTER` in both
`b5ccg/resources/cards/premiere.json` and `b5ccg/resources/cards/deluxe.json`.
Make a **fresh visual transcription for every available, distinguishable
printing**, including cards with existing transcriptions. Track Premiere and
Deluxe separately: identical titles and the `de_` prefix are not proof that
the same image represents both printings. Scan each distinct available image;
identify byte-identical copies without pretending they are independent reads.
If images are duplicates, or which set they represent cannot be established,
record the evidence and ambiguity for each affected set record rather than
inventing a mapping or claiming full coverage.

The pool census at seeding time was 92 Premiere and 69 Deluxe character
records (not 161 distinct titles or image files). Recalculate from the actual
inputs at execution time and record each input's path and SHA-256; these numbers
are a baseline, not an invariant. Premiere currently has an object wrapper with
a `cards` array while Deluxe is an array. Support both shapes. Preserve a
manifest of exact set, id, title, imageKey if present, and mapped printing for
every record. Reconcile manifest row counts to both input character counts,
and explicitly flag duplicate IDs, title aliases, unmatched records, and
ambiguous pairings.

Image root, authorized for this task only:

`C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images`

The filenames are unknown and need not exactly match a card title or id.
Inspect the supplied root and its in-root mapping and image files, including
`sorted/MAPPING.json` if present; use verified title aliases, file metadata,
and the image itself. Do not infer set/printing solely from a title, filename,
`(V)`, or file extension. Record mapping evidence, image path, byte hash,
dimensions, and any unresolved association. Restrict external inspection to
this supplied directory and its descendants; do not alter its files or inspect
sibling projects. Record missing image versus ambiguous image versus unreadable
image separately.

## Resolver warning

On 2026-10-31, `.agent/tools/find-card-scan.ps1 -CardId char_gkar -NoPool`
returned exit 1 and `card id 'char_gkar' is not in the card pool`, despite the
Premiere record being present. Source inspection shows the resolver iterates a
JSON root as an array, while the current Premiere input is wrapped in `cards`.
Recheck the current tool and inputs at execution. If it still fails, do not
interpret that as a missing card or scan, and do not use the default mode,
which exposes pool values. Use a read-only, pool-quarantined enumeration and
mapping procedure that handles both input shapes. Do not modify the resolver as
part of this task; a repair, if needed, requires its own tooling-scoped claim.

## Reading method

1. Establish image-reading capability and a magnification method before
   claiming image-read completion. If capability is unavailable, mark the
   affected items BLOCKED; do not substitute OCR or guessed values.
2. For each image, identify its regions and ability-badge occupancy before
   reading digits. Keep the pool's stats, traits and rules text out of view
   until the transcription has been sealed. The manifest may expose identity
   fields needed to locate an image, but not the answer key.
3. Read each visible number, badge colour and position, cost region, title,
   type, printed traits, rules and flavour. Record text verbatim, including
   apparent printing errors. Use distinct scales/crops when needed; give crop
   paths, dimensions and method. If a glyph or slot assignment is uncertain,
   say `UNRESOLVED`, record alternatives and what was tried. Distinguish a
   proven absent badge from a printed zero. Do not guess or fill from the pool.
   Record a legible glyph whose field identity is uncertain as such; do not
   assign a bottom-right orb to Leadership or cost without evidence.
4. Seal the read, then compare with the relevant current set record and any
   prior transcription; identify exact fields and values on each side. Mark
   `MATCH`, `CHANGED`, `INCONCLUSIVE`, or another specifically explained
   status, including unreadable fields and printing/mapping uncertainty.
   Capture the pool input hash used for comparison. Distinct printings are not
   competing readings of one image by default.
5. `.agent/CARD-TEXT/README.md` is the operative procedure. The occupancy-first,
   quarantine and magnification practices in the provisional
   `docs/proposals/proposal-b5-card-scanning-system-v2.md` are useful task
   instructions, **not adopted governance**. Read its assessment in
   `.agent/REPORTS/2026-10-30-freebuff-buffy-14-assess-v2.md` for its known
   gaps; do not present provider or agent identity as a model family, or a
   second crop as an independent model-family review.

## Outputs and preservation

- Place the per-printing manifest and fresh read sheets under a new
  `.agent/CARD-TEXT/.work-b175/` workspace, using separate set and record IDs
  so Premiere and Deluxe are never collapsed. State `observation, not authority`
  on each sheet; preserve exact authorship, date, source, image and method.
- Never overwrite existing `.agent/CARD-TEXT/char_*.md`, reports, seeds, crops,
  pool files, proposals, rulebook, or image files. Do not promote a reading or
  edit `b5ccg/resources/cards/`, other JSON data, or `docs/DECISIONS.md` as part
  of the scan. Any later rewrite requires a separate appropriately claimed,
  gated task.
- File a summary at `.agent/REPORTS/<date>-<agent-id>-B5-0175.md` with
  provenance, all manifest paths, current counts, mapping evidence, per-set
  coverage, duplicates, unresolved fields, missing and ambiguous printings,
  comparisons, image sources, image-read capability, verification results and
  remaining work. Use original source paths for every claim; clearly label
  inference. Where a different-family independent review is absent or cannot
  be established, record `unassessed_revision` rather than claiming review.
- Observe the applicable claim, heartbeat, ledger and verification rules.
  A red or unavailable required gate is not a pass; capture the exit code and
  failure details and leave the task BLOCKED where required. Do not overwrite
  or reset another agent's work to obtain green. Close out using the sanctioned
  ledger tools and release only your own claim.

## Acceptance

1. Both live inputs are hashed and enumerated; every `CHARACTER` record is
   represented exactly once per set in the reconciliation manifest, with
   duplicate IDs explicitly flagged rather than silently dropped.
2. Every available, distinguishable character-printing image is freshly read
   and has a source-cited sheet and post-seal comparison. Multiple nonidentical
   candidate images and alternative printings are investigated and logged;
   no pre-existing transcription substitutes for this fresh read.
3. Every set record lacking an unambiguous readable image is explicitly marked
   missing, ambiguous, unreadable, or blocked, with evidence and attempted
   resolution. Such a disposition is an honest gap, not a completed scan or a
   basis for falsely reporting that all printings were scanned.
4. Existing transcripts and images remain unchanged. A report reconciles
   manifest totals to the source sets and sheets, states independent-review
   limits, and names outstanding human decisions. All source paths resolve or
   are explicitly labelled unavailable; no unverified statistic is invented.
5. The repository's applicable verification gate is run as required by
   `AGENTS.md`, on the required compiler, with the real exit status and any
   failing checks recorded. Do not mark the row DONE while a required gate is
   red or while actual requested scans remain missing, ambiguous, unreadable,
   or blocked; report partial progress instead.
