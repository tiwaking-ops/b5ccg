#!/bin/bash
cd /c/temp/projects/b5ccg/b5ccg
export RUN_TESTS=1
export PATH=/c/temp/projects/b5ccg/b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin:/c/Program\ Files/Git/bin:$PATH
nohup ./compile.sh > compile_bg.log 2>&1 &
echo "Background job started PID $!"