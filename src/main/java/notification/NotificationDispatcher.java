package notification;


public class NotificationDispatcher implements NotificationEventHandler{

    private final UserRepository userRepository;
    private final UserPrefRepository userPrefRepository;
    private final NotificationTypeFactory notificationTypeFactory;

    public NotificationDispatcher(UserRepository userRepository, UserPrefRepository userPrefRepository, NotificationTypeFactory notificationTypeFactory){
        this.userPrefRepository = userPrefRepository;
        this.userRepository = userRepository;
        this.notificationTypeFactory = notificationTypeFactory;
    }

    @Override
    public void handleEvent(Notification notification) {

        User user = userRepository.getUser(notification.getUserId());
        if (user == null){
            System.out.println("user not found");
            return;
        }
        UserPreference pref = userPrefRepository.getPref(user.getId());
        if (pref == null){
            System.out.println("pref not found");
            return;
        }
        System.out.println("user pref "+pref);

        if (pref.isGlobalOptOut() || pref.getOptedOutNotifTypes().contains(notification.getNotificationType()))
            return;

        NotificationType notificationType = notificationTypeFactory.getNotificationType(notification.getNotificationType());
        notificationType.formatContent(user, notification);

        for (NotificationChannel channel : pref.getPreferredChannels(notification.getNotificationType())){
            if (channel.isChannelAvailableForUser(user)){
                channel.sendNotification(user, notification);
            }
        }

    }
}
