package BMS.repository;

import BMS.models.Show;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShowRepository {

    private Map<String,Show> showMap = new HashMap<>();

    public void save(Show show){
        showMap.put(show.getId(), show);
    }

    public Show getShow(String showId){
        return showMap.get(showId);
    }

    public List<Show> showList(){
        return showMap.values().stream().toList();
    }
}
