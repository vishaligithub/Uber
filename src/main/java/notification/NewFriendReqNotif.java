package notification;

public class NewFriendReqNotif implements NotificationType{
    @Override
    public String getNotifType() {
        return NotifType.NEW_FRIEND_REQ.name();
    }

    @Override
    public void formatContent(User user, Notification notification) {
        notification.setContent(notification.getContent().replace("{username}", user.getName()));
    }
}
