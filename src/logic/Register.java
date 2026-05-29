/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;
import java.sql.*;

public class Register {
public boolean registerUser(String fullName, String nationalId, String phone, 
                                String email, String city, String username, 
                                String password, String gender) {
        
        String sqlUser = "INSERT INTO users (full_name, national_id, phone_number, email, city, gender) VALUES (?, ?, ?, ?, ?, ?)";
        String sqlLogin = "INSERT INTO logins (user_id, username, password_hash) VALUES (?, ?, ?)";
        // SQL to initialize accounts with 0.0 balance
        String sqlAccount = "INSERT INTO accounts (user_id, account_type, balance) VALUES (?, ?, 0.0)";
        
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Begin Transaction

            // 1. Insert into 'users' table
            PreparedStatement psUser = conn.prepareStatement(sqlUser, Statement.RETURN_GENERATED_KEYS);
            psUser.setString(1, fullName);
            psUser.setString(2, nationalId);
            psUser.setString(3, phone);
            psUser.setString(4, email);
            psUser.setString(5, city);
            psUser.setString(6, gender);
            psUser.executeUpdate();
            
            // Capture the auto-generated ID
            ResultSet rs = psUser.getGeneratedKeys();
            int newUserId = 0;
            if (rs.next()) {
                newUserId = rs.getInt(1);
            }

            // 2. Insert into 'logins' table
            PreparedStatement psLogin = conn.prepareStatement(sqlLogin);
            psLogin.setInt(1, newUserId);
            psLogin.setString(2, username);
            psLogin.setString(3, password);
            psLogin.executeUpdate();
            
            // 3. Initialize 'Checking' account
            PreparedStatement psAcc1 = conn.prepareStatement(sqlAccount);
            psAcc1.setInt(1, newUserId);
            psAcc1.setString(2, "Checking");
            psAcc1.executeUpdate();
            
            // 4. Initialize 'Savings' account
            PreparedStatement psAcc2 = conn.prepareStatement(sqlAccount);
            psAcc2.setInt(1, newUserId);
            psAcc2.setString(2, "Savings");
            psAcc2.executeUpdate();

            conn.commit(); // Finalize all inserts
            return true;
            
        } catch (SQLException e) {
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
            return false;
        } finally {
            try { if (conn != null) conn.setAutoCommit(true); } catch (SQLException ex) { ex.printStackTrace(); }
        }
    }
}