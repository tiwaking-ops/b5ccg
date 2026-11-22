---
document:
  title: "Deluxe scan observation — de_conf_alliance (Alliance)"
  status: "Advisory (.agent/CARD-TEXT/): an observation, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "not disclosed", agent_id: "freebuff-buffy-20261031-deluxe-01"}
  source_image: "C:\\temp\\projects\\b5ccg\\verify-images\\deluxe\\de_conf_alliance.jpg"
  extracted_date: "2026-10-31"
  method_line: "LlamaParse agentic tier (version latest) with the card-format custom prompt from .agent/REPORTS/2026-10-31-opencode-inkling-llamaparse-card-scan.md section 5; raw response sealed at b5ccg/scratch/deluxe-scan-raw/de_conf_alliance.json. Presence/absence re-read from the image at two crops and two scales; stages executed: 0, 1, 2, 3, 5, 6, 7; -NoPool: yes"
  last_modified_date: "2026-10-31"
  last_modified_by_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff)", version: "not disclosed"}, date: "2026-10-31", change: "this observation", note: "one model family produced the parse re-read and the pixel re-read; no different-family assessment ran, so per AGENTS.md section 1 no assessor entry is claimed."}
---

# Alliance

Reading method: 36,167-byte JPEG, 305x448 px. LlamaParse agentic tier produced the
regional markdown; the structure below was re-read directly from the image. Absence
was checked at two crops and two scales (NEAREST 8x narrow origin, LANCZOS 3x
wider origin). Crop files live in `b5ccg/scratch/deluxe-scan-crops/`.

Type: **Diplomacy Conflict**

Stat bubbles: not applicable — the type line names a Conflict. The 8x left-column
crop shows no circles: **PROVEN-ABSENT** at 8x for Diplomacy, Intrigue, Psi,
Leadership and Military.

Effect / rules text (verbatim; the printed box runs as one paragraph):

```
Target another race with whom you have a
mutual tension of 1 and no Alliance. If successful,
there is a state of Alliance between your two races.
You each gain +1 influence for each 5 influence
your ally has. If your two races ever go to war,
the state of Alliance ends and you each lose
1 influence for each 5 influence your ally has.
```

Flavor text (verbatim):

```
When forming an alliance with other races, you can never be sure
on what grounds they will judge your race or its actions.
The Lumati, for example, will establish an alliance only
with races that practice a strict policy of evolution.
```

Cost / Influence (lower-right orange circle): **PROVEN-ABSENT**. The 3x wide crop
shows only flavour text in the lower-right region — `ur ally has.`, `in never be
sure`, `its actions.`, `ance only`, `volution.` — and the 8x narrow crop of the
same corner shows blank card stock with no circle. Both scales agree on absence.

Bottom icon / text: **PROVEN-ABSENT** at 3x wide; no star, icon or extra
bottom-right line is printed.

Unresolved fields: none. Every field resolved to a digit or to a proven absence.

Canary / print-error check (proposal v2 §6): no misspelling observed. The card
prints `Lumati`, which matches the faction name used elsewhere in the pool; it is
reproduced as printed and nothing was corrected toward canon.

## Pool comparison (second pass, after the transcription above was sealed)

Deployed record: `b5ccg/resources/cards/deluxe.json`, id `de_conf_alliance`. The
resolver was used only in `-NoPool` mode.

- `title`: pool `Alliance`, printed `Alliance`. Agrees.
- `type` / `subtype`: pool `CONFLICT` / `CONFLICT_DIPLOMACY`, printed type line
`Diplomacy Conflict`. Agrees.
- `text`: pool text and the printed rules box agree, character for character,
including `mutual tension of 1`, `+1 influence for each 5 influence` and the two
`lose 1 influence for each 5 influence` clauses.
- `cost`: printed `PROVEN-ABSENT`, and the pool record carries no `cost` field.
Agrees.
- `influenceReward: 1` and the `participation` block are not printed on the card
face, so they are not comparison fields for this observation.

Verdict: **MATCH** on every printed field.

Independent assessment status: OUTSTANDING (per AGENTS.md §1 — a different model
family must assess; same-family self-assessment is prohibited).
