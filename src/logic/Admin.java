/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Vector;
/**
 *
 * @author dinaa
 */
public class Admin {
  // Updated to join users and accounts tables
   public ArrayList<Vector<Object>> getAllUsers() {
    ArrayList<Vector<Object>> userList = new ArrayList<>();
    // JOINing users and accounts to get the balance
    String query = "SELECT u.user_id, u.full_name, u.email, u.phone_number, u.city, IFNULL(a.balance, 0.0) as balance " +
                   "FROM users u LEFT JOIN accounts a ON u.user_id = a.user_id";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(query);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {
            Vector<Object> row = new Vector<>();
            row.add(rs.getInt("user_id"));
            row.add(rs.getString("full_name"));
            row.add(rs.getString("email"));
            row.add(rs.getString("phone_number"));
            row.add(rs.getString("city"));
            row.add(rs.getDouble("balance")); // This is now a Double, matching your table model
            userList.add(row);
        }
    } catch (SQLException e) {
        System.out.println("Error fetching users: " + e.getMessage());
    }
    return userList;
}

    public boolean updateStatus(int userId, String newStatus) {
        String query = "UPDATE users SET status = ? WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, newStatus);
            pstmt.setInt(2, userId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean updateBalance(int userId, double newBalance) {
        // Balance is in the accounts table, not users table
        String query = "UPDATE accounts SET balance = ? WHERE user_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setDouble(1, newBalance);
            pstmt.setInt(2, userId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean deleteUser(int userId) {
        String deleteTransactions = "DELETE FROM transactions WHERE user_id = ?";
        String deleteAccounts = "DELETE FROM accounts WHERE user_id = ?";
        String deleteUser = "DELETE FROM users WHERE user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            // Delete in order of dependencies (Transactions -> Accounts -> Users)
            try (PreparedStatement ps1 = conn.prepareStatement(deleteTransactions)) {
                ps1.setInt(1, userId);
                ps1.executeUpdate();
            }
            try (PreparedStatement ps2 = conn.prepareStatement(deleteAccounts)) {
                ps2.setInt(1, userId);
                ps2.executeUpdate();
            }
            try (PreparedStatement ps3 = conn.prepareStatement(deleteUser)) {
                ps3.setInt(1, userId);
                ps3.executeUpdate();
            }
            
            conn.commit();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }
    public ArrayList<Vector<Object>> getPendingRequests() {
        ArrayList<Vector<Object>> requestList = new ArrayList<>();
        String query = "SELECT request_id, username, request_type, request_date, status FROM pending_requests WHERE status = 'Pending'";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("request_id"));
                row.add(rs.getString("username"));
                row.add(rs.getString("request_type"));
                row.add(rs.getString("request_date"));
                row.add(rs.getString("status"));
                requestList.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching requests: " + e.getMessage());
        }
        return requestList;
    }

    public void addAuditLog(String details) {
        String query = "INSERT INTO audit_logs (action_details) VALUES (?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, details);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Log failed: " + e.getMessage());
        }
    }

    public ArrayList<Vector<Object>> getAuditLogs() {
        ArrayList<Vector<Object>> logList = new ArrayList<>();
        String query = "SELECT action_details FROM audit_logs ORDER BY log_id DESC LIMIT 50";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("action_details"));
                logList.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching logs: " + e.getMessage());
        }
        return logList;
    }
    public boolean updateRequestStatus(int requestId, String newStatus) {
    String query = "UPDATE pending_requests SET status = ? WHERE request_id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(query)) {
        pstmt.setString(1, newStatus);
        pstmt.setInt(2, requestId);
        return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
        System.out.println("Error updating status: " + e.getMessage());
        return false;
    }
}
}
