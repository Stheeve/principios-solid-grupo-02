import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class PaymentTest {

    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {

        OrderService service = new OrderService(new MemoryOrderRepository());

        Order immediate = new Order("P1", 10000, "OTHER");
        Order deferred = new Order("P2", 10000, "OTHER");

        Payment creditCard = new CreditCardPayment();
        Payment deferredPayment = new DeferredPayment();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        long collectedImmediate;
        long collectedDeferred;

        try {
            System.setOut(new PrintStream(output));

            collectedImmediate =
                service.processOrder(immediate, creditCard);

            collectedDeferred =
                service.processOrder(deferred, deferredPayment);

        } finally {
            System.setOut(original);
        }

        String result = output.toString();

        check("Immediate payment",
            collectedImmediate == 10000);

        check("Deferred payment",
            collectedDeferred == 0);

        check("Stored immediate order",
            service.findOrder("P1") == immediate);

        check("Stored deferred order",
            service.findOrder("P2") == deferred);

        check("Immediate invoice",
            result.contains(
                "INVOICE P1 | total cents=10000 | collected cents=10000"));

        check("Deferred invoice",
            result.contains(
                "INVOICE P2 | total cents=10000 | collected cents=0"));

        check("Immediate notification",
            result.contains("EMAIL: Order confirmed: P1"));

        check("Deferred notification",
            result.contains("EMAIL: Order confirmed: P2"));

        System.out.println("Passed: " + passed);
    }
}
