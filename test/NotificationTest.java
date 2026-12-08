import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class NotificationTest {

    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    private static class RecordingEmailSender implements EmailSender {
        private String message;

        @Override
        public void sendEmail(String message) {
            this.message = message;
        }
    }

    public static void main(String[] args) {
        RecordingEmailSender sender = new RecordingEmailSender();
        SendNotification notification = new SendNotification(sender);

        notification.sendNotification(new Order("N1", 10000, "REGULAR"));

        check("Email-only sender",
            "Order confirmed: N1".equals(sender.message));

        OrderService service = new OrderService(new MemoryOrderRepository());
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        PrintStream capture = new PrintStream(output);
        long regularCollected;
        long premiumCollected;
        long vipCollected;

        try {
            System.setOut(capture);
            regularCollected = service.processOrder(
                new Order("A01", 10000, "REGULAR"),
                new CreditCardPayment());
            premiumCollected = service.processOrder(
                new Order("A02", 20000, "PREMIUM"),
                new DeferredPayment());
            vipCollected = service.processOrder(
                new Order("A03", 10000, "VIP"),
                new CreditCardPayment());
        } finally {
            System.setOut(original);
            capture.close();
        }

        String result = output.toString();
        check("Regular immediate payment", regularCollected == 9500);
        check("Premium deferred payment", premiumCollected == 0);
        check("VIP discount", vipCollected == 8000);
        check("Regular invoice", result.contains(
            "INVOICE A01 | total cents=9500 | collected cents=9500"));
        check("Premium invoice", result.contains(
            "INVOICE A02 | total cents=18000 | collected cents=0"));
        check("VIP invoice", result.contains(
            "INVOICE A03 | total cents=8000 | collected cents=8000"));
        check("Regular email", result.contains("EMAIL: Order confirmed: A01"));
        check("Premium email", result.contains("EMAIL: Order confirmed: A02"));
        check("VIP email", result.contains("EMAIL: Order confirmed: A03"));
        System.out.println("Passed: " + passed);
    }
}
