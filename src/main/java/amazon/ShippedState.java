package amazon;

public class ShippedState implements OrderState{
    @Override
    public String getState() {
        return "SHIPPED_STATE";
    }

    @Override
    public void pay(Order order) {
        throw new InvalidOrderStateException("payment done, order is shipped", order.getId());
    }

    @Override
    public void cancel(Order order) {
        throw new InvalidOrderStateException("order cannot be cancelled now", order.getId());
    }

    @Override
    public void ship(Order order) {
        throw new InvalidOrderStateException("already shipped", order.getId());
    }

    @Override
    public void deliver(Order order) {
        order.setOrderState(new DeliveredState());
    }
}
