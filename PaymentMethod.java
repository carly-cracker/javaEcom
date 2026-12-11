public interface PaymentMethod {
    String getName();
    PaymentResult pay(double amount);

    default boolean canPayForDigitalOnlyOrder() { return true; }
}