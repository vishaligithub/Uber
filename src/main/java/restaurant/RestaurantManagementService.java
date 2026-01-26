package restaurant;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class RestaurantManagementService {

    private final  RestauarantRepository restauarantRepository;
    private final RatingRepository ratingRepository;

    public RestaurantManagementService(RestauarantRepository restauarantRepository,
                                       RatingRepository ratingRepository){
        this.restauarantRepository = restauarantRepository;
        this.ratingRepository = ratingRepository;
    }

    public void registerRestaurant(String name, List<String> pincodes, MenuItem menuItems){
        Restaurant restaurant = new Restaurant(UUID.randomUUID().toString(), name, pincodes, menuItems);
        restauarantRepository.saveRestaurant(restaurant);
    }

    public void addPincode(String id, String pincode){}

    public void addMenu(String id, MenuItem menuItem){}

    public Restaurant getRestaurant(String id){
        Restaurant restaurant = restauarantRepository.getRestaurant(id);
        if (restaurant==null){
            throw new RuntimeException("Restaurant not found");
        }
        return restaurant;
    }

    public List<RestaurantResultRow> fetchRestaurantsBasedOnRatingAnd(String pincode, String sortByKey){
        List<Restaurant> allRestaurantsByPincode = restauarantRepository.getAllRestaurantsByPincode(pincode);
        if (allRestaurantsByPincode.isEmpty()){
            return new ArrayList<>();
        }
        System.out.println("allRestaurantsByPincode size "+allRestaurantsByPincode.size());
        List<RestaurantResultRow> restaurantResultRows = new ArrayList<>();
        allRestaurantsByPincode.stream().forEach( restaurant -> {
            List<Rating> allRatings = ratingRepository.getAllRatings(restaurant.getName());
            double avgRating = 0.0;
            if (allRatings!=null ){
                System.out.println("allRatings size "+allRatings);
                int ratingSum = 0;
                for (Rating rating : allRatings){
                    ratingSum+= rating.getRatings();
                }
                avgRating = (double) ratingSum /allRatings.size();
            }

            RestaurantResultRow restaurantResultRow = new RestaurantResultRow(restaurant.getName(),
                    restaurant.getMenuItem().getName(), restaurant.getMenuItem().getPrice(), avgRating);
            restaurantResultRows.add(restaurantResultRow);
        });
        Comparator<RestaurantResultRow> camp;
        if (sortByKey.equalsIgnoreCase("price")){
            camp = Comparator.comparing(RestaurantResultRow::getItemPrice, Comparator.reverseOrder())
                    .thenComparing(RestaurantResultRow::getAvgRating, Comparator.reverseOrder());
        }else {
            camp = Comparator.comparing(RestaurantResultRow::getAvgRating).reversed()
                    .thenComparing(RestaurantResultRow::getItemPrice).reversed();
        }
        restaurantResultRows.sort(camp);
        return restaurantResultRows;

    }
}
