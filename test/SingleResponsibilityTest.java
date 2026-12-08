import java.util.ArrayList;
import java.util.List;

public class SingleResponsibilityTest {

    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    private static class RecordingEmailSender implements EmailSender {
        private final List<String> messages = new ArrayList<>();

        @Override
        public void sendEmail(String message) {
            messages.add(message);
        }
    }

    public static void main(String[] args) {
        InvoiceGenerator invoices = new InvoiceGenerator();
        Order immediate = new Order("S1", 10000, "REGULAR");
        Order deferred = new Order("S2", 20000, "PREMIUM");

        check("Immediate invoice format",
            "INVOICE S1 | total cents=9500 | collected cents=9500"
                .equals(invoices.generateInvoice(immediate, 9500, 9500)));
        check("Deferred invoice format",
            "INVOICE S2 | total cents=18000 | collected cents=0"
                .equals(invoices.generateInvoice(deferred, 18000, 0)));

        RecordingEmailSender sender = new RecordingEmailSender();
        SendNotification notifications = new SendNotification(sender);
        notifications.sendNotification(immediate);
        notifications.sendNotification(deferred);

        check("One confirmation per order", sender.messages.size() == 2);
        check("Immediate order confirmation",
            "Order confirmed: S1".equals(sender.messages.get(0)));
        check("Deferred order confirmation",
            "Order confirmed: S2".equals(sender.messages.get(1)));

        System.out.println("Passed: " + passed);
    }
}
