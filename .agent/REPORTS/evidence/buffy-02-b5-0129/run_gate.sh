#!/bin/bash
# B5-0129 gate runner (freebuff-buffy-02): waits for b5ccg_build.lock.dir, runs the gate once per attempt,
# retries ONLY on lock contention. Any other outcome is stopped and classified for the report.
export PATH="/c/temp/projects/b5ccg/b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin:/c/Program Files/Git/bin:$PATH"
DIR="/c/temp/projects/b5ccg/.agent/REPORTS/evidence/buffy-02-b5-0129"
LOG="$DIR/gate.log"
cd /c/temp/projects/b5ccg/b5ccg || exit 9
: > "$LOG"
for i in $(seq 1 15); do
  # wait for the lock (max ~9 min per attempt)
  for j in $(seq 1 36); do
    [ -d b5ccg_build.lock.dir ] || break
    sleep 15
  done
  if [ -d b5ccg_build.lock.dir ]; then
    echo "LOCK_WAIT_TIMEOUT on attempt $i at $(date -u +%FT%TZ)" >> "$LOG"
    sleep 30
    continue
  fi
  echo "=== attempt $i started $(date -u +%FT%TZ) ===" >> "$LOG"
  out=$(RUN_TESTS=1 sh compile.sh 2>&1)
  code=$?
  printf '%s\n' "$out" >> "$LOG"
  echo "ATTEMPT_EXIT=$code" >> "$LOG"
  if [ $code -eq 0 ]; then
    echo "CLASSIFY=GATE_OK" >> "$LOG"
    exit 0
  fi
  if printf '%s' "$out" | grep -q "Could not acquire build lock"; then
    echo "CLASSIFY=LOCKED retry" >> "$LOG"
    sleep 40
    continue
  fi
  # completed but non-zero: classify from the summary/table
  fails=$(printf '%s\n' "$out" | grep -cE "^[0-9]+ +[0-9]+ms +FAIL ")
  printf 'CLASSIFY=COMPLETED_NONZERO fails=%s\n' "$fails" >> "$LOG"
  printf '%s\n' "$out" | grep -E "Summary:|ERROR:|GATE|invariant|FAIL " >> "$LOG"
  exit 1
done
echo "CLASSIFY=GAVE_UP" >> "$LOG"
exit 2
