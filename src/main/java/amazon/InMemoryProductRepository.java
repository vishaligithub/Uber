package amazon;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryProductRepository implements ProductRepository{

    private final Map<String, Product> productMap = new ConcurrentHashMap<>();

    @Override
    public void addProduct(Product product) {
        productMap.put(product.getId(), product);
    }

    @Override
    public Product getProduct(String id) {
        return productMap.get(id);
    }
}
