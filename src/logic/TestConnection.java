/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;
import logic.DatabaseConnection;
import java.sql.Connection;
/**
 *
 * @author dinaa
 */
public class TestConnection {
    public static void main(String[] args) {
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("Connection successful! Your system is ready.");
        } else {
            System.out.println("Connection failed. Check your password or URL.");
        }
    }
}
