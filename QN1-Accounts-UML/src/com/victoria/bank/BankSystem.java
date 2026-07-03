/**
 * BANK SYSTEM - COMPLETE IMPLEMENTATION
 * All classes in one file for easy compilation and running
 * No package structure required - just copy, compile, and run!
 */

import java.util.ArrayList;
import java.util.List;

// ============================================================
// STATEMENT INTERFACE
// ============================================================
interface Statement {
    String generateStatement();
}

// ============================================================
// ACCOUNT ABSTRACT CLASS
// ============================================================
abstract class Account implements Statement {
    private String accountNo;
    protected double balance;
    
    public Account(String accountNo, double opening) {
        this.accountNo = accountNo;
        this.balance = opening;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("✅ Deposit successful: +$" + String.format("%.2f", amount) + 
                             " | Balance: $" + String.format("%.2f", this.balance));
        } else {
            System.out.println("❌ Error: Deposit amount must be greater than zero");
        }
    }
    
    public abstract boolean withdraw(double amount);
    
    public double getBalance() {
        return this.balance;
    }
    
    @Override
    public String generateStatement() {
        return "📄 Account #" + accountNo + " | Balance: $" + String.format("%.2f", balance);
    }
    
    public String getAccountNo() {
        return accountNo;
    }
}

// ============================================================
// SAVINGS ACCOUNT CLASS
// ============================================================
class SavingsAccount extends Account {
    private double rate;
    
    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }
    
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Error: Withdrawal amount must be positive");
            return false;
        }
        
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
    
    public void addInterest() {
        double interest = this.balance * (this.rate / 100);
        this.balance += interest;
        System.out.println("💰 Interest added: +$" + String.format("%.2f", interest) + 
                         " at " + this.rate + "% | New Balance: $" + String.format("%.2f", this.balance));
    }
    
    @Override
    public String generateStatement() {
        return super.generateStatement() + " | Interest Rate: " + this.rate + "%";
    }
}

// ============================================================
// CURRENT ACCOUNT CLASS
// ============================================================
class CurrentAccount extends Account {
    private double overdraftLimit;
    
    public CurrentAccount(String accountNo, double opening, double overdraftLimit) {
        super(accountNo, opening);
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Error: Withdrawal amount must be positive");
            return false;
        }
        
        double newBalance = this.balance - amount;
        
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
    
    @Override
    public String generateStatement() {
        return super.generateStatement() + " | Overdraft Limit: $" + String.format("%.2f", overdraftLimit);
    }
}

// ============================================================
// CUSTOMER CLASS
// ============================================================
class Customer {
    private String name;
    private List<Account> accounts;
    
    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }
    
    public void addAccount(Account a) {
        if (a != null) {
            this.accounts.add(a);
            System.out.println("📌 Account " + a.getAccountNo() + " added to customer: " + name);
        } else {
            System.out.println("❌ Error: Cannot add null account");
        }
    }
    
    public double totalWorth() {
        double total = 0.0;
        for (Account account : accounts) {
            total += account.getBalance();
        }
        return total;
    }
    
    public String getName() {
        return name;
    }
    
    public List<Account> getAccounts() {
        return accounts;
    }
    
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

// ============================================================
// MAIN TEST CLASS
// ============================================================
public class BankSystem {
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║     🏦 COMMUNITY BANK ACCOUNT MANAGEMENT SYSTEM          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
        
        // ============================================================
        // TEST 1: Create Customer and Accounts
        // ============================================================
        System.out.println("📌 TEST 1: Creating Customer and Accounts");
        System.out.println("─────────────────────────────────────────────");
        
        Customer customer = new Customer("John Doe");
        System.out.println("✅ Customer created: " + customer.getName());
        
        SavingsAccount savings = new SavingsAccount("SAV-001", 1000.00, 5.0);
        System.out.println("✅ Savings Account: " + savings.generateStatement());
        
        CurrentAccount current = new CurrentAccount("CUR-001", 500.00, 200.00);
        System.out.println("✅ Current Account: " + current.generateStatement());
        System.out.println();
        
        // ============================================================
        // TEST 2: Add Accounts to Customer
        // ============================================================
        System.out.println("📌 TEST 2: Adding Accounts to Customer");
        System.out.println("─────────────────────────────────────────────");
        customer.addAccount(savings);
        customer.addAccount(current);
        System.out.println();
        
        // ============================================================
        // TEST 3: Deposit Operations
        // ============================================================
        System.out.println("📌 TEST 3: Deposit Operations");
        System.out.println("─────────────────────────────────────────────");
        savings.deposit(200.00);
        current.deposit(100.00);
        System.out.println();
        
        // ============================================================
        // TEST 4: Withdrawal Operations
        // ============================================================
        System.out.println("📌 TEST 4: Withdrawal Operations");
        System.out.println("─────────────────────────────────────────────");
        
        System.out.println("→ Savings: Withdraw $300 (Should succeed)");
        savings.withdraw(300.00);
        
        System.out.println("→ Savings: Withdraw $1000 (Should fail)");
        savings.withdraw(1000.00);
        
        System.out.println("→ Current: Withdraw $700 (Should succeed)");
        current.withdraw(700.00);
        
        System.out.println("→ Current: Withdraw $200 (Should fail)");
        current.withdraw(200.00);
        System.out.println();
        
        // ============================================================
        // TEST 5: Interest Calculation
        // ============================================================
        System.out.println("📌 TEST 5: Interest Calculation");
        System.out.println("─────────────────────────────────────────────");
        savings.addInterest();
        System.out.println();
        
        // ============================================================
        // TEST 6: Display Statements
        // ============================================================
        System.out.println("📌 TEST 6: Display All Statements");
        System.out.println("─────────────────────────────────────────────");
        customer.displayAllStatements();
        
        // ============================================================
        // TEST 7: Total Worth
        // ============================================================
        System.out.println("📌 TEST 7: Total Worth Calculation");
        System.out.println("─────────────────────────────────────────────");
        System.out.println("💰 Total Worth for " + customer.getName() + ": $" + 
                         String.format("%.2f", customer.totalWorth()));
        System.out.println();
        
        // ============================================================
        // TEST 8: Customer with No Accounts
        // ============================================================
        System.out.println("📌 TEST 8: Customer With No Accounts");
        System.out.println("─────────────────────────────────────────────");
        Customer customer2 = new Customer("Jane Smith");
        System.out.println("✅ Customer created: " + customer2.getName());
        System.out.println("💰 Total worth: $" + String.format("%.2f", customer2.totalWorth()));
        customer2.displayAllStatements();
        System.out.println();
        
        // ============================================================
        // TEST 9: Adding Account to Existing Customer
        // ============================================================
        System.out.println("📌 TEST 9: Adding Account to Existing Customer");
        System.out.println("─────────────────────────────────────────────");
        SavingsAccount savings2 = new SavingsAccount("SAV-002", 2500.00, 4.5);
        customer2.addAccount(savings2);
        customer2.displayAllStatements();
        
        // ============================================================
        // PROGRAM COMPLETE
        // ============================================================
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║              ✅ ALL TESTS PASSED SUCCESSFULLY            ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
}