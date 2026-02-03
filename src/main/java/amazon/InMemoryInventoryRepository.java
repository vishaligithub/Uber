package amazon;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryInventoryRepository implements InventoryRepository{

    private final Map<String, Integer> inventoryMap = new ConcurrentHashMap<>();

    @Override
    public int stock(String productId) {
        return inventoryMap.getOrDefault(productId, 0);
    }

    @Override
    public void addToInventory(String productId, int qty) {
        inventoryMap.compute(productId, (k, v) -> {
            if (v == null) return qty;
            return v+qty;
        });
    }
}
