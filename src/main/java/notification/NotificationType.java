package notification;

public interface NotificationType {

    String getNotifType();
    void formatContent(User user, Notification notification);
}
