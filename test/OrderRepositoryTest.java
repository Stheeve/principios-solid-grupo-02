import java.util.ArrayList;
import java.util.List;

public class OrderRepositoryTest {

    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    private static class ListOrderRepository implements OrderRepository {
        private final List<Order> orders = new ArrayList<>();

        @Override
        public void save(Order order) {
            for (int i = 0; i < orders.size(); i++) {
                if (orders.get(i).getId().equals(order.getId())) {
                    orders.set(i, order);
                    return;
                }
            }
            orders.add(order);
        }

        @Override
        public Order find(String id) {
            for (Order order : orders) {
                if (order.getId().equals(id)) return order;
            }
            return null;
        }
    }

    public static void main(String[] args) {
        OrderService memoryService =
            new OrderService(new MemoryOrderRepository());
        Order memoryOrder = new Order("M1", 10000, "OTHER");

        check("Memory order processed",
            memoryService.processOrder(memoryOrder, new CreditCardPayment()) == 10000);
        check("Memory order stored", memoryService.findOrder("M1") == memoryOrder);
        check("Unknown memory order", memoryService.findOrder("missing") == null);
        Order memoryReplacement = new Order("M1", 12000, "OTHER");
        memoryService.processOrder(memoryReplacement, new DeferredPayment());
        check("Memory order replaced",
            memoryService.findOrder("M1") == memoryReplacement);

        OrderService listService = new OrderService(new ListOrderRepository());
        Order listOrder = new Order("R1", 10000, "VIP");

        check("Alternate order processed",
            listService.processOrder(listOrder, new CreditCardPayment()) == 8000);
        check("Alternate order stored", listService.findOrder("R1") == listOrder);
        check("Unknown alternate order", listService.findOrder("missing") == null);

        Order replacement = new Order("R1", 12000, "OTHER");
        listService.processOrder(replacement, new DeferredPayment());
        check("Alternate order replaced", listService.findOrder("R1") == replacement);

        System.out.println("Passed: " + passed);
    }
}
