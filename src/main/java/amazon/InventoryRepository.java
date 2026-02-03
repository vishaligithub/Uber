package amazon;

public interface InventoryRepository {

    int stock(String productId);

    void addToInventory(String productId, int qty);
}
