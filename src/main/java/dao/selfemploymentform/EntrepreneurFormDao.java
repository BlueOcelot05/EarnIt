package dao.selfemploymentform;

import java.sql.*;
import java.util.*;
import java.util.Date;
import model.selfemploymentform.entrepreneurform.EntrepreneurForm;
import utils.Utils;

/**
 * DAO class for managing entrepreneur forms in the database.
 */
public enum EntrepreneurFormDao {
    INSTANCE;
    /**
     * Saves an entrepreneur form to the database.
     *
     * @param entrepreneurForm the EntrepreneurForm object to be saved
     * @return true if the form is saved successfully, false otherwise
     */
    public boolean saveEntrepreneurForm(EntrepreneurForm entrepreneurForm) {
        String sql = "INSERT INTO \"EntrepreneurForm\" (\"id\",\"name\",\"streetname\",\"housenum\",\"suffix\",\"postalcode\",\"city\"" +
                ",\"birthdate\",\"bsn\",\"studentemail\", \"staffemail\") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int newId=0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            String queryString = "SELECT \"id\" FROM \"EntrepreneurForm\" e ORDER BY \"id\"  DESC LIMIT 1";
            Statement statement2 = conn.createStatement();
            ResultSet resultSet = statement2.executeQuery(queryString);
            String formid = null;
            if (resultSet.next()) {
                formid = resultSet.getString("id");
            } else{
                formid = "0";
            }
            newId = Integer.parseInt(formid) + 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try (PreparedStatement statement = conn.prepareStatement(sql)) {
            statement.setInt(1,newId);
            statement.setString(2, entrepreneurForm.getName());
            statement.setString(3, entrepreneurForm.getStreetName());
            statement.setInt(4, entrepreneurForm.getHouseNumber());
            statement.setString(5, entrepreneurForm.getSuffix());
            statement.setString(6, entrepreneurForm.getPostCode());
            statement.setString(7, entrepreneurForm.getCity());
            statement.setDate(8, entrepreneurForm.getBirthDate());
            statement.setInt(9, entrepreneurForm.getBsn());
            statement.setString(10, entrepreneurForm.getStudentEmail());
            statement.setString(11, entrepreneurForm.getStaffEmail());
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
            System.err.println("ERROR IN THE SQL OF ENTREPRENEUR DAO");
        }
        return false;
    }
    /**
     * gets entrepreneur form data for the specified email.
     *
     * @param email the email to retrieve form data for
     * @return a map containing the form data
     */
    public Map<String,String> getEntrepreneurForm(String email) {
        List<String> result = new ArrayList<>();
        Map<String, String> stringMap = new HashMap<>();
        int newId = 0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            String queryString = "SELECT \"name\",\"streetname\",\"housenum\",\"suffix\",\"postalcode\",\"city\",\"birthdate\",\"bsn\" FROM \"EntrepreneurForm\" e WHERE e.\"studentemail\"=? ";
            PreparedStatement statement = conn.prepareStatement(queryString);
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();



            if (resultSet.next()) {
                stringMap.put("text_1wjou", resultSet.getString("name"));
                stringMap.put("text_2uomv",resultSet.getString("streetname"));
                stringMap.put("text_3erzr",String.valueOf(resultSet.getInt("housenum")));
                stringMap.put("text_4oalz",resultSet.getString("suffix"));
                stringMap.put("text_35uue",resultSet.getString("city"));
                stringMap.put("text_38wdge",resultSet.getString("postalcode")); // tel num
                Date date = (resultSet.getDate("birthdate"));
                String[] dateParts = date.toString().split("-");
                stringMap.put("text_49ibmg",String.valueOf(dateParts[0]));
                stringMap.put("text_51iokc",String.valueOf(dateParts[1]));
                stringMap.put("text_53qwxg",String.valueOf(dateParts[2]));
                stringMap.put("text_54dfea",String.valueOf(resultSet.getInt("postalcode")));
                stringMap.put("text_55abcy",String.valueOf(resultSet.getInt("bsn")));
                stringMap.put("checkbox_56uwwl","0");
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
        return stringMap;
    }

    public Map<String, String> getEntrepreneurForm2(String email) {
        Map<String, String> stringMap = new HashMap<>();
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            String queryString = "SELECT \"name\", \"streetname\", \"housenum\", \"suffix\", \"postalcode\", \"city\", \"birthdate\", \"bsn\" FROM \"EntrepreneurForm\" e WHERE e.\"studentemail\" = ?";
            PreparedStatement statement = conn.prepareStatement(queryString);
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                stringMap.put("name", resultSet.getString("name"));
                stringMap.put("streetname", resultSet.getString("streetname"));
                stringMap.put("housenum", String.valueOf(resultSet.getInt("housenum")));
                stringMap.put("suffix", resultSet.getString("suffix"));
                stringMap.put("city", resultSet.getString("city"));
                stringMap.put("postalcode", resultSet.getString("postalcode"));
                stringMap.put("birthdate", resultSet.getDate("birthdate").toString());
                stringMap.put("bsn", String.valueOf(resultSet.getInt("bsn")));
            }
            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return stringMap;
    }

}
