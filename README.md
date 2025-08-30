# BankMate - Bank Account Management System

A comprehensive banking application implemented in Java with extensive JUnit testing, following Object-Oriented Programming principles and Test-Driven Development practices.

## Features

### Core Banking Operations
- **Account Management**: Create, manage, and close different types of bank accounts
- **Deposits & Withdrawals**: Handle monetary transactions with proper validation
- **Money Transfers**: Transfer funds between accounts with overdraft protection
- **Interest Calculation**: Automatic interest application based on account type
- **Transaction History**: Complete audit trail of all account activities

### Account Types
- **Savings Account**: 2% interest rate, $500 minimum balance, $25 overdraft fee
- **Checking Account**: 0.1% interest rate, $500 overdraft limit, $35 overdraft fee  
- **Premium Account**: 3% interest rate, $1000 overdraft limit, no fees

### Advanced Features
- **Overdraft Protection**: Configurable limits and fees by account type
- **Transaction Tracking**: Detailed transaction history with timestamps
- **Bank Management**: Multi-account management with comprehensive reporting
- **Input Validation**: Robust error handling and data validation

## Project Structure

```
BankMate/
├── src/
│   ├── main/java/com/bankmate/
│   │   ├── BankAccount.java      # Core account operations
│   │   ├── Bank.java             # Bank management system
│   │   ├── Transaction.java      # Transaction record keeping
│   │   ├── TransactionType.java  # Transaction type enumeration
│   │   ├── AccountType.java      # Account type configuration
│   │   └── BankingApp.java       # Main application with CLI
│   └── test/java/com/bankmate/
│       ├── BankAccountTest.java  # BankAccount test suite (50+ tests)
│       ├── BankTest.java         # Bank management tests (40+ tests)
│       ├── TransactionTest.java  # Transaction tests (10+ tests)
│       ├── AccountTypeTest.java  # Account type tests (10+ tests)
│       └── TransactionTypeTest.java # Transaction type tests (6+ tests)
├── lib/                          # External libraries
├── README.md                     # This file
├── build.bat                     # Windows build script
└── run-tests.bat                 # Windows test execution script
```

## Skills Demonstrated

### Object-Oriented Programming
- **Encapsulation**: Private fields with controlled access through getters/setters
- **Inheritance**: Proper use of enums and class hierarchies
- **Polymorphism**: Different behavior based on account types
- **Abstraction**: Clean interfaces and separation of concerns

### Test-Driven Development
- **Comprehensive Coverage**: 5+ test cases per method
- **Edge Case Testing**: Boundary conditions and error scenarios
- **JUnit 5 Features**: Modern testing with annotations and assertions
- **Test Organization**: Logical grouping and descriptive naming

### Software Engineering Best Practices
- **Error Handling**: Proper exception handling and validation
- **Documentation**: JavaDoc comments and clear code structure
- **Code Quality**: Clean, readable, and maintainable code
- **Version Control Ready**: Proper project structure for Git

## Getting Started

### Prerequisites
- Java 8 or higher
- JUnit 5 library (included in lib/ directory)

### Building the Project

#### Windows:
```bash
# Compile all Java files
build.bat

# Run the main application
java -cp "src;lib/*" com.bankmate.BankingApp

# Run all tests
run-tests.bat
```

#### Linux/Mac:
```bash
# Compile all Java files
javac -cp "lib/*" -d . src/main/java/com/bankmate/*.java src/test/java/com/bankmate/*.java

# Run the main application
java -cp ".:lib/*" com.bankmate.BankingApp

# Run tests
java -cp ".:lib/*" org.junit.platform.console.ConsoleLauncher --scan-classpath
```

## Usage Examples

### Creating Accounts
```java
Bank bank = new Bank("MyBank");
BankAccount savings = bank.createAccount("John Doe", AccountType.SAVINGS, 1000.0);
BankAccount checking = bank.createAccount("Jane Smith", AccountType.CHECKING, 500.0);
```

### Performing Transactions
```java
// Deposit money
savings.deposit(250.0);

// Withdraw with overdraft protection
boolean success = checking.withdraw(600.0);

// Transfer between accounts
savings.transfer(checking, 200.0);

// Apply interest
savings.applyInterest();
```

### Transaction History
```java
// Get all transactions
List<Transaction> history = savings.getTransactionHistory();

// Get recent transactions
List<Transaction> recent = savings.getRecentTransactions(5);

// Get transaction count
int count = savings.getTransactionCount();
```

## Testing

The project includes over 100 test cases covering:

### BankAccount Tests (50+ tests)
- Constructor validation (6 tests)
- Deposit operations (5 tests)
- Withdrawal operations (5 tests)
- Transfer operations (5 tests)
- Interest calculations (5 tests)
- Account management (5 tests)
- Transaction history (5 tests)

### Bank Tests (40+ tests)
- Bank creation and management
- Account creation and retrieval
- Multi-account operations
- Statistics and reporting

### Supporting Class Tests (20+ tests)
- Transaction object validation
- Account type configurations
- Transaction type enumerations

### Test Categories
- **Unit Tests**: Individual method testing
- **Integration Tests**: Component interaction testing
- **Edge Cases**: Boundary and error condition testing
- **Business Logic**: Banking rule validation

## Key Learning Outcomes

1. **OOP Mastery**: Deep understanding of encapsulation, inheritance, and polymorphism
2. **Testing Expertise**: Comprehensive test suite development with JUnit 5
3. **Error Handling**: Robust exception handling and input validation
4. **Business Logic**: Real-world banking operations and constraints
5. **Code Organization**: Professional project structure and documentation
6. **Problem Solving**: Complex scenario handling and edge case management

## Extending the Project

### Potential Enhancements
- **Database Integration**: Persistent data storage
- **Web Interface**: REST API development
- **Security Features**: Authentication and authorization
- **Multi-Currency**: International banking support
- **Reporting**: Advanced analytics and reporting
- **Mobile App**: Android/iOS application development

## Author

Created as part of Java OOP and TDD learning curriculum, demonstrating professional software development practices and comprehensive testing methodologies.
