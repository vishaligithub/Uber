package restaurant;

import java.util.ArrayList;
import java.util.List;

public class Mainclass {

    public static void main(String[] args) {
        UserRepository userRepository = new InMemoryUserRepository();
        RatingRepository ratingRepository = new InMemoryRatingRepository();
        RestauarantRepository restauarantRepository = new InMemoryRestaurant();
        UserManagementService userManagementService = new UserManagementService(userRepository);
        RatingService ratingService = new RatingService(ratingRepository);
        RestaurantManagementService restaurantManagementService = new RestaurantManagementService(
                restauarantRepository,ratingRepository);

        userManagementService.registerUser("vishali","560102",Gender.FEMALE,"9012334455");
        userManagementService.registerUser("vineethe","560103",Gender.FEMALE,"90126564455");
        userManagementService.registerUser("shubham","560102",Gender.MALE,"8812334455");

//        System.out.println(userRepository.getUser("vishali"));

        restaurantManagementService.registerRestaurant(
                "leons",
                new ArrayList<>(List.of("560103", "560104")),
                new MenuItem("1","dosa", 145));

        restaurantManagementService.registerRestaurant(
                "meghana",
                new ArrayList<>(List.of("560102", "560103", "560104")),
                new MenuItem("1","dosa", 45));

        restaurantManagementService.registerRestaurant(
                "udipi",
                new ArrayList<>(List.of("560102", "560104")),
                new MenuItem("1","idli", 20));

//        System.out.println(restauarantRepository.getRestaurant("udipi"));
//        System.out.println(restauarantRepository.getAllRestaurantsByPincode("560104"));

        ratingService.addRating(new Rating(3,"", "leons","vishali"));
        ratingService.addRating(new Rating(5,"", "meghana","vishali"));
        ratingService.addRating(new Rating(4,"", "meghana","vishali"));
        ratingService.addRating(new Rating(4,"", "meghana","vishali"));



        List<RestaurantResultRow> restaurantResultRows = restaurantManagementService.fetchRestaurantsBasedOnRatingAnd("5603", "rating");

        System.out.println(restaurantResultRows);

        List<Rating> meghana = ratingService.getAllRatingsForRestaurant("meghana");
        System.out.println(meghana);
    }
}
