@echo off
echo ========================================
echo   VOYAGES & AFFAIRES - STOP SERVICES
echo ========================================

echo.
echo Arret des services microservices...
echo.

docker-compose down

echo.
echo ========================================
echo   SERVICES ARRETES AVEC SUCCES !
echo ========================================
echo.
echo Appuyez sur une touche pour continuer...
pause
