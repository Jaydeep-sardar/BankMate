package com.bankmate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for AccountType enum
 */
class AccountTypeTest {

    @Test
    @DisplayName("Account Type Values - All enum values exist")
    void testAccountTypeValues() {
        AccountType[] types = AccountType.values();
        assertEquals(3, types.length);
        
        assertEquals(AccountType.SAVINGS, types[0]);
        assertEquals(AccountType.CHECKING, types[1]);
        assertEquals(AccountType.PREMIUM, types[2]);
    }

    @Test
    @DisplayName("Savings Account - Properties verification")
    void testSavingsAccountProperties() {
        AccountType savings = AccountType.SAVINGS;
        
        assertEquals("Savings Account", savings.getDisplayName());
        assertEquals(0.02, savings.getInterestRate(), 0.001);
        assertEquals(500.0, savings.getOverdraftLimit(), 0.01);
        assertEquals(25.0, savings.getOverdraftFee(), 0.01);
    }

    @Test
    @DisplayName("Checking Account - Properties verification")
    void testCheckingAccountProperties() {
        AccountType checking = AccountType.CHECKING;
        
        assertEquals("Checking Account", checking.getDisplayName());
        assertEquals(0.001, checking.getInterestRate(), 0.0001);
        assertEquals(-500.0, checking.getOverdraftLimit(), 0.01);
        assertEquals(35.0, checking.getOverdraftFee(), 0.01);
    }

    @Test
    @DisplayName("Premium Account - Properties verification")
    void testPremiumAccountProperties() {
        AccountType premium = AccountType.PREMIUM;
        
        assertEquals("Premium Account", premium.getDisplayName());
        assertEquals(0.03, premium.getInterestRate(), 0.001);
        assertEquals(-1000.0, premium.getOverdraftLimit(), 0.01);
        assertEquals(0.0, premium.getOverdraftFee(), 0.01);
    }

    @Test
    @DisplayName("toString - Returns display name")
    void testToString() {
        assertEquals("Savings Account", AccountType.SAVINGS.toString());
        assertEquals("Checking Account", AccountType.CHECKING.toString());
        assertEquals("Premium Account", AccountType.PREMIUM.toString());
    }

    @Test
    @DisplayName("Interest Rates - Different rates for different types")
    void testInterestRates() {
        assertTrue(AccountType.PREMIUM.getInterestRate() > AccountType.SAVINGS.getInterestRate());
        assertTrue(AccountType.SAVINGS.getInterestRate() > AccountType.CHECKING.getInterestRate());
    }

    @Test
    @DisplayName("Overdraft Limits - Checking allows overdraft")
    void testOverdraftLimits() {
        assertTrue(AccountType.SAVINGS.getOverdraftLimit() >= 0);
        assertTrue(AccountType.CHECKING.getOverdraftLimit() < 0);
        assertTrue(AccountType.PREMIUM.getOverdraftLimit() < 0);
        assertTrue(AccountType.PREMIUM.getOverdraftLimit() < AccountType.CHECKING.getOverdraftLimit());
    }

    @Test
    @DisplayName("Overdraft Fees - Premium has no fees")
    void testOverdraftFees() {
        assertEquals(0.0, AccountType.PREMIUM.getOverdraftFee(), 0.01);
        assertTrue(AccountType.CHECKING.getOverdraftFee() > 0);
        assertTrue(AccountType.SAVINGS.getOverdraftFee() > 0);
    }

    @Test
    @DisplayName("Enum comparison - valueOf works correctly")
    void testValueOf() {
        assertEquals(AccountType.SAVINGS, AccountType.valueOf("SAVINGS"));
        assertEquals(AccountType.CHECKING, AccountType.valueOf("CHECKING"));
        assertEquals(AccountType.PREMIUM, AccountType.valueOf("PREMIUM"));
    }

    @Test
    @DisplayName("Enum comparison - Invalid valueOf throws exception")
    void testInvalidValueOf() {
        assertThrows(IllegalArgumentException.class, () -> 
            AccountType.valueOf("INVALID"));
    }
}
