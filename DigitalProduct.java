public class DigitalProduct extends Product{
    private final double fileSizeMb;

    public DigitalProduct(String id, String name, double basePrice, double fileSizeMb){
        super (id, name, basePrice);
        this.fileSizeMb = fileSizeMb;
    }

    @Override public double getUnitPrice(){return getBasePrice();}
    @Override public String getCategory(){return "Digital";}
    @Override public boolean requiresShipping(){return false;}
}