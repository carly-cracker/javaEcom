import java.util.*;


public class Store {
    private final Map<String, Product> catalogue = new LinkedHashMap<>();
    private final Map<String, Customer> customers = new LinkedHashMap<>();
    private final List<DiscountPolicy> discountPolicies = new ArrayList<>();

    public Store() {
        discountPolicies.add(new LoyaltyDiscount());
        discountPolicies.add(new BulkOrderDiscount());
    }

    public Customer registerCustomer(String name, String email, boolean loyalty) {
        for (Customer c : customers.values())
            if (c.getEmail().equalsIgnoreCase(email))
                throw new IllegalArgumentException("Email already registered: " + email);
        Customer c = new Customer(name, email, loyalty);
        customers.put(c.getId(), c);
        return c;
    }

    public void addProduct(Product p) { catalogue.put(p.getId(), p); }
    public Product findProduct(String id) { return catalogue.get(id); }
    public Collection<Product> getCatalogue() { return catalogue.values(); }
    public Collection<Customer> getCustomers() { return customers.values(); }
    public void addDiscountPolicy(DiscountPolicy p) { discountPolicies.add(p); }

    public void printCatalogue() {
        System.out.println("---- PRODUCT CATALOGUE ----");
        for (Product p : catalogue.values()) System.out.println(p.getDetails());
    }

    public Order createOrder(Customer customer, DeliveryMethod delivery) {
        ShoppingCart cart = customer.getCart();
        if (cart.isEmpty()) throw new IllegalStateException("Cart is empty");

        boolean physical = cart.hasPhysicalItems();
        if (physical && !delivery.canDeliverPhysical())
            throw new IllegalArgumentException(delivery.getName() + " cannot deliver physical goods");
        DeliveryMethod effective = physical ? delivery : new EmailDelivery();

        return new Order(customer, cart.getItems(), effective, discountPolicies);
    }
}