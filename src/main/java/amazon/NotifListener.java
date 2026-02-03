package amazon;

public class NotifListener implements IEventListener{

    @Override
    public void onEvent(String evenType, String orderId) {
        System.out.println(evenType+ " : "+orderId);
    }
}
