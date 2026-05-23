package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconfig {

    private static final String URL =
        "jdbc:mysql://localhost:3306/grage?useSSL=false&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASS = "root123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
