
import java.util.List;
 
/** Used automatically for orders with only digital items. */
public class EmailDelivery implements DeliveryMethod {
    @Override public String getName() { return "Email / Download link"; }
    @Override public double calculateCost(List<CartItem> items) { return 0; }
    @Override public boolean canDeliverPhysical() { return false; }
    @Override public String getEstimate() { return "Instant"; }
}
 
