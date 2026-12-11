public class CashOnDelivery extends AbstractPayment {
    @Override public String getName() { return "Cash on Delivery"; }

    @Override
    public PaymentResult pay(double amount) {
        return new PaymentResult(true, newReference("COD"),
                String.format("Pay KES %,.2f to the rider on delivery", amount));
    }

    @Override public boolean canPayForDigitalOnlyOrder() { return false; }
}
