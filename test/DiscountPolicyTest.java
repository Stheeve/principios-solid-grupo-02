public class DiscountPolicyTest {

    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {

        DiscountCalculator calculator = new DiscountCalculator();

        check("Regular discount",
            calculator.finalAmount(
                new Order("D1", 10000, "REGULAR")) == 9500);

        check("Premium discount",
            calculator.finalAmount(
                new Order("D2", 10000, "PREMIUM")) == 9000);

        check("No discount",
            calculator.finalAmount(
                new Order("D3", 10000, "OTHER")) == 10000);

        check("VIP discount",
            calculator.finalAmount(
                new Order("D4", 10000, "VIP")) == 8000);

        System.out.println("Passed: " + passed);
    }
}