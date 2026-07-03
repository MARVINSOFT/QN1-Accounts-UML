/**
 * CUSTOMER CLASS
 * ==============
 * Represents a bank customer with their account portfolio.
 * Relationship: Aggregation with Account (1 : 0..*)
 * 
 * Features:
 * - Customer can have multiple accounts (List<Account>)
 * - Can add accounts to their portfolio
 * - Calculates total worth across all accounts
 */
package com.victoria.bank;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    
    // Private fields - encapsulation
    private String name;
    private List<Account> accounts;
    
    /**
     * Constructor for Customer
     * @param name The customer's full name
     */
    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>(); // Initialize empty list
    }
    
    /**
     * Adds an account to the customer's portfolio
     * Implements the aggregation relationship (Customer contains Accounts)
     * @param a The Account to add
     */
    public void addAccount(Account a) {
        if (a != null) {
            this.accounts.add(a);
            System.out.println("📌 Account " + a.getAccountNo() + " added to customer: " + name);
        } else {
            System.out.println("❌ Error: Cannot add null account");
        }
    }
    
    /**
     * Calculates total net worth by summing all account balances
     * @return The total sum of all account balances
     */
    public double totalWorth() {
        double total = 0.0;
        for (Account account : accounts) {
            total += account.getBalance();
        }
        return total;
    }
    
    // Getters and utility methods
    public String getName() {
        return name;
    }
    
    public List<Account> getAccounts() {
        return accounts;
    }
    
    /**
     * Displays all account statements for this customer
     */
    public void displayAllStatements() {
        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("  📋 STATEMENTS FOR: " + name.toUpperCase());
        System.out.println("═══════════════════════════════════════════");
        
        if (accounts.isEmpty()) {
            System.out.println("  ❌ No accounts found for this customer.");
        } else {
            for (Account account : accounts) {
                System.out.println("  " + account.generateStatement());
            }
            System.out.println("───────────────────────────────────────────");
            System.out.println("  💰 TOTAL NET WORTH: $" + String.format("%.2f", totalWorth()));
        }
        System.out.println("═══════════════════════════════════════════\n");
    }
}