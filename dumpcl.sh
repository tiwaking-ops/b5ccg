#!/bin/sh
for f in .agent/CLAIMS/*.json; do
  echo "== $f"
  cat "$f"
  echo
done