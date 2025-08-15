import database.BookkeepingIncomeDao;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.sql.*;

public class BookkeepingIncomeDaoTest {

    private static final String URL = "jdbc:postgresql://bronto.ewi.utwente.nl:5432/dab_di23242b_38?currentSchema=earnit";
    private static final String USER = "dab_di23242b_38";
    private static final String PASSWORD = "YJFIPAOcuu9l3UKZ";

    @Test
    public void testRegisterIncomeSuccess() {

        // Clean up the database before insert
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement()) {
            statement.executeUpdate("DELETE FROM \"Earnings\" WHERE \"email\" = 'kolonos@gmail.com'");
        } catch (SQLException e) {
            e.printStackTrace();
            fail("Failed to clean up the database before the test.");
        }

        boolean result = BookkeepingIncomeDao.INSTANCE.registerIncome("2024-08-24", 275.25, "kolonos@gmail.com");
        assertTrue(result);

        // Verify the inserted record
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery("SELECT * FROM \"Earnings\" WHERE \"email\" = 'kolonos@gmail.com'");
            assertTrue(resultSet.next(), "No record found for the inserted income.");
            assertEquals(275.25, resultSet.getDouble("value"), 0.01);
            assertEquals(Date.valueOf("2024-08-24"), resultSet.getDate("date"));
            assertEquals("kolonos@gmail.com", resultSet.getString("email"));
        } catch (SQLException e) {
            e.printStackTrace();
            fail("Failed to verify the inserted record.");
        }
    }

    @Test
    public void testGetQuarterId() {
        LocalDate date = LocalDate.of(2024, 8, 24);
        String expectedQuarterId = "Q3-2024";
        assertEquals(expectedQuarterId, BookkeepingIncomeDao.getQuarterId(date));
    }
}
