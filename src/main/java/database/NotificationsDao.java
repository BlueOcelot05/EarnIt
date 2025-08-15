package database;

import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import model.Notification;
/**
 * A class for handling notifications in the database.
 */
public enum NotificationsDao {
    INSTANCE;
    String passwordd = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";
    /**
     * Inserts a new notification into the database.
     *
     * @param date the date of the notification in yyyy-MM-dd format
     * @param notification the text of the notification
     * @param email the email associated with the notification
     * @return true if the notification was inserted successfully, false otherwise
     */
    public boolean putNotifications(String date, String notification, String email) {

        Connection connection = null;

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate localDate = LocalDate.parse(date, formatter);
            Date formattedDate = Date.valueOf(localDate);

            Class.forName("org.postgresql.Driver"); // Load the PostgreSQL driver

            connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            connection.setAutoCommit(false);

            String query = "INSERT INTO \"Reminder\" (\"reminderId\", \"reminderDate\", \"reminderText\", email) VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);

            String queryString = "SELECT r.\"reminderId\"  FROM \"Reminder\" r ORDER BY r.\"reminderId\" DESC LIMIT 1";
            Statement statement2 = connection.createStatement();
            ResultSet resultSet = statement2.executeQuery(queryString);

            int newId = 0;
            if (resultSet.next()) {
                newId = resultSet.getInt("reminderId") + 1;
            }

            statement.setInt(1, newId);
            statement.setDate(2, formattedDate);
            statement.setString(3, notification);
            statement.setString(4, email);

            int rowsInserted = statement.executeUpdate(); // Use executeUpdate for INSERT statement
            if (rowsInserted > 0) {
                System.out.println("Notification inserted successfully!");
                connection.commit();
                return true;
            } else {
                connection.rollback();
            }
            statement.close();
            connection.close();

        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return false;
    }
    /**
     * Retrieves a list of notifications associated with a given email.
     *
     * @param email the email to fetch notifications for
     * @return a list of Notification objects
     */
    public List<Notification> getNotifications(String email) {
        List<Notification> notificationss = new ArrayList<>();
        Connection connection = null;

        try {
            Class.forName("org.postgresql.Driver"); // Load the PostgreSQL driver
            connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);

            String queryString = "SELECT r.\"reminderText\", r.\"reminderDate\" FROM \"Reminder\" r WHERE r.email = ? ORDER BY r.\"reminderId\"  DESC LIMIT 10";
            PreparedStatement statement = connection.prepareStatement(queryString);
            statement.setString(1, email);

            System.out.println("Fetching notifications for email: " + email); // temp debug

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Notification notifi = new Notification();
                notifi.setText(resultSet.getString("reminderText"));
                notifi.setDate(resultSet.getDate("reminderDate"));
                notificationss.add(notifi);
            }

            statement.close();
            connection.close();

            System.out.println("Fetched notifications: " + notificationss); // temp debug

        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }

        return notificationss;
    }
}