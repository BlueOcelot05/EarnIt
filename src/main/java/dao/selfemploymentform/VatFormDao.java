package dao.selfemploymentform;

import java.sql.*;
import java.util.*;
import java.util.Date;
import model.selfemploymentform.taxadvisor.TaxAdvisorForm;
import model.selfemploymentform.vatform.VatForm;
import utils.Utils;
/**
 * DAO class for managing VAT forms in the database.
 */
public enum VatFormDao {
    INSTANCE;
    /**
     * Saves a VAT form to the database.
     *
     * @param form the VatForm object to be saved
     * @return true if the form is saved successfully, false otherwise
     */
    public boolean saveVatFormForm(VatForm form) {
        String sql = "INSERT INTO \"VatForm\" (\"formId\", \"turnover\", \"costs\", \"supplyEU\", \"clients\", " +
                "\"vatAddress\", \"streetName\", \"houseNumber\", \"suffix\", \"postalCode\", \"city\", " +
                "\"staff\", \"studentEmail\", \"staffEmail\") " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int newId=0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            String queryString = "SELECT \"formId\" FROM \"VatForm\" e ORDER BY \"formId\"  DESC LIMIT 1";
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
            pstmt.setInt(1, newId);
            pstmt.setString(2, form.getTurnover());
            pstmt.setString(3,form.getCosts());
            pstmt.setBoolean(4, form.getSupplyEU());
            pstmt.setInt(5, form.getClients());
            pstmt.setString(6, form.getVatAddress());
            pstmt.setString(7, form.getStreetName());
            pstmt.setInt(8, form.getHouseNumber());
            pstmt.setString(9, form.getSuffix());
            pstmt.setString(10, form.getPostalCode());
            pstmt.setString(11, form.getCity());
            pstmt.setBoolean(12, form.getStaff());
            pstmt.setString(13, form.getStudentEmail());
            pstmt.setString(14, form.getStaffEmail());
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
    /**
     * Retrieves VAT form data for the specified email.
     *
     * @param email the email to retrieve form data for
     * @return a map containing the form data
     */
    public Map<String,String> getVatForm(String email) {
        Map<String,String> result = new HashMap<>();
        int newId = 0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            String queryString = "SELECT \"turnover\",\"costs\",\"supplyEU\",\"clients\",\"vatAddress\",\"streetName\",\"houseNumber\",\"suffix\",\"postalCode\",\"city\",\"staff\" FROM \"VatForm\" e WHERE e.\"studentEmail\"=? ";
            PreparedStatement statement = conn.prepareStatement(queryString);
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                result.put("8.0_A9",resultSet.getString("turnover"));
                result.put("8.1_A9",resultSet.getString("costs"));
                result.put("checkbox_72zhjw","1");
                result.put("8.3",String.valueOf(resultSet.getInt("clients")));
                if(resultSet.getString("vatAddress").equals("other")) {
                    result.put("8.4","3. Ander adres. Vul het andere correspondentieadres voor de btw in.");
                }
                else {
                    result.put("8.4","1. Bedrijfsadres (gelijk aan vraag 1b)");
                }
                if(!resultSet.getString("vatAddress").equals("other")) {
                    result.put("8.5.0", "-");
                    result.put("8.5.1_HN","-");
                    result.put("8.5.2", "-");
                    result.put("8.5.3_PC", "-");
                    result.put("8.5.4", "-");
                }else {
                    result.put("text_66mpum", resultSet.getString("streetName"));
                    result.put("text_67kfzz", String.valueOf(resultSet.getInt("houseNumber")));
                    result.put("text_68wzpi", resultSet.getString("suffix"));
                    result.put("text_70kqvo", resultSet.getString("city"));
                    result.put("text_69hnlt", resultSet.getString("postalCode"));
                }
                result.put("9.0.","1");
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
