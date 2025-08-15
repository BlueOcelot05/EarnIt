package dao.selfemploymentform;

import java.sql.*;
import java.util.*;
import java.util.Date;
import model.selfemploymentform.entrepreneurform.EntrepreneurForm;
import model.selfemploymentform.signature.SignaturesForm;
import utils.Utils;
/**
 *  DAO class for managing signature forms in the database.
 */
public enum SignaturesDao {
    INSTANCE;
    /**
     * Saves a signature form to the database.
     *
     * @param signaturesForm the SignaturesForm object to be saved
     * @return true if the form is saved successfully, false otherwise
     */
    public boolean saveSignaturesForm(SignaturesForm signaturesForm) {
        String sql = "INSERT INTO \"Signatures\" (\"formId\",\"signature\",\"studentEmail\", \"staffEmail\") VALUES (?, ?, ?, ?)";
        int newId=0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            String queryString = "SELECT \"formId\" FROM \"Signatures\" e ORDER BY \"formId\"  DESC LIMIT 1";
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
            statement.setInt(1,newId);
            statement.setString(2, signaturesForm.getSignature());
            statement.setString(3,signaturesForm.getStudentEmail());
            statement.setString(4,"staff@gmail.com");
            statement.executeUpdate();
            statement.close();
            conn.commit();
            return true;
        } catch (SQLException e) {
            System.err.println("ERROR IN THE SQL OF SIGNATURES DAO");
            try {
                conn.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        } finally {
            try {
                conn.close(); // Ensure connection is closed
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }
    /**
     * Retrieves the signature image for the specified email.
     *
     * @param email the email to retrieve the signature for
     * @return the signature image as a base64-encoded string
     */
    public String getSignatureImage(String email) {
        Connection conn = null;
        String signatureImage = null;
        try {
            conn = Utils.getConnection();
            String queryString = "SELECT \"signature\" FROM \"Signatures\" WHERE \"studentEmail\"=?";
            PreparedStatement statement = conn.prepareStatement(queryString);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                signatureImage = resultSet.getString("signature");
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback(); // Rollback transaction on error
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return signatureImage;
    }
    /**
     * Retrieves signature form data for the specified email.
     *
     * @param email the email to retrieve form data for
     * @return a map containing the form data
     */
    public Map<String, String> getSignatureForm(String email) {
        Map<String, String> result = new HashMap<>();
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            String queryString = "SELECT e.\"name\", e.\"streetname\", e.\"housenum\", e.\"suffix\", e.\"postalcode\", e.\"city\", e.\"birthdate\", e.\"bsn\", s.\"signature\" " +
                    "FROM \"EntrepreneurForm\" e " +
                    "JOIN \"Signatures\" s ON e.\"studentemail\" = s.\"studentEmail\" " +
                    "WHERE e.\"studentemail\" = ?";

            PreparedStatement statement = conn.prepareStatement(queryString);
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                result.put("11.0", resultSet.getString("name"));
                result.put("11.1.0", resultSet.getString("streetname"));
                result.put("11.1.1_HN", resultSet.getString("housenum"));
                result.put("11.1.2", resultSet.getString("suffix"));
                result.put("11.2_PC", resultSet.getString("postalcode"));
                result.put("11.3", resultSet.getString("city"));
                Date date = (resultSet.getDate("birthdate"));
                String[] dateParts = date.toString().split("-");
                result.put("11.date04.d_F",String.valueOf(dateParts[2]));
                result.put("11.date04.m_F",String.valueOf(dateParts[1]));
                result.put("11.date04.y_F",String.valueOf(dateParts[0]));

//                result.put("bsn", resultSet.getString("bsn"));
//                result.put("text_71pgqs", resultSet.getString("signature"));
             //   System.out.println(result);
            }
            conn.commit();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback(); // Rollback transaction on error
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return result;
    }
}
