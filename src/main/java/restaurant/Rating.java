package restaurant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.util.UUID;

@Data
@AllArgsConstructor
@ToString
public class Rating {

    private String id;
    private int ratings;
    private String comment;
    private String restaurantId;
    private String userId;

    public Rating(int ratings, String comment, String restaurantId, String userId) {
        this.id = UUID.randomUUID().toString();
        this.ratings = ratings;
        this.comment = comment;
        this.restaurantId = restaurantId;
        this.userId = userId;
    }
}
