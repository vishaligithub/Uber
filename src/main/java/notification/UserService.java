package notification;

public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository){
        this.repository = repository;
    }

    public void addUser(User user){
        repository.save(user);
    }

    public User getUserById(String userId){
        return repository.getUser(userId);
    }

}
