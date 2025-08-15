package database;

import java.sql.*;
import java.util.*;
import model.*;
/**
 * class for managing walkthrough operations in the database.
 */
public enum WalkthroughDao {
    INSTANCE;
    String passwordd = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";

    /**
     * Retrieves the total earnings for a given email and tax period ID.
     *
     * @param email the email associated with the earnings
     * @param taxId the tax period ID
     * @return the total earnings, or -1 if an error occurs
     */
    public double getTotalEarnings(String email, String taxId) {
        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            connection.setAutoCommit(false);
            String queryString = "SELECT e.\"totalEarnings\" FROM \"TaxFiling\" e WHERE e.\"email\" = ? AND e.\"taxid\" = ?";
            PreparedStatement statement2 = connection.prepareStatement(queryString);
            statement2.setString(1, email);
            statement2.setString(2, taxId);
            ResultSet resultSet = statement2.executeQuery();
            double sum;
            if (resultSet.next()) {
                sum = resultSet.getDouble(1);
            } else {
                sum = 0;
            }
            connection.commit();
            connection.close();
            return sum;
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return 0;
    }
    /**
     * Calculates the tax due for a given email and tax period ID.
     *
     * @param email the email associated with the earnings
     * @param taxId the tax period ID
     * @return the calculated tax due
     */
    public double getTaxDue(String email, String taxId){
        double taxDue = getTotalEarnings(email, taxId) * 0.21;
        return taxDue;
    }
    /**
     * Retrieves the write-offs for a given email and tax period ID.
     *
     * @param email the email associated with the write-offs
     * @param taxId the tax period ID
     * @return a list of write-offs
     */
    public List<WalkThrough> getWriteOffs(String email, String taxId){
        List<WalkThrough> writeOffs = new ArrayList<>();
        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");
            Connection connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            connection.setAutoCommit(false);
            connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            connection.setAutoCommit(false);
            String queryString = "SELECT \"w.writeOffDescription\", \"w.writeOffValue\"  FROM \"WriteOff\" w WHERE w.\"email\" = ? AND w.\"taxId\" = ? ";
            PreparedStatement statement2 = connection.prepareStatement(queryString);
            statement2.setString(1, email);
            statement2.setString(2, taxId);
            ResultSet resultSet = statement2.executeQuery();

            if (resultSet.next()) {
                WalkThrough w = new WalkThrough();
                w.setDescription(resultSet.getString(1));
                w.setValue(resultSet.getDouble(2));
                writeOffs.add(w);
            }
            connection.commit();
            connection.close();
            return writeOffs;
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return writeOffs;
    }

    public static void main(String[] args) {
        System.out.println(WalkthroughDao.INSTANCE.getTaxDue("kolonos@gmail.com", "Q1-2024"));
    }
}

