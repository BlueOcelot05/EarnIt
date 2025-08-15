package database;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import model.Earning;

/**
 *  class for managing bookkeeping income-related operations in the database.
 */
public enum BookkeepingIncomeDao {
    INSTANCE;
    String passwordd = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";

    /**
     * Registers an income entry in the database.
     *
     * @param date  the date of the income
     * @param value the value of the income
     * @param email the email associated with the income
     * @return true if the income is registered successfully, false otherwise
     */
    public boolean registerIncome(String date, double value, String email) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd"); //FIX THIS SHIT
            LocalDate localDate = LocalDate.parse((CharSequence) date, formatter);
            Date formattedDate = Date.valueOf(localDate);
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            connection.setAutoCommit(false);
            String query = "INSERT INTO \"Earnings\" (\"earningId\", \"date\", \"value\", \"email\", taxid) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);

            int newId = getLastestId();
            String taxId = getQuarterId(localDate);
            TaxFilingDao.INSTANCE.registerTax(false, email, taxId);
            statement.setInt(1, newId);
            statement.setDate(2, formattedDate);
            statement.setDouble(3, value);
            statement.setString(4, email);
            statement.setString(5, taxId);


            int rowsInserted = statement.executeUpdate(); // Use executeUpdate for INSERT statement
            if (rowsInserted > 0) {
                connection.commit(); // committing the transaction
                System.out.println("Earning inserted successfully!");
                return true;
            }
            connection.rollback(); // Rollback the transaction
            statement.close();
            connection.close();
            return false;
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return false;
    }
    /**
     * Gets the quarter ID for a given date.
     *
     * @param date the date
     * @return the quarter ID in the format "Qx-YYYY"
     */
    public static String getQuarterId(LocalDate date) {
        int month = date.getMonthValue();
        int year = date.getYear();
        String quarter;

        if (month >= 1 && month <= 3) {
            quarter = "Q1";
        } else if (month >= 4 && month <= 6) {
            quarter = "Q2";
        } else if (month >= 7 && month <= 9) {
            quarter = "Q3";
        } else {
            quarter = "Q4";
        }
        System.out.println(quarter + "-" + year);
        return quarter + "-" + year;
    }
    /**
     * Retrieves all earnings for a given email.
     *
     * @param email the email to filter earnings by
     * @return a list of earnings
     */
    public List<Earning> getAllEarinings(String email){
        List<Earning> entries = new ArrayList<>();
        try {
            Connection connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            String query = "SELECT date, value, \"earningId\" FROM \"Earnings\" e WHERE ?=e.email";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, email);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                Earning e = new Earning();
                e.setDate(rs.getString("date"));
                e.setEarnings(rs.getDouble("value"));
                e.setIde((rs.getInt("earningId")));
                entries.add(e);
            }

        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        }

        return entries;
    }

    /**
     * Deletes an income entry by its ID.
     *
     * @param id the ID of the income entry to delete
     */
    public void deleteIncome(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            connection.setAutoCommit(false);
            String queryString = "DELETE FROM \"Earnings\" WHERE \"earningId\"=?";
            PreparedStatement statement = connection.prepareStatement(queryString);
            statement.setInt(1, id);
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException sqle) {
            try {
                connection.rollback();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            System.err.println("Error connecting: " + sqle);
        } finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
    /**
     * Retrieves the latest earning ID from the database and increments it by one.
     *
     * @return the new earning ID
     */
    public int getLastestId(){
        Connection connection = null;
        int earningId  = 0;
        int newId = 0;
        try {
            connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            String queryString = "SELECT \"earningId\" FROM \"Earnings\" e ORDER BY \"earningId\" DESC LIMIT 1";
            Statement statement2 = connection.createStatement();
            ResultSet resultSet = statement2.executeQuery(queryString);
            if (resultSet.next()) {
                earningId = resultSet.getInt(1);
            }
            newId = earningId + 1;
            connection.close();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        }

        return newId;
    }


    public static void main(String[] args) {
        // List<Earning> e=BookkeepingIncome.INSTANCE.getAllEarinings("kolonos@gmail.com");

        System.out.println(BookkeepingIncomeDao.INSTANCE.getLastestId());
        // BookkeepingIncome.INSTANCE.registerIncome("2025-10-22", 1000, "kolonos@gmail.com");
    }
}
