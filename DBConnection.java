package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    
    private static final String URL = "jdbc:mysql://localhost:3306/hostel_db";
    private static final String USER = "root"; 
    private static final String PASSWORD = "123456"; // CHANGE THIS!

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load the driver for version 9.7.0
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database Connected Successfully!");
            
        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found! Check if the JAR is in WEB-INF/lib.");
        } catch (SQLException e) {
            System.out.println("Connection Failed! Check your password or if MySQL is running.");
            e.printStackTrace();
        }
        return conn;
    }
}