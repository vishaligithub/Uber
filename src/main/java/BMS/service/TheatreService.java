package BMS.service;

import BMS.models.Theatre;
import BMS.repository.TheatreRepository;

import java.util.List;

public class TheatreService {

    private final  TheatreRepository repository;
    public  TheatreService(TheatreRepository theatreRepository){
        repository = theatreRepository;
    }

    public void addTheatre(Theatre theatre){
        repository.create(theatre);
    }

    public List<Theatre> listAllTheatres(String location){
        return repository.listAllTheatresOfALocation(location);
    }

    public Theatre getTheatre(String id){
        return repository.getTheatreById(id);
    }
  }
