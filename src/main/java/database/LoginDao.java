package database;

import org.owasp.encoder.Encode;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.sql.*;

/**
 * The Login class handles user login processes.
 * It validates user credentials against stored data in the PostgreSQL database.
 */
public enum LoginDao {
    INSTANCE;
    private PassGenerator pass = new PassGenerator();
    String password = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";


    /**
     * Validates user login credentials.
     *
     * @param email    the user's email
     * @param password the user's password
     * @return true if the login is successful, false otherwise
     */
    public boolean logging(String email, String password) {
        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            // establish connection
            try (Connection connection = DriverManager.getConnection(url, database, this.password)) {
                connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);

                String query = "SELECT u.password, u.salt FROM \"User\" u WHERE u.email =? ";

                // parameterize
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, email);

                    try (ResultSet resultSet = statement.executeQuery()) {
                        if (resultSet.next()) {
                            String storedPassword = resultSet.getString(1);
                            String storedSalt = resultSet.getString(2);
                            byte[] saltBytes = storedSalt.getBytes("ISO-8859-1");

                            if (storedPassword.equals(pass.hashPassword(password, saltBytes))) {
                                System.out.println("logged in");
                                return true;
                            }
                        }
                    }
                }
            }
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
            // if postgre  driver not found
        } catch (ClassNotFoundException | UnsupportedEncodingException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return false;
    }
    public boolean admin(String email, String password) {
        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            // establish connection
            try (Connection connection = DriverManager.getConnection(url, database, this.password)) {
                connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);

                String query = "SELECT u.password, u.salt FROM \"User\" u WHERE u.email =? ";

                // parameterize
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, email);
                    if (email.equals("staff@gmail.com")){
                    try (ResultSet resultSet = statement.executeQuery()) {
                        if (resultSet.next()) {
                            String storedPassword = resultSet.getString(1);
                            String storedSalt = resultSet.getString(2);
                            byte[] saltBytes = storedSalt.getBytes("ISO-8859-1");

                            if (storedPassword.equals(pass.hashPassword(password, saltBytes))) {
                                System.out.println("logged in");
                                return true;
                            }
                        }
                    }
                }
            }}
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
            // if postgre  driver not found
        } catch (ClassNotFoundException | UnsupportedEncodingException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return false;
    }


    public static void main(String[] args) {
        String email = "kolonos@gmail.com";
        String password ="skata";

        if (LoginDao.INSTANCE.logging(email, password)) {
            System.out.println("User logged in: " + Encode.forHtml(email));
        } else {
            System.out.println("Login failed");
        }
    }
}
