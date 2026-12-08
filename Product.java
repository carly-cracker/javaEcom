public abstract class Product{
    private static int counter = 1000;
    private final String id;
    private final String name;
    private final double basePrice;

    protected Product(String idPrefix, String name, double basePrice){
        if (basePrice<0) throw new IllegalArgumentException("Baseprice cannot be less than 0 or negative");
        this.id = idPrefix + (++counter);
        this.name = name;
        this.basePrice = basePrice;

    }

    public String getId(){return id;}
    public String getName(){return name;}
    public double getBasePrice(){return basePrice;}

    public abstract double getUnitPrice();
    public abstract String getCategory();
    public abstract boolean requiresShipping();
    public double getShippingWeightKg(){return 0;};
    public boolean isAvailable (int quantity) {return true;}
    
    public void reserve(int quantity){

    }
    public String getDetails(){
        return String.format("[%s] %-12s %-28s KES%,10.2f", getCategory(),  getName(), getUnitPrice());
    }

    @Override public String toString(){return name + " (" + getCategory() + ") - KES" + getUnitPrice();}
}