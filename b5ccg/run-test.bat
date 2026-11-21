@echo off
set PATH=C:\Users\Tiwa Pene\AppData\Local\Temp\opencode\jdk21\jdk-21.0.5+11\bin;%PATH%
cd /d "%~dp0"
java -cp out %* 2>&1
