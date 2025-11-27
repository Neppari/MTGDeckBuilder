@echo off
setlocal enabledelayedexpansion

REM --- Paths (relative to this script) ---
set SERVER_DIR=%~dp0server
set CLIENT_DIR=%~dp0client
set FRONTEND_DIR=%~dp0frontend
set ENV_FILE=%~dp0.env

echo Loading environment variables from .env ...

REM --- Load .env ---
for /f "usebackq tokens=* delims=" %%A in ("%ENV_FILE%") do (
    set "line=%%A"
    if NOT "!line!"=="" (
        if "!line:~0,1!" NEQ "#" (
            for /f "tokens=1,* delims==" %%K in ("!line!") do (
                set "%%K=%%L"
            )
        )
    )
)

echo Environment variables loaded.

echo.
echo Starting SERVER...
start "server" cmd /k "cd /d %SERVER_DIR% && gradlew.bat bootRun"
start "" http://localhost:8081

echo Starting CLIENT...
start "client" cmd /k "cd /d %CLIENT_DIR% && gradlew.bat bootRun"
start "" http://localhost:8080

echo Starting FRONTEND...
start "frontend" cmd /k "cd /d %FRONTEND_DIR% && npm install && npm start"

echo.
echo All projects launched.
exit /b 0
