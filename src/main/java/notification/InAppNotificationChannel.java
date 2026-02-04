package notification;

public class InAppNotificationChannel implements NotificationChannel{
    @Override
    public String getNotifChannel() {
        return NotifChannelEnum.IN_APP.name();
    }

    @Override
    public boolean isChannelAvailableForUser(User user) {
        return true;
    }

    @Override
    public boolean sendNotification(User user, Notification notification) {
        System.out.println("[INAPP] "+ notification.getTitle() + notification.getContent()+ " for user "+user.getName());
        return true;
    }
}
