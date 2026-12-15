public class PhysicalProduct extends Product {
    public static final double VAT_RATE = 0.16;

    private int stock;
    private final double weightKg;

    public PhysicalProduct(String name, double basePrice, int stock, double weightKg) {
        super("PH", name, basePrice);
        this.stock = stock;
        this.weightKg = weightKg;
    }

    public synchronized int getStock() { return stock; }

    @Override public double getUnitPrice() { return getBasePrice() * (1 + VAT_RATE); }
    @Override public String getCategory() { return "Physical"; }
    @Override public boolean requiresShipping() { return true; }
    @Override public double getShippingWeightKg() { return weightKg; }
    @Override public synchronized boolean isAvailable(int quantity) { return quantity <= stock; }

    @Override
    public synchronized void reserve(int quantity) {
        if (quantity > stock) throw new OutOfStockException(getName(), stock, quantity);
        stock -= quantity;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + String.format(" | %.1fkg, stock: %d", weightKg, getStock());
    }
}