# Script de lancement de l'application Wedding Planner

Write-Host "=== Wedding Planner - Application JavaFX ===" -ForegroundColor Cyan
Write-Host ""

# Vérifier si Maven est installé
$mavenInstalled = $null -ne (Get-Command mvn -ErrorAction SilentlyContinue)

if ($mavenInstalled) {
    Write-Host "Maven détecté. Compilation et lancement de l'application..." -ForegroundColor Green
    mvn clean javafx:run
} else {
    Write-Host "Maven n'est pas installé." -ForegroundColor Yellow
    Write-Host ""
    Write-Host "Options :" -ForegroundColor Cyan
    Write-Host "1. Installez Maven depuis : https://maven.apache.org/download.cgi" -ForegroundColor White
    Write-Host "2. Ou utilisez IntelliJ IDEA pour compiler et lancer le projet" -ForegroundColor White
    Write-Host ""
    Write-Host "Avec IntelliJ IDEA :" -ForegroundColor Cyan
    Write-Host "  1. Ouvrez le projet" -ForegroundColor White
    Write-Host "  2. Attendez que Maven charge les dépendances" -ForegroundColor White
    Write-Host "  3. Exécutez: ui.WeddingPlannerApp" -ForegroundColor White
    Write-Host ""

    # Proposer d'ouvrir avec IntelliJ si disponible
    $intellijPath = "C:\Program Files\JetBrains\IntelliJ IDEA*\bin\idea64.exe"
    $intellijExe = Get-ChildItem -Path "C:\Program Files\JetBrains\" -Filter "idea64.exe" -Recurse -ErrorAction SilentlyContinue | Select-Object -First 1

    if ($intellijExe) {
        Write-Host "IntelliJ IDEA détecté. Voulez-vous ouvrir le projet ? (O/N)" -ForegroundColor Green
        $response = Read-Host
        if ($response -eq "O" -or $response -eq "o") {
            & $intellijExe.FullName $PSScriptRoot
        }
    }
}

Write-Host ""
Write-Host "Appuyez sur une touche pour quitter..." -ForegroundColor Gray
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
