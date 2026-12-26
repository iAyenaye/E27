@echo off
rem Headless smoke test: boots the real game loop with no window and
rem dumps one screenshot per second into captures\.
rem Optional first arg: seconds (default 20). More args: scripted keys, e.g. --press ENTER@5
setlocal
cd /d "%~dp0"
set SECS=20
if not "%~1"=="" set SECS=%~1
java -jar "%~dp0eFootball2027-PC.jar" --headless --seconds %SECS% %2 %3 %4 %5 %6
endlocal
