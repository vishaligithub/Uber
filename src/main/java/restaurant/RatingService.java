package restaurant;

import java.util.List;

public class RatingService {

    private final  RatingRepository ratingRepository;

    public RatingService(RatingRepository ratingRepository){
        this.ratingRepository = ratingRepository;
    }

    public void  addRating(Rating rating){
        ratingRepository.saveRating(rating);
    }

    public List<Rating> getAllRatingsForRestaurant(String restaurant){
        return ratingRepository.getAllRatings(restaurant);
    }
}
