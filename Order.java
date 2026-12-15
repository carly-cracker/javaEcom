import java.util.concurrent.atomic.AtomicInteger;
import java.time.LocalDateTime;
import java.util.*;

public class Order {
    public enum Status { CREATED, PAID, PAYMENT_FAILED }

    private static final AtomicInteger counter = new AtomicInteger(0);

    private final String id;
    private final Customer customer;
    private final List<CartItem> items;
    private final DeliveryMethod delivery;
    private final Map<String, Double> appliedDiscounts = new LinkedHashMap<>();
    private final double subtotal;
    private final double discountTotal;
    private final double deliveryCost;
    private final double total;
    private final LocalDateTime createdAt = LocalDateTime.now();

    private Status status = Status.CREATED;     
    private String paymentName;                  
    private PaymentResult paymentResult;         

    public Order(Customer customer, List<CartItem> cartItems, DeliveryMethod delivery,
                 List<DiscountPolicy> policies) {
        this.id = "ORD-" + String.format("%04d", counter.incrementAndGet());
        this.customer = customer;
        this.items = new ArrayList<>(cartItems);
        this.delivery = delivery;

        double sub = 0;
        for (CartItem i : items) sub += i.getLineTotal();
        this.subtotal = sub;

        double disc = 0;
        for (DiscountPolicy p : policies) {
            double amount = p.calculate(customer, subtotal, items);
            if (amount > 0) { appliedDiscounts.put(p.getName(), amount); disc += amount; }
        }
        this.discountTotal = Math.min(disc, subtotal);
        this.deliveryCost = delivery.calculateCost(items);
        this.total = subtotal - discountTotal + deliveryCost;
    }

    public void recordPayment(String methodName, PaymentResult result) {
        this.paymentName = methodName;
        this.paymentResult = result;
        this.status = result.isSuccess() ? Status.PAID : Status.PAYMENT_FAILED;
    }

    public String getId() { return id; }
    public Customer getCustomer() { return customer; }
    public List<CartItem> getItems() { return Collections.unmodifiableList(items); }
    public DeliveryMethod getDelivery() { return delivery; }
    public Map<String, Double> getAppliedDiscounts() { return appliedDiscounts; }
    public double getSubtotal() { return subtotal; }
    public double getDiscountTotal() { return discountTotal; }
    public double getDeliveryCost() { return deliveryCost; }
    public double getTotal() { return total; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Status getStatus() { return status; }
    public String getPaymentName() { return paymentName; }
    public PaymentResult getPaymentResult() { return paymentResult; }

    public void printSummary() {
        System.out.println("ORDER " + id + " for " + customer.getName());
        for (CartItem i : items)
            System.out.printf("  %-26s %2d x %,10.2f = %,11.2f%n",
                    i.getProduct().getName(), i.getQuantity(), i.getProduct().getUnitPrice(), i.getLineTotal());
        System.out.printf("  %-42s %,12.2f%n", "Subtotal", subtotal);
        for (Map.Entry<String, Double> d : appliedDiscounts.entrySet())
            System.out.printf("  %-42s %,12.2f%n", "Discount: " + d.getKey(), -d.getValue());
        System.out.printf("  %-42s %,12.2f%n", "Delivery: " + delivery.getName() + " (" + delivery.getEstimate() + ")", deliveryCost);
        System.out.printf("  %-42s %,12.2f%n", "TOTAL (KES)", total);
    }
}