import java.util.List;

public class BulkOrderDiscount implements DiscountPolicy {
    private static final double THRESHOLD = 50_000;

    @Override public String getName() { return "Bulk order over KES 50,000 (5%)"; }

    @Override
    public double calculate(Customer customer, double subtotal, List<CartItem> items) {
        return subtotal >= THRESHOLD ? subtotal * 0.05 : 0;
    }
}