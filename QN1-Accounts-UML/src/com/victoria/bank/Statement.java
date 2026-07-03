/**
 * STATEMENT INTERFACE
 * ===================
 * Defines the contract for generating account statements.
 * Any class implementing this interface must provide a 
 * generateStatement() method implementation.
 */
package com.victoria.bank;

public interface Statement {
    
    /**
     * Generates a formatted statement containing account information
     * @return A String representation of the account statement
     */
    String generateStatement();
}