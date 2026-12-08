public interface PaymentMethod{
    String getName();
    String pay(double amount);

    default boolean canPayForDigitalOnlyOrder() { return true; }
}