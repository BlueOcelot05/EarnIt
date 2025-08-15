import database.Sign_upDao;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.*;

public class SignUpTest {

    private static final String URL = "jdbc:postgresql://bronto.ewi.utwente.nl:5432/dab_di23242b_38?currentSchema=earnit";
    private static final String USER = "dab_di23242b_38";
    private static final String PASSWORD = "YJFIPAOcuu9l3UKZ";

    @Test
    public void testSignUpSuccess() {
        String testName = "Thomas";
        String testSurname = "ChooChoo";
        String testEmail = "exampl3r@gmail.com";
        String testPassword = "randompasswo3-Rrd";

        // Sign up usre
        boolean signUpResult = Sign_upDao.INSTANCE.signingUp(testName, testSurname, testEmail, testPassword);
        assertTrue(signUpResult, "User sign up failed.");

        // Verify the user added
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM \"User\" WHERE \"email\" = ?")) {
            statement.setString(1, testEmail);
            ResultSet resultSet = statement.executeQuery();
            assertTrue(resultSet.next(), "User was not added.");
            assertEquals(testEmail, resultSet.getString("email"));
        } catch (SQLException e) {
            e.printStackTrace();
            fail("Failed to verify the user addition.");
        }
    }
}
