package database;

import java.sql.*;
import java.util.*;
import model.*;

public enum DashboardDao {
    INSTANCE;
    String passwordd = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";

    public List<Double> getQuarterlyEarnings(String email, List<String> taxIds) {
        List<Double> earnings = new ArrayList<>();
        try {
            Class.forName("org.postgresql.Driver");
            Connection connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            connection.setAutoCommit(false);

            String queryString = "SELECT e.\"totalEarnings\" FROM \"TaxFiling\" e WHERE e.\"email\" = ? AND e.\"taxid\" = ?";
            PreparedStatement statement = connection.prepareStatement(queryString);

            for (String taxId : taxIds) {
                statement.setString(1, email);
                statement.setString(2, taxId);
                ResultSet resultSet = statement.executeQuery();
                if (resultSet.next()) {
                    earnings.add(resultSet.getDouble(1));
                } else {
                    earnings.add(0.0);
                }
            }

            connection.commit();
            connection.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return earnings;
    }

    public List<Double> getQuarterlyWriteOffs(String email, List<String> taxIds) {
        List<Double> writeOffs = new ArrayList<>();
        try {
            Class.forName("org.postgresql.Driver");
            Connection connection = DriverManager.getConnection(url, database, passwordd);
            connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            connection.setAutoCommit(false);

            String queryString = "SELECT SUM(w.\"writeOffValue\") FROM \"WriteOff\" w WHERE w.\"email\" = ? AND w.\"taxid\" = ?";
            PreparedStatement statement = connection.prepareStatement(queryString);

            for (String taxId : taxIds) {
                statement.setString(1, email);
                statement.setString(2, taxId);
                ResultSet resultSet = statement.executeQuery();
                if (resultSet.next()) {
                    writeOffs.add(resultSet.getDouble(1));
                } else {
                    writeOffs.add(0.0);
                }
            }

            connection.commit();
            connection.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return writeOffs;
    }



    public static void main(String[] args) {
        List<String> taxIds = Arrays.asList("Q1-2024", "Q4-2023", "Q3-2023", "Q2-2023");
        System.out.println(DashboardDao.INSTANCE.getQuarterlyEarnings("kolonos@gmail.com", taxIds));
        System.out.println(DashboardDao.INSTANCE.getQuarterlyWriteOffs("kolonos@gmail.com", taxIds));
    }
}
