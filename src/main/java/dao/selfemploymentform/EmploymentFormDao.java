package dao.selfemploymentform;

import java.sql.*;
import java.time.LocalDate;
import java.util.*;
import java.util.Date;
import model.Formmodel;
import model.selfemploymentform.employmentform.EmploymentForm;
import utils.Utils;

/**
 *  DAO class for managing employment forms in the database.
 */
public enum EmploymentFormDao {
    INSTANCE;
    /**
     * Saves an employment form to the database.
     *
     * @param form the EmploymentForm object to be saved
     * @return true if the form is saved successfully, false otherwise
     */
    public boolean saveEmploymentForm(EmploymentForm form) {
        String sql = "INSERT INTO \"EmploymentForm\" (\"formId\",\"businessName\",\"streetName\",\"postCode\",\"city\"," +
                "\"houseNumber\", "+"\"startDate\",\"studentEmail\", \"staffEmail\"," +
                "\"adressuffix\",\"companyphone\",\"website\", \"submitDate\") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int newId=0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            String queryString = "SELECT \"formId\" FROM \"EmploymentForm\" e ORDER BY \"formId\"  DESC LIMIT 1";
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

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, newId);
            pstmt.setString(2, form.getBusinessName());
            pstmt.setString(3, form.getStreetName());
            pstmt.setString(4, form.getPostCode());
            pstmt.setString(5, form.getCity());
            pstmt.setInt(6, form.getHouseNumber());
            pstmt.setDate(7, form.getStartDate());
            pstmt.setString(8,form.getStudentEmail());
            pstmt.setString(9,"staff@gmail.com");
            pstmt.setString(12, form.getWebsite());
            pstmt.setString(10, form.getSuffix());
            pstmt.setString(11, form.getPhoneNumber());
            pstmt.setDate(13, java.sql.Date.valueOf(LocalDate.now()));
            pstmt.executeUpdate();
            conn.commit();
            pstmt.close();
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
     * Retrieves a list of employment forms that are not yet approved, limited by the specified number.
     *
     * @param how the number of forms to retrieve
     * @return a list of Employmentformmodel objects
     */
    public List<Formmodel> getallemploymentforms(int how){
        List<Formmodel> result = new ArrayList<>();
        Connection conn = null;
        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");
            conn = Utils.getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            String query = "SELECT DISTINCT e.\"formId\", e.\"businessName\", e.\"streetName\", e.\"postCode\", e.\"city\", e.\"houseNumber\", e.\"startDate\", e.\"adressuffix\", e.\"companyphone\", e.\"website\", e.\"submitDate\", e.\"approved\", " +
                    "ef.\"name\" AS entrepreneurName, ef.\"streetname\" AS entrepreneurStreetName, ef.\"housenum\" AS entrepreneurHouseNum, ef.\"suffix\" AS entrepreneurSuffix, ef.\"postalcode\" AS entrepreneurPostCode, ef.\"city\" AS entrepreneurCity, ef.\"birthdate\" AS entrepreneurBirthDate, ef.\"bsn\" AS entrepreneurBsn, " +
                    "p.\"name\" AS partnerName, p.\"streetName\" AS partnerStreetName, p.\"houseNumber\" AS partnerHouseNum, p.\"suffix\" AS partnerSuffix, p.\"postalCode\" AS partnerPostCode, p.\"city\" AS partnerCity, p.\"phoneNumber\" AS partnerPhoneNumber, p.\"birthDate\" AS partnerBirthDate, p.\"bsn\" AS partnerBsn, " +
                    "t.\"name\" AS taxAdvisorName, t.\"contactName\" AS taxAdvisorContactName, t.\"streetName\" AS taxAdvisorStreetName, t.\"houseNumber\" AS taxAdvisorHouseNumber, t.\"suffix\" AS taxAdvisorSuffix, t.\"postalCode\" AS taxAdvisorPostalCode, t.\"city\" AS taxAdvisorCity, t.\"phoneNumber\" AS taxAdvisorPhoneNumber, t.\"regNumber\" AS taxAdvisorRegNumber, " +
                    "h.\"newlyStablished\" AS historyNewlyStablished, h.\"vat\" AS historyVat, h.\"taxNumber\" AS historyTaxNumber, h.\"continuity\" AS historyContinuity, " +
                    "n.\"description\" AS natureDescription, " +
                    "v.\"turnover\" AS vatTurnover, v.\"costs\" AS vatCosts, v.\"supplyEU\" AS vatSupplyEU, v.\"clients\" AS vatClients, v.\"vatAddress\" AS vatAddress, v.\"streetName\" AS vatStreetName, v.\"houseNumber\" AS vatHouseNumber, v.\"suffix\" AS vatSuffix, v.\"postalCode\" AS vatPostalCode, v.\"city\" AS vatCity, " +
                    "s.\"signature\" AS signatureData, " +
                    "e.\"studentEmail\" " +
                    "FROM \"EmploymentForm\" e " +
                    "LEFT JOIN \"EntrepreneurForm\" ef ON e.\"studentEmail\" = ef.\"studentemail\" " +
                    "LEFT JOIN \"PartnerDetailsForm\" p ON e.\"studentEmail\" = p.\"studentEmail\" " +
                    "LEFT JOIN \"TaxAdvisorForm\" t ON e.\"studentEmail\" = t.\"studentEmail\" " +
                    "LEFT JOIN \"HistoryOfCompanyForm\" h ON e.\"studentEmail\" = h.\"studentEmail\" " +
                    "LEFT JOIN \"NatureOfCompanyForm\" n ON e.\"studentEmail\" = n.\"studentEmail\" " +
                    "LEFT JOIN \"VatForm\" v ON e.\"studentEmail\" = v.\"studentEmail\" " +
                    "LEFT JOIN \"Signatures\" s ON e.\"studentEmail\" = s.\"studentEmail\" " +
                    "ORDER BY e.\"formId\"" +
                    "LIMIT ?";

            PreparedStatement statement = conn.prepareStatement(query);
            statement.setInt(1, how);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                System.out.println(resultSet.toString());

                Formmodel form = new Formmodel();

                // EmploymentForm fields
                form.setCity(resultSet.getString("city"));
                form.setHousenum(String.valueOf(resultSet.getInt("houseNumber")));
                form.setStreet(resultSet.getString("streetName"));
                form.setPostcode(resultSet.getString("postCode"));
                form.setStartdate(String.valueOf(resultSet.getDate("startDate")));
                form.setWebsite(resultSet.getString("website"));
                form.setAddressuffix(resultSet.getString("adressuffix"));
                form.setCompanyphone(resultSet.getString("companyphone"));
                form.setEmail(resultSet.getString("studentEmail"));
                form.setBusnises(resultSet.getString("businessName"));
                form.setFormid(String.valueOf(resultSet.getInt("formId")));

                if (resultSet.getBoolean("approved")) {
                    form.setApproved("Approved");
                } else {
                    form.setApproved("Pending review");
                }

                form.setSumbitdate(String.valueOf(resultSet.getDate("submitDate")));

                // EntrepreneurForm fields
                form.setEntrepreneurName(resultSet.getString("entrepreneurName"));
                form.setEntrepreneurStreetName(resultSet.getString("entrepreneurStreetName"));
                form.setEntrepreneurHouseNum(resultSet.getString("entrepreneurHouseNum"));
                form.setEntrepreneurSuffix(resultSet.getString("entrepreneurSuffix"));
                form.setEntrepreneurPostCode(resultSet.getString("entrepreneurPostCode"));
                form.setEntrepreneurCity(resultSet.getString("entrepreneurCity"));
                form.setEntrepreneurBirthDate(String.valueOf(resultSet.getDate("entrepreneurBirthDate")));
                form.setEntrepreneurBsn(resultSet.getString("entrepreneurBsn"));

                // PartnerDetailsForm fields
                form.setPartnerName(resultSet.getString("partnerName"));
                form.setPartnerStreetName(resultSet.getString("partnerStreetName"));
                form.setPartnerHouseNum(resultSet.getString("partnerHouseNum"));
                form.setPartnerSuffix(resultSet.getString("partnerSuffix"));
                form.setPartnerPostCode(resultSet.getString("partnerPostCode"));
                form.setPartnerCity(resultSet.getString("partnerCity"));
                form.setPartnerPhoneNumber(resultSet.getString("partnerPhoneNumber"));
                form.setPartnerBirthDate(String.valueOf(resultSet.getDate("partnerBirthDate")));
                form.setPartnerBsn(resultSet.getString("partnerBsn"));

                // TaxAdvisorForm fields
                form.setTaxAdvisorName(resultSet.getString("taxAdvisorName"));
                form.setTaxAdvisorContactName(resultSet.getString("taxAdvisorContactName"));
                form.setTaxAdvisorStreetName(resultSet.getString("taxAdvisorStreetName"));
                form.setTaxAdvisorHouseNumber(resultSet.getString("taxAdvisorHouseNumber"));
                form.setTaxAdvisorSuffix(resultSet.getString("taxAdvisorSuffix"));
                form.setTaxAdvisorPostalCode(resultSet.getString("taxAdvisorPostalCode"));
                form.setTaxAdvisorCity(resultSet.getString("taxAdvisorCity"));
                form.setTaxAdvisorPhoneNumber(resultSet.getString("taxAdvisorPhoneNumber"));
                form.setTaxAdvisorRegNumber(resultSet.getString("taxAdvisorRegNumber"));

                // HistoryOfCompanyForm fields
                form.setHistoryNewlyStablished(resultSet.getString("historyNewlyStablished"));
                form.setHistoryVat(resultSet.getString("historyVat"));
                form.setHistoryTaxNumber(resultSet.getString("historyTaxNumber"));
                form.setHistoryContinuity(resultSet.getString("historyContinuity"));

                // NatureOfCompanyForm fields
                form.setNatureDescription(resultSet.getString("natureDescription"));

                // VatForm fields
                form.setVatTurnover(resultSet.getString("vatTurnover"));
                form.setVatCosts(resultSet.getString("vatCosts"));
                form.setVatSupplyEU(resultSet.getString("vatSupplyEU"));
                form.setVatClients(resultSet.getString("vatClients"));
                form.setVatAddress(resultSet.getString("vatAddress"));
                form.setVatStreetName(resultSet.getString("vatStreetName"));
                form.setVatHouseNumber(resultSet.getString("vatHouseNumber"));
                form.setVatSuffix(resultSet.getString("vatSuffix"));
                form.setVatPostalCode(resultSet.getString("vatPostalCode"));
                form.setVatCity(resultSet.getString("vatCity"));

                // Signature fields
                form.setSignatureData(resultSet.getString("signatureData"));

                result.add(form);
            }

        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return result;
    }
    public List<Formmodel> getspecificform(String email){
        List<Formmodel> result = new ArrayList<>();
        Connection conn = null;
        try {
            // Load the PostgreSQL driver
            Class.forName("org.postgresql.Driver");
            conn = Utils.getConnection();
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            String queryString = "SELECT DISTINCT e.\"formId\", e.\"businessName\", e.\"streetName\", e.\"postCode\", e.\"city\", e.\"houseNumber\", e.\"startDate\", e.\"adressuffix\", e.\"companyphone\", e.\"website\", e.\"submitDate\", e.\"approved\", " +
                    "ef.\"name\" AS entrepreneurName, ef.\"streetname\" AS entrepreneurStreetName, ef.\"housenum\" AS entrepreneurHouseNum, ef.\"suffix\" AS entrepreneurSuffix, ef.\"postalcode\" AS entrepreneurPostCode, ef.\"city\" AS entrepreneurCity, ef.\"birthdate\" AS entrepreneurBirthDate, ef.\"bsn\" AS entrepreneurBsn, " +
                    "p.\"name\" AS partnerName, p.\"streetName\" AS partnerStreetName, p.\"houseNumber\" AS partnerHouseNum, p.\"suffix\" AS partnerSuffix, p.\"postalCode\" AS partnerPostCode, p.\"city\" AS partnerCity, p.\"phoneNumber\" AS partnerPhoneNumber, p.\"birthDate\" AS partnerBirthDate, p.\"bsn\" AS partnerBsn, " +
                    "t.\"name\" AS taxAdvisorName, t.\"contactName\" AS taxAdvisorContactName, t.\"streetName\" AS taxAdvisorStreetName, t.\"houseNumber\" AS taxAdvisorHouseNumber, t.\"suffix\" AS taxAdvisorSuffix, t.\"postalCode\" AS taxAdvisorPostalCode, t.\"city\" AS taxAdvisorCity, t.\"phoneNumber\" AS taxAdvisorPhoneNumber, t.\"regNumber\" AS taxAdvisorRegNumber, " +
                    "h.\"newlyStablished\" AS historyNewlyStablished, h.\"vat\" AS historyVat, h.\"taxNumber\" AS historyTaxNumber, h.\"continuity\" AS historyContinuity, " +
                    "n.\"description\" AS natureDescription, " +
                    "v.\"turnover\" AS vatTurnover, v.\"costs\" AS vatCosts, v.\"supplyEU\" AS vatSupplyEU, v.\"clients\" AS vatClients, v.\"vatAddress\" AS vatAddress, v.\"streetName\" AS vatStreetName, v.\"houseNumber\" AS vatHouseNumber, v.\"suffix\" AS vatSuffix, v.\"postalCode\" AS vatPostalCode, v.\"city\" AS vatCity, " +
                    "s.\"signature\" AS signatureData, " +
                    "e.\"studentEmail\" " +
                    "FROM \"EmploymentForm\" e " +
                    "LEFT JOIN \"EntrepreneurForm\" ef ON e.\"studentEmail\" = ef.\"studentemail\" " +
                    "LEFT JOIN \"PartnerDetailsForm\" p ON e.\"studentEmail\" = p.\"studentEmail\" " +
                    "LEFT JOIN \"TaxAdvisorForm\" t ON e.\"studentEmail\" = t.\"studentEmail\" " +
                    "LEFT JOIN \"HistoryOfCompanyForm\" h ON e.\"studentEmail\" = h.\"studentEmail\" " +
                    "LEFT JOIN \"NatureOfCompanyForm\" n ON e.\"studentEmail\" = n.\"studentEmail\" " +
                    "LEFT JOIN \"VatForm\" v ON e.\"studentEmail\" = v.\"studentEmail\" " +
                    "LEFT JOIN \"Signatures\" s ON e.\"studentEmail\" = s.\"studentEmail\" " +
                    "WHERE e.\"studentEmail\"=?";

                   ;
            PreparedStatement statement = conn.prepareStatement(queryString);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                System.out.println(resultSet.toString());
                Formmodel form = new Formmodel();
                // EmploymentForm fields
                form.setCity(resultSet.getString("city"));
                form.setHousenum(String.valueOf(resultSet.getInt("houseNumber")));
                form.setStreet(resultSet.getString("streetName"));
                form.setPostcode(resultSet.getString("postCode"));
                form.setStartdate(String.valueOf(resultSet.getDate("startDate")));
                form.setWebsite(resultSet.getString("website"));
                form.setAddressuffix(resultSet.getString("adressuffix"));
                form.setCompanyphone(resultSet.getString("companyphone"));
                form.setEmail(resultSet.getString("studentEmail"));
                form.setBusnises(resultSet.getString("businessName"));
                form.setFormid(String.valueOf(resultSet.getInt("formId")));

                if (resultSet.getBoolean("approved")) {
                    form.setApproved("Approved");
                } else {
                    form.setApproved("Pending review");
                }

                form.setSumbitdate(String.valueOf(resultSet.getDate("submitDate")));

                // EntrepreneurForm fields
                form.setEntrepreneurName(resultSet.getString("entrepreneurName"));
                form.setEntrepreneurStreetName(resultSet.getString("entrepreneurStreetName"));
                form.setEntrepreneurHouseNum(resultSet.getString("entrepreneurHouseNum"));
                form.setEntrepreneurSuffix(resultSet.getString("entrepreneurSuffix"));
                form.setEntrepreneurPostCode(resultSet.getString("entrepreneurPostCode"));
                form.setEntrepreneurCity(resultSet.getString("entrepreneurCity"));
                form.setEntrepreneurBirthDate(String.valueOf(resultSet.getDate("entrepreneurBirthDate")));
                form.setEntrepreneurBsn(resultSet.getString("entrepreneurBsn"));

                // PartnerDetailsForm fields
                form.setPartnerName(resultSet.getString("partnerName"));
                form.setPartnerStreetName(resultSet.getString("partnerStreetName"));
                form.setPartnerHouseNum(resultSet.getString("partnerHouseNum"));
                form.setPartnerSuffix(resultSet.getString("partnerSuffix"));
                form.setPartnerPostCode(resultSet.getString("partnerPostCode"));
                form.setPartnerCity(resultSet.getString("partnerCity"));
                form.setPartnerPhoneNumber(resultSet.getString("partnerPhoneNumber"));
                form.setPartnerBirthDate(String.valueOf(resultSet.getDate("partnerBirthDate")));
                form.setPartnerBsn(resultSet.getString("partnerBsn"));

                // TaxAdvisorForm fields
                form.setTaxAdvisorName(resultSet.getString("taxAdvisorName"));
                form.setTaxAdvisorContactName(resultSet.getString("taxAdvisorContactName"));
                form.setTaxAdvisorStreetName(resultSet.getString("taxAdvisorStreetName"));
                form.setTaxAdvisorHouseNumber(resultSet.getString("taxAdvisorHouseNumber"));
                form.setTaxAdvisorSuffix(resultSet.getString("taxAdvisorSuffix"));
                form.setTaxAdvisorPostalCode(resultSet.getString("taxAdvisorPostalCode"));
                form.setTaxAdvisorCity(resultSet.getString("taxAdvisorCity"));
                form.setTaxAdvisorPhoneNumber(resultSet.getString("taxAdvisorPhoneNumber"));
                form.setTaxAdvisorRegNumber(resultSet.getString("taxAdvisorRegNumber"));

                // HistoryOfCompanyForm fields
                form.setHistoryNewlyStablished(resultSet.getString("historyNewlyStablished"));
                form.setHistoryVat(resultSet.getString("historyVat"));
                form.setHistoryTaxNumber(resultSet.getString("historyTaxNumber"));
                form.setHistoryContinuity(resultSet.getString("historyContinuity"));

                // NatureOfCompanyForm fields
                form.setNatureDescription(resultSet.getString("natureDescription"));

                // VatForm fields
                form.setVatTurnover(resultSet.getString("vatTurnover"));
                form.setVatCosts(resultSet.getString("vatCosts"));
                form.setVatSupplyEU(resultSet.getString("vatSupplyEU"));
                form.setVatClients(resultSet.getString("vatClients"));
                form.setVatAddress(resultSet.getString("vatAddress"));
                form.setVatStreetName(resultSet.getString("vatStreetName"));
                form.setVatHouseNumber(resultSet.getString("vatHouseNumber"));
                form.setVatSuffix(resultSet.getString("vatSuffix"));
                form.setVatPostalCode(resultSet.getString("vatPostalCode"));
                form.setVatCity(resultSet.getString("vatCity"));

                // Signature fields
                form.setSignatureData(resultSet.getString("signatureData"));

                result.add(form);
            }

        } catch (SQLException sqle) {
            System.err.println("Error connecting: " + sqle);
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver not found.");
            e.printStackTrace();
        }
        return result;
    }



    //    public static void main(String[] args) {
    //        String sql = "DELETE FROM \"EntrepreneurForm\"";
    //        Connection connection = null;
    //        try {
    //            connection = Utils.getConnection();
    //        } catch (SQLException e) {
    //            throw new RuntimeException(e);
    //        }
    //        PreparedStatement preparedStatement = null;
    //        try {
    //            preparedStatement = connection.prepareStatement(sql);
    //        } catch (SQLException e) {
    //            throw new RuntimeException(e);
    //        }
    //        try {
    //            preparedStatement.executeUpdate();
    //        } catch (SQLException e) {
    //            throw new RuntimeException(e);
    //        }
    //    }
    /**
     * Retrieves employment form data for the specified email.
     *
     * @param email the email to retrieve form data for
     * @return a map containing the form data
     */
    public Map<String,String> getEmplymentForm(String email) {
        List<String> result = new ArrayList<>();
        Map<String, String> stringMap = new HashMap<>();

        String sql = "INSERT INTO \"EmploymentForm\" (\"formId\",\"businessName\",\"streetName\",\"postCode\",\"city\"," + "\"houseNumber\", " + "\"startDate\",\"studentEmail\", \"staffEmail\"," + "\"adressuffix\",\"companyphone\",\"website\") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int newId = 0;
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            String queryString = "SELECT \"businessName\",\"streetName\",\"postCode\",\"city\",\"houseNumber\",\"startDate\",\"adressuffix\",\"companyphone\",\"website\" FROM \"EmploymentForm\" e WHERE e.\"studentEmail\"=? ";
            PreparedStatement statement = conn.prepareStatement(queryString);
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            conn.setAutoCommit(false);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Date date = (resultSet.getDate("startDate"));
                String[] dateParts = date.toString().split("-");
                stringMap.put("1.0",resultSet.getString("businessName"));
                stringMap.put("1.1.0",resultSet.getString("streetName"));
                stringMap.put("1.1.1_HN",resultSet.getString("houseNumber"));
                stringMap.put("1.1.2",resultSet.getString("adressuffix"));
                stringMap.put("1.2_PC",resultSet.getString("postCode"));
                stringMap.put("1.3",resultSet.getString("city"));
                stringMap.put("1.5_TEL",resultSet.getString("companyphone"));
                stringMap.put("1.6",resultSet.getString("website"));
                stringMap.put("1.date01.d", String.valueOf(dateParts[2]));
                stringMap.put("1.date01.m", String.valueOf(dateParts[1]));
                stringMap.put("1.date01.y", String.valueOf(dateParts[0]));
                stringMap.put("2.0.","1. Eenmanszaak. Vul vraag 3 in en sla vraag 4 over.");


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
    public boolean isFormApproved(String email) {
        Connection connection = null;
        try {
            connection = Utils.getConnection();
            String query = "SELECT approved FROM \"EmploymentForm\" WHERE \"studentEmail\" = ?";
            try (PreparedStatement ps = connection.prepareStatement(query)) {
                ps.setString(1, email);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return rs.getBoolean("approved");
                    }
                }
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean approveEmploymentForm(String studentEmail) {
        String sql = "UPDATE \"EmploymentForm\" SET approved = true WHERE \"studentEmail\" = ?";
        Connection conn = null;
        try {
            conn = Utils.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, studentEmail);
            int rowsUpdated = pstmt.executeUpdate();
            conn.close();
            return rowsUpdated > 0;
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
        public static void main(String[] args) {
            String studentEmail = "oooooooooooooooooooooooo@gmai.com";
        //    boolean isApproved = EmploymentFormDao.INSTANCE.approveEmploymentForm(studentEmail);
//
//            if (isApproved) {
//                System.out.println("The employment form for studentEmail " + studentEmail + " has been approved.");
//            } else {
//                System.out.println("Failed to approve the employment form for studentEmail " + studentEmail + ".");
//            }
//
            System.out.println( EmploymentFormDao.INSTANCE.getallemploymentforms(2));
          //  EmploymentFormDao.INSTANCE.getspecificform("kolonos@gmail.com");
        }

}