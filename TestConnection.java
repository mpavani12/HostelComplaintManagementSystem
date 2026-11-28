package util;
import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        System.out.println("Attempting to connect to database...");
        Connection conn = DBConnection.getConnection();
        if (conn != null) {
            System.out.println("SUCCESS! Database is connected.");
        } else {
            System.out.println("FAILED. Check your password or server.");
        }
    }
}