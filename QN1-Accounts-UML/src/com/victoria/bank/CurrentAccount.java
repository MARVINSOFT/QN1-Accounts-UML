/**
 * CURRENT ACCOUNT CLASS
 * =====================
 * Extends Account with specific current account rules:
 * 1. Allows balance to go negative (overdraft)
 * 2. Overdraft is limited to a specified amount
 * 3. Cannot exceed overdraft limit
 */
package com.victoria.bank;

public class CurrentAccount extends Account {
    
    // Overdraft limit (positive value representing maximum negative balance allowed)
    private double overdraftLimit;
    
    /**
     * Constructor for CurrentAccount
     * @param accountNo Account identifier
     * @param opening Initial balance
     * @param overdraftLimit Maximum overdraft allowed (positive number)
     */
    public CurrentAccount(String accountNo, double opening, double overdraftLimit) {
        super(accountNo, opening);
        this.overdraftLimit = overdraftLimit;
    }
    
    /**
     * Withdraw from current account
     * RULE: Balance can go negative but not below -overdraftLimit
     * @param amount Amount to withdraw
     * @return true if successful, false if overdraft limit exceeded
     */
    @Override
    public boolean withdraw(double amount) {
        // Validate withdrawal amount
        if (amount <= 0) {
            System.out.println("❌ Error: Withdrawal amount must be positive");
            return false;
        }
        
        double newBalance = this.balance - amount;
        
        // Check if new balance would exceed overdraft limit
        // Example: if limit is 200, balance cannot go below -200
        if (newBalance >= -overdraftLimit) {
            this.balance = newBalance;
            System.out.println("✅ Withdrawal successful: -$" + String.format("%.2f", amount) + 
                             " | Balance: $" + String.format("%.2f", this.balance));
            return true;
        } else {
            System.out.println("❌ Overdraft limit exceeded! Limit: $" + String.format("%.2f", overdraftLimit) + 
                             " | Requested withdrawal would make balance: $" + String.format("%.2f", newBalance));
            return false;
        }
    }
    
    /**
     * Enhanced statement with overdraft limit information
     * @return Statement including overdraft limit
     */
    @Override
    public String generateStatement() {
        return super.generateStatement() + " | Overdraft Limit: $" + String.format("%.2f", overdraftLimit);
    }
}