package dao.selfemploymentform;

import java.sql.*;
import model.selfemploymentform.entrepreneurform.EntrepreneurForm;
import model.selfemploymentform.partnerdetails.PartnerDetailsForm;
import utils.Utils;
/**
 * DAO class for managing partner details forms in the database.
 */
public enum PartnerDetailsFormDao {

    INSTANCE;
    /**
     * Saves a partner details form to the database.
     *
     * @param partnerDetailsForm the PartnerDetailsForm object to be saved
     * @return true if the form is saved successfully, false otherwise
     */
    public boolean savePartnerDetailsForm(PartnerDetailsForm partnerDetailsForm) {
        String sql = "INSERT INTO \"PartnerDetailsForm\" (\"formId\",\"name\",\"streetName\",\"houseNumber\",\"suffix\",\"postalCode\",\"city\",\"phoneNumber\"" +
                ",\"birthDate\",\"bsn\",\"studentEmail\", \"staffEmail\") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int newId=0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            String queryString = "SELECT \"formId\" FROM \"PartnerDetailsForm\" e ORDER BY \"formId\"  DESC LIMIT 1";
            Statement statement2 = conn.createStatement();
            ResultSet resultSet = statement2.executeQuery(queryString);
            String formid = null;
            if (resultSet.next()) {
                formid = resultSet.getString("formId");
            } else{
                formid = "0";
            }
            newId = Integer.parseInt(formid) + 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try (PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setString(1,String.valueOf(newId));
            statement.setString(2, partnerDetailsForm.getName());
            statement.setString(3, partnerDetailsForm.getStreetName());
            statement.setInt(4, partnerDetailsForm.getHouseNumber());
            statement.setString(5, partnerDetailsForm.getSuffix());
            statement.setString(6, partnerDetailsForm.getPostCode());
            statement.setString(7, partnerDetailsForm.getCity());
            statement.setString(8, partnerDetailsForm.getPhoneNumber());
            statement.setDate(9, partnerDetailsForm.getBirthDate());
            statement.setString(10, partnerDetailsForm.getBsn());
            statement.setString(11,"kolonos@gmail.com");
            statement.setString(12,"staff@gmail.com");
            statement.executeUpdate();
            statement.close();
            conn.commit();
            return true;
        } catch (SQLException e) {
            System.err.println("ERROR IN THE SQL OF PARTNER DETAILS DAO");
            try {
                conn.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        }finally {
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
