@echo off
rem eFootball 2027 - PC port launcher
rem Optional: run.bat 3  for a forced 3x scaled window
setlocal
cd /d "%~dp0"
set SCALE=2
if not "%~1"=="" set SCALE=%~1
java -jar "%~dp0eFootball2027-PC.jar" --scale %SCALE%
endlocal
