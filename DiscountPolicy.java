import java.util.List;

public interface DiscountPolicy{
    String getName();
    double calculate(Customer customer, double subtotal, List<CartItem> items);
}