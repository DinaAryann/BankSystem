/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

/**
 *
 * @author dinaa
 */
public class TestTransactions {
    public static void main(String[] args) {
      
        Transaction trans = new Transaction();
        
        // Test 1: Try a deposit for user ID 1
        // ADDED "Checking" as the second argument to match your new method
        boolean depSuccess = trans.processTransaction(1, "Checking", "Deposit", 100.0);
        System.out.println("Deposit Test: " + (depSuccess ? "Passed" : "Failed"));
        
        // Test 2: Try a transfer from user 1 to user 2
        // CHANGED: Use the correct method name 'processTransfer' (not processTransaction)
        boolean transSuccess = trans.processTransfer(1, 2, 50.0);
        System.out.println("Transfer Test: " + (transSuccess ? "Passed" : "Failed"));
    }
}
