public class SendNotification {
    private final NotificationService notifications;

    public SendNotification(NotificationService notifications) {
        this.notifications = notifications;
    }

    public void sendNotification(Order order) {
        notifications.sendEmail("Order confirmed: " + order.getId());
    }
}
