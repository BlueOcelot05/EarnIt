package database;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Utility class for password generation, hashing, and verification.
 */
public class PassGenerator {
    /**
     * Generates a new random salt.
     *
     * @return a byte array representing the salt
     * @throws NoSuchAlgorithmException if no strong secure random algorithm is available
     */
    public  byte[] getSalt() throws NoSuchAlgorithmException {
        SecureRandom sr = SecureRandom.getInstanceStrong();
        byte[] salt = new byte[16];
        sr.nextBytes(salt);
        return salt;
    }
/**
 * Hashes the provided password with the specified salt using SHA-256.
 *
 * @param password the password to be hashed
 * @param salt     the salt to be used in the hashing process
 * @return the hashed password as a Base64 encoded string
 * @throws NoSuchAlgorithmException if SHA-256 algorithm is not available
 */
    public  String hashPassword(String password, byte[] salt) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(salt);
        byte[] hashedPassword = md.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(hashedPassword);
    }
    /**
     * Generates a secure password by combining a random salt and hashed password.
     *
     * @param password the plain text password to be hashed
     * @return a string containing the salt and hashed password, separated by a colon
     * @throws NoSuchAlgorithmException if SHA-256 or secure random algorithm is not available
     */
    public  String generateSecurePassword(String password) throws NoSuchAlgorithmException {
        byte[] salt = getSalt();
        String hashedPassword = hashPassword(password, salt);
        String saltString = Base64.getEncoder().encodeToString(salt);
        return saltString + ":" + hashedPassword;
    }
    /**
     * Verifies if the provided password matches the stored hashed password.
     *
     * @param password       the plain text password to be verified
     * @param storedPassword the stored password containing the salt and hashed password
     * @return true if the password matches, false otherwise
     * @throws NoSuchAlgorithmException if SHA-256 algorithm is not available
     */
    public  boolean verifyPassword(String password, String storedPassword) throws NoSuchAlgorithmException {
        String[] parts = storedPassword.split(":");
        byte[] salt = Base64.getDecoder().decode(parts[0]);
        String hashedPassword = hashPassword(password, salt);
        return hashedPassword.equals(parts[1]);
    }




}
