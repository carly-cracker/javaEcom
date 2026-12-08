import java.util.LinkedHashMap;
import java.util.Map;

public class Store{
    private final Map<String, Product> catalogue = new LinkedHashMap<>();
    private final Map<String, Customer> customers =  new LinkedHashMap<>();
}