
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.sql.*;

public class ConnectionProvider {
    public static Connection getCon() {
        try {
            // Use the updated driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Make sure the database "project" exists in MySQL
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/project", "root", "2002@Anu"
            );
            return con;
        } catch (Exception e) {
            e.printStackTrace();  // This will help with debugging
            return null;
        }
    }
}
