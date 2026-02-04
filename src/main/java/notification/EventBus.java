package notification;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class EventBus {

    private Map<NotifType, List<NotificationEventHandler>> handlers = new ConcurrentHashMap<>();

    public void subscribe(NotifType notifType, NotificationEventHandler handler){
        handlers.computeIfAbsent(notifType, t -> new ArrayList<>()).add(handler);
    }

    public void publish(Notification notification){
        handlers.get(notification.getNotificationType())
                .forEach(notificationEventHandler ->
                        notificationEventHandler.handleEvent(notification));
    }
}
