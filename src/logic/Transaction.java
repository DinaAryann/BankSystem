/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
/**
 *
 * @author dinaa
 */
public class Transaction {
  // Process a Deposit or Withdrawal
  public boolean processTransaction(int userId, String accountType, String transactionType, double amount) {
        // Fix 1: Always trim input strings
        String cleanAccount = accountType.trim();
        String cleanTransType = transactionType.trim();
        
        String updateSql = "UPDATE accounts SET balance = balance + ? WHERE user_id = ? AND account_type = ?";
        if ("Withdrawal".equalsIgnoreCase(cleanTransType)) {
            updateSql = "UPDATE accounts SET balance = balance - ? WHERE user_id = ? AND account_type = ? AND balance >= ?";
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            int rows = 0;
            
            // 1. Perform the Update
            try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                ps.setDouble(1, amount);
                ps.setInt(2, userId);
                ps.setString(3, cleanAccount); // Use cleaned string
                if ("Withdrawal".equalsIgnoreCase(cleanTransType)) ps.setDouble(4, amount);
                
                rows = ps.executeUpdate();
                
                // Fix 2: Debugging - if rows is 0, the database couldn't find the user/account
                if (rows == 0) {
                    System.out.println("Transaction Failed: No account found for UserID " + userId + " and Type " + cleanAccount);
                }
            }

            // 2. Log the Transaction
            if (rows > 0) {
                String logSql = "INSERT INTO transactions (user_id, account_type, transaction_type, amount, transaction_date) VALUES (?, ?, ?, ?, NOW())";
                try (PreparedStatement psLog = conn.prepareStatement(logSql)) {
                    psLog.setInt(1, userId);
                    psLog.setString(2, cleanAccount);
                    psLog.setString(3, cleanTransType);
                    psLog.setDouble(4, amount);
                    psLog.executeUpdate();
                } catch (SQLException e) {
                    System.out.println("Log Error: " + e.getMessage());
                }
                return true;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean processTransfer(int senderId, int recipientId, double amount) {
        String deductSql = "UPDATE accounts SET balance = balance - ? WHERE user_id = ? AND account_type = 'Checking' AND balance >= ?";
        String creditSql = "UPDATE accounts SET balance = balance + ? WHERE user_id = ? AND account_type = 'Checking'";

        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            // 1. Deduct from Sender
            try (PreparedStatement psDeduct = conn.prepareStatement(deductSql)) {
                psDeduct.setDouble(1, amount);
                psDeduct.setInt(2, senderId);
                psDeduct.setDouble(3, amount);
                if (psDeduct.executeUpdate() == 0) throw new SQLException("Insufficient funds or account not found.");
            }

            // 2. Credit to Recipient
            try (PreparedStatement psCredit = conn.prepareStatement(creditSql)) {
                psCredit.setDouble(1, amount);
                psCredit.setInt(2, recipientId);
                if (psCredit.executeUpdate() == 0) throw new SQLException("Recipient not found.");
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            System.out.println("Transfer Error: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) try { conn.setAutoCommit(true); } catch (SQLException ex) { ex.printStackTrace(); }
        }
    }
}