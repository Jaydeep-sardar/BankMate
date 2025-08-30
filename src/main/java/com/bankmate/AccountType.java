package com.bankmate;

/**
 * Enumeration for different types of bank accounts
 */
public enum AccountType {
    SAVINGS("Savings Account", 0.02, 500.0, 25.0),
    CHECKING("Checking Account", 0.001, -500.0, 35.0),
    PREMIUM("Premium Account", 0.03, -1000.0, 0.0);

    private final String displayName;
    private final double interestRate;
    private final double overdraftLimit;
    private final double overdraftFee;

    AccountType(String displayName, double interestRate, double overdraftLimit, double overdraftFee) {
        this.displayName = displayName;
        this.interestRate = interestRate;
        this.overdraftLimit = overdraftLimit;
        this.overdraftFee = overdraftFee;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public double getOverdraftFee() {
        return overdraftFee;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
