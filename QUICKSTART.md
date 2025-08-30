# BankMate Quick Start Guide

## 🚀 Quick Start (Windows)

1. **Run the application immediately:**
   ```cmd
   run.bat
   ```

2. **Choose from the menu:**
   - Option 1: Interactive Banking Application
   - Option 2: Automated Demo
   - Option 3: Test Suite (100+ tests)

## 🚀 Quick Start (Linux/Mac)

1. **Make the script executable and run:**
   ```bash
   chmod +x run.sh
   ./run.sh
   ```

## 📁 What You Get

### ✅ Complete Banking System
- **5 Core Classes**: BankAccount, Bank, Transaction, AccountType, TransactionType
- **3 Account Types**: Savings (2% interest), Checking (overdraft), Premium (3% interest, no fees)
- **Full Transaction Support**: Deposits, withdrawals, transfers, interest calculation
- **Overdraft Protection**: Configurable limits and fees by account type

### ✅ Comprehensive Testing
- **100+ Test Cases**: 5+ tests per method as requested
- **5 Test Classes**: Complete JUnit 5 test suite
- **Manual Test Runner**: Works without JUnit setup
- **Edge Case Coverage**: Error conditions, boundary testing

### ✅ Professional Features
- **Transaction History**: Complete audit trail with timestamps
- **Input Validation**: Robust error handling
- **Business Rules**: Real banking logic and constraints
- **Clean Code**: Well-documented, OOP principles

## 🎯 Key Features Demonstrated

### Object-Oriented Programming
- ✅ **Encapsulation**: Private fields with controlled access
- ✅ **Inheritance**: Enum hierarchies and class relationships
- ✅ **Polymorphism**: Different behavior by account type
- ✅ **Abstraction**: Clean interfaces and separation of concerns

### Test-Driven Development
- ✅ **JUnit 5**: Modern testing framework
- ✅ **5+ Tests per Method**: As specifically requested
- ✅ **Edge Cases**: Boundary and error condition testing
- ✅ **Test Organization**: Logical grouping with clear naming

## 📊 Project Stats

- **Source Files**: 10 Java classes
- **Test Cases**: 100+ comprehensive tests
- **Code Coverage**: All major methods tested 5+ times
- **Documentation**: JavaDoc comments throughout
- **Error Handling**: Robust validation and exception handling

## 🔧 Advanced Usage

### With JUnit 5 (Optional)
If you want to run the full JUnit test suite:

1. **Windows**: Run `build.bat` (auto-downloads JUnit)
2. **Linux/Mac**: Run `build.sh` (requires curl)
3. **Run tests**: `run-tests.bat` or `run-tests.sh`

### Manual Testing
The `TestRunner` class provides comprehensive testing without external dependencies:
```bash
java -cp build com.bankmate.TestRunner
```

## 💡 Learning Outcomes

This project demonstrates:
- **Banking Domain Logic**: Real-world business requirements
- **Error Handling**: Comprehensive validation and exception management  
- **Data Structures**: Collections, enums, and object relationships
- **Testing Strategies**: Unit testing, integration testing, edge cases
- **Code Organization**: Professional project structure
- **Documentation**: Clear comments and README files

## 🎓 Extension Ideas

- Add database persistence
- Create REST API endpoints
- Implement user authentication
- Add multi-currency support
- Create mobile app interface
- Add reporting and analytics

---

**Ready to explore? Just run `run.bat` (Windows) or `./run.sh` (Linux/Mac) and choose option 2 for the automated demo!**
