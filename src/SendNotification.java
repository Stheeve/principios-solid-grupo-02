public class SendNotification {
    private final EmailSender emailSender;

    public SendNotification(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    public void sendNotification(Order order) {
        emailSender.sendEmail("Order confirmed: " + order.getId());
    }
}
