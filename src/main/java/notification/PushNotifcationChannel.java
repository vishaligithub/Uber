package notification;

public class PushNotifcationChannel implements NotificationChannel{
    @Override
    public String getNotifChannel() {
        return NotifChannelEnum.PUSH.name();
    }

    @Override
    public boolean isChannelAvailableForUser(User user) {
        return true;
    }

    @Override
    public boolean sendNotification(User user, Notification notification) {
        System.out.println("[PUSH]" + notification.getContent()+ " "+notification.getTitle() + " for user "+user.getName());
        return true;
    }
}
