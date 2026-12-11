public class PaymentResult {
    private final boolean success;
    private final String reference;
    private final String message;

    public PaymentResult(boolean success, String reference, String message) {
        this.success = success;
        this.reference = reference;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public String getReference() { return reference; }
    public String getMessage() { return message; }
}