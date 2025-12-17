package BMS.repository;

import BMS.models.Theatre;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TheatreRepository {

    private Map<String, Theatre> theatreMap = new HashMap<>();

    public void create(Theatre theatre){
        theatreMap.put(theatre.getId(), theatre);
    }

    public List<Theatre> listAllTheatresOfALocation(String location){
        return theatreMap.values().stream().filter( loc -> location.equalsIgnoreCase(loc.getLocation())).toList();
    }

    public Theatre getTheatreById(String id){
        return theatreMap.get(id);
    }
}
