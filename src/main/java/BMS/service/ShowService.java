package BMS.service;

import BMS.models.*;
import BMS.repository.ScreenRepository;
import BMS.repository.ShowRepository;

import java.util.List;

public class ShowService {

    private final ShowRepository showRepository;
    private final ScreenRepository screenRepository;

    public ShowService(ShowRepository showRepository,  ScreenRepository screenRepository){
        this.showRepository = showRepository;
        this.screenRepository = screenRepository;

    }

    public void addShow(Show show){
        showRepository.save(show);
    }

    public Show getShowById(String showId){
        return showRepository.getShow(showId);
    }

    public List<Show> getShowsByTitle(String movieTitle, String location){
        List<Show> shows = showRepository.showList().stream()
                .filter(show -> show.getShowStatus().equals(ShowEnum.SCHEDULED)
                        && show.getMovie().getName().equalsIgnoreCase(movieTitle))
                .toList();
        return shows.stream().filter( show -> screenRepository.getScreen(show.getScreenId())
                        .getTheatre().getLocation().equalsIgnoreCase(location))
                .toList();
    }


}
