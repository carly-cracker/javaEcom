public class Sprint2demo {
    public static void main(String[] args) {
        Store store = new Store();

        Customer amina = store.registerCustomer("Amina Wanjiru", "amina@example.com", true);
        Customer brian = store.registerCustomer("Brian Otieno", "brian@example.com", false);
        System.out.println("Registered: " + amina.getId() + " " + amina.getName()
                + ", " + brian.getId() + " " + brian.getName());

        try { store.registerCustomer("Dup", "AMINA@example.com", false); }
        catch (IllegalArgumentException e) { System.out.println("Rejected: " + e.getMessage()); }

        store.addProduct(new PhysicalProduct("Dell Latitude Laptop", 45_000, 5, 2.0));
        store.addProduct(new PhysicalProduct("Wireless Mouse", 1_500, 50, 0.2));
        store.addProduct(new DigitalProduct("Java OOP E-Book", 800, 12));
        store.addProduct(new DigitalProduct("Spring Boot Video Course", 6_000, 2_400));

        System.out.println();
        store.printCatalogue();

        // Polymorphism: one loop, three different pricing rules
        System.out.println("\nSame call, different behaviour:");
        for (Product p : store.getCatalogue())
            System.out.printf("%-26s %-13s ships? %-5s unit price %,.2f%n",
                    p.getName(), p.getCategory(), p.requiresShipping(), p.getUnitPrice());
    }
}