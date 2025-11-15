@echo off

:: NOTE: This script does not work yet. It's a vibe coded draft.

REM ================================================
REM CONFIGURATION
REM ================================================

set "RUN_GRADLE1=true"
set "RUN_GRADLE2=true"
set "RUN_NPM=true"

set "DIR_GRADLE1=./Server"
set "DIR_GRADLE2=./Client"
set "DIR_NPM=./frontend"

set "CMD_GRADLE=gradlew.bat bootRun"
set "CMD_NPM=npm start"

REM ================================================
REM FUNCTIONS
REM ================================================

:check_running
REM %1 = keyword to check
REM %2 = flag variable name
tasklist /FI "IMAGENAME eq java.exe" /V | findstr /I "%1" >nul 2>&1
if %errorlevel%==0 (
    echo [%1] is already running, skipping...
    set "%2=false"
)
pause
exit /b

REM ================================================
REM CHECK IF ALREADY RUNNING
REM ================================================

if "%RUN_GRADLE1%"=="true" call :check_running "%DIR_GRADLE1%" RUN_GRADLE1
if "%RUN_GRADLE2%"=="true" call :check_running "%DIR_GRADLE2%" RUN_GRADLE2
if "%RUN_NPM%"=="true" call :check_running "%DIR_NPM%" RUN_NPM

REM ================================================
REM BUILD TERMINAL ARGUMENTS
REM ================================================

set "TABS="

if "%RUN_GRADLE1%"=="true" (
    set "TABS=%TABS% --tab-color "#4CAF50" --title "Service 1" --startingDirectory "%DIR_GRADLE1%" -p "Command Prompt" cmd /k "%CMD_GRADLE%""
)

if "%RUN_GRADLE2%"=="true" (
    if defined TABS set "TABS=%TABS% ;"
    set "TABS=%TABS% --tab-color "#2196F3" --title "Service 2" --startingDirectory "%DIR_GRADLE2%" -p "Command Prompt" cmd /k "%CMD_GRADLE%""
)

if "%RUN_NPM%"=="true" (
    if defined TABS set "TABS=%TABS% ;"
    set "TABS=%TABS% --tab-color "#FFC107" --title "Frontend" --startingDirectory "%DIR_NPM%" -p "Command Prompt" cmd /k "%CMD_NPM%""
)

REM ================================================
REM OPEN WINDOWS TERMINAL
REM ================================================

if defined TABS (
    echo Starting Windows Terminal with tabs...
    wt %TABS%
) else (
    echo All processes are already running or disabled.
)

pause
exit /b
