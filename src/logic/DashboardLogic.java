/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author dinaa
 */
public class DashboardLogic {
 // Pulls both checking and savings balances at once into an array
    public boolean processTransfer(int userId, double amount) {
    // Simple update: Deduct from Checking account
   String sql = "UPDATE accounts SET balance = balance - ? WHERE user_id = ? AND account_type = 'Checking'";
    
    try (java.sql.Connection conn = DatabaseConnection.getConnection();
         java.sql.PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setDouble(1, amount);
        stmt.setInt(2, userId);
        
        int updated = stmt.executeUpdate();
        return updated > 0; // Returns true if the update happened
        
    } catch (java.sql.SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    public double[] getUserBalances(int userId) {
        double[] balances = new double[2]; // balances[0] = Checking, balances[1] = Savings
        balances[0] = 0.0;
        balances[1] = 0.0;

       String sql = "SELECT account_type, balance FROM accounts WHERE user_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String type = rs.getString("account_type");
                    double bal = rs.getDouble("balance");
                    
                    if ("Checking".equalsIgnoreCase(type)) {
                        balances[0] = bal;
                    } else if ("Savings".equalsIgnoreCase(type)) {
                        balances[1] = bal;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return balances;
    }
  public java.util.ArrayList<Object[]> getRecentTransactions(int userId) {
    java.util.ArrayList<Object[]> list = new java.util.ArrayList<>();
    
    // We removed the JOIN because you don't have account_id in transactions
    String sql = "SELECT transaction_date, transaction_type, amount " +
                 "FROM transactions " +
                 "WHERE user_id = ? " +
                 "ORDER BY transaction_date DESC LIMIT 5";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setInt(1, userId);
        
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Object[] row = {
                    rs.getString("transaction_date"), // Changed to String based on your DB schema
                    "N/A", // Placeholder for description since you don't have that column
                    rs.getString("transaction_type"),
                    rs.getDouble("amount")
                };
                list.add(row);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}
}