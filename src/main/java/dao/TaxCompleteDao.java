package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import utils.Utils;
/**
 *  DAO class for managing tax completion updates in the database.
 */
public enum TaxCompleteDao {
    INSTANCE;

    /**
     * Updates the tax filing status for a specific quarter and email.
     *
     * @param quarter the quarter for which the tax filing status is to be updated
     * @param email the email of the user
     * @param sucess the new status of the tax filing (true if submitted, false otherwise)
     */
    public void CompleteTax(String quarter,String email, boolean sucess ) {
        try {
            Connection conn = Utils.getConnection();
            String queryString = "UPDATE   \"TaxFiling\" t SET submitted=? WHERE t.taxid=? AND t.email=? ";
            PreparedStatement statement = conn.prepareStatement(queryString);
            statement.setBoolean(1, sucess);
            statement.setString(2, quarter);
            statement.setString(3, email);
            statement.execute();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        TaxCompleteDao.INSTANCE.CompleteTax("Q2-2024", "kolonos@gmail.com", false);
    }
}
