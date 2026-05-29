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
public class Branches {
    // Method to fetch all bank branches from the database
    public ArrayList<Vector<Object>> getAllBranches() {
        ArrayList<Vector<Object>> data = new ArrayList<>();
        String sql = "SELECT branch_name, address, branch_id, phone, open_hours FROM branches";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("branch_name"));
                row.add(rs.getString("address"));
                row.add(rs.getString("branch_id")); // Hidden or extra tracking ID
                row.add(rs.getString("phone"));
                row.add(rs.getString("open_hours"));
                data.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }
}
