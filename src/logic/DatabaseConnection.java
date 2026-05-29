/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Replace 'your_database_name' with the name you chose in MySQL Workbench
    private static final String URL = "jdbc:mysql://localhost:3306/banking_system";
    private static final String USER = "root"; 
    // Replace 'your_password' with your actual MySQL password
    private static final String PASSWORD = "Heartattack2006."; 

    public static Connection getConnection() {
        Connection con = null;
        try {
            // Loading the driver (required for older environments)
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Database Connection Failed: " + e.getMessage());
        }
        return con;
    }
}
