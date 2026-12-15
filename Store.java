import java.util.*;

public class Store {
    private final Map<String, Product> catalogue = new LinkedHashMap<>();
    private final Map<String, Customer> customers = new LinkedHashMap<>();
    private final List<Order> orders = new ArrayList<>();                 
    private final List<DiscountPolicy> discountPolicies = new ArrayList<>();

    public Store() {
        discountPolicies.add(new LoyaltyDiscount());
        discountPolicies.add(new BulkOrderDiscount());
    }

    public synchronized Customer registerCustomer(String name, String email, boolean loyalty) {
        for (Customer c : customers.values())
            if (c.getEmail().equalsIgnoreCase(email))
                throw new IllegalArgumentException("Email already registered: " + email);
        Customer c = new Customer(name, email, loyalty);
        customers.put(c.getId(), c);
        return c;
    }

    public synchronized void addProduct(Product p) { catalogue.put(p.getId(), p); }
    public synchronized Product findProduct(String id) { return catalogue.get(id); }
    public Collection<Product> getCatalogue() { return catalogue.values(); }
    public Collection<Customer> getCustomers() { return customers.values(); }
    public List<Order> getOrders() { return Collections.unmodifiableList(orders); }
    public void addDiscountPolicy(DiscountPolicy p) { discountPolicies.add(p); }

    public synchronized void printCatalogue() {
        System.out.println("---- PRODUCT CATALOGUE ----");
        for (Product p : catalogue.values()) System.out.println(p.getDetails());
    }

    /** Sprint 3: builds an order from the cart without paying. */
    public synchronized Order createOrder(Customer customer, DeliveryMethod delivery) {
        ShoppingCart cart = customer.getCart();
        if (cart.isEmpty()) throw new IllegalStateException("Cart is empty");

        boolean physical = cart.hasPhysicalItems();
        if (physical && !delivery.canDeliverPhysical())
            throw new IllegalArgumentException(delivery.getName() + " cannot deliver physical goods");
        DeliveryMethod effective = physical ? delivery : new EmailDelivery();

        return new Order(customer, cart.getItems(), effective, discountPolicies);
    }

    /**
      Validate, build the order, pay, then reduce stock and clear the cart.
      synchronized: the stock check and the stock reduction happen as ONE step,
      so two customers can never both claim the last item.
     */
    public synchronized Order placeOrder(Customer customer, DeliveryMethod delivery, PaymentMethod payment) {
        ShoppingCart cart = customer.getCart();
        if (!cart.hasPhysicalItems() && !cart.isEmpty() && !payment.canPayForDigitalOnlyOrder())
            throw new IllegalArgumentException(payment.getName() + " is not allowed for digital-only orders");

        for (CartItem i : cart.getItems())
            if (!i.getProduct().isAvailable(i.getQuantity()))
                throw new OutOfStockException(i.getProduct().getName(), 0, i.getQuantity());

        Order order = createOrder(customer, delivery);          
        PaymentResult result = payment.pay(order.getTotal());   // polymorphism: any PaymentMethod
        order.recordPayment(payment.getName(), result);
        orders.add(order);

        if (result.isSuccess()) {
            for (CartItem i : order.getItems()) i.getProduct().reserve(i.getQuantity());
            cart.clear();
        }                                                       // on failure the cart is kept so the customer can retry
        return order;
    }
}