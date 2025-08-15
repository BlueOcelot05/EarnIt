package mailServer;

import database.NotificationsDao;
import database.TaxFilingDatabaseDao;
import java.time.LocalDate;
import utils.MailUtil;

import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.internet.MimeMessage;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * For sending emails for a specific time. testing only
 */
public class EmailSchedulerBeta {

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    //private final TaxFilingDatabase taxFilingDatabase = new TaxFilingDatabase();

    public void scheduleForExactTime(LocalDateTime targetDateTime) {
        LocalDateTime nowTime = LocalDateTime.now();
        long delay = ChronoUnit.MILLIS.between(nowTime, targetDateTime);

        System.out.println("Current time: " + nowTime);
        System.out.println("Target time: " + targetDateTime);
        System.out.println("Delay (ms): " + delay);

        scheduler.schedule(this::sendTestEmail, delay, TimeUnit.MILLISECONDS);
    }

    private void sendTestEmail() {
        System.out.println("Sending test email...");
        List<TaxFilingDatabaseDao.UserInfo> pendingUsers = TaxFilingDatabaseDao.INSTANCE.getPendingSubmissions();

        Session session = MailUtil.getSession();
        String subject = "Test Email at Exact Time";
        String body = "This is a test email sent at the exact scheduled time.";

        for (TaxFilingDatabaseDao.UserInfo userInfo : pendingUsers) {
            try {
                System.out.println("Sending email to: " + userInfo.getEmail());
                MimeMessage message = EmailContentBuilder.buildTaxReminderEmail(session,
                                                                                userInfo.getEmail(),
                                                                                userInfo.getName(),
                                                                                subject,
                                                                                body);
                new EmailService().sendEmail(message);
                NotificationsDao.INSTANCE.putNotifications(LocalDate.now().toString(), body, userInfo.getEmail());
            } catch (MessagingException e) {
                e.printStackTrace();
            }
        }
    }
}
