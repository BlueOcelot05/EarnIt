package database;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import model.Writeoff;

/**
 *  class for managing write-off operations in the database.
 */
public enum WriteOffsDao {
    INSTANCE;
    String passwordd = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";
    /**
     * Registers a new write-off entry in the database.
     *
     * @param date        the date of the write-off
     * @param value       the value of the write-off
     * @param email       the email associated with the write-off
     * @param description the description of the write-off
     * @return true if the write-off is registered successfully, false otherwise
     */
    public boolean registerWriteOff(String date, Double value, String email, String description) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate localDate = LocalDate.parse((CharSequence) date, formatter);
            Date formattedDate = Date.valueOf(localDate);
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            connection.setAutoCommit(false);
            String query = "INSERT INTO \"WriteOff\" (\"writeOffId\",  \"writeOffValue\", taxid, date, email, \"writeOffDescription\") VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);

            int newId = getLastestId();

            String taxId = getQuarterId(localDate);


            statement.setInt(1, newId);
            statement.setString(6, description);
            statement.setDouble(2, value);
            statement.setString(3, taxId);
            statement.setDate(4, Date.valueOf(date));
            statement.setString(5, email);


            int rowsInserted = statement.executeUpdate(); // Use executeUpdate for INSERT statement
            if (rowsInserted > 0) {
                connection.commit();
                System.out.println("WriteOff inserted successfully!");
                return true;
            }
            connection.rollback();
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

        return quarter + "-" + year;
    }

    /**
     * Retrieves all write-offs for a given email.
     *
     * @param email the email to filter write-offs by
     * @return a list of write-offs
     */
    public List<Writeoff> getAllWriteOffs(String email){
        List<Writeoff> entries = new ArrayList<>();
        ResultSet rs = null;
        try {
            Connection connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            String query = "SELECT date, \"writeOffValue\", \"writeOffDescription\", \"writeOffId\" FROM \"WriteOff\" e WHERE ?=e.email";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, email);
            rs = statement.executeQuery();
            while (rs.next()) {
                Writeoff entry = new Writeoff();
                entry.setDate(rs.getString("date"));
                entry.setEarnings(rs.getDouble("writeOffValue"));
                entry.setDescription(rs.getString("writeOffDescription"));
                entry.setIds(rs.getInt("writeOffId"));
                entries.add(entry);
            }


        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        }

        return entries;
    }

    /**
     * Deletes a write-off entry by its ID.
     *
     * @param id the ID of the write-off entry to delete
     */
    public void deleteWriteoff(int id) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            connection.setAutoCommit(false);
            String queryString = "DELETE FROM \"WriteOff\" WHERE \"writeOffId\"=?";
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
                if (connection!= null) {
                    connection.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
    /**
     * Retrieves the latest write-off ID from the database and increments it by one.
     *
     * @return the new write-off ID
     */
    public int getLastestId() {
        Connection connection = null;
        int writeOffId = 0;
        int newId = 0;

        try {
            connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);

            String queryString = "SELECT \"writeOffId\" FROM \"WriteOff\" ORDER BY \"writeOffId\" DESC LIMIT 1";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(queryString);

            if (resultSet.next()) {
                writeOffId = resultSet.getInt("writeOffId");
            }
            newId = writeOffId + 1;

        } catch (SQLException e) {
            e.printStackTrace(); // Print the stack trace to understand the error
            throw new RuntimeException(e);
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace(); // Log if closing the connection fails
                }
            }
        }
        return newId;
    }






    public static void main(String[] args) {
      //  WriteOffs.INSTANCE.registerWriteOff("2024-01-22", 275.25, "kolonos@gmail.com", "Vanilla ice cream toes");
//        List<Writeoff> d=w.getAllWriteOffs("kolonos@gmail.com");
//        for (Writeoff s : d) {
//            System.out.println(s.getDate());
//            System.out.println(s.getEarnings());
//            System.out.println(s.getDescription());
//            System.out.println(s.getIds());
//        }
       // w.deleteWriteoff(3);

        System.out.println(WriteOffsDao.INSTANCE.getLastestId());
    }

    }
