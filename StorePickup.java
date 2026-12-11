import java.util.List;

public class StorePickup implements DeliveryMethod {
    @Override public String getName() { return "Store Pickup"; }
    @Override public double calculateCost(List<CartItem> items) { return 0; }
    @Override public boolean canDeliverPhysical() { return true; }
    @Override public String getEstimate() { return "Ready in 2 hours"; }
}
