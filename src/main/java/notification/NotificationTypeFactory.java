package notification;

public class NotificationTypeFactory {


    public NotificationType getNotificationType(NotifType notifType){
        switch (notifType){
            case NEW_DM -> {
                return new DMNotif();
            }
            case NEW_FRIEND_REQ -> {
                return new NewFriendReqNotif();
            }
            default ->
            {
                return null;
            }
        }
    }
}
