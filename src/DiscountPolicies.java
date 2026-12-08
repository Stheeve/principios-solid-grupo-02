import java.util.HashMap;
import java.util.Map;

public class DiscountPolicies {

    public static Map<String, DiscountPolicy> create() {

        Map<String, DiscountPolicy> policies = new HashMap<>();

        policies.put("REGULAR", new PercentageDiscount(5));
        policies.put("PREMIUM", new PercentageDiscount(10));
        policies.put("VIP", new PercentageDiscount(20));

        return policies;
    }
}