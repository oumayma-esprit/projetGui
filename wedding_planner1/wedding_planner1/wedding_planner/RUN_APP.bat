@echo off
echo ========================================
echo     Wedding Planner - Launch App
echo ========================================
echo.

cd /d "%~dp0"
set "PATH=%PATH%;C:\ProgramData\chocolatey\lib\maven\apache-maven-3.9.12\bin"

echo Launching JavaFX Application...
echo.

mvn javafx:run

pause
