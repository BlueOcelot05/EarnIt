package dao.selfemploymentform;

import java.sql.*;
import java.util.*;
import java.util.Date;
import model.selfemploymentform.natureofcompany.NatureOfCompanyForm;
import model.selfemploymentform.partnerdetails.PartnerDetailsForm;
import utils.Utils;
/**
 *  DAO class for managing nature of company forms in the database.
 */
public enum NatureOfCompanyDao {
    INSTANCE;
    /**
     * Saves a nature of company form to the database.
     *
     * @param natureOfCompanyForm the NatureOfCompanyForm object to be saved
     * @return true if the form is saved successfully, false otherwise
     */
    public boolean saveNatureOfCompanyForm(NatureOfCompanyForm natureOfCompanyForm) {
        String sql = "INSERT INTO \"NatureOfCompanyForm\" (\"formId\",\"description\",\"studentEmail\", \"staffEmail\") VALUES (?, ?, ?, ?)";
        int newId=0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            String queryString = "SELECT \"formId\" FROM \"NatureOfCompanyForm\" e ORDER BY \"formId\"  DESC LIMIT 1";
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
            statement.setString(2,natureOfCompanyForm.getDescription());
            statement.setString(3,natureOfCompanyForm.getStudentEmail());
            statement.setString(4,"staff@gmail.com");
            statement.executeUpdate();
            statement.close();
            conn.commit();
            return true;
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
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
    /**
     * Retrieves nature of company form data for the specified email.
     *
     * @param email the email to retrieve form data for
     * @return a map containing the form data
     */
    public Map<String,String> getNatureOfCompanyForm(String email) {
        Map<String,String> result = new HashMap<>();
        int newId = 0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            String queryString = "SELECT \"description\" FROM \"NatureOfCompanyForm\" e WHERE e.\"studentEmail\"=? ";
            PreparedStatement statement = conn.prepareStatement(queryString);
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();
//            String toSplit = resultSet.getString("description");
            if (resultSet.next()) {
                String description = resultSet.getString("description");
                String[] sentences = description.split("\\.\\s*"); // Split by period followed by optional whitespace
                String[] keys = {"text_58fpdt", "text_59zynu", "text_60ctak", "text_61flgm", "text_62mcjc", "text_63rwqm", "text_64oqpe", "text_65jyte"};

                for (int i = 0; i < sentences.length && i < keys.length; i++) {
                    result.put(keys[i], sentences[i].trim()); // Store each sentence in the map
                }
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
