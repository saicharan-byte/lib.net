package filehandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Manages PostgreSQL database connections for LibraryNet.
 * Provides a centralized connection factory so all data operations
 * go through a single configuration point.
 */
public class DatabaseManager {

    private static final String URL = "jdbc:postgresql://localhost:5432/librarynet";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("[FATAL] PostgreSQL JDBC Driver not found!");
            System.out.println("  Make sure postgresql-42.7.3.jar is in lib/ folder.");
            e.printStackTrace();
        }
    }

    /**
     * Returns a new connection to the librarynet database.
     * Caller is responsible for closing the connection.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Tests the database connection and prints status.
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("[DB] Connected to PostgreSQL - librarynet database");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("[DB Error] Connection failed: " + e.getMessage());
        }
        return false;
    }
}
