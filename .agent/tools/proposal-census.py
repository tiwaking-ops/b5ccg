#!/usr/bin/env python3
"""Regenerate the starter-deck proposal's sets from live data (B5-0233).

The proposal states three things that move whenever the data moves: the number
of starter ids with no scan record (Appendix A), the number of behaviour-bearing
starter ids not yet covered (Appendix B), and their overlap. On 2026-11-05 the
data moved and the prose did not, so the proposal claimed 102 while the ledger
encoded 91.

Run this instead of retyping a number. `--check` (the default) is the same
comparison the gate runs in PowerShell; the write modes print text to paste.

    python proposal-census.py                 # check the live tree
    python proposal-census.py --counts        # the one-line summary
    python proposal-census.py --families      # id families, for re-partitioning
    python proposal-census.py --emit-a        # Appendix A markdown
    python proposal-census.py --emit-b        # Appendix B markdown
    python proposal-census.py --emit-41       # section 4.1 rows, cards per family

Exit 0 when the check passes, 1 when the proposal and the data disagree.
"""

import argparse
import collections
import json
import re
import sys
from pathlib import Path

REPO = Path(__file__).resolve().parents[2]
PROPOSAL = REPO / "docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md"
STARTER = REPO / "b5ccg/resources/decks/premiere-starter-decks.json"
SCAN = REPO / "scan-data.json"
CENSUS = REPO / "b5ccg/resources/census/effect-census.json"
PREMIERE = REPO / "b5ccg/resources/cards/premiere.json"

TRIVIAL = {"VANILLA", "TRAIT_ONLY"}


def load():
    starter = json.loads(STARTER.read_text(encoding="utf-8"))
    starter_ids = sorted({row["id"] for row in starter})
    scan = json.loads(SCAN.read_text(encoding="utf-8"))
    census = json.loads(CENSUS.read_text(encoding="utf-8"))["records"]
    cards = json.loads(PREMIERE.read_text(encoding="utf-8"))["cards"]
    title_by_id = {c["id"]: c["title"] for c in cards}
    record_by_title = {}
    for r in census:
        record_by_title.setdefault(r["title"], r)

    def record(cid):
        return record_by_title.get(title_by_id.get(cid))

    set_a = {c for c in starter_ids if c not in scan}
    set_b = {
        c for c in starter_ids
        if record(c) is not None
        and record(c)["class"] not in TRIVIAL
        and not record(c)["covered"]
    }
    return starter_ids, set_a, set_b, record, title_by_id


def parse_proposal():
    text = PROPOSAL.read_text(encoding="utf-8")
    part_a = text.split("## Appendix B")[0].split("## Appendix A")[1]
    part_b = text.split("End of proposal")[0].split("## Appendix B")[1]
    ids_a = re.findall(r"^\|\s*`([a-z0-9_]+)`\s*\|", part_a, re.M)
    rows_b = re.findall(r"^\|\s*`([a-z0-9_]+)`\s*\|\s*([^|\r\n]*?)\s*\|\s*([A-Z_]+)\s*\|", part_b, re.M)
    head_a = re.search(r"## Appendix A[^\r\n]*\((\d+)\)", part_a)
    head_b = re.search(r"## Appendix B[^\r\n]*\((\d+)\)", part_b)
    return text, ids_a, rows_b, head_a, head_b


def check():
    starter_ids, set_a, set_b, record, _ = load()
    _, ids_a, rows_b, head_a, head_b = parse_proposal()
    ids_b = {r[0] for r in rows_b}

    problems = []
    if set(ids_a) != set_a or len(ids_a) != len(set_a):
        problems.append("Appendix A: text has %d (%d unique), data has %d"
                        % (len(ids_a), len(set(ids_a)), len(set_a)))
        for x in sorted(set_a - set(ids_a)):
            problems.append("  data-only: " + x)
        for x in sorted(set(ids_a) - set_a):
            problems.append("  text-only: " + x)
    if ids_b != set_b:
        problems.append("Appendix B: text has %d, data has %d" % (len(ids_b), len(set_b)))
    for cid, _title, cls in rows_b:
        rec = record(cid)
        if rec is None or rec["class"] != cls:
            problems.append("Appendix B class mismatch: %s text=%s census=%s"
                            % (cid, cls, "none" if rec is None else rec["class"]))
    if head_a and int(head_a.group(1)) != len(set_a):
        problems.append("Appendix A heading claims %s, data has %d" % (head_a.group(1), len(set_a)))
    if head_b and int(head_b.group(1)) != len(set_b):
        problems.append("Appendix B heading claims %s, data has %d" % (head_b.group(1), len(set_b)))

    print("starters=%d  A=%d  B=%d  overlap=%d"
          % (len(starter_ids), len(set_a), len(set_b), len(set_a & set_b)))
    if problems:
        print("MISMATCH:")
        for p in problems:
            print("  " + p)
        return 1
    print("PASS: proposal sets equal live data.")
    return 0


def main():
    ap = argparse.ArgumentParser(description=__doc__,
                                 formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--check", action="store_true", help="compare the proposal with live data (default)")
    ap.add_argument("--counts", action="store_true", help="print the summary line only")
    ap.add_argument("--families", action="store_true", help="print id families and counts")
    ap.add_argument("--emit-a", action="store_true", help="print Appendix A markdown")
    ap.add_argument("--emit-b", action="store_true", help="print Appendix B markdown")
    ap.add_argument("--emit-41", action="store_true", help="print section 4.1 rows in family order")
    args = ap.parse_args()

    mode = any([args.counts, args.families, args.emit_a, args.emit_b, args.emit_41])
    if not mode or args.check:
        rc = check()
        if not mode:
            return rc

    starter_ids, set_a, set_b, record, title_by_id = load()

    if args.counts:
        print("starters=%d  A=%d  B=%d  overlap=%d"
              % (len(starter_ids), len(set_a), len(set_b), len(set_a & set_b)))

    if args.families:
        fam = collections.Counter(c.split("_")[0] for c in set_a)
        for k in sorted(fam):
            print("%-10s %d" % (k, fam[k]))

    if args.emit_a:
        print("## Appendix A - starter cards missing from `scan-data.json` (%d)" % len(set_a))
        by_fam = collections.defaultdict(list)
        for c in sorted(set_a):
            by_fam[c.split("_")[0]].append(c)
        for fam in sorted(by_fam):
            print()
            print("### A.%s" % fam)
            print()
            print("| Card id |")
            print("|---|")
            for c in by_fam[fam]:
                print("| `%s` |" % c)

    if args.emit_b:
        print("## Appendix B - starter behaviour-bearing cards currently uncovered (%d)" % len(set_b))
        by_fam = collections.defaultdict(list)
        for c in sorted(set_b):
            by_fam[c.split("_")[0]].append(c)
        for fam in sorted(by_fam):
            print()
            print("### B.%s" % fam)
            print()
            print("| Card id | Title | Census class |")
            print("|---|---|---|")
            for c in by_fam[fam]:
                print("| `%s` | %s | %s |" % (c, title_by_id.get(c, ""), record(c)["class"]))

    if args.emit_41:
        fam = collections.defaultdict(list)
        for c in sorted(set_a):
            fam[c.split("_")[0]].append(c)
        for k in sorted(fam):
            print("%-10s %2d  %s" % (k, len(fam[k]), " ".join("`%s`" % x for x in fam[k])))

    return 0


if __name__ == "__main__":
    sys.exit(main())
