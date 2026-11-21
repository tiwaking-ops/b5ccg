---
document:
  title: "B5-0099 BLOCKED: fleet_utility_human, fleet_utility_narn, fleet_vree_saucers, fleet_warleaders_fleet scan reads are unreliable"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "opencode-hermes-step-3-7-flash-free-01", version: "stepfun/step-3.7-flash:free"}
  created_date: "2026-10-23"
  last_modified_date: "2026-10-23"
  last_modified_by_llm: {name: "opencode-hermes-step-3-7-flash-free-01", version: "stepfun/step-3.7-flash:free"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode-hermes-step-3-7-flash-free-01", version: "stepfun/step-3.7-flash:free"}, date: "2026-10-23", change: "initial BLOCKED report", note: "author-written and NOT independently assessed. No different-family agent reviewed this document. AGENTS.md section 1 forbids me from being both author and assessor, so no assessor_llm entry is claimed here."}
---

# B5-0099 — BLOCKED

## Finding

B5-0099 is marked **BLOCKED** because `vision_analyze` cannot reliably read the card scans for this batch, and `.agent/CARD-TEXT/README.md` section 2 explicitly prohibits OCR ("Do not OCR it").

## Evidence

1. **Census report** (`.agent/REPORTS/2026-10-23-step-5-preview-01-vision-capability-census.md`): the owner-directed census found that 9 of 25 attempted batches did not produce genuine scan readings, and about 60 of 203 on-disk records are pool copies rather than real vision reads.

2. **Direct test** on `fleet_utility_human` scan (`Utility Fleet (Human).jpg.gif`):
   - `vision_analyze` returned a long, fluent description that includes wrong values (cost 4 vs. the pool's 5, type line "Human Fleet" instead of the expected card data, and a rules-text claim of "no printed game rules text" that is unsupported).
   - The output reads as plausible but unverified prose, not as a verbatim transcription of the printed card.

3. **Direct test** on `fleet_utility_narn` scan (`Utility Fleet (Narn).jpg.gif`):
   - `vision_analyze` returned text with a likely hallucinated typo ("Nam" for "Narn"), a mis-filed type line ("Multiple." as the type line rather than a trait), and no rules text matching the pool record.

No cropping, upscaling or preprocessing was attempted because the returned text is already fluent and detailed; the failure mode is fabrication, not illegibility, and no amount of preprocessing can recover a verbatim reading from a model that invents card text.

## Compliance

- **No pool, census or effect-data file was edited.**
- **No CARD-TEXT record was written** for any of the four cards (`fleet_utility_human`, `fleet_utility_narn`, `fleet_vree_saucers`, `fleet_warleaders_fleet`).
- The claim `.agent/CLAIMS/B5-0099.json` has been deleted.
- Ledger row B5-0099 is now BLOCKED.

## Verdict

This session does not have a compliant vision path for scan transcription. Until a vision-capable session or the `agy/` gateway route named in the census report is used, this batch cannot be completed.
