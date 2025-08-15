package database;

import java.sql.*;
/**
 *  class for managing account deletion operations in the database.
 */
public enum DeleteAccountDao {
    INSTANCE;
    String passwordd = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";

    /**
     * Deletes a user account from the database.
     *
     * @param email    the email associated with the account
     * @param password the password of the account
     * @return true if the account is deleted successfully, false otherwise
     */
    public boolean deleting(String email) {
        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            connection.setAutoCommit(false);
            String query = "DELETE FROM \"User\" u WHERE u.email = ? ";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, email);
            statement.executeUpdate();
            connection.commit();
            System.out.println("deleted");
            statement.close();
            connection.close();
            return true;
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return false;
    }

    public static void main(String[] args) {
DeleteAccountDao.INSTANCE.deleting("");    }
}
