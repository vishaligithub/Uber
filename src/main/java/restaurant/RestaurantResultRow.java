package restaurant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class RestaurantResultRow {

    private String restaurantName;
    private String itemName;
    private double itemPrice;
    private double avgRating;
}
