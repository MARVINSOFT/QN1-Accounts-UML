/**
 * ACCOUNT ABSTRACT CLASS
 * =======================
 * Serves as the base class for all account types in the banking system.
 * Implements the Statement interface to provide statement generation.
 * 
 * Visibility: 
 * - # balance: protected (accessible to subclasses)
 * - + methods: public (accessible to all classes)
 * - - accountNo: private (encapsulated)
 */
package com.victoria.bank;

public abstract class Account implements Statement {
    
    // Private field - only accessible within this class
    private String accountNo;
    
    // Protected field - accessible to subclasses (SavingsAccount, CurrentAccount)
    protected double balance;
    
    /**
     * Constructor for Account
     * @param accountNo The unique account identifier
     * @param opening The initial deposit/opening balance
     */
    public Account(String accountNo, double opening) {
        this.accountNo = accountNo;
        this.balance = opening;
    }
    
    /**
     * Deposits a positive amount into the account
     * @param amount The amount to deposit (must be > 0)
     */
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("✅ Deposit successful: +$" + String.format("%.2f", amount) + 
                             " | Balance: $" + String.format("%.2f", this.balance));
        } else {
            System.out.println("❌ Error: Deposit amount must be greater than zero");
        }
    }
    
    /**
     * Abstract withdraw method - implementation forced in subclasses
     * @param amount The amount to withdraw
     * @return true if withdrawal was successful, false otherwise
     */
    public abstract boolean withdraw(double amount);
    
    /**
     * Gets the current account balance
     * @return The current balance as a double
     */
    public double getBalance() {
        return this.balance;
    }
    
    /**
     * Generates a statement with account number and balance
     * Overrides the interface method
     * @return Formatted statement string
     */
    @Override
    public String generateStatement() {
        return "📄 Account #" + accountNo + " | Balance: $" + String.format("%.2f", balance);
    }
    
    /**
     * Getter for account number (encapsulation)
     * @return The account number
     */
    public String getAccountNo() {
        return accountNo;
    }
}