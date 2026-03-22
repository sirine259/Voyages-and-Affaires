@echo off
echo Testing compilation of all services...
echo.

echo Testing matching-service...
cd matching-service
if exist mvnw.cmd (
    mvnw.cmd clean compile
) else (
    echo Maven wrapper not found, skipping compilation test
)
cd ..

echo.
echo Testing forum-service...
cd forum-service
if exist mvnw.cmd (
    mvnw.cmd clean compile
) else (
    echo Maven wrapper not found, skipping compilation test
)
cd ..

echo.
echo Testing auth-service...
cd auth-service
if exist mvnw.cmd (
    mvnw.cmd clean compile
) else (
    echo Maven wrapper not found, skipping compilation test
)
cd ..

echo.
echo Testing user-service...
cd user-service
if exist mvnw.cmd (
    mvnw.cmd clean compile
) else (
    echo Maven wrapper not found, skipping compilation test
)
cd ..

echo.
echo Testing travel-service...
cd travel-service
if exist mvnw.cmd (
    mvnw.cmd clean compile
) else (
    echo Maven wrapper not found, skipping compilation test
)
cd ..

echo.
echo Testing entreprise-service...
cd entreprise-service
if exist mvnw.cmd (
    mvnw.cmd clean compile
) else (
    echo Maven wrapper not found, skipping compilation test
)
cd ..

echo.
echo Testing discovery-service...
cd discovery-service
if exist mvnw.cmd (
    mvnw.cmd clean compile
) else (
    echo Maven wrapper not found, skipping compilation test
)
cd ..

echo.
echo Testing config-server...
cd config-server
if exist mvnw.cmd (
    mvnw.cmd clean compile
) else (
    echo Maven wrapper not found, skipping compilation test
)
cd ..

echo.
echo Testing api-gateway...
cd api-gateway
if exist mvnw.cmd (
    mvnw.cmd clean compile
) else (
    echo Maven wrapper not found, skipping compilation test
)
cd ..

echo.
echo Compilation test completed!
pause
