public class CartItem{
    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity){
        this.product =  product;
        this.quantity = quantity;

    }

    public Product getProduct(){return product;}
    public int getQuantity(){return quantity;}
    public void addQuantity(int extra){this.quantity += extra;}
    public double getLineTotal(){return product.getUnitPrice() * quantity;} //polymorhic call the right pricing runs depending on the product type

}