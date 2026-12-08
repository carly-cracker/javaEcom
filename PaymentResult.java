public class PaymentResult{
    private final boolean success;
    private final String message;
    private final String reference;

    public PaymentResult(boolean success, String message, String reference){
        this.success = success;
        this.message = message;
        this.reference = reference;
    }

    public boolean isSuccess(){return success;}
    public String getMessage(){return message;}
    public String getReference(){return reference;}
}