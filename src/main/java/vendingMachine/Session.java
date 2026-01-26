package vendingMachine;

import lombok.Data;

@Data
public class Session {

    private double insertedAmount;
    private String productId;
    private int qty;
}
