package database;

import java.sql.*;
import java.time.LocalDate;

public enum CommentDao {
    INSTANCE;
    String passwordd = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";


    public boolean addcomment(String comment, String fomr) {
        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            try (Connection connection = DriverManager.getConnection(url, database, passwordd)) {
                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);
                String query = "INSERT INTO \"Comment\" (\"commentText\",\"staffEmail\",\"employmentFormId\", \"datePosted\")  VALUES (?, ?,?,?)";
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, comment);
                    statement.setString(2, "staff@gmail.com");
                    statement.setString(3, fomr);
                    statement.setDate(4, java.sql.Date.valueOf(LocalDate.now()));

                    int rowsInserted = statement.executeUpdate();
                    if (rowsInserted > 0) {
                        connection.commit();
                        System.out.println("commentadded");
                        return true;
                    } else {
                        connection.rollback();
                    }
                }
            }
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return false;
    }

    public String getComment(String email) {
        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");

            try (Connection connection = DriverManager.getConnection(url, database, passwordd)) {
                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);
                String query = "SELECT c.\"commentText\" FROM \"Comment\" c,\"EmploymentForm\"e  WHERE c.\"employmentFormId\"=CAST(e.\"formId\" AS VARCHAR)AND e.\"studentEmail\"=?  ";
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setString(1, email);
                    ResultSet resultSet = statement.executeQuery();
                    if (resultSet.next()) {
                        return resultSet.getString("commentText");
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }

        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return null;
    }

    public static void main(String[] args) {

        System.out.println(CommentDao.INSTANCE.getComment("kolonos@gmail.com"));
    }

}
