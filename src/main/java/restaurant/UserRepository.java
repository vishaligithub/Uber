package restaurant;

public interface UserRepository {

    void saveUser(User  user);
    User getUser(String id);
}
