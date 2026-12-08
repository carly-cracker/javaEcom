public class PhysicalProduct extends Product{
    private final int stock;
    private final double weightKg;

    public PhysicalProduct(String id, String name, double basePrice, int stock, double weightKg){
        super(id, name, basePrice);
        this.stock = stock;
        this.weightKg = weightKg;
    }

    @Override public double getUnitPrice(){return getBasePrice();}
    @Override public String getCategory(){return "Physical";}
    @Override public boolean requiresShipping(){return true;}
}