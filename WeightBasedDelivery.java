import java.util.List;

/** Abstract class that shares the "base fee + fee per kg" logic between courier options. */
public abstract class WeightBasedDelivery implements DeliveryMethod {
    private final double baseFee;
    private final double perKg;

    protected WeightBasedDelivery(double baseFee, double perKg) {
        this.baseFee = baseFee;
        this.perKg = perKg;
    }

    @Override
    public double calculateCost(List<CartItem> items) {
        double weight = 0;
        for (CartItem i : items) weight += i.getProduct().getShippingWeightKg() * i.getQuantity();
        return weight == 0 ? 0 : baseFee + perKg * weight;
    }

    @Override public boolean canDeliverPhysical() { return true; }
}
