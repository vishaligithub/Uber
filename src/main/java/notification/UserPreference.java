package notification;

import lombok.Data;

import java.util.*;

@Data
public class UserPreference {

    private String userId;
    private Set<NotifType> optedOutNotifTypes;
    private boolean globalOptOut;
    private Map<NotifType, Set<NotificationChannel>> pref;

    public UserPreference(String userId) {
        this.userId = userId;
        this.globalOptOut = false;
        this.optedOutNotifTypes = new HashSet<>();
        this.pref = new HashMap<>();
    }

    public void subscribeToANotification(NotifType notifType, NotificationChannel channel){
        pref.computeIfAbsent(notifType,  t -> new HashSet<>()).add(channel);
    }

    public Set<NotificationChannel> getPreferredChannels(NotifType notifType){
        if (optedOutNotifTypes.contains(notifType) || globalOptOut)
            return Collections.emptySet();
        return pref.getOrDefault(notifType, new HashSet<>());
    }

    public boolean isSubscribedTo(NotifType notifType){
        return !optedOutNotifTypes.contains(notifType) && !globalOptOut && pref.containsKey(notifType);
    }

    public void optOutFromNotifType(NotifType notifType){
        optedOutNotifTypes.add(notifType);
        pref.remove(notifType);
        System.out.println("opted out from "+notifType);
    }
}
