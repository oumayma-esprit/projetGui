@echo off
echo ========================================
echo Wedding Planner - Ouverture du Projet
echo ========================================
echo.

REM Vérifier si IntelliJ IDEA est installé
set "INTELLIJ_PATH=C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2023.3\bin\idea64.exe"
set "INTELLIJ_PATH_2=C:\Program Files\JetBrains\IntelliJ IDEA 2023.3\bin\idea64.exe"
set "INTELLIJ_PATH_3=C:\Program Files (x86)\JetBrains\IntelliJ IDEA Community Edition\bin\idea64.exe"

if exist "%INTELLIJ_PATH%" (
    echo Lancement d'IntelliJ IDEA...
    start "" "%INTELLIJ_PATH%" "%~dp0"
    goto end
)

if exist "%INTELLIJ_PATH_2%" (
    echo Lancement d'IntelliJ IDEA...
    start "" "%INTELLIJ_PATH_2%" "%~dp0"
    goto end
)

if exist "%INTELLIJ_PATH_3%" (
    echo Lancement d'IntelliJ IDEA...
    start "" "%INTELLIJ_PATH_3%" "%~dp0"
    goto end
)

echo IntelliJ IDEA n'est pas detecte dans les emplacements standards.
echo.
echo Veuillez :
echo 1. Ouvrir IntelliJ IDEA manuellement
echo 2. File ^> Open
echo 3. Selectionner ce dossier : %~dp0
echo.

:end
echo.
echo Consultez GUIDE_DEMARRAGE.md pour les instructions detaillees.
echo.
pause
