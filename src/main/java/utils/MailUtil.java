package utils;

import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import java.util.Properties;
/**
 * Utility class for creating mail sessions.
 */
public class MailUtil {
    /**
     * Creates and returns a new mail session with the necessary properties and authentication.
     *
     * @return a Session object configured for sending emails
     */
    public static Session getSession() {
        final String username = "mail.earnit5@gmail.com";
        final String password = "buyvnbwdxxitijgb";
        final String host = "smtp.gmail.com";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true"); // enable smtp auth (will require auth for sending emails)
        props.put("mail.smtp.starttls.enable", "true"); // upgrate to secure connection using tls
        props.put("mail.smtp.host", host); // sets host name of SMTP server to connect to
        props.put("mail.smtp.port", "587"); // port number on which SMTP server will listen.
        props.put("mail.smtp.ssl.protocols", "TLSv1.2 TLSv1.3"); // specify protocols

        return Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });
    }
}