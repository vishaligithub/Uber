package amazon;

import java.util.HashMap;
import java.util.Map;

public class InMemoryCartRepository implements CartRepository{

    private final Map<String, Cart> cartMap = new HashMap<>();

    @Override
    public Cart updateCart(Cart cart) {
        return cartMap.computeIfAbsent(cart.getUserId(), k -> cart);
    }

    @Override
    public Cart getCart(String userId) {
        return cartMap.getOrDefault(userId, null);
    }
}
