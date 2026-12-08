import java.util.List;

public interface DeliveryMethod{
    String getName();
    double calculatCost(List<CartItem> items);
    boolean canDeliverPhysical();
    String getEstimate();

}