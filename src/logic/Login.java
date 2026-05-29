/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

import java.sql.*;

public class Login {
    // This now returns a complete User object
    public User authenticateUser(String username, String password) {
    // We join 'users' (u) and 'logins' (l) tables
    String sql = "SELECT u.*, l.username " +
                 "FROM users u " +
                 "JOIN logins l ON u.user_id = l.user_id " +
                 "WHERE l.username = ? AND l.password_hash = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, username);
        stmt.setString(2, password);

        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                // Note: Double-check that these column names match your DB table columns exactly
                return new User(
    rs.getInt("user_id"), 
    rs.getString("username"),
    rs.getString("full_name"),
    "Customer",             // 4. Role (Adding default)
    rs.getString("email"),
    rs.getString("phone_number"),
    "Not Provided"          // 6. Address (Adding default)
);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}
}