package com.app.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Use integrated security so you don't need 'sa', and specify the SQLEXPRESS instance
    private static final String URL = "jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=citystyle_footwear;encrypt=true;trustServerCertificate=true;integratedSecurity=true;";
    // USER and PASSWORD can be ignored when integratedSecurity=true, but we keep them for compatibility
    private static final String USER = "";
    private static final String PASSWORD = ""; 

    private static Connection connection = null;

    private DBConnection() {
        // private constructor to prevent instantiation
    }

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Load the SQL Server driver class
                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database connection successful.");
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }
}
