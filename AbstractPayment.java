public abstract class AbstractPayment implements PaymentMethod {
    private static int txCounter = 0;

    protected String newReference(String prefix) {
        return prefix + String.format("%06d", ++txCounter);
    }
}