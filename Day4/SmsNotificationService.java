package Day4;

public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String to, String message) {
        System.out.println("Sending SMS to " + to + " with message: " + message);
    }

}
