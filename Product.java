public abstract class Product{
    private final String id;
    private final String name;
    private final double basePrice;

    protected Product(String id, String name, double basePrice){
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;

    }

    public String getId(){return id;}
    public String getName(){return name;}
    public double getBasePrice(){return basePrice;}
    public abstract double getUnitPrice();
    public abstract String getCategory();
    public abstract boolean requiresShipping();
}