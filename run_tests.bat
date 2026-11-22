@echo off
setlocal
cd /d C:\temp\projects\b5ccg\b5ccg
set PATH=C:\temp\projects\b5ccg\b5ccg\scratch\jdk25-win\jdk-25.0.4.1+1\bin;%PATH%
"C:\Program Files\Git\bin\bash.exe" -c "cd /c/temp/projects/b5ccg/b5ccg && export PATH=/c/temp/projects/b5ccg/b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin:$PATH && RUN_TESTS=1 ./compile.sh"