package restaurant;

import java.util.HashMap;
import java.util.Map;

public class InMemoryUserRepository implements UserRepository{

    private  final Map<String, User> userMap = new HashMap<>();
    @Override
    public void saveUser(User user) {
        userMap.put(user.getName(), user);
    }

    @Override
    public User getUser(String name) {

        return userMap.get(name);
    }
}
