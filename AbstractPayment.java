import java.util.concurrent.atomic.AtomicInteger;
/** Shared helper for payment methods: generates unique transaction references. */
public abstract class AbstractPayment implements PaymentMethod {
    private static final AtomicInteger txCounter = new AtomicInteger(0);

    protected String newReference(String prefix) {
        return prefix + String.format("%06d", txCounter.incrementAndGet());
    }
}
