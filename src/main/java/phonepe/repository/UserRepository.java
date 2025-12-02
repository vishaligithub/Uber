package phonepe.repository;

import phonepe.model.User;

public interface UserRepository {

    void save(User user);
    User findById(int id);
}
