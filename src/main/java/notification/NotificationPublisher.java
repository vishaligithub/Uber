package notification;

public class NotificationPublisher implements Publisher{

    private final EventBus eventBus;

    public NotificationPublisher(EventBus eventBus){
        this.eventBus = eventBus;
    }

    @Override
    public void publish(Notification notification) {
        eventBus.publish(notification);
    }
}
