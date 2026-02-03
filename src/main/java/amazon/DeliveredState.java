package amazon;

public class DeliveredState implements OrderState{
    @Override
    public String getState() {
        return "DELIVERED";
    }

    @Override
    public void pay(Order order) {
        throw new InvalidOrderStateException("payment done, order is delivered", order.getId());
    }

    @Override
    public void cancel(Order order) {
        throw new InvalidOrderStateException("order cannot be cancelled now", order.getId());
    }

    @Override
    public void ship(Order order) {
        throw new InvalidOrderStateException("order is already delivered", order.getId());
    }

    @Override
    public void deliver(Order order) {
        throw new InvalidOrderStateException("order is already delivered", order.getId());

    }
}
