package amazon;

import lombok.Data;

import java.util.Map;

@Data
public class Order {
    private String id;
    private String userId;
    private OrderState orderState;
    private double price;
    private Map<String, Integer> products;
    private long createdAt;
    private long updatedAt;

    public Order(String orderId, String userId, double price, Map<String, Integer> items){
        this.id = orderId;
        this.userId = userId;
        this.price = price;
        this.products = items;
        this.orderState = new CreatedState();
        this.createdAt = System.currentTimeMillis();
        this.updatedAt = System.currentTimeMillis();
    }

    public void pay(){
        orderState.pay(this);
    }

    public void cancel(){
        orderState.cancel(this);
    }

    public void ship(){
        orderState.ship(this);
    }

    public void deliver(){
        orderState.deliver(this);
    }

}

