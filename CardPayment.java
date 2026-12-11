public class CardPayment extends AbstractPayment {
    private final String cardNumber;
    private final String holder;
    private final double limit;

    public CardPayment(String cardNumber, String holder, double limit) {
        this.cardNumber = cardNumber;
        this.holder = holder;
        this.limit = limit;
    }

    @Override public String getName() { return "Card"; }

    private boolean luhnValid() {
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) return false;
        int sum = 0;
        for (int i = 0; i < 16; i++) {
            int d = cardNumber.charAt(15 - i) - '0';
            if (i % 2 == 1) { d *= 2; if (d > 9) d -= 9; }
            sum += d;
        }
        return sum % 10 == 0;
    }

    @Override
    public PaymentResult pay(double amount) {
        if (!luhnValid()) return new PaymentResult(false, null, "Invalid card number");
        if (amount > limit) return new PaymentResult(false, null, "Card limit exceeded");
        String masked = "**** **** **** " + cardNumber.substring(12);
        return new PaymentResult(true, newReference("CD"), "Charged " + holder + " (" + masked + ")");
    }
}
