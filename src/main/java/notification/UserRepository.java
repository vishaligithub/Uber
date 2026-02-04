package notification;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserRepository {

    private final Map<String, User> userMap = new ConcurrentHashMap<>();

    public void save(User user){
        userMap.put(user.getId(), user);
    }

    public User getUser(String userId){
        return userMap.getOrDefault(userId, null);
    }
}
