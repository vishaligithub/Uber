package phonepe.repository;


import phonepe.model.User;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryUserRepository implements UserRepository {

    private final Map<Integer, User> userMap = new ConcurrentHashMap<>(Map.of(1, new User()));

    @Override
    public void save(User user) {
        userMap.put(user.getId(), user);
    }

    @Override
    public User findById(int id) {
        return userMap.get(id);
    }
}
