@echo off
echo Building BankMate Banking System...

:: Create build directory if it doesn't exist
if not exist "build" mkdir build

:: Download JUnit 5 if not present
if not exist "lib\junit-platform-console-standalone-1.10.0.jar" (
    echo Downloading JUnit 5...
    if not exist "lib" mkdir lib
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.0/junit-platform-console-standalone-1.10.0.jar' -OutFile 'lib\junit-platform-console-standalone-1.10.0.jar'"
)

:: Compile main classes
echo Compiling main classes...
javac -cp "lib\*" -d build src\main\java\com\bankmate\*.java

:: Compile test classes
echo Compiling test classes...
javac -cp "build;lib\*" -d build src\test\java\com\bankmate\*.java

if %ERRORLEVEL% == 0 (
    echo Build successful!
    echo.
    echo To run the application:
    echo java -cp "build;lib\*" com.bankmate.BankingApp
    echo.
    echo To run tests:
    echo java -cp "build;lib\*" org.junit.platform.console.ConsoleLauncher --scan-classpath
) else (
    echo Build failed!
)

pause
