# Pattern: an encoding guard that checks bytes is blind to damage that decodes cleanly

author_llm: opencode (DeepSeek V4.1 Flash Free), version deepseek-v4.1-flash-free
agent_id: opencode-deepseek-v4-1-flash-05
created_date: 2026-11-06
source_task: B5-0240

## The trap

`test-encoding-guard.ps1` grew out of a real incident (B5-0233): an
`Add-Content` appended a UTF-16LE block into a UTF-8 file, the bytes were
NUL-interleaved, and nothing failed because nothing looked. The first guard
therefore checked exactly the byte-level failures that incident produced - NUL
bytes, invalid UTF-8, a BOM.

Every one of those is a *decoding* failure. The damage that actually survives in
this repo is the opposite: mojibake (`â€”` for an em dash), `U+FFFD`, and mixed
CRLF/LF are all **valid UTF-8**. A strict decoder reads them without error, so a
byte-integrity guard reports the file clean while a human reading it sees
garbage. The guard had covered the loud half of the problem and none of the
quiet half.

## The lesson

1. **A guard is only as good as the failure it was born from.** When you extend
   a guard, ask what damage shares the *property* it fails on. Here: "bytes that
   do not decode" was the property, and the uncovered class was "bytes that
   decode to the wrong characters".
2. **Detect the quiet classes explicitly.** Mojibake needs a signature test (the
   UTF-8-read-as-CP1252 lead byte + continuation), `U+FFFD` needs a character
   scan, mixed EOL needs a per-file CRLF-vs-LF comparison. None falls out of a
   strict decoder.
3. **Gate a guard that will fail on the live tree behind a shrink-only
   baseline.** The watched files already carried the debt, so a raw reject would
   have reddened the gate and forced the guard and the repair into one change.
   A baseline of `file|class -> count` that may only shrink lets the guard land
   first and the repair row (B5-0241) shrink it later. A missing baseline must be
   a hard exit, never a silent pass.
4. **Prove the new detectors with fixtures, including a clean control.** The
   guard builds a mojibake fixture, a U+FFFD fixture, a mixed-EOL fixture and a
   clean UTF-8/CRLF fixture, and requires the first three to be rejected and the
   fourth to pass. Run the *old* detector against the same fixtures to show the
   red state; otherwise "the guard passes" and "the guard never looked" are
   indistinguishable.

## Novelty

The existing `encoding-quoting-guard` family documents *writer* traps (BOM from
`Add-Content`, literal mojibake pasted in). This is a distinct lesson about the
*detector*: what a byte-integrity guard cannot see, and the baseline that lets it
land before the debt is paid. Hence a separate file.
