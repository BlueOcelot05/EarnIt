package database;

import java.sql.*;
import model.Registered;
import utils.Utils;

/**
 * The RegisterStudent class handles the registration process of students.
 * It stores user details in the PostgreSQL database.
 */
public enum RegisterStudentDao {
    INSTANCE;
    String passwordd = "YJFIPAOcuu9l3UKZ";
    String host = "bronto.ewi.utwente.nl";
    String database = "dab_di23242b_38";
    String url = "jdbc:postgresql://" + host + ":5432/" + database + "?currentSchema=earnit";

    /**
     * Registers a new student with the provided details.
     *
     * @param email       the student's email
     * @param bsn         the student's BSN (social security number)
     * @param btw         the student's BTW (tax number)
     * @param address     the student's address
     * @param postCode    the student's postal code
     * @param phoneNumber the student's phone number
     * @return true if the registration is successful, false otherwise
     */
    public boolean saveDetails(String email, long bsn, String btw, String address, String postCode, String phoneNumber, String house_num, String suffix, String city) {
        try {
            Class.forName("org.postgresql.Driver");

            try (Connection connection = DriverManager.getConnection(url, database, passwordd)) {
                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);

                String query = "UPDATE \"RegisteredStudent\" SET bsn = ?, btw = ?, address = ?, postCode = ?, phoneNumber = ?, house_num = ?, suffix = ?, city = ? WHERE email = ?";
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setLong(1, bsn);
                    statement.setString(2, btw);
                    statement.setString(3, address);
                    statement.setString(4, postCode);
                    statement.setString(5, phoneNumber);
                    statement.setString(6, house_num);
                    statement.setString(7, suffix);
                    statement.setString(8, city);
                    statement.setString(9, email);

                    int rowsInserted = statement.executeUpdate();
                    if (rowsInserted > 0) {
                        connection.commit();
                        System.out.println("Student was registered successfully!");
                        return true;
                    } else {
                        connection.rollback();
                    }
                }
            }
        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return false;
    }

    public boolean saveAndApplyForBTW(String email, long bsn, String address, String postCode, String phoneNumber, String houseNum, String suffix, String city) {
        try {
            Class.forName("org.postgresql.Driver");

            try (Connection connection = DriverManager.getConnection(url, database, passwordd)) {
                connection.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
                connection.setAutoCommit(false);

                String query = "UPDATE \"RegisteredStudent\" SET bsn = ?, address = ?, postCode = ?, phoneNumber = ?, house_num = ?, suffix = ?, city = ? WHERE email = ?";
                try (PreparedStatement statement = connection.prepareStatement(query)) {
                    statement.setLong(1, bsn);
                    statement.setString(2, address);
                    statement.setString(3, postCode);
                    statement.setString(4, phoneNumber);
                    statement.setString(5, houseNum);
                    statement.setString(6, suffix);
                    statement.setString(7, city);
                    statement.setString(8, email);

                    int rowsInserted = statement.executeUpdate();
                    if (rowsInserted > 0) {
                        connection.commit();
                        return true;
                    } else {
                        connection.rollback();
                    }
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return false;
    }


    public Registered  getStudent(String email){
        Registered student=new Registered();
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            String queryString = "SELECT e.\"email\",\"btw\",\"address\",\"house_num\",\"phonenumber\",s.\"name\",s.\"surname\" FROM \"RegisteredStudent\" e, \"student\" s WHERE e.\"email\"=? AND e.\"email\"=s.\"email\" ";
            PreparedStatement statement = conn.prepareStatement(queryString);
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                student.setName(resultSet.getString("name")+" "+resultSet.getString("surname"));
                student.setEmail(resultSet.getString("email"));
                student.setBtw(String.valueOf(resultSet.getLong("btw")));
                student.setAdress(resultSet.getString("address")+" "+resultSet.getString("house_num"));
                student.setPhone(resultSet.getString("phonenumber"));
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
        return student;
    }
    public static void main(String[] args) {

      //  RegisterStudent.INSTANCE.saveDetails("beleza@gmail.com", 123456781L, 987653321L, "UTwente", "7522CN", "+3164385235", "43", "b", "Chernobyl");
   RegisterStudentDao.INSTANCE.getStudent("kolonos@gmail.com");

    }
}

