package amazon;

public interface OrderState {

    String getState();
    void pay(Order order);
    void cancel(Order order);
    void ship(Order order);
    void deliver(Order order);
}
