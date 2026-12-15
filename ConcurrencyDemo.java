import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ConcurrencyDemo {

    static class SlowPayment extends AbstractPayment {
        final AtomicInteger charges = new AtomicInteger();
        @Override public String getName() { return "Slow M-Pesa"; }
        @Override public PaymentResult pay(double amount) {
            try { Thread.sleep(2); } catch (InterruptedException ignored) { }
            charges.incrementAndGet();                      
            return new PaymentResult(true, newReference("SL"), "charged");
        }
    }

    public static void main(String[] args) throws Exception {
        int rounds = args.length > 0 ? Integer.parseInt(args[0]) : 500;
        int badRounds = 0;

        for (int r = 1; r <= rounds; r++) {
            Store store = new Store();
            PhysicalProduct mouse = new PhysicalProduct("Wireless Mouse", 1_500, 3, 0.2);
            store.addProduct(mouse);

            int buyers = 10;
            List<Customer> customers = new ArrayList<>();
            for (int i = 0; i < buyers; i++) {
                Customer c = store.registerCustomer("Buyer" + i, "buyer" + i + "@x.com", false);
                c.getCart().add(mouse, 1);          
                customers.add(c);
            }

            ExecutorService pool = Executors.newFixedThreadPool(buyers);
            CountDownLatch startGun = new CountDownLatch(1);
            AtomicInteger paid = new AtomicInteger();
            AtomicInteger rejected = new AtomicInteger();
            SlowPayment payment = new SlowPayment();
            List<Future<?>> futures = new ArrayList<>();

            for (Customer c : customers) {
                futures.add(pool.submit(() -> {
                    try {
                        startGun.await();          
                        Order o = store.placeOrder(c, new StandardDelivery(), payment);
                        if (o.getStatus() == Order.Status.PAID) paid.incrementAndGet();
                    } catch (OutOfStockException e) {
                        rejected.incrementAndGet();
                    } catch (Exception e) {
                        rejected.incrementAndGet();
                    }
                    return null;
                }));
            }
            startGun.countDown();
            for (Future<?> f : futures) f.get();
            pool.shutdown();

            boolean ok = paid.get() == 3 && mouse.getStock() == 0 && payment.charges.get() == 3;
            if (!ok) {
                badRounds++;
                if (badRounds <= 3)
                    System.out.println("Round " + r + " WRONG: paid=" + paid + " rejected=" + rejected + " customers charged=" + payment.charges + " stock=" + mouse.getStock());
            }
        }
        System.out.println("Rounds: " + rounds + ", rounds with wrong result: " + badRounds);
        System.out.println(badRounds == 0 ? "PASS: never oversold" : "FAIL: stock was oversold or lost");
    }
}