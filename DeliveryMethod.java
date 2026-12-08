import java.util.List;

public interface DeliveryMethod{
    String getName();
    double calculateCost(List<CartItem> items);
    boolean canDeliverPhysical();
    String getEstimate();

}