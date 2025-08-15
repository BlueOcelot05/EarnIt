package mailServer;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Transport;
/**
 * Service class for sending emails.
 */
public class EmailService {
    /**
     * Sends an email message using the provided Message object.
     *
     * @param message the Message object containing the email content and recipient details
     */
    public void sendEmail(Message message) {
        try {
            Transport.send(message);
            System.out.println("Email sent successfully!");
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}