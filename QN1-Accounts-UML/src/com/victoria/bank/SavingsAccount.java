/**
 * SAVINGS ACCOUNT CLASS
 * =====================
 * Extends Account with specific savings account rules:
 * 1. Cannot withdraw below zero balance
 * 2. Earns interest at a specified rate
 * 3. Interest added through addInterest() method
 */
package com.victoria.bank;

public class SavingsAccount extends Account {
    
    // Rate stored as percentage (e.g., 5.0 for 5%)
    private double rate;
    
    /**
     * Constructor for SavingsAccount
     * @param accountNo Account identifier
     * @param opening Initial balance
     * @param rate Interest rate as percentage
     */
    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }
    
    /**
     * Withdraw from savings account
     * RULE: Balance must not go below zero
     * @param amount Amount to withdraw
     * @return true if successful, false if insufficient funds
     */
    @Override
    public boolean withdraw(double amount) {
        // Validate withdrawal amount
        if (amount <= 0) {
            System.out.println("❌ Error: Withdrawal amount must be positive");
            return false;
        }
        
        // Check if sufficient funds are available
        if (this.balance >= amount) {
            this.balance -= amount;
            System.out.println("✅ Withdrawal successful: -$" + String.format("%.2f", amount) + 
                             " | Balance: $" + String.format("%.2f", this.balance));
            return true;
        } else {
            System.out.println("❌ Insufficient funds! Need $" + String.format("%.2f", amount) + 
                             " | Available: $" + String.format("%.2f", this.balance));
            return false;
        }
    }
    
    /**
     * Adds interest to the account balance
     * Interest = balance * (rate / 100)
     */
    public void addInterest() {
        double interest = this.balance * (this.rate / 100);
        this.balance += interest;
        System.out.println("💰 Interest added: +$" + String.format("%.2f", interest) + 
                         " at " + this.rate + "% | New Balance: $" + String.format("%.2f", this.balance));
    }
    
    /**
     * Enhanced statement with interest rate information
     * @return Statement including interest rate
     */
    @Override
    public String generateStatement() {
        return super.generateStatement() + " | Interest Rate: " + this.rate + "%";
    }
}