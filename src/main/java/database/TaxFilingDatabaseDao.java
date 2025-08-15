package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 * A class for handling tax filing database operations.
 */
public enum TaxFilingDatabaseDao {
    INSTANCE;
    private String passwordd = "YJFIPAOcuu9l3UKZ";
    private String host = "bronto.ewi.utwente.nl";
    private String database = "dab_di23242b_38";
    private String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";
    /**
     * Retrieves a list of users who have pending tax submissions.
     *
     * @return a list of UserInfo objects representing users with pending submissions
     */
    public List<UserInfo> getPendingSubmissions() {

        List<UserInfo> pendingUsers = new ArrayList<>();

        String query = "SELECT t.email, s.name FROM \"earnit\".\"TaxFiling\" t " +
                "JOIN \"earnit\".\"User\" s ON t.email = s.email " +
                "WHERE t.submitted = FALSE AND";

        try (Connection connection = DriverManager.getConnection(url, database, passwordd);
             PreparedStatement statement = connection.prepareStatement(query)) {

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    String email = resultSet.getString("email");
                    String name = resultSet.getString("name");
                    pendingUsers.add(new UserInfo(email, name));

                    System.out.println("Email: " + email + ", Name: " + name);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pendingUsers;
    }
    /**
    * Inner class representing user information with email and name.
    */
    public static class UserInfo {
        private final String email;
        private final String name;

        private UserInfo(String email, String name) {
            this.email = email;
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public String getName() {
            return name;
        }
    }

    public static void main(String[] args) {
        List<UserInfo> pendingSubmissions = TaxFilingDatabaseDao.INSTANCE.getPendingSubmissions();

        if (pendingSubmissions.isEmpty()) {
            System.out.println("Not found");
        } else {
            for (UserInfo userInfo : pendingSubmissions) {
                System.out.println("Email: " + userInfo.getEmail() + ", Name: " + userInfo.getName());
            }
        }
    }
}
