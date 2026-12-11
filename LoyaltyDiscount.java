import java.util.List;

public class LoyaltyDiscount implements DiscountPolicy {
    @Override public String getName() { return "Loyalty member (3%)"; }

    @Override
    public double calculate(Customer customer, double subtotal, List<CartItem> items) {
        return customer.isLoyaltyMember() ? subtotal * 0.03 : 0;
    }
}
