package amazon;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryOrderRepository implements OrderRepository{

    private final Map<String, Order> orderMap = new ConcurrentHashMap<>();

    @Override
    public void saveOrder(Order order) {
        orderMap.put(order.getId(), order);
    }

    @Override
    public Order getOrder(String orderId) {
        return orderMap.getOrDefault(orderId, null);
    }

    @Override
    public void updateOrder(Order order) {
        orderMap.computeIfAbsent(order.getId(), k -> order);
    }
}
