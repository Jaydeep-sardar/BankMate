#!/bin/bash

echo "========================================"
echo "BankMate Banking System"
echo "========================================"

# Create build directory if it doesn't exist
mkdir -p build

# Compile all Java files
echo "Compiling Java files..."
javac -d build src/main/java/com/bankmate/*.java

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Compilation successful!"
echo ""

while true; do
    echo "Choose an option:"
    echo "1. Run Banking Application (Interactive)"
    echo "2. Run Banking Demo (Automated Demo)"
    echo "3. Run Test Suite (Manual Tests)"
    echo "4. Exit"
    echo ""
    read -p "Enter your choice (1-4): " choice

    case $choice in
        1)
            echo ""
            echo "========================================"
            echo "Starting Banking Application..."
            echo "========================================"
            java -cp build com.bankmate.BankingApp
            ;;
        2)
            echo ""
            echo "========================================"
            echo "Running Banking Demo..."
            echo "========================================"
            java -cp build com.bankmate.BankingDemo
            echo ""
            read -p "Press Enter to continue..."
            ;;
        3)
            echo ""
            echo "========================================"
            echo "Running Test Suite..."
            echo "========================================"
            java -cp build com.bankmate.TestRunner
            echo ""
            read -p "Press Enter to continue..."
            ;;
        4)
            echo "Thank you for using BankMate!"
            exit 0
            ;;
        *)
            echo "Invalid choice. Please try again."
            echo ""
            ;;
    esac
done
