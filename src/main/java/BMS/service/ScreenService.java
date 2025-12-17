package BMS.service;

import BMS.models.Screen;
import BMS.repository.ScreenRepository;

public class ScreenService {

    private final ScreenRepository repository;

    public ScreenService(ScreenRepository repository){
        this.repository = repository;
    }

    public void addScreen(Screen screen){
        repository.save(screen);
    }

    public Screen getScreen(String id){
        return repository.getScreen(id);
    }
}
