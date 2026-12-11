public class StandardDelivery extends WeightBasedDelivery {
    public StandardDelivery() { super(300, 50); }
    @Override public String getName() { return "Standard Delivery"; }
    @Override public String getEstimate() { return "3-5 working days"; }
}
