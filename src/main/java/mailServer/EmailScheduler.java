package mailServer;

import database.NotificationsDao;
import database.TaxFilingDatabaseDao;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import utils.MailUtil;

import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.internet.MimeMessage;
import java.time.Month;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Class for scheduling email reminders for tax return submissions.
 */
public class EmailScheduler {

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
//    private final TaxFilingDatabase taxFilingDatabase = new TaxFilingDatabase(); // fetch pending tax filings

    public void start() {
        System.out.println("Starting the scheduler...");
        scheduleReminders();
    }

    // for testing purposes
    public void testWithHardcodedDate(LocalDateTime testDateTime) {
        System.out.println("Testing with hardcoded date and time: " + testDateTime);
        scheduleReminders(testDateTime);
    }
    /**
     * Schedules reminders to be sent at the appropriate times.
     */
    private void scheduleReminders() {
        scheduleReminders(LocalDateTime.now());
    }

    /**
     * Schedules reminders to be sent 1 month, 1 week, and 1 day before the end of the current quarter.
     * It calculates the next reminder dates for each period and schedules the reminders at the appropriate times.
     *
     *  @param nowTime the current date and time
     */
    private void scheduleReminders(LocalDateTime nowTime) {
        System.out.println("Scheduling reminders...");
        System.out.println("Current time: " + nowTime);

        // Set reminders 30, 7 and 1 days in advance
        LocalDateTime nextMonthReminderDate = getNextReminderDate(nowTime, 30);
        LocalDateTime next2WeekReminderDate = getNextReminderDate(nowTime, 14);
        LocalDateTime nextWeekReminderDate = getNextReminderDate(nowTime, 7);
        LocalDateTime nextDayReminderDate = getNextReminderDate(nowTime, 1);

        long initialDelayMonth = ChronoUnit.MILLIS.between(nowTime, nextMonthReminderDate);
        long initialDelay2Week = ChronoUnit.MILLIS.between(nowTime, next2WeekReminderDate);
        long initialDelayWeek = ChronoUnit.MILLIS.between(nowTime, nextWeekReminderDate);
        long initialDelayDay = ChronoUnit.MILLIS.between(nowTime, nextDayReminderDate);

        scheduler.schedule(this::sendMonthlyReminders, initialDelayMonth, TimeUnit.MILLISECONDS);
        scheduler.schedule(this::sendBiWeeklyReminders, initialDelay2Week, TimeUnit.MILLISECONDS);
        scheduler.schedule(this::sendWeeklyReminders, initialDelayWeek, TimeUnit.MILLISECONDS);
        scheduler.schedule(this::sendDailyReminders, initialDelayDay, TimeUnit.MILLISECONDS);
    }

    /**
     * Determines the reminder date based on the current date and the specified number of days before the end of the quarter.
     * This method calculates which quarter the current date belongs to and assigns the last day of that quarter.
     * It then subtracts the specified number of days from the last day of the quarter to determine the reminder date.
     *
     * The method takes care of leap years, as LocalDate handles leap years correctly.
     * Note that the months MARCH, JUNE, SEPTEMBER, and DECEMBER always have the same number of days (31, 30, 30, and 31 respectively).
     *
     * @param dateTime The current date, time
     * @param daysBefore The number of days before the end of the quarter to send the reminder
     * @return The date to send the reminder
     */
    private LocalDateTime getNextReminderDate(LocalDateTime dateTime, int daysBefore) {
        LocalDateTime nextReminderDate;

        if (dateTime.getMonthValue() <= 3) {
            nextReminderDate = LocalDateTime.of(dateTime.getYear(), Month.APRIL, 30, 8, 59);
        } else if (dateTime.getMonthValue() <= 6) {
            nextReminderDate = LocalDateTime.of(dateTime.getYear(), Month.JULY, 31, 8, 59);
        } else if (dateTime.getMonthValue() <= 9) {
            nextReminderDate = LocalDateTime.of(dateTime.getYear(), Month.OCTOBER, 31, 8, 59);
        } else {
            nextReminderDate = LocalDateTime.of(dateTime.getYear(), Month.JANUARY, 31, 8, 59);
        }

        return nextReminderDate.minusDays(daysBefore);
    }

    /**
     * Sends monthly reminders to users. This method sends reminders to users who haven't submitted their tax filings
     * and schedules the next set of reminders.
     */
    private void sendMonthlyReminders() {
        System.out.println("Sending monthly reminders...");
        sendReminders("month");
        scheduleReminders();
    }
    /**
     * Sends bi-weekly reminders to users. This method sends reminders to users who haven't submitted their tax filings
     * and schedules the next set of reminders.
     */
    private void sendBiWeeklyReminders() {
        System.out.println("Sending bi-weekly reminders...");
        sendReminders("2week");
        scheduleReminders();
    }


    /**
     * Sends weekly reminders to users. This method sends reminders to users who haven't submitted their tax filings
     * and schedules the next set of reminders.
     */
    private void sendWeeklyReminders() {
        System.out.println("Sending weekly reminders...");
        sendReminders("week");
        scheduleReminders();
    }

    /**
     * Sends daily reminders to users. This method sends reminders to users who haven't submitted their tax filings
     * and schedules the next set of reminders.
     */
    private void sendDailyReminders() {
        System.out.println("Sending daily reminders...");
        sendReminders("day");
        scheduleReminders();
    }

    /**
     * Sends reminders to users who haven't submitted their tax filings. This method fetches the list of pending users,
     * constructs the reminder email, and sends it to each user. The reminder type determines the message content.
     *
     * @param reminderType The type of reminder ("month", "2week", "week", "day").
     */
    private void sendReminders(String reminderType) {
        List<TaxFilingDatabaseDao.UserInfo> pendingUsers = TaxFilingDatabaseDao.INSTANCE.getPendingSubmissions();

        Session session = MailUtil.getSession();
        String subject = "Tax Filing Reminder";
        String body = "This is a reminder that your tax filing is due in: ";

        switch (reminderType) {
            case "month":
                body += "one month.";
                break;
            case "2week":
                body += "two week.";
                break;
            case "week":
                body += "one week.";
                break;
            case "day":
                body += "one day.";
                break;
        }

        // Send email to each user who didnt file
        for (TaxFilingDatabaseDao.UserInfo userInfo : pendingUsers) {
            try {
                MimeMessage message = EmailContentBuilder.doEmailWithAttachment(session,
                                                                                userInfo.getEmail(),
                                                                                userInfo.getName(),
                                                                                subject,
                                                                                body,
                                                                                "src/main/webapp/images/tax_1.png");
                new EmailService().sendEmail(message);
                NotificationsDao.INSTANCE.putNotifications(LocalDateTime.now().toString(), body, userInfo.getEmail());
            } catch (MessagingException e) {
                throw new RuntimeException(e);
            }
        }
    }
}