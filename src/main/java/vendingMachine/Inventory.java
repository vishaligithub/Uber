package vendingMachine;

import java.util.HashMap;
import java.util.Map;

public class Inventory {

    private Map<String, Product> productMap = new HashMap<>();
    private Map<String, Integer> inventory = new HashMap<>();

    public void addProduct(Product product){
        productMap.put(product.getId(), product);
        inventory.put(product.getId(), inventory.getOrDefault(product.getId(), 0)+1);
    }

    public Product getProduct(String id){
        return productMap.get(id);
    }

    public int getQuantity(String id ){
        return inventory.get(id);
    }

    public void reduceQuantity(int qty, String prdId){
        if (inventory.containsKey(prdId)){
            inventory.put(prdId, inventory.getOrDefault(prdId,0)-qty);
        }
    }
}
