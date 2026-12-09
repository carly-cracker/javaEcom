import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Collection;
import java.util.Collections;

public class Store{
    private final Map<String, Product> catalogue = new LinkedHashMap<>();
    private final Map<String, Customer> customers =  new LinkedHashMap<>();

    public Customer registerCustomer(String name, String email, boolean loyaltyMember){
        for (Customer c : customers.values())
            if(c.getEmail().equalsIgnoreCase(email))
                throw new IllegalArgumentException("Email already registered: " + email);

        Customer c = new Customer(name, email, loyaltyMember);
        customers.put(c.getId(), c);
        return c;
    }

    public void addProduct(Product p){catalogue.put(p.getId(), p);}
    public Product findProduct(String id){return catalogue.get(id);}
    public Collection<Product> getCatalogue(){return catalogue.values();}
    public Collection<Customer> getCustomers(){return customers.values();}

    public void printCatalogue(){
        System.out.println("--- PRODUCT CATALOGUE ---");
        for (Product p : catalogue.values()) System.out.println(p.getDetails());
    }
}