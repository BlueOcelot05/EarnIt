package dao.selfemploymentform;

import java.sql.*;
import model.selfemploymentform.employmentform.EmploymentForm;
import model.selfemploymentform.taxadvisor.TaxAdvisorForm;
import utils.Utils;
/**
 * DAO class for managing tax advisor forms in the database.
 */
public enum TaxAdvisorFormDao {
    INSTANCE;
    /**
     * Saves a tax advisor form to the database.
     *
     * @param form the TaxAdvisorForm object to be saved
     * @return true if the form is saved successfully, false otherwise
     */
    public boolean saveTaxAdvisorForm(TaxAdvisorForm form) {
        String sql = "INSERT INTO \"TaxAdvisorForm\" (\"formId\",\"name\",\"contactName\"," +
                "\"streetName\",\"houseNumber\",\"suffix\",\"postalCode\",\"city\",\"phoneNumber\"," +
                "\"regNumber\",\"studentEmail\", \"staffEmail\") " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int newId=0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            String queryString = "SELECT \"formId\" FROM \"TaxAdvisorForm\" e ORDER BY \"formId\"  DESC LIMIT 1";
            Statement statement2 = conn.createStatement();
            ResultSet resultSet = statement2.executeQuery(queryString);
            String formid = "0";
            if (resultSet.next()) {
                formid = resultSet.getString("formId");
            }
            if (formid == null || formid.isEmpty()) {
                formid = "0";
            }
            newId = Integer.parseInt(formid) + 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, String.valueOf(newId));
            pstmt.setString(2, form.getName());
            pstmt.setString(3,form.getContactName());
            pstmt.setString(4, form.getStreetName());
            pstmt.setInt(5, form.getHouseNumber());
            pstmt.setString(6, form.getSuffix());
            pstmt.setString(7, form.getPostalCode());
            pstmt.setString(8, form.getCity());
            pstmt.setString(9, form.getPhoneNumber());
            pstmt.setString(10, form.getRegNumber());
            pstmt.setString(11,"kolonos@gmail.com");
            pstmt.setString(12,"staff@gmail.com");
            pstmt.executeUpdate();
            pstmt.close();
            conn.commit();
            return true;
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close(); // Ensure connection is closed
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }
}
