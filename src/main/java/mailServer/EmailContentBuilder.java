package mailServer;


import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
/**
 * A class for building email content related to tax return reminders.
 */
public class EmailContentBuilder {
    /**
     * Builds a tax reminder email message.
     *
     * @param session  the mail session
     * @param to       the recipient's email address
     * @param userName the recipient's name
     * @param subject  the email subject
     * @param body     the email body
     * @return the constructed MimeMessage
     * @throws MessagingException if an error occurs while creating the email
     */
    public static MimeMessage buildTaxReminderEmail(Session session, String to, String userName, String subject, String body) throws MessagingException {
        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress("mail.earnit5@gmail.com"));
        message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
        message.setSubject(subject);

        String personalizedMail = "Dear " + userName + ",\n\n" + body;
        message.setText(body);

        return message;
    }
    /**
     * Builds an email message with an attachment.
     *
     * @param session  the mail session
     * @param to       the recipient's email address
     * @param userName the recipient's name
     * @param subject  the email subject
     * @param body     the email body
     * @param file     the file path of the attachment
     * @return the constructed MimeMessage
     * @throws MessagingException if an error occurs while creating the email
     */
    public static MimeMessage doEmailWithAttachment(Session session, String to, String userName, String subject, String body, String file) throws MessagingException {

        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress("mail.earnit5@gmail.com"));
        message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
        message.setSubject(subject);

        // message template
        BodyPart messageBodyPart = new MimeBodyPart();
        messageBodyPart.setText("Dear " + userName + ",\n\n" + body);

        // Create multipart msg for attachments, part 1:
        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(messageBodyPart);

        // part 2 for attachments:
        messageBodyPart = new MimeBodyPart();
        DataSource source = new FileDataSource(file);
        messageBodyPart.setDataHandler(new DataHandler(source));
        messageBodyPart.setFileName(file);
        multipart.addBodyPart(messageBodyPart);

        // Send full message:
        message.setContent(multipart);

        return message;
    }
}