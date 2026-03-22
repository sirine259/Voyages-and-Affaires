@echo off
echo ========================================
echo TEST FORUM SERVICE - VOYAGES & AFFAIRES
echo ========================================
echo.

echo 🔧 Test de démarrage du Forum Service...
echo.

cd forum-service
if exist mvnw.cmd (
    echo Démarrage du Forum Service en cours...
    echo.
    mvnw.cmd spring-boot:run
) else (
    echo ⚠️  Maven wrapper non trouvé
    echo.
    echo Veuillez installer Maven ou utiliser l'IDE pour démarrer le service
)

echo.
echo ========================================
echo TEST TERMINÉ
echo ========================================
pause
