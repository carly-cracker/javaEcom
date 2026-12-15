public class SubscriptionProduct extends Product {
    private int months;
       public SubscriptionProduct(String ID,String ProductName,double price,int months){
        super(ID, ProductName, price);
        this.months=months;   
    }
    @Override
     public  double calculatePrice(){
        return getPrice() *months;
     }
     @Override
     public String getDetails(){
        return "Product Name :"+ getProductName() +", Product ID:"+getID()+ ", Price :"+getPrice()+", Months of Subscription :"+ months;
     } 
     @Override
     public boolean needsShipping(){
        return false ;
     }

}
