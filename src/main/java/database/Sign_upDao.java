package database;

import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * The Sign_up class handles the registration process for new users.
 * It includes methods for validating user inputs and saving user data to a PostgreSQL database.
 */
public enum Sign_upDao {
    INSTANCE;
    private PassGenerator pass = new PassGenerator();
    String passwordd = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";

    private static final Set<String> commonPasswords = new HashSet<>(Arrays.asList(
            "password"
    ));

    /**
     * Registers a new user by validating the input and saving the user data to the database.
     *
     * @param name     the user's name
     * @param surname     the user's name
     * @param email    the user's email
     * @param password the user's password
     * @return true if the registration was successful, false otherwise
     */
    public boolean signingUp(String name, String surname, String email, String password) {
        if (!isValidNameSurname(name) || !isValidNameSurname(surname) || !isValidEmail(email) || !isValidPassword(password)) {
            System.out.println("Invalid input");
            return false;
        }

        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            try (Connection connection = DriverManager.getConnection(url, database, passwordd)) {
                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);

                // Check if email exists
                String checkQuery = "SELECT COUNT(*) FROM \"User\" WHERE email = ?";
                try (PreparedStatement checkStatement = connection.prepareStatement(checkQuery)) {
                    checkStatement.setString(1, email);
                    try (ResultSet resultSet = checkStatement.executeQuery()) {
                        if (resultSet.next() && resultSet.getInt(1) > 0) {
                            System.out.println("Email already exists.");
                            return false;
                        }
                    }
                }

                byte[] salt = pass.getSalt();
                String query = "INSERT INTO \"User\" (email, password, salt, name, surname)  VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, email);
                    statement.setString(2, pass.hashPassword(password, salt));
                    statement.setString(3, new String(salt, StandardCharsets.ISO_8859_1));
                    statement.setString(4, name);
                    statement.setString(5, surname);

                    int rowsInserted = statement.executeUpdate();
                    if (rowsInserted > 0) {
                        connection.commit();
                        System.out.println("A new user was inserted successfully!");

                        String notificationDate = LocalDate.now().format(
                                DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                        String notificationText = "Welcome! To set up your account, provide further details";
                        NotificationsDao.INSTANCE.putNotifications(notificationDate, notificationText, email);

                        return true;
                    } else {
                        connection.rollback();
                    }
                }
            }
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Validates the user's name.
     *
     * @param name the user's name
     * @return true if the name is valid, false otherwise
     */
    private boolean isValidNameSurname(String name) {
        return Pattern.matches("[a-zA-Z]+$", name);
    }

    /**
     * Validates the user's email.
     *
     * @param email the user's email
     * @return true if the email is valid, false otherwise
     */
    private boolean isValidEmail(String email) {
        return Pattern.matches("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$", email);
    }

    /**
     * Validates the user's password.
     *
     * @param password the user's password
     * @return true if the password is valid, false otherwise
     */
    private boolean isValidPassword(String password) {
        if (password.length() < 8) return false;
        if (!Pattern.matches(".*[A-Z].*", password)) return false;
        if (!Pattern.matches(".*[a-z].*", password)) return false;
        if (!Pattern.matches(".*[0-9].*", password) && !Pattern.matches(".*[!@#\\$%\\^&\\*].*", password)) return false;
        if (commonPasswords.contains(password.toLowerCase())) return false;
        if (Pattern.matches(".*(123|abc|password|qwerty).*", password)) {
            return false;
        }
        return true;
    }

    /**
     * Main method for testing the Sign_up class.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        System.out.println(
                Sign_upDao.INSTANCE.signingUp("THoma", "username", "mmmmmmm@gmail.com", "Kourada.12"));
    }
}
