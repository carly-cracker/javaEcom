public class SubscriptionProduct extends Product {
    private final int months;

    public SubscriptionProduct(String name, double monthlyPrice, int months) {
        super("SB", name, monthlyPrice);
        if (months <= 0) throw new IllegalArgumentException("Months must be positive");
        this.months = months;
    }

    @Override public double getUnitPrice() { return getBasePrice() * months; }
    @Override public String getCategory() { return "Subscription"; }
    @Override public boolean requiresShipping() { return false; }

    @Override
    public String getDetails() {
        return super.getDetails() + String.format(" | %d month(s)", months);
    }
}
