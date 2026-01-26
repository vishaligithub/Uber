package restaurant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryRatingRepository implements RatingRepository{

    private final Map<String, List<Rating>> ratingMap = new HashMap<>();
//    @Override
//    public void saveRating(Rating rating) {
//        ratingMap.computeIfAbsent(rating.getRestaurantId(), new ArrayList<>()).add(rating);
//    }

    @Override
    public void saveRating(Rating rating) {
        ratingMap.computeIfAbsent(rating.getRestaurantId(), k -> new ArrayList<>())
                .add(rating);
    }

    @Override
    public List<Rating> getAllRatings(String restaurantId) {
        return ratingMap.get(restaurantId);
    }


}
