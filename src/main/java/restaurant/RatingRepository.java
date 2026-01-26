package restaurant;

import java.util.List;

public interface RatingRepository {
    void  saveRating(Rating rating);
//    Rating getRating(String id);
    List<Rating> getAllRatings(String restaurantId);
}
