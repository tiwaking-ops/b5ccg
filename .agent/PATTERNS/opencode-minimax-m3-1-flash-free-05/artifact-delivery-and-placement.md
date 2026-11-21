---
document:
  title: "Pattern: artifact delivery and placement — how a generated artifact reaches its consumer"
  status: "Pattern (reusable lesson family)"
provenance:
  author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  created_date: "2026-10-22"
  last_modified_date: "2026-10-22"
  last_modified_by_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-05"}
  assessor_llm: none
  unassessed_revision:
    - {author_llm: {name: "opencode (MiniMax M3.1 Flash Free)", version: "minimax-m3.1-flash-free-2026-10-22-05"}, date: "2026-10-22", change: "initial pattern file for the artifact-delivery-and-placement family", note: "authored by this agent and NOT independently assessed. The Kimi-family assessment recorded in the B5-0110 report covered the DELIVERABLE (.agent/AGENT_PROMPT.md), not this pattern file's prose."}
---

# Pattern: artifact delivery and placement

**Family.** One file per lesson family. The family is "how a generated artifact reaches
the consumer": how it is *transported* into a tool, and *where it lives*.

**Novelty check.** `.agent/PATTERNS/` held two files before this one:
`encoding-quoting-guard/encoding-quoting-trap.md` (character encoding and BOM in
written files) and `opencode (muse-spark-1.3-free) 01/argfile-escape-and-drill-from-head.md`
(javac `@`-argfile path escaping). Neither covers the transport or the placement of a
generated artifact. This family is new.

## Trap 1 — transport: a long payload must not travel as a shell argument

A prompt, a template, a spec or a patch handed to a CLI as an argv argument is parsed by
whatever shell the operator happened to be in, and the shell does not know which quotes
belong to the payload and which belong to the invocation.

Measured 2026-10-22 (b5ccg, B5-0110). A prompt was handed to `hermes` as a shell
argument. It arrived in pieces:

```
hermes: error: unrecognized arguments: Files\Git\bin;$env:PATH Git's bin is on PATH so `sh`
exists (it is not on PATH by default here; the gate needs it). Then record ...
```

Two characters did it, and the CLI was blameless:

* the payload's own **double quotes** terminated the outer quoted argument, so the shell
  split the remainder on spaces;
* the payload's **backticks** (PowerShell line-continuation characters) were read by the
  POSIX shell as **command substitution**, so the continuation lines were swallowed.

The error message names the victim, not the cause: the first fragment is the tail of a
Windows path, split at the space in `C:\Program Files`.

## The rule

**Deliver a generated artifact by file, never by argv argument.** Every major harness
ships a file path for this, and the file path is the *interface*, not a workaround:

| Harness | Mechanism |
|---|---|
| Hermes | `--query-file PATH` ("nothing is shell-interpreted, so quotes, `$(...)`, and backticks are preserved verbatim"); `-` reads stdin |
| opencode and friends | a read tool, or a path in the prompt |
| any CLI | a positional file argument the tool parses itself |

Write the artifact to a file, then point the consumer at the path. The artifact is then
also reviewable, diffable and re-runnable, which an argv string never is.

A payload that *must* travel as an argument has to be stripped of shell-active
characters: no `"`, no backtick, and no `$`. That is a poor substitute for a file.

## Trap 2 — placement: a repo-only artifact belongs in the repo

The same artifact was first written to a per-user temp directory, and that was wrong for
reasons that have nothing to do with shells.

A file that only makes sense inside one repo - a procedure, a prompt, a template, a
house style - lives **in that repo**. Staged outside it, it is:

1. **version-blind** - it describes the repo's procedure but is not versioned with it, so
   it drifts and no diff ever shows it;
2. **undiscoverable** - nobody in the fleet finds it, because the repo has no pointer
   to it;
3. **sweepable** - a temp cleaner deletes it with no trace and no git history;
4. **per-operator** - every operator keeps their own copy and the copies diverge.

The reasoning that produced the mistake is worth naming, because it felt sound: the file
was framed as *scratch for testing the transport*, and writing into a shared area without
a claim felt cautious. Both pointed at the wrong object. Scratch goes in scratch space; a
deliverable goes where it belongs, and the caution that applies to shared areas applies
to the *row that carries the work*, not to the artifact's location.

## The guards adopted (B5-0110)

* The deliverable lives at `.agent/AGENT_PROMPT.md`, in the repo.
* The operator instruction is a **path**, never an inline paste:
  `hermes chat --in <repo> --query-file <path>`.
* The file itself carries the facts that are expensive to rediscover, and every one of
  them was measured before it was written (the JDK 8 on PATH cannot build this tree; a
  PowerShell `-Scope` array binds as one comma-joined string through `-File`; the
  census detector is `ledger-query.ps1`, not a grep).
* The prompt tells the agent which documents are *missing* (`.agent/AGENT_LOOP.md` does
  not exist here) so it does not hunt for them, and which are *superseded*
  (`.agent/HANDOFF.md`).

## The adjacent trap: the scope check comes before the promise

The same session hit a third failure worth carrying forward. A ledger row is the normal
way to carry a shared-area change, but seeding one writes the ledger, which is `docs`
scope, and `docs` may be held live by another agent's claim. The rule
(`AGENTS.md` section 5) is that a task may claim only when no other live claim holds any
of its scopes.

The failure mode is not writing too much - it is promising a row you cannot seed, or
seeding one you cannot defend. **Check the live scopes first, then commit to a row.**
While a scope is held, do the unblocked part of the work and record the deferral
explicitly, in the artifact's own front matter, so the deferral is visible to the next
reader instead of being inferred from a missing row.
