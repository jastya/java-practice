package Day4;

public class PushNotificationService implements NotificationService {
    @Override
    public void send(String to, String message) {
        System.out.println("Sending Push Notification to " + to + " with message: " + message);
    }

}
