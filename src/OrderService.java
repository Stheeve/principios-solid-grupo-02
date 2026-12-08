public class OrderService {

    private final OrderRepository repository;

    private final DiscountCalculator discounts =
        new DiscountCalculator();

    private final SendNotification sendNotifications =
        new SendNotification(new EmailNotification());

    private final InvoiceGenerator invoices =
        new InvoiceGenerator();

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public long processOrder(Order order, Payment payment) {

        long amount = discounts.finalAmount(order);

        long collected = payment.pay(amount);

        repository.save(order);

        System.out.println(
            invoices.generateInvoice(order, amount, collected)
        );

        sendNotifications.sendNotification(order);

        return collected;
    }

    public Order findOrder(String id) {
        return repository.find(id);
    }
}
