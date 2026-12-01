package week09_sakila_db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SakilaConnection {
    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/sakila";
            String user = "test";
            String password = "test";
            Connection conn = DriverManager.getConnection(url, user, password);
            return conn;
        }
        catch(SQLException e) {
            return null;
        }
    }
}
