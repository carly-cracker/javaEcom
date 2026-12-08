public class OutOfStockException extends RuntimeException {
    public OutOfStockException(String product, int available, int requested) {
        super("Insufficient stock for " + product + ": requested " + requested + ", available " + available);
    }
}
