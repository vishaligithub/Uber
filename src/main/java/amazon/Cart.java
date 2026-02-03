package amazon;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Data
public class Cart {

    private String userId;
    private String id;
    private List<CartItem> cartItems = new ArrayList<>();
    private double totalPrice;

    public Cart(String userId, String id) {
        this.userId = userId;
        this.id = id;
    }
}
