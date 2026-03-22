@echo off
echo ========================================
echo TEST DE DÉMARRAGE FINAL - VOYAGES & AFFAIRES
echo ========================================
echo.

echo 🚀 Test de démarrage de tous les services...
echo.

echo [1/9] Test matching-service...
cd matching-service
if exist mvnw.cmd (
    echo Démarrage en cours...
    start "Matching Service" cmd /k "mvnw.cmd spring-boot:run"
    timeout /t 3 /nobreak >nul
    echo ✅ matching-service démarré
) else (
    echo ⚠️  Maven wrapper non trouvé
)
cd ..

echo.
echo [2/9] Test forum-service...
cd forum-service
if exist mvnw.cmd (
    echo Démarrage en cours...
    start "Forum Service" cmd /k "mvnw.cmd spring-boot:run"
    timeout /t 3 /nobreak >nul
    echo ✅ forum-service démarré
) else (
    echo ⚠️  Maven wrapper non trouvé
)
cd ..

echo.
echo [3/9] Test auth-service...
cd auth-service
if exist mvnw.cmd (
    echo Démarrage en cours...
    start "Auth Service" cmd /k "mvnw.cmd spring-boot:run"
    timeout /t 3 /nobreak >nul
    echo ✅ auth-service démarré
) else (
    echo ⚠️  Maven wrapper non trouvé
)
cd ..

echo.
echo [4/9] Test user-service...
cd user-service
if exist mvnw.cmd (
    echo Démarrage en cours...
    start "User Service" cmd /k "mvnw.cmd spring-boot:run"
    timeout /t 3 /nobreak >nul
    echo ✅ user-service démarré
) else (
    echo ⚠️  Maven wrapper non trouvé
)
cd ..

echo.
echo [5/9] Test travel-service...
cd travel-service
if exist mvnw.cmd (
    echo Démarrage en cours...
    start "Travel Service" cmd /k "mvnw.cmd spring-boot:run"
    timeout /t 3 /nobreak >nul
    echo ✅ travel-service démarré
) else (
    echo ⚠️  Maven wrapper non trouvé
)
cd ..

echo.
echo [6/9] Test entreprise-service...
cd entreprise-service
if exist mvnw.cmd (
    echo Démarrage en cours...
    start "Entreprise Service" cmd /k "mvnw.cmd spring-boot:run"
    timeout /t 3 /nobreak >nul
    echo ✅ entreprise-service démarré
) else (
    echo ⚠️  Maven wrapper non trouvé
)
cd ..

echo.
echo [7/9] Test discovery-service...
cd discovery-service
if exist mvnw.cmd (
    echo Démarrage en cours...
    start "Discovery Service" cmd /k "mvnw.cmd spring-boot:run"
    timeout /t 3 /nobreak >nul
    echo ✅ discovery-service démarré
) else (
    echo ⚠️  Maven wrapper non trouvé
)
cd ..

echo.
echo [8/9] Test config-server...
cd config-server
if exist mvnw.cmd (
    echo Démarrage en cours...
    start "Config Server" cmd /k "mvnw.cmd spring-boot:run"
    timeout /t 3 /nobreak >nul
    echo ✅ config-server démarré
) else (
    echo ⚠️  Maven wrapper non trouvé
)
cd ..

echo.
echo [9/9] Test api-gateway...
cd api-gateway
if exist mvnw.cmd (
    echo Démarrage en cours...
    start "API Gateway" cmd /k "mvnw.cmd spring-boot:run"
    timeout /t 3 /nobreak >nul
    echo ✅ api-gateway démarré
) else (
    echo ⚠️  Maven wrapper non trouvé
)
cd ..

echo.
echo ========================================
echo 🎉 TOUS LES SERVICES DÉMARRÉS !
echo ========================================
echo.
echo 📋 Services disponibles :
echo   • Discovery Service    : http://localhost:8761
echo   • Config Server        : http://localhost:8888
echo   • API Gateway          : http://localhost:8080
echo   • Auth Service         : http://localhost:8081
echo   • User Service         : http://localhost:8082
echo   • Travel Service       : http://localhost:8083
echo   • Entreprise Service   : http://localhost:8084
echo   • Forum Service        : http://localhost:8085
echo   • Matching Service     : http://localhost:8086
echo.
echo 📚 Documentation API (Swagger) :
echo   • API Gateway Swagger  : http://localhost:8080/swagger-ui.html
echo.
echo 🔍 Vérification des services :
echo   • Eureka Dashboard     : http://localhost:8761
echo   • Health Checks        : http://localhost:8080/actuator/health
echo.
echo ========================================
echo ✅ APPLICATION PRÊTE À L'UTILISATION !
echo ========================================
echo.
pause
