package amazon;

public class CancelState implements OrderState{
    @Override
    public String getState() {
        return "CANCEL_STATE";
    }

    @Override
    public void pay(Order order) {
        throw new InvalidOrderStateException("order already cancelled", order.getId());
    }

    @Override
    public void cancel(Order order) {
        throw new InvalidOrderStateException("order already cancelled", order.getId());

    }

    @Override
    public void ship(Order order) {
        throw new InvalidOrderStateException("order already cancelled", order.getId());
    }

    @Override
    public void deliver(Order order) {
        throw new InvalidOrderStateException("order already cancelled", order.getId());
    }
}
