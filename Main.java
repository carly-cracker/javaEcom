public class Main {
    public static void main(String[] args) {
        Store store = new Store();

        // 1. Register customers
        Customer amina = store.registerCustomer("Amina Wanjiru", "amina@example.com", true);
        Customer brian = store.registerCustomer("Brian Otieno", "brian@example.com", false);
        System.out.println("Registered: " + amina.getId() + " " + amina.getName() + ", " + brian.getId() + " " + brian.getName());

        // 2. Add different product categories
        Product laptop = new PhysicalProduct("Dell Latitude Laptop", 45_000, 5, 2.0);
        Product mouse  = new PhysicalProduct("Wireless Mouse", 1_500, 50, 0.2);
        Product ebook  = new DigitalProduct("Java OOP E-Book", 800, 12);
        Product course = new DigitalProduct("Spring Boot Video Course", 6_000, 2_400);
        for (Product p : new Product[]{laptop, mouse, ebook, course}) store.addProduct(p);

        // 3. Display details and prices
        System.out.println();
        store.printCatalogue();

        // 4-5. Shopping cart (Amina: physical + digital)
        amina.getCart().add(laptop, 1);
        amina.getCart().add(mouse, 2);
        amina.getCart().add(ebook, 1);

        // 6-8. Pay with M-Pesa, Express delivery, print receipt
        System.out.println("\n>>> Order 1: Amina pays with M-Pesa, express delivery");
        Order o1 = store.placeOrder(amina, new ExpressDelivery(), new MpesaPayment("0712345678"));
        System.out.println(Receipt.generate(o1));
        Product netflix = new SubscriptionProduct("Netflix Premium", 1_100, 3);
        store.addProduct(netflix);
        // ...
        brian.getCart().add(netflix, 1);   

        // Brian: digital + subscription only, pays by card (delivery auto-switches to email)
        brian.getCart().add(course, 1);
        System.out.println("\n>>> Order 2: Brian pays with Card (digital items only)");
        Order o2 = store.placeOrder(brian, new StandardDelivery(), new CardPayment("4111111111111111", "Brian Otieno", 100_000));
        System.out.println(Receipt.generate(o2));

        // Failed payment: invalid M-Pesa number, cart is kept so he can retry
        brian.getCart().add(mouse, 3);
        System.out.println("\n>>> Order 3: Brian tries M-Pesa with a wrong number");
        Order o3 = store.placeOrder(brian, new StandardDelivery(), new MpesaPayment("12345"));
        System.out.println(Receipt.generate(o3));

        System.out.println("\n>>> Order 4: Brian retries with Cash on Delivery");
        Order o4 = store.placeOrder(brian, new StandardDelivery(), new CashOnDelivery());
        System.out.println(Receipt.generate(o4));

        System.out.println("\nStock after orders:");
        store.printCatalogue();
    }
}
