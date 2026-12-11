
public class ExpressDelivery extends WeightBasedDelivery {
    public ExpressDelivery() { super(800, 120); }
    @Override public String getName() { return "Express Delivery"; }
    @Override public String getEstimate() { return "Within 24 hours"; }
}
 