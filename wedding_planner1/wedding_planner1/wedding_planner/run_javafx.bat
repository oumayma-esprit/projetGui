@echo off
echo Starting Wedding Planner Application...
echo.

cd /d "%~dp0"

REM Add JVM options to prevent crashes
set JAVA_OPTS=-Dprism.order=sw -Dprism.verbose=true -Djava.awt.headless=false

REM Get the module path from Maven
for /f "delims=" %%i in ('mvn dependency:build-classpath -Dmdep.outputFile=-') do set CLASSPATH=%%i

REM Run the application with software rendering to avoid GPU issues
java ^
  --module-path "%CLASSPATH%;target\classes" ^
  --add-modules javafx.controls,javafx.fxml ^
  -Dprism.order=sw ^
  -Dprism.verbose=true ^
  -Djava.library.path=. ^
  -cp "%CLASSPATH%;target\classes" ^
  ui.WeddingPlannerApp

pause
