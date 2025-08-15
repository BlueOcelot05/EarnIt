package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 * class for managing database connections.
 */
public class Utils {
    private static final String DB_URL = "jdbc:postgresql://bronto.ewi.utwente.nl:5432/dab_di23242b_38?currentSchema=earnit";
    private static final String USERNAME = "dab_di23242b_38";
    private static final String PASSWORD = "YJFIPAOcuu9l3UKZ";
    /**
     * Establishes and returns a connection to the database.
     *
     * @return a Connection object for the database
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);

    }
}
