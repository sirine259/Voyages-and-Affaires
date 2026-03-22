@echo off
echo ========================================
echo   VOYAGES ^& AFFAIRES - START SERVICES
echo ========================================

echo.
echo Demarrage des services microservices...
echo.

echo 1. Demarrage de MySQL...
docker-compose up -d mysql

echo.
echo 2. Attente du demarrage de MySQL...
timeout /t 10 /nobreak

echo.
echo 3. Demarrage des services Spring Boot...
docker-compose up -d discovery-service

echo.
echo 4. Attente du demarrage du service discovery...
timeout /t 15 /nobreak

echo.
echo 5. Demarrage des autres services...
docker-compose up -d config-server api-gateway auth-service user-service travel-service entreprise-service forum-service matching-service

echo.
echo ========================================
echo   SERVICES DEMARRES AVEC SUCCES !
echo ========================================
echo.
echo URLs des services:
echo - Discovery Service: http://localhost:8761
echo - API Gateway: http://localhost:8080
echo - Auth Service: http://localhost:8081
echo - User Service: http://localhost:8082
echo - Travel Service: http://localhost:8083
echo - Entreprise Service: http://localhost:8084
echo - Forum Service: http://localhost:8085
echo - Matching Service: http://localhost:8086
echo.
echo Documentation Swagger:
echo - Forum API: http://localhost:8085/swagger-ui.html
echo - Matching API: http://localhost:8086/swagger-ui.html
echo.
echo Appuyez sur une touche pour continuer...
pause
