#!/bin/bash

echo "Running BankMate Test Suite..."

# Check if build directory exists
if [ ! -d "build" ]; then
    echo "Build directory not found. Running build first..."
    chmod +x build.sh
    ./build.sh
fi

# Run all tests
echo ""
echo "====================================="
echo "Running JUnit 5 Test Suite"
echo "====================================="

java -cp "build:lib/*" org.junit.platform.console.ConsoleLauncher --scan-classpath --details=verbose

echo ""
echo "====================================="
echo "Test Execution Complete"
echo "====================================="
