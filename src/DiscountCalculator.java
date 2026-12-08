import java.util.Map;

public class DiscountCalculator {

    private final Map<String, DiscountPolicy> policies =
        DiscountPolicies.create();

    public long finalAmount(Order order) {

        DiscountPolicy policy = policies.getOrDefault(
            order.getCustomerType(),
            new PercentageDiscount(0)
        );

        return policy.apply(order.getTotalCents());
    }
}