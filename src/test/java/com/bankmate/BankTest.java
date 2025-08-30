package com.bankmate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * Comprehensive test suite for Bank class
 */
class BankTest {

    private Bank bank;
    private BankAccount testAccount1;
    private BankAccount testAccount2;

    @BeforeEach
    void setUp() {
        bank = new Bank("Test Bank");
        testAccount1 = bank.createAccount("John Doe", AccountType.SAVINGS, 1000.0);
        testAccount2 = bank.createAccount("Jane Smith", AccountType.CHECKING, 500.0);
    }

    // Constructor Tests
    @Test
    @DisplayName("Constructor - Valid bank creation")
    void testValidBankCreation() {
        Bank newBank = new Bank("My Bank");
        assertEquals("My Bank", newBank.getBankName());
        assertEquals(0, newBank.getTotalAccountCount());
        assertEquals(0, newBank.getActiveAccountCount());
    }

    @Test
    @DisplayName("Constructor - Null bank name throws exception")
    void testBankCreationNullName() {
        assertThrows(IllegalArgumentException.class, () -> new Bank(null));
    }

    @Test
    @DisplayName("Constructor - Empty bank name throws exception")
    void testBankCreationEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> new Bank("   "));
    }

    @Test
    @DisplayName("Constructor - Bank name trimmed correctly")
    void testBankNameTrimming() {
        Bank newBank = new Bank("  Test Bank  ");
        assertEquals("Test Bank", newBank.getBankName());
    }

    @Test
    @DisplayName("Constructor - Initial state verification")
    void testInitialBankState() {
        Bank newBank = new Bank("Empty Bank");
        assertEquals(0, newBank.getTotalAccountCount());
        assertEquals(0, newBank.getActiveAccountCount());
        assertEquals(0.0, newBank.getTotalDeposits(), 0.01);
        assertTrue(newBank.getAllAccounts().isEmpty());
    }

    // Create Account Tests
    @Test
    @DisplayName("Create Account - Valid account with initial balance")
    void testCreateAccountWithBalance() {
        BankAccount account = bank.createAccount("Alice Brown", AccountType.PREMIUM, 2000.0);
        
        assertNotNull(account);
        assertEquals("Alice Brown", account.getAccountHolderName());
        assertEquals(AccountType.PREMIUM, account.getAccountType());
        assertEquals(2000.0, account.getBalance(), 0.01);
        assertTrue(account.isActive());
        assertEquals(3, bank.getTotalAccountCount()); // 2 from setup + 1 new
    }

    @Test
    @DisplayName("Create Account - Valid account without initial balance")
    void testCreateAccountWithoutBalance() {
        BankAccount account = bank.createAccount("Bob Wilson", AccountType.SAVINGS);
        
        assertNotNull(account);
        assertEquals("Bob Wilson", account.getAccountHolderName());
        assertEquals(AccountType.SAVINGS, account.getAccountType());
        assertEquals(0.0, account.getBalance(), 0.01);
        assertTrue(account.isActive());
    }

    @Test
    @DisplayName("Create Account - Multiple accounts for same person")
    void testCreateMultipleAccountsSamePerson() {
        BankAccount savings = bank.createAccount("Charlie Green", AccountType.SAVINGS, 1000.0);
        BankAccount checking = bank.createAccount("Charlie Green", AccountType.CHECKING, 500.0);
        
        assertNotEquals(savings.getAccountNumber(), checking.getAccountNumber());
        assertEquals("Charlie Green", savings.getAccountHolderName());
        assertEquals("Charlie Green", checking.getAccountHolderName());
        assertEquals(4, bank.getTotalAccountCount());
    }

    @Test
    @DisplayName("Create Account - Null name throws exception")
    void testCreateAccountNullName() {
        assertThrows(IllegalArgumentException.class, () -> 
            bank.createAccount(null, AccountType.SAVINGS, 100.0));
    }

    @Test
    @DisplayName("Create Account - Account added to bank registry")
    void testAccountAddedToRegistry() {
        BankAccount account = bank.createAccount("Test User", AccountType.SAVINGS, 100.0);
        
        BankAccount retrieved = bank.getAccount(account.getAccountNumber());
        assertSame(account, retrieved);
    }

    // Get Account Tests
    @Test
    @DisplayName("Get Account - Retrieve existing account")
    void testGetExistingAccount() {
        BankAccount retrieved = bank.getAccount(testAccount1.getAccountNumber());
        assertSame(testAccount1, retrieved);
    }

    @Test
    @DisplayName("Get Account - Non-existent account returns null")
    void testGetNonExistentAccount() {
        BankAccount retrieved = bank.getAccount("INVALID_ACCOUNT_NUMBER");
        assertNull(retrieved);
    }

    @Test
    @DisplayName("Get Account - Null account number returns null")
    void testGetAccountNullNumber() {
        BankAccount retrieved = bank.getAccount(null);
        assertNull(retrieved);
    }

    @Test
    @DisplayName("Get Account - Empty account number returns null")
    void testGetAccountEmptyNumber() {
        BankAccount retrieved = bank.getAccount("");
        assertNull(retrieved);
    }

    @Test
    @DisplayName("Get Account - Case sensitive account number")
    void testGetAccountCaseSensitive() {
        String accountNumber = testAccount1.getAccountNumber();
        BankAccount retrieved = bank.getAccount(accountNumber.toLowerCase());
        assertNull(retrieved); // Should be case sensitive
    }

    // Get Accounts By Holder Tests
    @Test
    @DisplayName("Get Accounts By Holder - Single account holder")
    void testGetAccountsBySingleHolder() {
        List<BankAccount> accounts = bank.getAccountsByHolder("John Doe");
        assertEquals(1, accounts.size());
        assertEquals(testAccount1, accounts.get(0));
    }

    @Test
    @DisplayName("Get Accounts By Holder - Multiple accounts same holder")
    void testGetAccountsByMultipleHolder() {
        bank.createAccount("John Doe", AccountType.CHECKING, 300.0);
        bank.createAccount("John Doe", AccountType.PREMIUM, 1500.0);
        
        List<BankAccount> accounts = bank.getAccountsByHolder("John Doe");
        assertEquals(3, accounts.size());
        
        for (BankAccount account : accounts) {
            assertEquals("John Doe", account.getAccountHolderName());
        }
    }

    @Test
    @DisplayName("Get Accounts By Holder - No accounts found")
    void testGetAccountsByHolderNotFound() {
        List<BankAccount> accounts = bank.getAccountsByHolder("Non Existent");
        assertTrue(accounts.isEmpty());
    }

    @Test
    @DisplayName("Get Accounts By Holder - Case insensitive search")
    void testGetAccountsByHolderCaseInsensitive() {
        List<BankAccount> accounts = bank.getAccountsByHolder("john doe");
        assertEquals(1, accounts.size());
        assertEquals(testAccount1, accounts.get(0));
    }

    @Test
    @DisplayName("Get Accounts By Holder - Null name returns empty list")
    void testGetAccountsByHolderNull() {
        List<BankAccount> accounts = bank.getAccountsByHolder(null);
        assertTrue(accounts.isEmpty());
    }

    // Remove Account Tests
    @Test
    @DisplayName("Remove Account - Successfully remove closed account")
    void testRemoveClosedAccount() {
        // Empty and close the account
        testAccount1.withdraw(1000.0);
        testAccount1.closeAccount();
        
        boolean removed = bank.removeAccount(testAccount1.getAccountNumber());
        assertTrue(removed);
        assertEquals(1, bank.getTotalAccountCount());
        assertNull(bank.getAccount(testAccount1.getAccountNumber()));
    }

    @Test
    @DisplayName("Remove Account - Cannot remove active account")
    void testRemoveActiveAccount() {
        boolean removed = bank.removeAccount(testAccount1.getAccountNumber());
        assertFalse(removed);
        assertEquals(2, bank.getTotalAccountCount());
        assertNotNull(bank.getAccount(testAccount1.getAccountNumber()));
    }

    @Test
    @DisplayName("Remove Account - Non-existent account returns false")
    void testRemoveNonExistentAccount() {
        boolean removed = bank.removeAccount("INVALID_ACCOUNT");
        assertFalse(removed);
        assertEquals(2, bank.getTotalAccountCount());
    }

    @Test
    @DisplayName("Remove Account - Null account number returns false")
    void testRemoveAccountNull() {
        boolean removed = bank.removeAccount(null);
        assertFalse(removed);
    }

    @Test
    @DisplayName("Remove Account - Account with balance cannot be removed")
    void testRemoveAccountWithBalance() {
        testAccount1.closeAccount(); // This should fail due to balance
        boolean removed = bank.removeAccount(testAccount1.getAccountNumber());
        assertFalse(removed); // Account still active due to failed close
    }

    // Apply Interest Tests
    @Test
    @DisplayName("Apply Interest - Interest applied to all active accounts")
    void testApplyInterestToAllAccounts() {
        double initialBalance1 = testAccount1.getBalance();
        double initialBalance2 = testAccount2.getBalance();
        
        bank.applyInterestToAllAccounts();
        
        double expectedInterest1 = initialBalance1 * AccountType.SAVINGS.getInterestRate();
        double expectedInterest2 = initialBalance2 * AccountType.CHECKING.getInterestRate();
        
        assertEquals(initialBalance1 + expectedInterest1, testAccount1.getBalance(), 0.01);
        assertEquals(initialBalance2 + expectedInterest2, testAccount2.getBalance(), 0.01);
    }

    @Test
    @DisplayName("Apply Interest - No interest to closed accounts")
    void testApplyInterestExcludesClosedAccounts() {
        // Close one account
        testAccount1.withdraw(1000.0);
        testAccount1.closeAccount();
        
        double balance2Initial = testAccount2.getBalance();
        bank.applyInterestToAllAccounts();
        
        // Closed account balance unchanged, active account gets interest
        assertEquals(0.0, testAccount1.getBalance(), 0.01);
        assertTrue(testAccount2.getBalance() > balance2Initial);
    }

    @Test
    @DisplayName("Apply Interest - Empty bank handles gracefully")
    void testApplyInterestEmptyBank() {
        Bank emptyBank = new Bank("Empty Bank");
        assertDoesNotThrow(() -> emptyBank.applyInterestToAllAccounts());
    }

    @Test
    @DisplayName("Apply Interest - Accounts with negative balance excluded")
    void testApplyInterestNegativeBalance() {
        // Create account with overdraft capability
        testAccount2.withdraw(600.0); // Goes negative with fee
        double negativeBalance = testAccount2.getBalance();
        
        bank.applyInterestToAllAccounts();
        
        // Negative balance account should not receive interest
        assertEquals(negativeBalance, testAccount2.getBalance(), 0.01);
    }

    @Test
    @DisplayName("Apply Interest - Multiple interest applications")
    void testMultipleInterestApplications() {
        double initialBalance = testAccount1.getBalance();
        
        bank.applyInterestToAllAccounts();
        double balanceAfterFirst = testAccount1.getBalance();
        
        bank.applyInterestToAllAccounts();
        double balanceAfterSecond = testAccount1.getBalance();
        
        assertTrue(balanceAfterFirst > initialBalance);
        assertTrue(balanceAfterSecond > balanceAfterFirst);
    }

    // Bank Statistics Tests
    @Test
    @DisplayName("Bank Statistics - Total account count")
    void testTotalAccountCount() {
        assertEquals(2, bank.getTotalAccountCount());
        
        bank.createAccount("New User", AccountType.SAVINGS);
        assertEquals(3, bank.getTotalAccountCount());
    }

    @Test
    @DisplayName("Bank Statistics - Active account count")
    void testActiveAccountCount() {
        assertEquals(2, bank.getActiveAccountCount());
        
        testAccount1.withdraw(1000.0);
        testAccount1.closeAccount();
        assertEquals(1, bank.getActiveAccountCount());
    }

    @Test
    @DisplayName("Bank Statistics - Total deposits calculation")
    void testTotalDeposits() {
        double expectedTotal = testAccount1.getBalance() + testAccount2.getBalance();
        assertEquals(expectedTotal, bank.getTotalDeposits(), 0.01);
    }

    @Test
    @DisplayName("Bank Statistics - Total deposits excludes negative balances")
    void testTotalDepositsExcludesNegative() {
        testAccount2.withdraw(600.0); // Goes negative
        double expectedTotal = testAccount1.getBalance(); // Only positive balance
        assertEquals(expectedTotal, bank.getTotalDeposits(), 0.01);
    }

    @Test
    @DisplayName("Bank Statistics - Get all accounts")
    void testGetAllAccounts() {
        List<BankAccount> allAccounts = bank.getAllAccounts();
        assertEquals(2, allAccounts.size());
        assertTrue(allAccounts.contains(testAccount1));
        assertTrue(allAccounts.contains(testAccount2));
    }

    // toString Tests
    @Test
    @DisplayName("ToString - Proper format")
    void testToStringFormat() {
        String bankString = bank.toString();
        assertTrue(bankString.contains("Test Bank"));
        assertTrue(bankString.contains("Total Accounts: 2"));
        assertTrue(bankString.contains("Active: 2"));
    }

    @Test
    @DisplayName("ToString - Reflects account state changes")
    void testToStringWithStateChanges() {
        testAccount1.withdraw(1000.0);
        testAccount1.closeAccount();
        
        String bankString = bank.toString();
        assertTrue(bankString.contains("Total Accounts: 2"));
        assertTrue(bankString.contains("Active: 1"));
    }
}
