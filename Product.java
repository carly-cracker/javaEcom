import java.util.concurrent.atomic.AtomicInteger;

public abstract class Product {
    private static final AtomicInteger counter = new AtomicInteger(1000);

    private final String id;
    private final String name;
    private final double basePrice;

    protected Product(String idPrefix, String name, double basePrice) {
        if (basePrice < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.id = idPrefix + counter.incrementAndGet();
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }

    public abstract double getUnitPrice();

    public abstract String getCategory();

    public abstract boolean requiresShipping();

    public double getShippingWeightKg() { return 0; }

    public boolean isAvailable(int quantity) { return true; }

    public void reserve(int quantity) { }

    public String getDetails() {
        return String.format("[%s] %-12s %-28s KES %,10.2f", id, getCategory(), name, getUnitPrice());
    }

    @Override
    public String toString() { return name + " (" + id + ")"; }
}