public class MpesaPayment extends AbstractPayment {
    private static final double MAX_TRANSACTION = 250_000;
    private final String phone;

    public MpesaPayment(String phone) { this.phone = phone; }

    @Override public String getName() { return "M-Pesa"; }

    @Override
    public PaymentResult pay(double amount) {
        if (phone == null || !phone.matches("^(254|0)[71]\\d{8}$"))
            return new PaymentResult(false, null, "Invalid M-Pesa phone number");
        if (amount > MAX_TRANSACTION)
            return new PaymentResult(false, null, "Exceeds M-Pesa transaction limit");
        return new PaymentResult(true, newReference("MP"), "STK push approved for " + phone);
    }
}