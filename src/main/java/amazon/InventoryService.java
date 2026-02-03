package amazon;


import lombok.Data;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Data
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    private final Map<String, Object> locks = new ConcurrentHashMap<>();

    public InventoryService(InventoryRepository inventoryRepository){
        this.inventoryRepository = inventoryRepository;
    }


    public  void addToInventory(String productId, int qty){
        inventoryRepository.addToInventory(productId, qty);
    }

    public int checkAvailability(String productId){
        return inventoryRepository.stock(productId);
    }

    public boolean reserve(List<CartItem> cartItems){
        Map<String,Integer> reserved = new HashMap<>();
        for (CartItem entry : cartItems){
            String productId = entry.getProductId();
            int qty = entry.getQty();
            Object lock = locks.computeIfAbsent(productId, k -> new Object());
            synchronized (lock) {
                int qtyInStock = checkAvailability(productId);
                if (qty <= qtyInStock) {
                    System.out.println(-(qtyInStock - qty));
                    addToInventory(productId, -(qty));
                    reserved.put(productId, qty);
                }else {
                    for (Map.Entry<String, Integer> reservedEntry : reserved.entrySet()){
                        Object lock1 = locks.computeIfAbsent(reservedEntry.getKey(), k -> new Object());
                        synchronized (lock1){
                            addToInventory(productId, reservedEntry.getValue());
                        }
                    }
                    throw new OutOfStockException(productId, qtyInStock, qty);
                }
            }

        }
        return reserved.size()== cartItems.size();
    }


}
