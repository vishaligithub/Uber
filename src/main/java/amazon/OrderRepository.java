package amazon;

public interface OrderRepository {

    void saveOrder(Order order);
    Order getOrder(String orderId);
    void updateOrder(Order order);
}
