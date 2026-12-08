    public class DigitalProduct extends Product {
    public static final double DIGITAL_LEVY = 0.05;

    private final double fileSizeMb;

    public DigitalProduct(String name, double basePrice, double fileSizeMb) {
        super("DG", name, basePrice);
        this.fileSizeMb = fileSizeMb;
    }

    @Override public double getUnitPrice() { return getBasePrice() * (1 + DIGITAL_LEVY); }
    @Override public String getCategory() { return "Digital"; }
    @Override public boolean requiresShipping() { return false; }

    @Override
    public String getDetails() {
        return super.getDetails() + String.format(" | download: %.0fMB", fileSizeMb);
    }
}