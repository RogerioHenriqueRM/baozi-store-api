@echo off
setlocal
where mvn >nul 2>nul
if errorlevel 1 (
  echo Maven nao foi encontrado. Instale o Maven 3.9+ e configure a variavel PATH.
  echo Alternativa: abra a pasta no IntelliJ IDEA e execute BaoziStoreApiApplication.java.
  pause
  exit /b 1
)
echo Iniciando Baozi Store API em http://localhost:8080 ...
mvn spring-boot:run
pause
