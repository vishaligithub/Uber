package notification;

public class UserPreferenceService {

    private final UserPrefRepository repository;

    public UserPreferenceService(UserPrefRepository repository){
        this.repository = repository;
    }

    public void addPreference(UserPreference userPreference){
        repository.save(userPreference);
    }

    public UserPreference getPref(String userId){
        return  repository.getPref(userId);
    }
}

