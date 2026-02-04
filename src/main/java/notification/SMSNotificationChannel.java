package notification;

public class SMSNotificationChannel implements NotificationChannel{

    private String provider;
    private String apiKey;
    public SMSNotificationChannel(String provider, String apiKey){
        this.provider = provider;
        this.apiKey = apiKey;
    }

    @Override
    public String getNotifChannel() {
        return NotifChannelEnum.SMS.name();
    }

    @Override
    public boolean isChannelAvailableForUser(User user) {
        return !user.getMobileNumber().isBlank();
    }

    @Override
    public boolean sendNotification(User user, Notification notification) {
        if (user.getMobileNumber().isEmpty()){
            System.out.println("No phone number was found for user " + user.getName());
            return false;
        }
        System.out.println("[SMS] "+notification.getTitle()+" "+notification.getContent() + " for user "+user.getName());
        return true;
    }
}
