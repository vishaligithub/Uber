package restaurant;

import java.util.UUID;

public class UserManagementService {

    private final  UserRepository userRepository;
    public UserManagementService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public void registerUser(String name, String pincode, Gender gender, String mobileNumber){
        User user = new User(UUID.randomUUID().toString(), mobileNumber, name, gender, pincode);
        userRepository.saveUser(user);
    }

    public void getUser(String id){
        User user = userRepository.getUser(id);
        if (user==null){
            throw new RuntimeException("UserNotFound");
        }
    }
}
