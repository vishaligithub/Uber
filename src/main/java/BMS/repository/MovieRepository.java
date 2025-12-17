package BMS.repository;

import BMS.models.Movie;

import java.util.HashMap;
import java.util.Map;

public class MovieRepository {

    private Map<String, Movie> movieMap = new HashMap<>();

    public void save(Movie movie){
        movieMap.put(movie.getId(), movie);
    }

    public Movie findMovie(String movieId){
        return movieMap.get(movieId);
    }
}
