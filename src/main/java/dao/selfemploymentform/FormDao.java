//package dao.selfemploymentform;
//
//import model.selfemploymentform.employmentform.EmploymentForm;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//public enum FormDao {
//    INSTANCE;
//
//    // JDBC connection details
//    private static final String DB_URL = "jdbc:postgresql://bronto.ewi.utwente.nl:5432/dab_di23242b_38?currentSchema=earnit";
//    private static final String USERNAME = "dab_di23242b_38";
//    private static final String PASSWORD = "YJFIPAOcuu9l3UKZ";
//
//    // SQL queries
//    private static final String INSERT_FORM_SQL = "INSERT INTO self_employment_form (form_id, business_name, street_name, post_code, city, house_number, start_date, student_email, staff_email) " +
//            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
//    private static final String SELECT_FORM_SQL = "SELECT * FROM self_employment_form WHERE form_id = ?";
//    // Add other CRUD operations as needed (update, delete, etc.)
//
//    public boolean submitSelfEmploymentForm(EmploymentForm form) {
//        try (Connection conn = DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);
//             PreparedStatement pstmt = conn.prepareStatement(INSERT_FORM_SQL)) {
//
//            pstmt.setString(1, form.getFormId());
//            pstmt.setString(2, form.getBusinessName());
//            pstmt.setString(3, form.getStreetName());
//            pstmt.setString(4, form.getPostCode());
//            pstmt.setString(5, form.getCity());
//            pstmt.setString(6, form.getHouseNumber());
//            pstmt.setDate(7, java.sql.Date.valueOf(form.getStartDate()));
//            pstmt.setString(8, form.getStudentEmail());
//            pstmt.setString(9, form.getStaffEmail());
//
//            int rowsInserted = pstmt.executeUpdate();
//            return rowsInserted > 0;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    public EmploymentForm getSelfEmploymentForm(String formId) {
//        try (Connection conn = DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);
//             PreparedStatement pstmt = conn.prepareStatement(SELECT_FORM_SQL)) {
//
//            pstmt.setString(1, formId);
//            ResultSet rs = pstmt.executeQuery();
//            if (rs.next()) {
//                return extractSelfEmploymentFormFromResultSet(rs);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//
//    private EmploymentForm extractSelfEmploymentFormFromResultSet(ResultSet rs) throws SQLException {
//        EmploymentForm form = new EmploymentForm();
//        form.setFormId(rs.getString("form_id"));
//        form.setBusinessName(rs.getString("business_name"));
//        form.setStreetName(rs.getString("street_name"));
//        form.setPostCode(rs.getString("post_code"));
//        form.setCity(rs.getString("city"));
//        form.setHouseNumber(rs.getString("house_number"));
//        form.setStartDate(rs.getDate("start_date").toLocalDate());
//        form.setStudentEmail(rs.getString("student_email"));
//        form.setStaffEmail(rs.getString("staff_email"));
//        return form;
//    }
//
//    // Other methods like updateSelfEmploymentForm(), deleteSelfEmploymentForm(), etc. can be added similarly
//}
