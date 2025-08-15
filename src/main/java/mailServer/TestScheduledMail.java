package mailServer;

import java.time.LocalDate;
import java.time.LocalDateTime;


/**
 * Run to test email for specific date.
 */
public class TestScheduledMail {
    public static void main(String[] args) {
        EmailSchedulerBeta scheduler = new EmailSchedulerBeta();

        System.out.println("Current time: " + LocalDateTime.now());

        LocalDateTime testDateTime = LocalDateTime.now().plusSeconds(15);

        System.out.println("Scheduling email to be sent at: " + testDateTime);

        scheduler.scheduleForExactTime(testDateTime);
    }
}
