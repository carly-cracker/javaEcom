import java.util.*;

public class ShoppingCart {
    private final List<CartItem> items = new ArrayList<>();

    public void add(Product product, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
        CartItem existing = find(product);
        int wanted = quantity + (existing == null ? 0 : existing.getQuantity());
        if (!product.isAvailable(wanted)) {
            int stock = (product instanceof PhysicalProduct) ? ((PhysicalProduct) product).getStock() : 0;
            throw new OutOfStockException(product.getName(), stock, wanted);
        }
        if (existing != null) existing.addQuantity(quantity);
        else items.add(new CartItem(product, quantity));
    }

    public void remove(Product product) { items.removeIf(i -> i.getProduct() == product); }

    private CartItem find(Product p) {
        for (CartItem i : items) if (i.getProduct() == p) return i;
        return null;
    }

    public double getSubtotal() {
        double sum = 0;
        for (CartItem i : items) sum += i.getLineTotal();
        return sum;
    }

    public boolean hasPhysicalItems() {
        for (CartItem i : items) if (i.getProduct().requiresShipping()) return true;
        return false;
    }

    public boolean isEmpty() { return items.isEmpty(); }
    public void clear() { items.clear(); }
    public List<CartItem> getItems() { return Collections.unmodifiableList(items); }
}