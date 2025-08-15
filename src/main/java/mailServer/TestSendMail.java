package mailServer;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.internet.MimeMessage;
import utils.MailUtil;
/**
 * test class for sending an email with an attachment using the email utility classes.
 */
public class TestSendMail {
    /**
     * method to test sending an email with an attachment.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {

        Session session = MailUtil.getSession(); // mail session

        // Define params for email
        String recipientEmail = "a.puslys@student.utwente.nl";
        String userName = "Adomas";
        String subject = "Test Email with attachment - Tax Filing Reminder";
        String body = "This is a test email to remind you of your tax filing.";
        String file = "src/main/webapp/images/tax_2.png";

        // build email
        try {
            MimeMessage message = EmailContentBuilder.doEmailWithAttachment(session, recipientEmail, userName, subject, body, file);

            // Send email
            new EmailService().sendEmail(message);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
