package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    private static final String URL = System.getenv("DB_URL") != null ? System.getenv("DB_URL") : "jdbc:mysql://localhost:3306/tanent_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = System.getenv("DB_USER") != null ? System.getenv("DB_USER") : "root";
    private static final String PASSWORD = System.getenv("DB_PASSWORD") != null ? System.getenv("DB_PASSWORD") : "root";

    // 🔥 DRIVER LOAD CHECK (VERY IMPORTANT)
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ MYSQL JDBC DRIVER LOADED SUCCESSFULLY");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MYSQL JDBC DRIVER NOT FOUND");
            e.printStackTrace();
        }
    }

    private DBUtil() {}

    public static Connection getConnection() throws SQLException {
        System.out.println("DEBUG: DB URL: " + URL);
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
