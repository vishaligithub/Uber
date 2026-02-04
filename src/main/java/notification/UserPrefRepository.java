package notification;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserPrefRepository {

    private Map<String, UserPreference> preferenceMap = new ConcurrentHashMap<>();

    public void save(UserPreference userPreference){
        preferenceMap.put(userPreference.getUserId(), userPreference);
    }

    public UserPreference getPref(String userId){
        return preferenceMap.getOrDefault(userId, null);
    }
}
