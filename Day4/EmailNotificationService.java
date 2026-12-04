package Day4;

public class EmailNotificationService implements NotificationService {
    @Override
    public void send(String to, String message) {
        System.out.println("Sending email to " + to + " with message: " + message);
    }

}
