package dao;

import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.NotSupportedException;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
/**
 *  DAO class for managing earnings in a JSON file.
 */
public enum EarningsDao {
    INSTANCE;

    private static final String EARNINGS_JSON = "path/to/earnings.json";

    private Map<Integer, Double> earningsMap = new HashMap<>();
    /**
     * Retrieves the earnings for a specific user by their ID.
     *
     * @param userId the ID of the user
     * @return the earnings for the specified user, or 0.0 if the user has no earnings
     */
    public Double getEarningsByUserId(int userId) {
        return earningsMap.getOrDefault(userId, 0.0);
    }
    /**
     * Updates the earnings for a specific user.
     *
     * @param userId the ID of the user
     * @param newEarnings the new earnings to be set
     */
    public void updateEarnings(int userId, double newEarnings) {
        earningsMap.put(userId, newEarnings);
    }
    /**
     * Loads the earnings data from the JSON file.
     *
     * @throws IOException if an I/O error occurs
     */
    public void load() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File source = new File(EARNINGS_JSON);
        if (!source.exists()) {
            return; // If file doesn't exist, return without loading
        }

        earningsMap = mapper.readValue(source, HashMap.class);
    }
    /**
     * Saves the earnings data to the JSON file.
     *
     * @throws IOException if an I/O error occurs
     */
    public void save() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        ObjectWriter writer = mapper.writer(new DefaultPrettyPrinter());
        File destination = new File(EARNINGS_JSON);

        writer.writeValue(destination, earningsMap);
    }
    /**
     * Retrieves the total number of users with earnings.
     *
     * @return the number of users with earnings
     */
    public int getTotalUsersWithEarnings() {
        return earningsMap.size();
    }

    // Example method to add earnings for a user
    /**
     * Adds earnings for a specific user.
     *
     * @param userId the ID of the user
     * @param earnings the earnings to be added
     * @throws BadRequestException if earnings already exist for the specified user
     */
    public void addEarningsForUser(int userId, double earnings) {
        if (earningsMap.containsKey(userId)) {
            throw new BadRequestException("Earnings already exist for user with ID: " + userId);
        }
        earningsMap.put(userId, earnings);
    }

    // Example method to delete earnings for a user
    /**
     * Deletes the earnings for a specific user.
     *
     * @param userId the ID of the user
     * @throws NotFoundException if no earnings are found for the specified user
     */
    public void deleteEarningsForUser(int userId) {
        if (!earningsMap.containsKey(userId)) {
            throw new NotFoundException("Earnings not found for user with ID: " + userId);
        }
        earningsMap.remove(userId);
    }
}
