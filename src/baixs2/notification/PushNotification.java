package baixs2.notification;

public class PushNotification implements NotificationService {
    public void send(String message) {
        System.out.println("Push: " + message);
    }
}
