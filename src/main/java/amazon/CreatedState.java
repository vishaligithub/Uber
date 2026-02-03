package amazon;

public class CreatedState implements OrderState{
    @Override
    public String getState() {
        return "ORDER_CREATED";
    }

    @Override
    public void pay(Order order) {
        order.setOrderState(new PaymentState());
    }

    @Override
    public void cancel(Order order) {
        order.setOrderState(new CancelState());
    }

    @Override
    public void ship(Order order) {
        throw new InvalidOrderStateException("payment is due, cannot ship", order.getId());
    }

    @Override
    public void deliver(Order order) {
        throw new InvalidOrderStateException("payment is due, cannot deliver", order.getId());
    }
}
