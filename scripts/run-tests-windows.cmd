@echo off
setlocal

REM Uso:
REM   scripts\run-tests-windows.cmd [API_KEY]
REM Si no pasas API_KEY, usa la gratuita por defecto: reqres-free-v1

set "API_KEY=%~1"
if "%API_KEY%"=="" set "API_KEY=reqres-free-v1"

echo ================================================
echo  Ejecutando pruebas (Maven + REST Assured)
echo  REQRES_API_KEY=%API_KEY%
echo ================================================
echo.

REM Ejecuta con salida normal (sin -q) y stacktraces completos
mvn clean test -DREQRES_API_KEY=%API_KEY% -DtrimStackTrace=false

echo.
echo Reportes generados en: target\surefire-reports
dir /b target\surefire-reports\*.txt 2>nul
echo.
pause
endlocal
