import java.util.*;

public class TestRunner {
    static int passed = 0, failed = 0;

    static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("  PASS  " + name); }
        else { failed++; System.out.println("  FAIL  " + name); }
    }

    static boolean near(double a, double b) { return Math.abs(a - b) < 0.01; }

    public static void main(String[] args) {
        System.out.println("== INHERITANCE ==");
        Product phys = new PhysicalProduct("Phone", 10_000, 3, 0.5);
        Product dig = new DigitalProduct("App", 1_000, 50);
        check("PhysicalProduct is-a Product", phys instanceof Product);
        check("DigitalProduct is-a Product", dig instanceof Product);
        check("Subclass inherits getId()/getName() from Product", phys.getName().equals("Phone") && phys.getId().startsWith("PH"));
        check("ExpressDelivery inherits from WeightBasedDelivery", new ExpressDelivery() instanceof WeightBasedDelivery);
        check("CardPayment inherits from AbstractPayment", new CardPayment("4111111111111111", "x", 1) instanceof AbstractPayment);

        System.out.println("== POLYMORPHISM ==");
        List<Product> all = Arrays.asList(phys, dig);
        check("Physical price = base + 16% VAT", near(all.get(0).getUnitPrice(), 11_600));
        check("Digital price = base + 5% levy", near(all.get(1).getUnitPrice(), 1_050));
        check("requiresShipping differs by type", phys.requiresShipping() && !dig.requiresShipping());
        check("Same call getCategory() gives different results",
                !phys.getCategory().equals(dig.getCategory()));
        

        System.out.println("== INTERFACES ==");
        PaymentMethod[] methods = {new MpesaPayment("254712345678"), new CardPayment("4111111111111111", "A B", 50_000), new CashOnDelivery()};
        boolean allPay = true;
        for (PaymentMethod m : methods) allPay &= m.pay(1_000).isSuccess();
        check("M-Pesa, Card and COD all usable through PaymentMethod", allPay);
        check("M-Pesa rejects invalid number", !new MpesaPayment("123").pay(100).isSuccess());
        check("Card rejects bad Luhn number", !new CardPayment("1234567890123456", "A", 99999).pay(100).isSuccess());
        check("Card rejects amount above limit", !new CardPayment("4111111111111111", "A", 500).pay(1_000).isSuccess());
        check("COD default method overridden (not for digital-only)", !new CashOnDelivery().canPayForDigitalOnlyOrder());

        DeliveryMethod[] ds = {new StandardDelivery(), new ExpressDelivery(), new StorePickup(), new EmailDelivery()};
        List<CartItem> one = Arrays.asList(new CartItem(phys, 2));   // 1.0 kg total
        check("Standard cost = 300 + 50*1kg", near(ds[0].calculateCost(one), 350));
        check("Express cost = 800 + 120*1kg", near(ds[1].calculateCost(one), 920));
        check("Pickup is free", near(ds[2].calculateCost(one), 0));
        check("Email cannot deliver physical goods", !ds[3].canDeliverPhysical());

        System.out.println("== DISCOUNTS (interface + strategy) ==");
        Customer member = new Customer("M", "m@x.com", true);
        Customer regular = new Customer("R", "r@x.com", false);
        check("Loyalty gives 3% to members", near(new LoyaltyDiscount().calculate(member, 1_000, null), 30));
        check("Loyalty gives nothing to non-members", near(new LoyaltyDiscount().calculate(regular, 1_000, null), 0));
        check("Bulk gives 5% at >= 50,000", near(new BulkOrderDiscount().calculate(regular, 60_000, null), 3_000));
        check("Bulk gives nothing below 50,000", near(new BulkOrderDiscount().calculate(regular, 10_000, null), 0));

        System.out.println("== COMPOSITION & ORDER FLOW ==");
        Store store = new Store();
        Customer c = store.registerCustomer("Test User", "t@x.com", true);
        check("Customer owns a cart", c.getCart() != null && c.getCart().isEmpty());
        PhysicalProduct item = new PhysicalProduct("Keyboard", 2_000, 2, 1.0);
        store.addProduct(item);
        c.getCart().add(item, 2);
        Order o = store.placeOrder(c, new StandardDelivery(), new MpesaPayment("0700000000"));
        check("Order paid", o.getStatus() == Order.Status.PAID);
        check("Stock reduced after payment", item.getStock() == 0);
        check("Cart cleared after payment", c.getCart().isEmpty());
        // subtotal 2*2320=4640; loyalty 3% = 139.2; delivery 300+50*2=400
        check("Total = subtotal - discount + delivery", near(o.getTotal(), 4_640 - 139.2 + 400));

        System.out.println("== EXCEPTIONS / VALIDATION ==");
        boolean threw = false;
        try { c.getCart().add(item, 1); } catch (OutOfStockException e) { threw = true; }
        check("Adding out-of-stock item throws OutOfStockException", threw);
        threw = false;
        try { store.registerCustomer("Dup", "T@X.com", false); } catch (IllegalArgumentException e) { threw = true; }
        check("Duplicate email rejected", threw);
        threw = false;
        try { store.placeOrder(c, new StandardDelivery(), new CashOnDelivery()); } catch (IllegalStateException e) { threw = true; }
        check("Empty cart cannot be checked out", threw);

        System.out.println("\nResult: " + passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }
}