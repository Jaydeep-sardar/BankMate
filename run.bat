@echo off
echo ========================================
echo BankMate Banking System
echo ========================================

:: Create build directory if it doesn't exist
if not exist "build" mkdir build

:: Compile all Java files
echo Compiling Java files...
javac -d build src\main\java\com\bankmate\*.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.

:menu
echo Choose an option:
echo 1. Run Banking Application (Interactive)
echo 2. Run Banking Demo (Automated Demo)
echo 3. Run Test Suite (Manual Tests)
echo 4. Exit
echo.
set /p choice="Enter your choice (1-4): "

if "%choice%"=="1" goto run_app
if "%choice%"=="2" goto run_demo
if "%choice%"=="3" goto run_tests
if "%choice%"=="4" goto exit
echo Invalid choice. Please try again.
echo.
goto menu

:run_app
echo.
echo ========================================
echo Starting Banking Application...
echo ========================================
java -cp build com.bankmate.BankingApp
goto menu

:run_demo
echo.
echo ========================================
echo Running Banking Demo...
echo ========================================
java -cp build com.bankmate.BankingDemo
echo.
pause
goto menu

:run_tests
echo.
echo ========================================
echo Running Test Suite...
echo ========================================
java -cp build com.bankmate.TestRunner
echo.
pause
goto menu

:exit
echo Thank you for using BankMate!
pause
