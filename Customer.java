public class Customer{
    private final String id;
    private final String name;
    private final String email;
    private final boolean loyaltyMember;


    public Customer(String id, String name, String email, boolean loyaltyMember){
        this.id = id;
        this.name = name;
        this.email = email;
        this.loyaltyMember = loyaltyMember;
    }

    public String getId(){return id;}
    public String getName(){return name;}
    public String getEmail(){return email;}
    public boolean isLoyaltyMember(){return loyaltyMember;} 

}