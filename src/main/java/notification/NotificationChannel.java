package notification;

public interface NotificationChannel {

    String getNotifChannel();
    boolean isChannelAvailableForUser(User user);
    boolean sendNotification(User user, Notification notification);
}
