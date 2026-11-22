---
document:
  title: "Hermetic tool probes: test an instrument's output shape against a fixture you build, not against whatever is on the machine"
  status: "Advisory (.agent/PATTERNS/): a lesson record, not authority"
provenance:
  author_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-11"}
  created_date: "2026-10-30"
  last_modified_date: "2026-10-30"
  last_modified_by_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-11"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "Buffy (Freebuff desktop agent)", version: "freebuff-buffy-11"}, date: "2026-10-30", change: "initial placement", note: "author-written and NOT independently assessed. No different-family agent reviewed this file in this session. Recorded as unassessed rather than given a nominal assessor, per AGENTS.md section 1."}
---

# Hermetic tool probes

**The lesson family:** a probe for a tool that reads external data should build its own
fixture, not borrow the real corpus. A probe that depends on the pre-fork scan repository
reports the machine's state as the tool's behaviour, and it goes red on the first host
that does not have that repository.

**What was built (B5-0169, 2026-10-30).** `find-card-scan.ps1` resolves a card id to a
scan under `C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images` — a path
outside this repo, on the pre-fork tree the fork deliberately left behind. Its new probe
had to assert three things about output shape: the quarantine prints no pool value, the
default output still does, and the pixel dimensions are the file's real dimensions.

The obvious probe reads a real card. That probe cannot distinguish "the tool printed the
wrong thing" from "this machine has no scans", and it cannot prove the dimension line is
computed rather than constant.

**The shape that works.** `test-find-card-scan-nopool.ps1`:

1. makes `$env:TEMP\b5-find-card-scan-nopool\sorted\`;
2. writes a `MAPPING.json` naming one **real** pool card (`char_delenn`) — so the pool
   lookup under test is the production one, not a stub;
3. draws a `40x30` GIF with `System.Drawing` and saves it as the mapped file — so the
   expected dimensions are known to the probe and are not the card's real 305x441;
4. runs the tool as a **child process** with `-ScanRoot` pointed at the fixture, so the
   exit code and the stdout/stderr split are what a real caller sees;
5. deletes the fixture in a `finally`.

The probe is therefore red for the right reason (the switch does not exist), green for the
right reason, and portable.

**Three details that make it honest.**

* **A control case is mandatory.** Quarantine assertions pass trivially against a tool that
  prints nothing. The probe asserts the *default* output still contains `POOL RECORD(S)` and
  a stat digit, so a broken tool cannot satisfy the quarantine by silence.
* **Know which digits are allowed.** The quarantine forbids every digit except those on the
  `BYTES` and `PIXELS` lines — but a scan file may legitimately be named `13.jpg.gif`, so
  `FILE NAME` and `PATH` are exempt too, and the tool's own `SCAN FILE 1` index had to go
  (it is a number that is neither a file property nor the caller's input).
* **Assert against the fixture's value, not a plausible one.** `40x30` came from the image
  the probe drew. If the tool ever returns a hard-coded card size, the probe says so.

**When to install the fixture instead of testing the real thing.** Whenever the tool's
contract is about the *shape* of what it prints (or what it refuses to print). When the
contract is about a specific real record — a card's actual stats, a ledger's actual rows —
the real corpus is the subject and a fixture would be testing the fixture.
