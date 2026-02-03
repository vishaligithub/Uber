package amazon;

import lombok.Data;

@Data
public class OrderNotFoundException extends RuntimeException{

    private String orderId;

    public OrderNotFoundException(String orderId){
        super("order not found");
        this.orderId = orderId;
    }
}
