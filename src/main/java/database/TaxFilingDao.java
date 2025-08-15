package database;

import java.sql.*;

/**
 * class for managing tax filing operations in the database.
 */
public enum TaxFilingDao {
    INSTANCE;
    String passwordd = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";

    /**
     * Registers or updates a tax filing entry in the database.
     *
     * @param submitted indicates if the tax filing has been submitted
     * @param email     the email associated with the tax filing
     * @param taxId     the tax period ID
     * @return true if the tax filing is registered/updated successfully, false otherwise
     * @throws SQLException if a database access error occurs
     */
    public boolean registerTax(Boolean submitted, String email, String taxId) throws SQLException {
        setTaxIds(email, taxId);
        try {
            //for(String period : periods) {
                // Load the PostgreSQL driver
                Class.forName("org.postgresql.Driver");

                Connection connection = DriverManager.getConnection(url, database, passwordd);
                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);
                String query = "UPDATE \"TaxFiling\" SET \"totalEarnings\" = ?, \"taxDue\" = ?, \"email\" = ?, \"submitted\" = ? WHERE taxid = ?";

                PreparedStatement statement = connection.prepareStatement(query);
                statement.setString(1, taxId);

                String queryString = "SELECT SUM(e.value)  FROM \"Earnings\" e, \"TaxFiling\" t WHERE e.taxid = t.taxid AND t.taxid = ? AND t.email = ? AND t.email = e.email";
                PreparedStatement statement2 = connection.prepareStatement(queryString);
                statement2.setString(1, taxId);
                statement2.setString(2, email);
                ResultSet resultSet = statement2.executeQuery();
                double sum;
                if (resultSet.next()) {
                    sum = resultSet.getDouble(1);
                } else {
                    sum = 0;
                }
                double taxDue = sum * 0.21;

                statement.setDouble(1, sum);
                statement.setDouble(2, taxDue);
                statement.setString(3, email);
                statement.setBoolean(4, submitted);
                statement.setString(5, taxId);

                int rowsInserted = statement.executeUpdate(); // Use executeUpdate for INSERT statement
                if (rowsInserted > 0) {
                    connection.commit();
                    System.out.println("Tax Filing inserted successfully!");
//                    return true;
                }
                connection.rollback();
                statement.close();
                connection.close();
//                return false;
           // }
            return true;
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return false;
    }

    public static void main(String[] args) throws SQLException {
        TaxFilingDao.INSTANCE.registerTax(true, "kolonos@gmail.com", "Q2-2024");
    }
    /**
     * Ensures that a tax filing entry exists for the specified email and tax period ID.
     *
     * @param email the email associated with the tax filing
     * @param taxId the tax period ID
     * @throws SQLException if a database access error occurs
     */
    public void setTaxIds(String email, String taxId) throws  SQLException {
//        periods.add("Q1-2024");
//        periods.add("Q2-2024");
//        periods.add("Q3-2024");
//        periods.add("Q4-2024");

        String selectQuery = "SELECT 1 FROM \"TaxFiling\" WHERE taxid = ? AND email = ?";
        String insertQuery = "INSERT INTO \"TaxFiling\" (taxid, email, submitted) VALUES (?,?,?)";

        Connection connection = DriverManager.getConnection(url, database, passwordd);
        connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
        connection.setAutoCommit(false);
        try {
//            for (String period : periods) {
                PreparedStatement selectStatement = connection.prepareStatement(selectQuery);
                selectStatement.setString(1, taxId);
                selectStatement.setString(2, email);
                ResultSet resultSet = selectStatement.executeQuery();

                if (!resultSet.next()) {
                    PreparedStatement insertStatement = connection.prepareStatement(insertQuery);
                    insertStatement.setString(1, taxId);
                    insertStatement.setString(2,email);
                    insertStatement.setBoolean(3,false);
                    insertStatement.executeUpdate();
                    insertStatement.close();
                }

                selectStatement.close();
                resultSet.close();
//            }
            connection.commit();
        }catch (SQLException e){
            connection.rollback();
            throw e;
        }finally {
            connection.close();
        }
    }
}

