package notification;


import java.util.Arrays;

public class MainClass {

    public static void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        UserPrefRepository userPrefRepository = new UserPrefRepository();

        EventBus eventBus = new EventBus();
        NotificationEventHandler eventHandler = new NotificationDispatcher(userRepository, userPrefRepository, new NotificationTypeFactory());
        Arrays.stream(NotifType.values()).forEach( notifType -> eventBus.subscribe(notifType, eventHandler));



        UserService userService = new UserService(userRepository);
        UserPreferenceService userPreference = new UserPreferenceService(userPrefRepository);

        User user1 = new User("user1", "vishali", "7013957234" , "examplemail@gmail.com");
        UserPreference userPreference1 = new UserPreference(user1.getId());
        userService.addUser(user1);
        userPreference.addPreference(userPreference1);
        userPreference1.subscribeToANotification(NotifType.NEW_FRIEND_REQ, new InAppNotificationChannel());
        userPreference1.subscribeToANotification(NotifType.NEW_DM, new InAppNotificationChannel());

        userPreference.addPreference(userPreference1);
        UserPreference pref = userPreference.getPref(user1.getId());

        System.out.println(pref);
        System.out.println(pref.getPreferredChannels(NotifType.NEW_FRIEND_REQ));



        User user2 = new User("user2", "vineetha", "7097712193" , "examplemail2@gmail.com");
        UserPreference userPreference2 = new UserPreference(user2.getId());
        userPreference2.subscribeToANotification(NotifType.NEW_FRIEND_REQ, new InAppNotificationChannel());
        userPreference2.subscribeToANotification(NotifType.NEW_FRIEND_REQ, new PushNotifcationChannel());
        userPreference2.subscribeToANotification(NotifType.NEW_DM, new InAppNotificationChannel());
        userPreference2.subscribeToANotification(NotifType.NEW_DM, new PushNotifcationChannel());

        userService.addUser(user2);
        userPreference.addPreference(userPreference2);





        NotificationPublisher publisher = new NotificationPublisher(eventBus);

        Notification notification = new Notification.Builder("1", user1.getId())
                .notificationType(NotifType.NEW_DM)
                .content("new Friend req")
                .title("new friend title")
                .build();
        publisher.publish(notification);
    }
}
