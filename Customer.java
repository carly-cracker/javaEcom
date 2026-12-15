import java.util.concurrent.atomic.AtomicInteger;
public class Customer {
    private static final AtomicInteger counter = new AtomicInteger(0);

    private final String id;
    private final String name;
    private final String email;
    private final boolean loyaltyMember;
    private final ShoppingCart cart = new ShoppingCart();   
    public Customer(String name, String email, boolean loyaltyMember) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name is required");
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid email");
        this.id = "C" + String.format("%03d", counter.incrementAndGet());
        this.name = name;
        this.email = email;
        this.loyaltyMember = loyaltyMember;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public boolean isLoyaltyMember() { return loyaltyMember; }
    public ShoppingCart getCart() { return cart; }
}