@echo off
rem Run the B5 CCG Card Editor for single-card edits (UI: b5ccg.ui.CardEditorApp).
setlocal
cd /d "%~dp0" || goto :eof

set OUT=out
set MARKER=%OUT%\b5ccg-build-ok.txt

javac --release 8 -version >nul 2>&1
if errorlevel 1 (
  if exist "scratch\jdk25-win\jdk-25.0.4.1+1\bin\javac.exe" (
    set "PATH=scratch\jdk25-win\jdk-25.0.4.1+1\bin;%PATH%"
  )
)

if not exist "%MARKER%" (
  echo Project not built or build is stale. Running compile.bat first...
  call compile.bat
  if errorlevel 1 exit /b 1
)

java -cp "%OUT%" b5ccg.ui.CardEditorApp %*