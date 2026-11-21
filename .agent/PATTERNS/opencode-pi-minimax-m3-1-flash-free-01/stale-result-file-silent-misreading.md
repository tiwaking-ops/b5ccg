---
document:
  title: "Pattern: a measurement helper that reads a shared result file will return the PREVIOUS measurement when a step fails - and the misreading is invisible"
  status: "Pattern (reusable lesson family)"
provenance:
  author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode-pi-minimax-m3-1-flash-free-01", version: "minimax-m3.1-flash-free-2026-10-23-01"}, date: "2026-10-22", change: "initial pattern file for the stale-result-file family", note: "authored by this agent and NOT independently assessed. The events recorded here were measured in the working tree of b5ccg on 2026-10-22 and are documented in the B5-0067 report."}
---

# Pattern: a stale result file is a silent misreading

**Family.** One file per lesson family. The family is: **a helper that measures
something and reports through a shared intermediate file, where the
measurement can silently be the PREVIOUS one.**

**Novelty check.** `.agent/PATTERNS/` held `encoding-quoting-guard`, `argfile-escape-and-drill-from-head`,
`artifact-delivery-and-placement`, `shared-file-write-durability`, `unattended-decision-contract`,
`non-vision-card-scan-reading`, `choosing-files-by-explicit-list-not-by-predicate`,
`claim-loop-success-string` and `reading-a-card-scan-without-a-vision-model` before this family
existed. `shared-file-write-durability` covers **durability** of a write to a shared file under a
concurrent writer; this family is about **staleness of a read** - a value that is read back as
valid when the writer never wrote it. None of the existing files covers it.

## The trap

`Windows.Media.Ocr` is driven from PowerShell, and the PowerShell script writes its
result to `last.json`. The Python helper then reads `last.json` back:

```python
def ocr(img, tag):
    img.save(p)
    subprocess.run([...ocrjson.ps1, "-Path", p], capture_output=True, text=True)
    with open(os.path.join(HERE, "last.json"), encoding="utf-8") as f:
        d = json.load(f)          # <-- may be the PREVIOUS call's file
    return d["lines"]
```

If the PowerShell call **fails** - a crop the OCR engine refuses, a transient file lock, a
resource the runtime will not open - `last.json` is left exactly as the previous call wrote it,
and the helper returns the **previous crop's lines**. Nothing raises. The output is
a plausible-looking list of text lines from a **different image**.

**Measured 2026-10-22 (b5ccg, B5-0067), on ten Babylon 5 CCG EVENT card scans.**
The bottom-right corner crop of *For the Common Good* returned the flavour text of
*Hour of the Wolf* ("the Hour", "the night", "when", "Eep") - two cards apart in the run
order. A stray "1" appeared in *For the Common Good*'s title band in the same run, and it
was the only reading that would have supported a printed cost digit on that card.

## Why it is dangerous

The failure has **no** local signal. A transcription that is wrong in this way is
indistinguishable from a legitimate reading, because the text is fluent, in the right
language, and in the right general area of the card. It is caught only by cross-checking
against something else: a later crop of the same card, or a different card entirely.

The measurement is *plural* in a way that hides it. The pipeline's design asks for many
passes over the same region and adopts a reading only where two or more agree. A stale
pass does not disagree - it *agrees with the previous pass*, because it IS the previous
pass. Agreement across passes stops being evidence of correctness the moment one pass can
be a copy of another.

## The fix

```python
def ocr(img, tag):
    lj = os.path.join(HERE, "last.json")
    if os.path.exists(lj):
        os.remove(lj)            # 1. the previous result is not a result
    img.save(p)
    r = subprocess.run([...], capture_output=True, text=True)
    if not os.path.exists(lj):   # 2. the call must have written it
        raise RuntimeError("OCR FAILED for tag %s (rc=%s)" % (tag, r.returncode))
    with open(lj, encoding="utf-8") as f:
        d = json.load(f)
    return d["lines"]
```

**Delete the result file before the call, and require the call to recreate it.** Then a
failed call is a loud failure, and a stale value can never be returned.

## The general rule

> **A helper that reads a value back through a file must verify that the write
> happened.** If the writer can fail without writing, the reader must treat a missing
> file as an error, not as "use what is there".

This is the same shape as the repo's own `flip-ledger.ps1` defect (it wrote the ledger and
trusted the write, and a concurrent writer reverted it) and as `new-claim.ps1`'s
payload-vs-mtime agreement check: **a write that trusts itself is not a write that
happened.** The new part here is that the failure is *silent on the read side* and can
manufacture a fluent, plausible, wrong measurement.

## The check to add to any measurement pipeline

1. **Delete the result file before every call**, and **raise when it is not recreated**.
2. **Look for the tell**: a region that returns text belonging to a different input is
   the signature of a stale read. When a measurement looks wrong, check the neighbours
   before doubting the measurement.
3. **Re-run after any fix.** The readings that were produced before the fix are not
   evidence; they have to be re-measured. In this session the whole batch was re-run
   (about 20 minutes of OCR) and the two artefacts disappeared, which is what confirmed
   the diagnosis.
4. **Say so in the deliverable.** The ten records of B5-0067 carry a sentence in their
   reading-method line naming the defect and stating that every quoted reading comes
   from the fixed run, so a later reader knows which evidence to trust.

**Where the scripts live matters.** These scripts are scratch, in
`%TEMP%\opencode\cardtext-b15\`, and a promoted version under `.agent/tools/` should
carry the fail-loud handling with them - otherwise the next batch inherits the trap.
