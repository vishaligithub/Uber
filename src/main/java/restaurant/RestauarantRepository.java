package restaurant;

import java.util.List;

public interface RestauarantRepository {

    void saveRestaurant(Restaurant restaurant);

    Restaurant getRestaurant(String id);

    List<Restaurant> getAllRestaurantsByPincode(String pincode);
}
