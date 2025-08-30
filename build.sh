#!/bin/bash

echo "Building BankMate Banking System..."

# Create build directory if it doesn't exist
mkdir -p build

# Download JUnit 5 if not present
if [ ! -f "lib/junit-platform-console-standalone-1.10.0.jar" ]; then
    echo "Downloading JUnit 5..."
    mkdir -p lib
    curl -L "https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.0/junit-platform-console-standalone-1.10.0.jar" -o "lib/junit-platform-console-standalone-1.10.0.jar"
fi

# Compile main classes
echo "Compiling main classes..."
javac -cp "lib/*" -d build src/main/java/com/bankmate/*.java

# Compile test classes
echo "Compiling test classes..."
javac -cp "build:lib/*" -d build src/test/java/com/bankmate/*.java

if [ $? -eq 0 ]; then
    echo "Build successful!"
    echo ""
    echo "To run the application:"
    echo "java -cp \"build:lib/*\" com.bankmate.BankingApp"
    echo ""
    echo "To run tests:"
    echo "java -cp \"build:lib/*\" org.junit.platform.console.ConsoleLauncher --scan-classpath"
else
    echo "Build failed!"
fi
