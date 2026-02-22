/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication4;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author NCGC
 */
public class DB_Connector {
      private static final String URL = "jdbc:mysql://localhost:3306/library_db1";
    private static final String USER = "root";  // change if needed
    private static final String PASSWORD = "root";  // change if needed

  public static Connection getConnection() throws SQLException {
    try {
        // This is the missing link!
        Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException e) {
        System.out.println("Driver still not found: " + e.getMessage());
    }
    return DriverManager.getConnection(URL, USER, PASSWORD);
}
}

