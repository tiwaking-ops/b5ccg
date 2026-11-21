---
document:
  title: "Same title is not the same printing: verify a scan-pair premise before trusting the comparison"
  status: "Pattern (advisory, no authority)"
provenance:
  author_llm: {name: "Buffy (Freebuff)", version: "freebuff-desktop"}
  agent_id: "freebuff-buffy-13"
  created_date: "2026-10-30"
  task: "B5-0170"
---

# Same title is not the same printing

A task said: `Delenn (V).jpg` is "a second scan of the same card" as
`Delenn.jpg.gif`, so reading it is an **independent-render check** — confirmation
of the earlier read by a second image of the same pixels-under-ink.

It is not. The two files are two different **printings**: same title, same
character, different rules text (two extra words plus a whole sentence), different
flavour (a quotation vs a two-sentence biography), and a different Leadership
value. Comparing them is a printing comparison, not a render check, and treating
the differences as reading errors would have produced two false findings — one
against the earlier reader and one against me.

## The trap, stated plainly

Two files with the same character's name, near-identical byte counts and a
`(V)` marker read like two renders. The tell is not in the metadata: sizes
24,710 vs 22,480, dimensions 300x434 vs 305x441, both JPEG-with-a-.gif-name.
**Nothing in the file facts distinguishes "second render" from "second printing".
Only a text field does.**

## The test that settles it, and it costs one crop

Before treating a scan pair as an independent render, read **one** text field on
both files and compare it. Not the title — the title is the field most likely to
be identical across printings. Use the longest string on the card: the capability
line, the rules sentence, or the flavour.

Here that was two crops (`other-rules-a-4x.png`, `other-rules-b-4x.png`) and a
one-word answer: `Babylon Project` present on one, absent on the other. Ten
seconds of work that invalidated the row's central premise.

## What to do with each outcome

- **Same text** → the pair really is an independent render. Compare digits and
  text; a disagreement is now a genuine reading error in one of the two reads.
- **Different text** → it is a printing pair. Say so in the report *before* the
  comparison table, and label every disagreement "printing difference" or "reading
  difference" explicitly. An unlabelled table invites the next reader to score a
  printing difference as an error against whichever reader they distrust more.
- **Different text but same digits** → still not an independent render. Agreement
  on a shared field is not corroboration when the shared field was never the
  question.

## Why this generalises past card scans

Any "verify read A against artifact B" task carries the same assumption — that A
and B describe the same thing. Below an `applies to` list:

- two scans of one card;
- two JSON exports of one dataset taken at different times (`char_delenn.md`
  quotes a pool block that the live pool no longer contains — a stale quote is the
  same failure with no image involved);
- two test fixtures that were "the same fixture" before one was edited;
- a golden-master file compared against current output after the master was
  regenerated.

In each case the premise is cheap to test and expensive to assume, and the test is
always: **pick one field the two artefacts are supposed to share, and check that
they actually do, before you interpret any field where they differ.**

## With a seal in place, do the premise check after the seal

Order matters. The premise test reads a *different* file, so it can be done after
the sealed read without contaminating it — and it must not be done before, because
reading the other scan's text first is exactly the leak the seal exists to
prevent. Seal, compare, then verify the premise, then write the table.

A corollary worth keeping: when the premise fails, the *negative* result is the
deliverable. "This pair cannot serve as an independent-render check, here is the
crop that proves it" is a finished finding, not a missing one.
