package database;

import java.sql.*;
import java.util.*;
import model.*;
/**
 * A class for handling staff search operations in the database.
 */

public enum StaffSearchDao {
    INSTANCE;
    String passwordd = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";

    /**
     * Retrieves student details (name, surname, phone number) for a given email.
     *
     * @param email the email to fetch student details for
     * @return a list of Staffsearch objects containing student details
     */
    public List<Staffsearch> getStudentDetails(String email) {
        List<Staffsearch> result = new ArrayList<>();
        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            String queryString = "SELECT \"s.name\", \"s.surname\", \"r.phonenumber\" FROM \"student\" s, \"RegisteredStudent\" r WHERE s.\"email\" = ? AND r.email = ?";
            PreparedStatement statement2 = connection.prepareStatement(queryString);
            statement2.setString(1, email);
            statement2.setString(2, email);
            ResultSet resultSet = statement2.executeQuery();

            if (resultSet.next()) {
                Staffsearch staff = new Staffsearch();
                staff.setName(resultSet.getString(1));
                staff.setSurname(resultSet.getString(2));
                staff.setPhoneNumber(resultSet.getString(3));
                result.add(staff);
            }
            connection.close();
            return result;
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return result;
    }
    /**
     * Retrieves student details (name, surname, phone number) for a given email in the context of a company form.
     *
     * @param email the email to fetch student company form details for
     * @return a list of Staffsearch objects containing student company form details
     */
    public List<Staffsearch> getStudentCompanyform(String email) {
        List<Staffsearch> result = new ArrayList<>();
        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            String queryString = "SELECT \"s.name\", \"s.surname\", \"r.phonenumber\" FROM \"student\" s, \"RegisteredStudent\" r WHERE s.\"email\" = ? AND r.email = ?";
            PreparedStatement statement2 = connection.prepareStatement(queryString);
            statement2.setString(1, email);
            statement2.setString(2, email);
            ResultSet resultSet = statement2.executeQuery();

            if (resultSet.next()) {
                Staffsearch staff = new Staffsearch();
                staff.setName(resultSet.getString(1));
                staff.setSurname(resultSet.getString(2));
                staff.setPhoneNumber(resultSet.getString(3));
                result.add(staff);
            }
            connection.close();
            return result;
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return result;
    }
}
