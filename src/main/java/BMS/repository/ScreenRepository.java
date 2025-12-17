package BMS.repository;

import BMS.models.Screen;

import java.util.HashMap;
import java.util.Map;

public class ScreenRepository {

    private Map<String, Screen> screenMap = new HashMap<>();

    public void save(Screen screen){
        screenMap.put(screen.getId(), screen);
    }

    public Screen getScreen(String id){
        return screenMap.get(id);
    }
}
