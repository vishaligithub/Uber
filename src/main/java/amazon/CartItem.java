package amazon;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class CartItem {

    private String productId;
    private int qty;
    private double pricePerProduct;
}
