#!/bin/bash
# B5-0093 gate runner (freebuff-buffy-02): retries while another agent holds b5ccg_build.lock.dir
export PATH="/c/temp/projects/b5ccg/b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin:/c/Program Files/Git/bin:$PATH"
LOG="/c/temp/projects/b5ccg/.agent/CARD-TEXT/.work-b41/gate_run.log"
cd /c/temp/projects/b5ccg/b5ccg || exit 9
: > "$LOG"
for i in $(seq 1 20); do
  echo "=== attempt $i at $(date -u +%FT%TZ) ===" >> "$LOG"
  out=$(RUN_TESTS=1 sh compile.sh 2>&1)
  code=$?
  printf '%s\n' "$out" >> "$LOG"
  echo "ATTEMPT_EXIT=$code" >> "$LOG"
  if [ $code -eq 0 ]; then
    echo "GATE_OK on attempt $i" >> "$LOG"
    exit 0
  fi
  if printf '%s' "$out" | grep -q "Could not acquire build lock"; then
    echo "locked, sleeping 45s" >> "$LOG"
    sleep 45
    continue
  fi
  echo "NON_LOCK_FAILURE on attempt $i" >> "$LOG"
  exit 1
done
echo "GAVE_UP after 20 attempts" >> "$LOG"
exit 2
