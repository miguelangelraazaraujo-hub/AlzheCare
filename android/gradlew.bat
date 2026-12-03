@echo off
setlocal
set "ROOT=%~dp0"
for /f "tokens=1,* delims==" %%A in ('findstr /b "distributionUrl=" "%ROOT%gradle\wrapper\gradle-wrapper.properties"') do set "URL=%%B"
set "URL=%URL:\:=:%"
for %%F in ("%URL%") do set "ARCHIVE=%%~nxF"
set "VERSION=%ARCHIVE:-bin.zip=%"
if "%GRADLE_USER_HOME%"=="" set "GRADLE_USER_HOME=%USERPROFILE%\.gradle"
set "DIST=%GRADLE_USER_HOME%\wrapper\dists\%VERSION%\alzhecare"
set "GRADLE=%DIST%\%VERSION%\bin\gradle.bat"
if not exist "%GRADLE%" (
  if not exist "%DIST%" mkdir "%DIST%"
  powershell -NoProfile -ExecutionPolicy Bypass -Command "Invoke-WebRequest -Uri '%URL%' -OutFile '%DIST%\%ARCHIVE%'; Expand-Archive -Path '%DIST%\%ARCHIVE%' -DestinationPath '%DIST%' -Force"
)
call "%GRADLE%" -p "%ROOT%" %*
exit /b %ERRORLEVEL%
