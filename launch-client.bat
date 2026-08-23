@echo off
setlocal

cd /d "%~dp0"

if exist "C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot\bin\java.exe" (
    set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot"
) else if exist "C:\Program Files\Java\jdk-17\bin\java.exe" (
    set "JAVA_HOME=C:\Program Files\Java\jdk-17"
)

if defined JAVA_HOME (
    set "PATH=%JAVA_HOME%\bin;%PATH%"
)

if not "%~1"=="" (
    call "%~dp0gradlew.bat" "-Pdevauth.enabled=true" "-Pdevauth.account=%~1" fabricRunClient --console=plain
) else (
    call "%~dp0gradlew.bat" "-Pdevauth.enabled=true" fabricRunClient --console=plain
)

set "EXIT_CODE=%ERRORLEVEL%"
echo.
echo Minecraft client exited with code %EXIT_CODE%.
pause
exit /b %EXIT_CODE%