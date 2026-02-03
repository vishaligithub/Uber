package amazon;

import java.util.ArrayList;
import java.util.List;

public class EventBus {

    private List<IEventListener> listeners = new ArrayList<>();

    public void registerListener(IEventListener listener){
        listeners.add(listener);
    }

    public void publish(String eventType, String orderId){
        listeners.forEach(listener -> listener.onEvent(eventType, orderId));
    }
}
