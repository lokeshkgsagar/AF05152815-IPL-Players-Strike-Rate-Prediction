package com.ipl.project;

import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ipl_db",
                "root",
                "Lokesh@123"
            );

            System.out.println("Connected Successfully");

        } catch (Exception e) {
            System.out.println("Connection Error: " + e);
        }
        return con;
    }
}
