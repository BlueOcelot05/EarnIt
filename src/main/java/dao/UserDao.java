package dao;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.mindrot.jbcrypt.BCrypt;

/**
 * DAO class for managing users stored in a text file.
 */
public enum UserDao {
    INSTANCE;

    private static final String FILE_PATH = "users.txt";

    /**
     * Authenticates a user by email and password.
     *
     * @param email    the email of the user
     * @param password the raw password of the user
     * @return true if authentication is successful, false otherwise
     */
    public boolean authenticateUser(String email, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] userDetails = line.split(",");
                if (userDetails[1].equals(email)) {
                    // Compare hashed password
                    return BCrypt.checkpw(password, userDetails[3]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * gets the user ID by email.
     *
     * @param email the email of the user
     * @return the user ID if found, -1 otherwise
     */
    public int getUserIdByEmail(String email) {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                User user = parseUser(line);
                if (user.getEmail().equals(email)) {
                    return user.getId(); // Return user ID if email matches
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return -1; // Return -1 if user with given email not found
    }

    /**
     * Adds a new user to the text file.
     *
     * @param user        the User object to be added
     * @param rawPassword the raw password of the user
     */
    public void addUser(User user, String rawPassword) {
        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {
            String hashedPassword = BCrypt.hashpw(rawPassword, BCrypt.gensalt());
            writer.write(user.toString() + "," + hashedPassword + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieves all users from the text file.
     *
     * @return a list of User objects
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                User user = parseUser(line);
                users.add(user);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    /**
     * Deletes a user from the text file.
     *
     * @param user the User object to be deleted
     */
    public void deleteUser(User user) {
        File inputFile = new File(FILE_PATH);
        File tempFile = new File("tempUsers.txt");

        try (BufferedReader reader = new BufferedReader(
                new FileReader(inputFile)); FileWriter writer = new FileWriter(tempFile)) {

            String line;
            while ((line = reader.readLine()) != null) {
                User currentUser = parseUser(line);
                if (!currentUser.equals(user)) {
                    writer.write(currentUser.toString() + "\n");
                }
            }

            inputFile.delete();
            tempFile.renameTo(inputFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Parses a string to create a User object.
     *
     * @param userString the string representation of a user
     * @return the User object
     */
    private User parseUser(String userString) {
        String[] userDetails = userString.split(",");
        return new User(Integer.parseInt(userDetails[0]), userDetails[1], userDetails[2],
                        userDetails[3]);
    }
}

/**
 * class representing a user.
 */
class User {
    private int id;
    private String name;
    private String email;
    private String password;

    /**
     * Constructs a new User object.
     *
     * @param id       the ID of the user
     * @param name     the name of the user
     * @param email    the email of the user
     * @param password the password of the user
     */
    public User(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    /**
     * Retrieves the ID of the user.
     *
     * @return the ID of the user
     */
    public int getId() {
        return id;
    }

    /**
     * Retrieves the email of the user.
     *
     * @return the email of the user
     */
    public String getEmail() {
        return email;
    }

    /**
     * Retrieves the password of the user.
     *
     * @return the password of the user
     */
    public String getPassword() {
        return password;
    }

    /**
     * Concatenates id,name,email,apssword and returns it as a string.
     */
    @Override
    public String toString() {
        return id + "," + name + "," + email + "," + password;
    }
    /**
     * checks if the user and the object passed as a paramter are the same.
     * @return boolean, true if equal, false if not
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) { return true; }
        if (obj == null || getClass() != obj.getClass()) { return false; }

        User user = (User) obj;

        if (id != user.id) { return false; }
        if (!name.equals(user.name)) { return false; }
        if (!email.equals(user.email)) { return false; }
        return password.equals(user.password);
    }

    @Override
    public int hashCode() {
        int result = id;
        result = 31 * result + name.hashCode();
        result = 31 * result + email.hashCode();
        result = 31 * result + password.hashCode();
        return result;
    }
}
