@echo off
echo ===========================================
echo Running Recruitment Dashboard Tests...
echo ===========================================
echo.

REM Check if Maven is installed
mvn --version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven and add it to your PATH
    echo.
    pause
    exit /b 1
)

echo Maven found, running Recruitment Dashboard tests...
echo.

REM Create logs directory if not exists
if not exist "logs" mkdir logs

REM Run specific test class
mvn clean test -Dtest=RecruitmentDashboardTest

echo.
echo ===========================================
echo Recruitment Dashboard Tests completed!
echo ===========================================
echo.

REM Find the latest HTML report and open it
for /f "delims=" %%i in ('dir /b /od "test-output\ExtentReports\*.html" 2^>nul') do set "latest=%%i"

if defined latest (
    echo Opening test report: %latest%
    start "" "test-output\ExtentReports\%latest%"
) else (
    echo No HTML report found in test-output\ExtentReports\
    echo Check the logs directory for any errors
)

echo.
echo Press any key to exit...
pause >nul