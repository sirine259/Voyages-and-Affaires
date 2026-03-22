@echo off
echo ========================================
echo TEST DE COMPILATION FINAL - VOYAGES & AFFAIRES
echo ========================================
echo.

echo [1/9] Test matching-service...
cd matching-service
if exist mvnw.cmd (
    echo Compilation en cours...
    mvnw.cmd clean compile -q
    if %ERRORLEVEL% EQU 0 (
        echo ✅ matching-service: OK
    ) else (
        echo ❌ matching-service: ERREUR
    )
) else (
    echo ⚠️  Maven wrapper non trouvé, test ignoré
)
cd ..

echo.
echo [2/9] Test forum-service...
cd forum-service
if exist mvnw.cmd (
    echo Compilation en cours...
    mvnw.cmd clean compile -q
    if %ERRORLEVEL% EQU 0 (
        echo ✅ forum-service: OK
    ) else (
        echo ❌ forum-service: ERREUR
    )
) else (
    echo ⚠️  Maven wrapper non trouvé, test ignoré
)
cd ..

echo.
echo [3/9] Test auth-service...
cd auth-service
if exist mvnw.cmd (
    echo Compilation en cours...
    mvnw.cmd clean compile -q
    if %ERRORLEVEL% EQU 0 (
        echo ✅ auth-service: OK
    ) else (
        echo ❌ auth-service: ERREUR
    )
) else (
    echo ⚠️  Maven wrapper non trouvé, test ignoré
)
cd ..

echo.
echo [4/9] Test user-service...
cd user-service
if exist mvnw.cmd (
    echo Compilation en cours...
    mvnw.cmd clean compile -q
    if %ERRORLEVEL% EQU 0 (
        echo ✅ user-service: OK
    ) else (
        echo ❌ user-service: ERREUR
    )
) else (
    echo ⚠️  Maven wrapper non trouvé, test ignoré
)
cd ..

echo.
echo [5/9] Test travel-service...
cd travel-service
if exist mvnw.cmd (
    echo Compilation en cours...
    mvnw.cmd clean compile -q
    if %ERRORLEVEL% EQU 0 (
        echo ✅ travel-service: OK
    ) else (
        echo ❌ travel-service: ERREUR
    )
) else (
    echo ⚠️  Maven wrapper non trouvé, test ignoré
)
cd ..

echo.
echo [6/9] Test entreprise-service...
cd entreprise-service
if exist mvnw.cmd (
    echo Compilation en cours...
    mvnw.cmd clean compile -q
    if %ERRORLEVEL% EQU 0 (
        echo ✅ entreprise-service: OK
    ) else (
        echo ❌ entreprise-service: ERREUR
    )
) else (
    echo ⚠️  Maven wrapper non trouvé, test ignoré
)
cd ..

echo.
echo [7/9] Test discovery-service...
cd discovery-service
if exist mvnw.cmd (
    echo Compilation en cours...
    mvnw.cmd clean compile -q
    if %ERRORLEVEL% EQU 0 (
        echo ✅ discovery-service: OK
    ) else (
        echo ❌ discovery-service: ERREUR
    )
) else (
    echo ⚠️  Maven wrapper non trouvé, test ignoré
)
cd ..

echo.
echo [8/9] Test config-server...
cd config-server
if exist mvnw.cmd (
    echo Compilation en cours...
    mvnw.cmd clean compile -q
    if %ERRORLEVEL% EQU 0 (
        echo ✅ config-server: OK
    ) else (
        echo ❌ config-server: ERREUR
    )
) else (
    echo ⚠️  Maven wrapper non trouvé, test ignoré
)
cd ..

echo.
echo [9/9] Test api-gateway...
cd api-gateway
if exist mvnw.cmd (
    echo Compilation en cours...
    mvnw.cmd clean compile -q
    if %ERRORLEVEL% EQU 0 (
        echo ✅ api-gateway: OK
    ) else (
        echo ❌ api-gateway: ERREUR
    )
) else (
    echo ⚠️  Maven wrapper non trouvé, test ignoré
)
cd ..

echo.
echo ========================================
echo RÉSUMÉ DES CORRECTIONS APPLIQUÉES
echo ========================================
echo.
echo ✅ Versions Spring Boot/Cloud harmonisées
echo ✅ Conflits d'enums MatchStatus résolus
echo ✅ Annotations @EnableDiscoveryClient mises à jour
echo ✅ Conflits de beans Feign résolus
echo ✅ PostRepository corrigé
echo ✅ ForumService mis à jour
echo.
echo ========================================
echo TEST TERMINÉ
echo ========================================
echo.
echo Pour démarrer tous les services:
echo   start-services.bat
echo.
echo Pour arrêter tous les services:
echo   stop-services.bat
echo.
pause
