package dao.selfemploymentform;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import model.selfemploymentform.historyofcompany.HistoryOfCompanyForm;
import model.selfemploymentform.partnerdetails.PartnerDetailsForm;
import utils.Utils;

/**
 *  DAO class for managing the history of company forms in the database.
 */
public enum HistoryOfCompanyDao {
    INSTANCE;
    /**
     * Saves a history of company form to the database.
     *
     * @param historyOfCompanyForm the HistoryOfCompanyForm object to be saved
     * @return true if the form is saved successfully, false otherwise
     */
    public boolean saveHistoryOfCompanyForm(HistoryOfCompanyForm historyOfCompanyForm) {
        String sql = "INSERT INTO \"HistoryOfCompanyForm\" (\"formId\",\"newlyStablished\",\"vat\"" +
                ",\"taxNumber\",\"continuity\",\"studentEmail\", \"staffEmail\") VALUES (?, ?, ?, ?, ?, ?, ?)";
        int newId=0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            String queryString = "SELECT \"formId\" FROM \"HistoryOfCompanyForm\" e ORDER BY \"formId\"  DESC LIMIT 1";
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
            statement.setBoolean(2, historyOfCompanyForm.getNewlyStablished());
            statement.setString(3, historyOfCompanyForm.getVat());
            statement.setString(4, historyOfCompanyForm.getTaxNumber());
            statement.setBoolean(5, historyOfCompanyForm.getContinuity());
            statement.setString(6, historyOfCompanyForm.getStudentEmail());
            statement.setString(7,"staff@gmail.com");
            statement.executeUpdate();
            statement.close();
            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback(); // Rollback transaction on error
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            if(conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }
    /**
     * Retrieves history form data for the specified email.
     *
     * @param email the email to retrieve form data for
     * @return a list containing the form data
     */
    public List<String> getHistoryForm(String email) {
        List<String> result = new ArrayList<>();
        int newId = 0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            String queryString = "SELECT \"newlyStablished\",\"vat\",\"taxNumber\",\"continuity\" FROM \"HistoryOfCompanyForm\" e WHERE e.\"studentEmail\"=? ";
            PreparedStatement statement = conn.prepareStatement(queryString);
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                result.add("Ja. Ga verder met vraag 7.");
//                result.add(resultSet.getString("vat"));
//                result.add((resultSet.getString("taxNumber")));
//                result.add(String.valueOf(resultSet.getBoolean("continuity")));
                System.out.println(result);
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
