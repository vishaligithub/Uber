package restaurant;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class InMemoryRestaurant implements RestauarantRepository{

    private final Map<String, Restaurant> restaurantMap = new HashMap<>();

    @Override
    public void saveRestaurant(Restaurant restaurant) {
        restaurantMap.put(restaurant.getName(), restaurant);
    }

    @Override
    public Restaurant getRestaurant(String name) {
        return restaurantMap.get(name);
    }

    @Override
    public List<Restaurant> getAllRestaurantsByPincode(String pincode) {
        return restaurantMap.values().stream()
                .filter(res -> res.getPincodes().contains(pincode))
                .collect(Collectors.toList());
    }
}
