package notification;

public class DMNotif implements NotificationType {
    @Override
    public String getNotifType() {
        return NotifType.NEW_DM.name();
    }

    @Override
    public void formatContent(User user, Notification notification) {
        notification.setContent(notification.getContent());
    }
}
