@echo off
echo Running BankMate Test Suite...

:: Check if build directory exists
if not exist "build" (
    echo Build directory not found. Running build first...
    call build.bat
)

:: Run all tests
echo.
echo =====================================
echo Running JUnit 5 Test Suite
echo =====================================

java -cp "build;lib\*" org.junit.platform.console.ConsoleLauncher --scan-classpath --details=verbose

echo.
echo =====================================
echo Test Execution Complete
echo =====================================

pause
