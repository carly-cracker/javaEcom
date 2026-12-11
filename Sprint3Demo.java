public class Sprint3Demo {
    public static void main(String[] args) {
        Store store = new Store();
        Customer amina = store.registerCustomer("Amina Wanjiru", "amina@example.com", true);
        Customer brian = store.registerCustomer("Brian Otieno", "brian@example.com", false);

        Product laptop = new PhysicalProduct("Dell Latitude Laptop", 45_000, 5, 2.0);
        Product mouse  = new PhysicalProduct("Wireless Mouse", 1_500, 50, 0.2);
        Product ebook  = new DigitalProduct("Java OOP E-Book", 800, 12);
        Product course = new DigitalProduct("Spring Boot Video Course", 6_000, 2_400);
        for (Product p : new Product[]{laptop, mouse, ebook, course}) store.addProduct(p);

        // Mixed cart, loyalty member, large order -> both discounts apply
        amina.getCart().add(laptop, 1);
        amina.getCart().add(mouse, 2);
        amina.getCart().add(ebook, 1);
        amina.getCart().add(mouse, 1);          // duplicate line is merged -> quantity 3

        System.out.println("=== Same cart, three delivery methods ===");
        for (DeliveryMethod d : new DeliveryMethod[]{new StandardDelivery(), new ExpressDelivery(), new StorePickup()}) {
            store.createOrder(amina, d).printSummary();
            System.out.println();
        }

        System.out.println("=== Digital-only cart: delivery switches to email automatically ===");
        brian.getCart().add(course, 1);
        brian.getCart().add(ebook, 1);
        store.createOrder(brian, new ExpressDelivery()).printSummary();

        System.out.println("\n=== Validation ===");
        try { amina.getCart().add(laptop, 10); }
        catch (OutOfStockException e) { System.out.println("Stock check: " + e.getMessage()); }
        try { store.createOrder(brian, new EmailDelivery()); brian.getCart().clear(); store.createOrder(brian, new StandardDelivery()); }
        catch (IllegalStateException e) { System.out.println("Empty cart: " + e.getMessage()); }
    }
}