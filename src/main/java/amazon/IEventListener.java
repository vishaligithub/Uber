package amazon;

public interface IEventListener {

    void onEvent(String evenType, String orderId);
}
