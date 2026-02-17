@echo off
setlocal enabledelayedexpansion

REM ===============================
REM Config
REM ===============================
set ROOT=C:\Users\LO20175714\IdeaProjects\microservices\microservices

REM If you use Maven Wrapper, keep MVN=.\mvnw
REM Otherwise set MVN=mvn
set MVN=mvn

REM If you want separate windows for each service (parallel), keep PARALLEL=1
REM Set PARALLEL=0 to run in same window (not ideal for multiple services)
set PARALLEL=1

echo ==================================================
echo Building parent + all submodules...
echo ==================================================
cd /d "%ROOT%"
%MVN% -T 1C -DskipTests clean install
if errorlevel 1 (
  echo Build failed. Exiting.
  exit /b 1
)

echo.
echo ==================================================
echo Starting all Spring Boot submodules...
echo ==================================================

REM --------------------------------------------------
REM List only modules that are actual runnable services
REM Add/remove module folder names here
REM --------------------------------------------------
set SERVICES=service-discovery api-gateway auth-service order-service product-service

for %%S in (%SERVICES%) do (
  if "%PARALLEL%"=="1" (
    echo Starting %%S in a new window...
    start "%%S" cmd /k "cd /d %ROOT%\%%S && %MVN% -q spring-boot:run"
  ) else (
    echo Starting %%S in current window...
    cd /d "%ROOT%\%%S"
    %MVN% -q spring-boot:run
  )
)

echo.
echo All services triggered.
endlocal
``